package uk.ac.tees.mad.simpleapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DetailsScreen(medicine: MedicineInfo, onContactSupport: () -> Unit, onBack: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF7F9FC)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Medicine Details",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF17314F)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 18.dp, bottom = 16.dp)
                    .background(
                        Brush.linearGradient(listOf(medicine.color, medicine.color.copy(alpha = 0.75f))),
                        RoundedCornerShape(24.dp)
                    )
                    .padding(18.dp)
            ) {
                Column {
                    Text(
                        text = medicine.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = medicine.type,
                        modifier = Modifier.padding(top = 8.dp),
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            Text(
                text = medicine.description,
                color = Color(0xFF2F3B4D),
                modifier = Modifier.padding(bottom = 14.dp)
            )

            DetailSection(title = "Condition used for", value = medicine.whenToUse)
            DetailSection(title = "How to use", value = medicine.howToUse)
            DetailSection(title = "Caution", value = medicine.caution)

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onContactSupport,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7A1FA2))
            ) {
                Text("Contact support")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEAF2FF), contentColor = Color(0xFF17314F))
            ) {
                Text("Back")
            }
        }
    }
}

@Composable
fun DetailSection(title: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF17314F)
        )
        Text(
            text = value,
            color = Color(0xFF465566),
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Preview(showBackground = true, name = "Medicine Details Screen", widthDp = 390, heightDp = 844)
@Composable
fun DetailsScreenPreview() {
    SimpleAppTheme {
        DetailsScreen(
            medicine = MedicineRepository.searchByName("Paracetamol")
                ?: MedicineInfo(
                    name = "Paracetamol",
                    type = "Pain relief",
                    description = "Paracetamol is used to reduce fever and relieve mild to moderate pain.",
                    whenToUse = "For headache, fever, toothache, sore throat, cold symptoms, and general body pain.",
                    howToUse = "Take as directed on the packet or by a clinician.",
                    caution = "Do not exceed the recommended daily dose.",
                    color = Color(0xFF7ED957)
                ),
            onContactSupport = {},
            onBack = {}
        )
    }
}
