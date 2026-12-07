package uk.ac.tees.mad.simpleapp

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun HomeScreen(
    authManager: AppAuthManager,
    onContactSupport: () -> Unit,
    onSearchByName: () -> Unit,
    onSearchBySymptoms: () -> Unit,
    onLogout: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF7F7F7)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Home",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1F1F1F)
                )

                Button(
                    onClick = onLogout,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB00020))
                ) {
                    Text("Logout")
                }
            }

            Text(
                text = "Welcome to Pharma Care",
                modifier = Modifier.padding(top = 6.dp, bottom = 20.dp),
                color = Color(0xFF5A5A5A)
            )

            HomeOptionCard(
                title = "Contact Support Team",
                subtitle = "Talk to our help desk for any issue.",
                color = Color(0xFF7A1FA2),
                onClick = onContactSupport
            )

            HomeOptionCard(
                title = "Search Medicine by Name",
                subtitle = "Find medicine details quickly.",
                color = Color(0xFF2E8B57),
                onClick = onSearchByName
            )

            HomeOptionCard(
                title = "Search Medicine by Symptoms",
                subtitle = "Check which medicine matches your condition.",
                color = Color(0xFF1E88E5),
                onClick = onSearchBySymptoms
            )
        }
    }
}

@Composable
fun HomeOptionCard(title: String, subtitle: String, color: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .border(1.dp, Color(0xFFE6E6E6), RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .background(color, RoundedCornerShape(50f))
        )

        Spacer(modifier = Modifier.width(14.dp))

        Column(verticalArrangement = Arrangement.Center) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1F1F1F)
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF626262),
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Home Screen", widthDp = 390, heightDp = 844)
@Composable
fun HomeScreenPreview() {
    SimpleAppTheme {
        val context = androidx.compose.ui.platform.LocalContext.current
        HomeScreen(
            authManager = AppAuthManager(context),
            onContactSupport = {},
            onSearchByName = {},
            onSearchBySymptoms = {},
            onLogout = {}
        )
    }
}
