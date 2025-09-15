package com.example.aula15_09

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.gson.Gson

// O Composable que representa a primeira tela. Ele recebe o NavController para poder navegar.
@Composable
fun Tela1(navController: NavController) {
    // Cria uma lista estática de contatos como fonte de dados.
    val contatos = listOf(
        Contato("Legolas", "Elfo", "Ranger", "12")
    )

    // LazyColumn é usado para exibir a lista de forma eficiente, renderizando apenas os itens visíveis.
    LazyColumn {
        // 'items' itera sobre a lista de 'contatos'. O lambda é executado para cada 'contato' na lista.
        items(contatos) { contato ->
            // Exibe um Composable de Texto para cada contato.
            Text(
                text = "${contato.nome} - ${contato.especie} - ${contato.classe} - ${contato.level} - ",
                // O Modifier torna este Text clicável.
                modifier = Modifier
                    .padding(16.dp) // Adiciona um espaçamento para facilitar o clique.
                    .clickable {
                        // AÇÃO DO CLIQUE:
                        // 1. Serializa o objeto 'contato' atual para uma string no formato JSON.
                        val contatoJson = Gson().toJson(contato)
                        // 2. Navega para a rota "tela2", passando a string 'contatoJson' como argumento.
                        // O valor de 'contatoJson' substituirá o placeholder {contatoJson} na definição da rota.
                        navController.navigate("tela2/$contatoJson")
                    }
            )
        }
    }
}