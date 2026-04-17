package com.example.keishaaurelratuassyifa_2417051015_utp_tam

import com.example.keishaaurelratuassyifa_2417051015_utp_tam.model.Burger
import com.example.keishaaurelratuassyifa_2417051015_utp_tam.modell.burgersource
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.keishaaurelratuassyifa_2417051015_utp_tam.ui.theme.KeishaAurelRatuAssyifa_2417051015_UTP_TAMTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KeishaAurelRatuAssyifa_2417051015_UTP_TAMTheme {
                DaftarBurgerScreen()
            }
        }
    }
}

@Composable
fun DaftarBurgerScreen() {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)
    ){
        burgersource.dummyburger.forEach { burger ->
            DetailScreen(burger = burger)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun DetailScreen(burger: Burger) {
    Column(modifier = Modifier.fillMaxWidth()){
        Image(
            painterResource(id = burger.gambar),
            burger.nama,
            Modifier.fillMaxWidth().height(200.dp),
            contentScale = ContentScale.Crop)

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = burger.nama,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = burger.deskripsi,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = burger.harga,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Pesan Sekarang")
            }
    }
}

@Preview(showBackground = true)
@Composable
fun DaftarBurgerScreenPreview() {
    KeishaAurelRatuAssyifa_2417051015_UTP_TAMTheme {
        DaftarBurgerScreen()
    }
}