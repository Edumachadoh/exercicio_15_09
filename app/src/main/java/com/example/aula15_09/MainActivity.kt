package com.example.aula15_09

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier

// A atividade principal do aplicativo.
class MainActivity : ComponentActivity() {
    // O método onCreate é chamado quando a atividade é criada.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 'setContent' é o ponto de entrada para a UI do Jetpack Compose.
        setContent {
            // 'Surface' é um contêiner que aplica um fundo e elevação, seguindo o Material Design.
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                // Chama nosso Composable 'AppNavigation', que inicializa o NavHost e define as rotas.
                // É aqui que a navegação do aplicativo começa.
                AppNavigation()
            }
        }
    }
}







