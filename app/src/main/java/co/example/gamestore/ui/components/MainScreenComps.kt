package co.example.gamestore.ui.components

// <--- Onde os seus Componets de UI devem estar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.example.gamestore.R // <--- Importação explícita da classe R
import androidx.compose.ui.res.painterResource // <--- Necessário para painterResource(id = R.drawable...)
import co.example.gamestore.data.Game
import com.example.gamestore.GameCard
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.res.painterResource


@Composable
fun MainScreen(
    games: List<Game>,
    onGameClick: (Game) -> Unit
) {
    Scaffold(
        topBar = { MainTopBar() }, // <--- Implemente este Composable
        bottomBar = { MainBottomBar() } // <--- Implemente este Composable
    ) { paddingValues ->
        // Lista de Cards de Jogo (Game Cards)
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(games) { game ->
                // O seu componente GameCard (precisa de ser implementado noutro ficheiro)
                GameCard(
                    game = game,
                    onClick = { onGameClick(game) }
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
@Composable
fun MainBottomBar() {
    // Estado para controlar qual item da navegação está selecionado
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf("Featured", "History", "Profile")
    val icons = listOf(R.drawable.ic_star, R.drawable.ic_history, R.drawable.ic_person)

    NavigationBar {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedItem == index,
                onClick = { selectedItem = index },
                icon = {
                    Icon(
                        painter = painterResource(id = icons[index]),
                        contentDescription = item
                    )
                },
                label = { Text(item) }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar() {
   TopAppBar(
       title = { Text("Game Store Company") },
       actions = {
            IconButton(onClick = {
                println("Settings clicked")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_settings),
                    contentDescription = "Configurações"
                )
            }
        }
    )
}