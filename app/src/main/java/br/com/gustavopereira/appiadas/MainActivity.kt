package br.com.gustavopereira.appiadas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.remote.creation.random
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.gustavopereira.appiadas.ui.theme.AppiadasTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppiadasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppiadasScreen(
                    )
                }
            }
        }
    }
}


@Composable
fun AppiadasScreen(modifier: Modifier = Modifier) {

    val piadas = listOf("Piada 1: ", "Piada 2: ", "Piada 3: ")
    var piadaEscolhida by remember { mutableStateOf("Aqui será exibida a piada") }

    fun contarPiada() {
        val numeroEscolhido = Random.nextInt(piadas.size)
        piadaEscolhida = piadas[numeroEscolhido]
    }

    Box (modifier = Modifier.fillMaxSize()) {
        Image(

            painterResource(
                R.drawable.background_joker ) ,
                contentDescription = "Imagem de fundo do Appiadas" ,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop

        )

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally


            
        ) {

            Text(
                text = piadaEscolhida,
                fontSize = 24.sp,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFEA9005),
                textAlign = TextAlign.Center,
                lineHeight = 30.sp

            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { contarPiada()},
                modifier = Modifier.fillMaxWidth()

            ) {
                Text("Nova piada")
            }
        }

    }

}

@Preview
@Composable
fun AppiadasScreenPreview() {
    AppiadasTheme {
        AppiadasScreen()
    }

}