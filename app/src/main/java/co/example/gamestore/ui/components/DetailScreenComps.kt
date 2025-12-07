package co.example.gamestore.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.*
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import co.example.gamestore.BottomSheetContent
import co.example.gamestore.GameDetailsHeader
import co.example.gamestore.PurchasableItemCard
import co.example.gamestore.data.Game
import co.example.gamestore.data.PurchasableItem
import co.example.gamestore.R // Importe R.drawable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailScreen(
    game: Game,
    onBackClick: () -> Unit,
    onBuyItem: (PurchasableItem) -> Unit
) {
    // 1. Controle do Bottom Sheet
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedItemForPurchase by remember { mutableStateOf<PurchasableItem?>(null) }

    Scaffold(
        topBar = { GameDetailTopBar(game.name, onBackClick) } // <--- Componente da Top Bar
    ) { paddingValues ->

        // 2. Conteúdo Principal da Tela (Detalhes e Lista de Itens)
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp)
        ) {
            // Seção 1: Imagem e Descrição (Implemente este bloco)
            item {
                GameDetailsHeader(game)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Itens Compráveis", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Seção 2: Lista de Itens
            items(game.purchasableItems) { item ->
                // O seu componente de cartão de item
                PurchasableItemCard(
                    item = item,
                    onItemClick = {
                        selectedItemForPurchase = it
                        showBottomSheet = true
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    // 3. Modal Bottom Sheet (Se for visível)
    if (showBottomSheet) {
        selectedItemForPurchase?.let { item ->
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState
            ) {
                // Conteúdo do Modal Bottom Sheet (Compra)
                BottomSheetContent(
                    item = item,
                    onConfirmPurchase = {
                        onBuyItem(item)
                        showBottomSheet = false
                    },
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}
@Composable
fun GameDetailTopBar(
    title: String,
    onBackClick: () -> Unit
) {
    // Usa CenterAlignedTopAppBar para centralizar o título
    CenterAlignedTopAppBar(
        title = { Text(title) },

        // Ícone de Navegação (Voltar)
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    // O R.drawable.ic_arrow_back deve estar criado como Vector Asset
                    painter = painterResource(id = R.drawable.ic_arrow_back),
                    contentDescription = "Voltar"
                )
            }
        },

        // Ícone de Ação (Favorito)
        actions = {
            IconButton(onClick = {
                // Lógica para adicionar/remover dos Favoritos
                println("Favorito clicado!")
            }) {
                Icon(
                    // O R.drawable.ic_heart deve estar criado como Vector Asset
                    painter = painterResource(id = R.drawable.ic_heart),
                    contentDescription = "Adicionar aos Favoritos"
                )
            }
        }
    )
}