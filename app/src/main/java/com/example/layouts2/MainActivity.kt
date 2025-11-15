package com.example.layouts2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.layouts2.ui.theme.Layouts2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Layouts2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val model = CitaModel()
                    val presenter = CitaPresenter(model)

                    CitaScreen(presenter = presenter)
                }
            }
        }
    }
}

@Composable
fun CitaScreen(presenter: CitaContract.Presenter) {

    var citaTexto by remember { mutableStateOf("Presiona el botón para una cita.") }

    val view = object : CitaContract.View {
        override fun mostrarCita(cita: String) {
            citaTexto = cita
        }
    }

    DisposableEffect(presenter) {
        presenter.attachView(view)
        onDispose {
            presenter.detachView()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = citaTexto,
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                presenter.onNuevaCitaClicked()
            }
        ) {
            Text("Dame una nueva cita")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Layouts2Theme {
        CitaScreen(presenter = CitaPresenter(CitaModel()))
    }
}