package co.example.gamestore.data


// Importe o pacote R gerado para poder usar R.drawable.
// O seu pacote base é co.example.gamestore
import co.example.gamestore.R

// --- 1. ITENS COMPRÁVEIS (HADES) ---
private val hadesItems = listOf(
    PurchasableItem(
        id = "hades_exp_01",
        name = "Passe de Deus do Olimpo",
        description = "Desbloqueia permanentemente 3 Skins lendárias e um modo de dificuldade extra.",
        price = 9.99, // Tipo DOUBLE (Decimal)
        imageResId = R.drawable.item_hades_god_pass // Tipo INT (R.drawable)
    ),
    PurchasableItem(
        id = "hades_exp_02",
        name = "Banda Sonora Oficial",
        description = "Uma cópia digital dos 42 temas originais do jogo, prontos para download.",
        price = 4.99,
        imageResId = R.drawable.item_hades_soundtrack
    ),
    PurchasableItem(
        id = "hades_exp_03",
        name = "Poder de Éter",
        description = "Um novo Keepsake que permite ao jogador saltar 2 vezes. (Só pode ser comprado após a primeira fuga).",
        price = 1.99,
        imageResId = R.drawable.item_hades_ether_power
    )
)

// --- 2. ITENS COMPRÁVEIS (HOLLOW KNIGHT) ---
private val hkItems = listOf(
    PurchasableItem(
        id = "hk_dlc_01",
        name = "The Godseeker Bundle",
        description = "Pacote que inclui a expansão Godmaster e um novo mapa de localização de todos os Talismãs.",
        price = 7.99,
        imageResId = R.drawable.item_hk_godseeker
    ),
    PurchasableItem(
        id = "hk_item_02",
        name = "Design de Talismã Único",
        description = "Conjunto de 3 designs visuais exclusivos para os seus talismãs favoritos. Apenas cosmético.",
        price = 2.50,
        imageResId = R.drawable.item_hk_talisman_design
    ),
    PurchasableItem(
        id = "hk_item_03",
        name = "Fim da Rainha",
        description = "Expansão de história com uma nova área de floresta, novos bosses e um final alternativo para o jogo.",
        price = 5.99,
        imageResId = R.drawable.item_hk_queens_end
    )
)

// --- 3. LISTA DE JOGOS (A ser usada na MainActivity) ---
val sampleGames = listOf(
    Game(
        id = "hades_001",
        name = "Hades",
        description = "Hades é um roguelike de masmorras da Supergiant Games, no qual você desafia o deus da morte enquanto corta e abre caminho através do Submundo.",
        backgroundResId = R.drawable.`game_cover_hades`,
        detailImageResId = R.drawable.hades_detail_hero,
        purchasableItems = hadesItems
    ),
    Game(
        id = "hollow_001",
        name = "Hollow Knight",
        description = "Domine a arte do combate com espadas para explorar um vasto mundo interconectado de ruínas e selvas em Hallownest. Jogo clássico de Metroidvania.",
        backgroundResId = R.drawable.game_cover_hollow,
        detailImageResId = R.drawable.hollow_detail_protagonist,
        purchasableItems = hkItems
    )
)