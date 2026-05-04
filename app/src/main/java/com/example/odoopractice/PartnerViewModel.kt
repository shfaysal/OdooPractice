package com.example.odoopractice

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class PartnerViewModel(
    odooApi: OdooApi,
    private val service: OdooService
) : ViewModel() {

//    private val service = OdooService(odooApi)

    var partners = mutableStateOf<List<Partner>>(emptyList())
        private set

    var isLoading = mutableStateOf(false)
        private set

    var errorMessage = mutableStateOf<String?>(null)
        private set

    fun loadPartners() {
        viewModelScope.launch {
            try {
                isLoading.value = true
                errorMessage.value = null

                partners.value = service.fetchPartners()

            } catch (e: Exception) {
                errorMessage.value = e.message ?: "Unknown error"

            } finally {
                isLoading.value = false
            }
        }
    }
}