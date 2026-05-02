package com.example.odoopractice

data class Partner(
    val id: Int? = null,
    val name: String? = null,
    val email: String? = null
){

    val safeId get() = id ?: -1
    val safeName get() = name ?: ""
    val safeEmail get() = email ?: ""

}