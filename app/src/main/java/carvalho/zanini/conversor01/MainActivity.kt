package carvalho.zanini.conversor01


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import carvalho.zanini.conversor01.ui.theme.Conversor01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ConversorMoedasApp()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConversorMoedasApp() {
    var valorTexto by remember { mutableStateOf("") }
    var moedaSelecionada by remember { mutableStateOf("Dólar") }
    var resultado by remember { mutableStateOf("Resultado aparecerá aqui") }

    val moedas = listOf("Dólar", "Euro", "Iene")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Conversor de Moedas",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Escolha a moeda:")

        moedas.forEach { moeda ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = moedaSelecionada == moeda,
                    onClick = { moedaSelecionada = moeda }
                )
                Text(text = moeda)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = valorTexto,
            onValueChange = { valorTexto = it },
            label = { Text("Valor em reais") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val valor = valorTexto.toDoubleOrNull()

                resultado = if (valor != null) {
                    val convertido = when (moedaSelecionada) {
                        "Dólar" -> valor * 1
                        "Euro" -> valor / 4.78
                        "Iene" -> valor + 200.0
                        else -> 0.0
                    }

                    "R$ %.2f equivalem a %.2f em %s"
                        .format(valor, convertido, moedaSelecionada)
                } else {
                    "Digite um valor válido."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Converter")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = resultado,
            fontSize = 20.sp
        )
    }
}