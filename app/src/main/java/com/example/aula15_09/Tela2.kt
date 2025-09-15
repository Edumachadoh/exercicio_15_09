package com.example.aula15_09

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Color

// O Composable para a segunda tela. Note que ele recebe um objeto 'Contato' completo, não uma string JSON.
@Composable
fun Tela2(navController: NavController, contato: Contato) {
    // Column para organizar o conteúdo verticalmente e centralizá-lo.
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Exibe o nome do contato, acessando a propriedade '.nome' do objeto recebido.
        Text(text = "Nome: ${contato.nome}")
        // Exibe o telefone do contato, acessando a propriedade '.telefone'.
        Text(text = "Especie: ${contato.especie}")

        // Exibe o telefone do contato, acessando a propriedade '.telefone'.
        Text(text = "Classe: ${contato.classe}")

        // Exibe o telefone do contato, acessando a propriedade '.telefone'.
        Text(text = "Level: ${contato.level}")

        // Adiciona um espaço entre o texto e o botão.
        Spacer(modifier = Modifier.height(16.dp))

        // Botão para retornar à tela anterior.
        Button(onClick = {
            // Chama 'popBackStack' para remover a tela atual da pilha de navegação e voltar para a Tela1.
            navController.popBackStack()
        }) {
            // Texto do botão.
            Text("Voltar")
        }
    }
}