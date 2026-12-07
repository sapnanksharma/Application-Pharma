package uk.ac.tees.mad.simpleapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun SearchBySymptomsScreen(onSearch: (String) -> Unit, onBack: () -> Unit) {
    var symptom by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F7FA)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Search by Symptoms",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1D2A39)
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = symptom,
                onValueChange = { symptom = it },
                label = { Text("Describe your symptoms") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = { if (symptom.isNotBlank()) onSearch(symptom) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
            ) {
                Text("Find medicine")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Try: fever, headache, allergy, pain, sore throat, infection",
                color = Color(0xFF4B5563)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE8E8F0), contentColor = Color(0xFF1D2A39))
            ) {
                Text("Back")
            }
        }
    }
}

@Preview(showBackground = true, name = "Search by Symptoms Screen", widthDp = 390, heightDp = 844)
@Composable
fun SearchBySymptomsScreenPreview() {
    SimpleAppTheme {
        SearchBySymptomsScreen(
            onSearch = {},
            onBack = {}
        )
    }
}
