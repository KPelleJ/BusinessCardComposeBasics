package com.example.businesscardcomposebasics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscardcomposebasics.ui.theme.BusinessCardComposeBasicsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardComposeBasicsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BusinessCardApp()
                }
            }
        }
    }
}

@Composable
fun BusinessCardApp() {
    Column(modifier = Modifier.background(Color(0xFFb8b5a5))) {
        Column(
            Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
            ) {
                val image = painterResource(R.drawable.zealand_logo)
                Image(
                    painter = image,
                    contentDescription = null,
                    modifier = Modifier
                        .height(175.dp)
                        .width(175.dp)
                )
                Text(
                    text = "Kasper Pelle Jensen",
                    fontSize = 32.sp,
                    modifier = Modifier
                        .padding(12.dp)
                )
                Text(
                    text = "Software Developer"
                )
            }
        Column(
            Modifier
                .fillMaxWidth()
                .weight(0.5f)
                .padding(bottom = 60.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
            ) {
            val iconColor = Color(0xFFcee864)
            Row(modifier = Modifier.padding(bottom = 8.dp)) {
                Icon(
                    Icons.Rounded.Phone,
                    contentDescription = "Phone icon",
                    tint = iconColor
                )
                CommunicationInfoText("+45 31 50 26 33")
            }
            Row(modifier = Modifier.padding(bottom = 8.dp)) {
                Icon(
                    Icons.Rounded.Share,
                    contentDescription = "Socials icon",
                    tint = iconColor
                )
                CommunicationInfoText("@KPelleJ")
            }
            Row {
                Icon(
                    Icons.Rounded.Email,
                    contentDescription = "Email icon",
                    tint = iconColor
                )
                CommunicationInfoText("kaj007@edu.zealand.dk")
            }
        }
    }
}

@Composable
fun CommunicationInfoText(info: String) {
    Text(
        text = info,
        fontSize = 24.sp
    )
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BusinessCardComposeBasicsTheme {
        BusinessCardApp()
    }
}