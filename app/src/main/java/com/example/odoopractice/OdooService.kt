package com.example.odoopractice

import androidx.compose.ui.text.Paragraph
import com.google.gson.JsonArray
import com.google.gson.JsonObject

class OdooService (
    private val api: OdooApi
) {

    companion object{
        private val DB = "logeaci"
        private val USERNAME = "sazzadfaysal671@gmail.com"
        private val PASSWORD = "_G7.xwiuuD#n!WP"
    }



    suspend fun login(): Int {

        val body = JsonObject().apply {
            addProperty("jsonrpc", "2.0")
            addProperty("method", "call")

            add("params", JsonObject().apply {
                addProperty("service", "common")
                addProperty("method", "login")
                add("args", JsonArray().apply {
                    add(DB)
                    add(USERNAME)
                    add(PASSWORD)
                })
            })
            addProperty("id",1)
        }

        val response = api.call(body)

        if (response.has("error")){
            throw Exception(response["error"].toString())
        }

        return response["result"].asInt
    }

    suspend fun fetchPartners(): List<Partner> {

        val uid = login()

        val body = JsonObject().apply {
            addProperty("jsonrpc", "2.0")
            addProperty("method","call")

            add("params", JsonObject().apply {
                addProperty("service", "object")
                addProperty("method","execute_kw")

                add("args", JsonArray().apply {
                    add(DB)
                    add(uid)
                    add(PASSWORD)

                    //odoo model
                    add("res.partner")

                    //odoo method
                    add("search_read")

                    //args: domain/filter
                    add(JsonArray().apply {
                        add(JsonArray()) //empty domain = fetch all
                    })

                    //kwargs
                    add(JsonObject().apply {
                        add("fields", JsonArray().apply {
                            add("id")
                            add("name")
                            add("email")
                        })
                        addProperty("limit", 50)
                    })
                })

                addProperty("id",2)
            })

            addProperty("id",1)
        }

        val response = api.call(body)

        if (response.has("error")) {
            throw Exception(response["error"].toString())
        }

        val result = response["result"].asJsonArray

        return result.map { item ->

            val obj = item.asJsonObject

            Partner(
                id = obj["id"].asInt,
                name = obj["name"].asString,
                email = if (obj["email"].isJsonPrimitive && obj["email"].asJsonPrimitive.isString){
                    obj["email"].asString
                }else {
                    null
                }
            )

        }

    }



}