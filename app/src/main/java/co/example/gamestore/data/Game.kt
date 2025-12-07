package co.example.gamestore.data

import android.os.Parcelable
import co.example.gamestore.R
import kotlinx.parcelize.Parcelize

// Define a data class para os itens compráveis (DLCs, expansões, etc.)
@Parcelize
data class PurchasableItem(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val imageResId: Int
) : Parcelable

// Define a data class para os jogos
@Parcelize
data class Game(
    val id: String,
    val name: String,
    val description: String,
    // ID do recurso da imagem de fundo/card.
    val backgroundResId: Int,
    // ID do recurso da imagem de detalhe.
    val detailImageResId: Int,
    val purchasableItems: List<PurchasableItem>
) : Parcelable

// --- GameData.kt (Simulação de serviço Web) ---

// Objeto para fornecer dados de exemplo, imitando uma fonte de dados Web [cite: 12, 18]
object GameData {
    fun getSampleGames(): List<Game> {
        val hadesItems = listOf(
            PurchasableItem("hades_dlc_01", "The Doom Expansion", "bsdvbhvbsk", 19.99, R.drawable.`hades_dlc_doom`),
            PurchasableItem(
                "hades_item_02", "Cosmic Sigil Pack", "4.99",  4.99, R.drawable.hades_item_sigil),

            PurchasableItem("hades_exp_03", "Olympus Trials", "9.99", 9.99, R.drawable.item_hades_god_pass)
        )

        val hollowKnightItems = listOf(
            PurchasableItem("hk_dlc_01", "Godmaster DLC", "R.drawable.item_hk_queens_end", 0.00, R.drawable.item_hk_queens_end),
            PurchasableItem("hk_item_02", "Voidheart Charm", "2.99", 2.99, R.drawable.item_hk_talisman_design),
            PurchasableItem("hk_exp_03", "SilkSong Pre-Order", "14.99", 14.99, R.drawable.hk_exp_silksong)
        )

        // Nota: R.drawable.hades_card, R.drawable.hades_detail, etc. são placeholders.
        // Você deve importar imagens adequadas para a pasta res/drawable. [cite: 76]
        return listOf(
            Game(
                "hades_001",
                "Hades",
                "Hades é um roguelike de masmorras da Supergiant Games, no qual você desafia o deus da morte enquanto corta e abre caminho pelo Submundo da mitologia grega.",
                R.drawable.`game_cover_hades`,
                R.drawable.hades_detail,
                hadesItems
            ),
            Game(
                "hk_002",
                "Hollow Knight",
                "Hollow Knight é um jogo de ação e aventura em 2D de plataforma com foco em combate satisfatório, exploração e uma história sombria e intrigante em Hallownest.",
                R.drawable.game_cover_hollow,
                R.drawable.hollow_detail_protagonist,
                hollowKnightItems
            )
        ) // Deve ter no mínimo 2 jogos com pelo menos 3 itens compráveis cada
    }
}