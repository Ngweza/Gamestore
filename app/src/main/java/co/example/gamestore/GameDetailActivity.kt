package co.example.gamestore
// Altere para o seu package

import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import co.example.gamestore.PurchasableItemCard
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color

import co.example.gamestore.BottomSheetContent
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.material3.Card
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import co.example.gamestore.data.Game
import co.example.gamestore.data.PurchasableItem
import co.example.gamestore.EXTRA_GAME
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import co.example.gamestore.data.GameData
 // Importe os modelos

class GameDetailActivity : ComponentActivity() {

    // Obtém o objeto Game passado via Intent.putExtra [cite: 11]
    private val game: Game? by lazy {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_GAME, Game::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_GAME)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Se o objeto Game for nulo, encerra a Activity
        if (game == null) {
            finish()
            return
        }

        setContent {
            // ... Tema da Aplicação ...
            GameDetailScreen(
                game = game!!,
                onBackClick = { finish() }, // Navegação de volta (Intents) [cite: 11]
                onBuyItem = { item ->
                    // Lógica para mostrar o Toast após a compra [cite: 71]
                    Toast.makeText(
                        this,
                        "Acabou de comprar o item ${item.name} por $${item.price}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            )
        }
    }
}

// --- View/UI Components (GameDetailActivity) ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailScreen(game: Game, onBackClick: () -> Unit, onBuyItem: (PurchasableItem) -> Unit) {
    // Estado para controlar a visibilidade e o conteúdo da ModalBottomSheet [cite: 60]
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf<PurchasableItem?>(null) }

    Scaffold(
        topBar = { DetailTopAppBar(gameName = game.name, onBackClick = onBackClick) }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            // Seção de Detalhes do Jogo
            item {
                GameDetailsHeader(
                    detailImageResId = game.detailImageResId,
                    description = game.description
                )
            }

            // Título para Itens Compráveis [cite: 41]
            item {
                Text(
                    text = "Purchasable Items",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
                )
            }

            // Lista de Itens Compráveis
            items(game.purchasableItems) { item ->
                PurchasableItemCard(
                    item = item,
                    onItemClick = {
                        selectedItem = it
                        showBottomSheet = true // Abre o BottomSheet ao clicar no item [cite: 60]
                    }
                )
            }
        }
    }

    // Modal Bottom Sheet [cite: 60]
    if (showBottomSheet && selectedItem != null) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = sheetState,
            modifier = Modifier.fillMaxHeight(0.5f) // Altura controlável
        ) {
            BottomSheetContent(
                item = selectedItem!!,
                // CORREÇÃO: Remova o ' item -> ' da declaração da lambda.
                onConfirmPurchase = {
                    // Acessamos o item através do estado (o 'selectedItem' já é PurchasableItem)
                    onBuyItem(selectedItem!!)
                    // Encerra o Modal
                    showBottomSheet = false
                }
            )
        }
    }
}

@Composable
fun DetailTopAppBar(gameName: String, onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Botão de voltar [cite: 35]
        Icon(
            painter = painterResource(id = R.drawable.ic_arrow_back), // Assumindo ic_arrow_back
            contentDescription = "Go Back",
            modifier = Modifier
                .size(24.dp)
                .clickable { onBackClick() }
        )
        Spacer(modifier = Modifier.width(16.dp))
        // Nome do Jogo [cite: 35]
        Text(
            text = gameName,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        // Ícone de Favorito (placeholder) [cite: 35]
        Icon(
            painter = painterResource(id = R.drawable.ic_heart), // Assumindo ic_heart
            contentDescription = "Favorite",
            modifier = Modifier.size(24.dp)
        )
    }
    TopAppBar(
        title = { Text(gameName) }, // Usa o nome do jogo

        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_back),
                    contentDescription = "Go Back"
                )
            }
        },
        actions = {
            // Ícone do Favorito (sem ação de clique visível na imagem, mas deve ter um IconButton)
            Icon(
                painter = painterResource(id = R.drawable.ic_heart),
                contentDescription = "Favorite",
                modifier = Modifier.size(24.dp)
            )
        }
    )
}

@Composable
fun GameDetailsHeader(detailImageResId: Int, description: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Imagem do Jogo [cite: 36, 37]
        Image(
            painter = painterResource(id = detailImageResId),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(120.dp)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(8.dp))
        )
        Spacer(modifier = Modifier.width(16.dp))
        // Descrição do Jogo [cite: 38, 39, 40]
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )
    }
}




@Composable
fun PurchasableItemCard(
    item: PurchasableItem,
    onItemClick: (PurchasableItem) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp) // Altura fixa para o item
            .clickable { onItemClick(item) }
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Imagem do Item
            Image(
                painter = painterResource(id = item.imageResId),
                contentDescription = item.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Nome e Descrição
            Column(modifier = Modifier.weight(1f)) {
                Text(item.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    item.description,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis // Usar TextOverflow correto
                )
            }

            // Preço
            Text("$${item.price}", style = MaterialTheme.typography.titleMedium)
        }
    }
}



@Composable
fun BottomSheetContent(
    item: PurchasableItem,
    onConfirmPurchase: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Imagem maior e Título (do item)
        // Replicar a imagem e descrição com mais detalhes (como exigido pelo requisito)
        Text(item.name, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(item.description, style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Preço
            Text("$${item.price}", style = MaterialTheme.typography.titleLarge)

            // Botão "Buy with 1-click"
            Button(
                onClick = onConfirmPurchase,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Magenta) // Cor de exemplo
            ) {
                Text("Buy with 1-click") // [cite: 175]
            }
        }

    }
}

// Preview da Activity (com dados de exemplo) [cite: 75]
@Preview(showBackground = true)
@Composable
fun PreviewGameDetailScreen() {
    val sampleGame = GameData.getSampleGames().first()
    // ... Tema da Aplicação ...
    GameDetailScreen(game = sampleGame, onBackClick = {}, onBuyItem = {})
}