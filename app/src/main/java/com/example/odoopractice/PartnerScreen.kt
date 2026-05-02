package com.example.odoopractice

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PartnerScreen(
    viewModel: PartnerViewModel = viewModel()
) {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Button(
            onClick = {
                viewModel.loadPartners()
            }
        ) {
            Text("Fetch Contacts")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (viewModel.isLoading.value) {
            CircularProgressIndicator()
        }

        viewModel.errorMessage.value?.let { error ->
            Text(text = "Error: $error")
        }

        viewModel.partners.value.forEach { partner ->
            Text(text = "ID: ${partner.id}")
            Text(text = "Name: ${partner.name}")
            Text(text = "Email: ${partner.email ?: "No email"}")
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}