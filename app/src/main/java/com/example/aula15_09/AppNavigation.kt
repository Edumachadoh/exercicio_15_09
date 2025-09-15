package com.example.aula15_09

// Importações necessárias para Navegação e a biblioteca Gson.
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.gson.Gson

// O modelo de dados que será passado entre as telas.
data class Contato(val nome: String, val especie: String, val classe: String, val level: String)

// @Composable indica que esta função descreve um componente de UI.
@Composable
fun AppNavigation() {
    // Cria e armazena uma instância do NavController, que sobrevive a recomposições.
    // Este controlador é o cérebro da navegação.
    val navController = rememberNavController()

    // NavHost é o contêiner que exibe o destino (tela) atual da navegação.
    NavHost(
        navController = navController,         // Associa o controlador à hierarquia de navegação.
        startDestination = "tela1"              // Define a rota que será exibida ao iniciar.
    ) {
        // Define a primeira rota, chamada "tela1".
        composable("tela1") {
            // Quando a rota "tela1" for acessada, o Composable Tela1 será exibido.
            // Passamos o navController para a Tela1 para que ela possa iniciar a navegação para outras telas.
            Tela1(navController)
        }
        // Define a segunda rota, "tela2", que aceita um argumento chamado "contatoJson".
        // A sintaxe "{argumento}" cria um placeholder na rota para receber dados.
        composable("tela2/{contatoJson}") { backStackEntry ->
            // O lambda 'composable' nos dá acesso ao 'backStackEntry', que contém os argumentos passados.
            // Extrai o argumento "contatoJson" da rota. A chave deve ser a mesma definida no placeholder.
            val contatoJson = backStackEntry.arguments?.getString("contatoJson")

            // Usa a biblioteca Gson para deserializar a string JSON de volta para um objeto da classe Contato.
            val contato = Gson().fromJson(contatoJson, Contato::class.java)

            // Exibe a Tela2, passando o objeto 'contato' já reconstruído.
            Tela2(navController, contato)
        }
    }
}