package com.example.gamestore // Altere para o seu package

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import co.example.gamestore.R
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import co.example.gamestore.GameDetailActivity
import co.example.gamestore.data.Game
import co.example.gamestore.data.GameData
// Importe GameData e os modelos

// Constante para a chave do Intent, seguindo as melhores práticas
const val EXTRA_GAME = "extra_game"

class MainActivity : ComponentActivity() {
    private val gameList = GameData.getSampleGames() // Instanciação dos modelos de dados de exemplo [cite: 18]

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // ... Tema da Aplicação ...
            MainScreen(gameList = gameList, onGameClick = { game ->
                navigateToGameDetail(game) // Lógica de navegação
            })
        }
    }

    // Lógica de navegação usando Intents [cite: 11]
    private fun navigateToGameDetail(game: Game) {
        val intent = Intent(this, GameDetailActivity::class.java).apply {
            // Passa o objeto Game para a próxima Activity [cite: 11]
            putExtra(EXTRA_GAME, game)
        }
        startActivity(intent)
    }
}

// --- View/UI Components (MainActivity) ---

@Composable
fun MainScreen(gameList: List<Game>, onGameClick: (Game) -> Unit) {
    Scaffold(
        topBar = { TopAppBarMain() },
        bottomBar = { BottomNavigationBar() }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(gameList) { game ->
                GameCard(game = game, onClick = onGameClick) // Card de jogo [cite: 33]
            }
        }
    }
}

@Composable
fun TopAppBarMain() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Name of the company", // [cite: 22]
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        // Ícone de Definições (placeholder)
        Icon(
            painter = painterResource(id = R.drawable.ic_settings), // Assumindo que você tem um ícone
            contentDescription = "Settings",
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun GameCard(game: Game, onClick: (Game) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick(game) } // Torna o Card clicável [cite: 33]
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Imagem de fundo do Card [cite: 23]
            Image(
                painter = painterResource(id = game.backgroundResId),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            // Sombra para contraste do texto
            Spacer(modifier = Modifier
                .matchParentSize()
                .background(Color.Black.copy(alpha = 0.3f)))

            // Nome do Jogo [cite: 24]
            Text(
                text = game.name,
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) {
        NavigationBarItem(
            selected = true,
            onClick = { /* Navegação para Featured */ },
            icon = { Icon(painterResource(id = R.drawable.ic_star), contentDescription = "Featured") }, // [cite: 27]
            label = { Text("Featured") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { /* Navegação para History */ },
            icon = { Icon(painterResource(id = R.drawable.ic_history), contentDescription = "History") }, // [cite: 28]
            label = { Text("History") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { /* Navegação para Profile */ },
            icon = { Icon(painterResource(id = R.drawable.ic_person), contentDescription = "Profile") }, // [cite: 29]
            label = { Text("Profile") }
        )
    }
}

// Preview da Activity [cite: 75]
@Preview(showBackground = true)
@Composable
fun PreviewMainActivity() {
    // ... Tema da Aplicação ...
    MainScreen(gameList = GameData.getSampleGames(), onGameClick = {})
}