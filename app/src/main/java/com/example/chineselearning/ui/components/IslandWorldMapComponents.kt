package com.example.chineselearning.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.ui.theme.DeepNavy
import com.example.chineselearning.ui.theme.NunitoFontFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

/**
 * Six progressive evolutionary eras across the HaloHanzi 2.5D Flat-Vector Archipelago (HSK 1 - HSK 6).
 */
enum class IslandEra(
    val eraLabel: String,
    val hskLevel: Int
) {
    ERA_1_NATURAL_DAWN("ERA I · ALAM MURNI & FAJAR", 1),
    ERA_2_ANCIENT_PREHISTORIC("ERA II · PERADABAN PURBA", 2),
    ERA_3_CLASSICAL_WONDERS("ERA III · KEAJAIBAN KLASIK", 3),
    ERA_4_STEAMPUNK_MARITIME("ERA IV · MARITIM & STEAMPUNK", 4),
    ERA_5_FUTURISTIC_NEON("ERA V · METROPOLIS FUTURISTIK", 5),
    ERA_6_MYTHIC_COSMOS("ERA VI · MITOLOGI & KOSMOS", 6)
}

/**
 * Distinct per-chapter biome palette & metadata so EVERY island looks unmistakably unique!
 */
data class IslandWorldTheme(
    val unitNumber: Int,
    val islandName: String,
    val era: IslandEra,
    val bannerStart: Color,
    val bannerMid: Color,
    val bannerEnd: Color,
    val bannerAccent: Color,
    val bannerSubtitleColor: Color,
    val oceanColor: Color,
    val oceanWaveColor: Color,
    val shallowHaloColor: Color,
    val landHighlight: Color,
    val landTop: Color,
    val landPatch: Color,
    val landDark: Color,
    val cliffLight: Color,
    val cliffFront: Color,
    val cliffShadow: Color,
    val roadFill: Color,
    val roadBorder: Color,
    val roadDash: Color,
    val bridgeWood: Color,
    val bridgeRail: Color,
    val propPrimary: Color,
    val propSecondary: Color,
    val treeLight: Color,
    val treeDark: Color,
    val activeHexTint: Color,
    val activeHexIconTint: Color
)

/**
 * Geometric definition of a single sculpted archipelago island so every land prop
 * is mathematically guaranteed to sit INSIDE the island terrain (never floating on water!).
 */
private data class IslandBody(
    val cx: Float,
    val cy: Float,
    val rx: Float,
    val ry: Float,
    val seed: Float,
    val cliffDepthDp: Float
) {
    /**
     * Returns a point strictly inside this island's organic boundary at [angleDeg] and [radiusFrac] (0f..0.72f).
     */
    fun pointInside(angleDeg: Float, radiusFrac: Float): Offset {
        val rad = angleDeg * PI.toFloat() / 180f
        val safeFrac = radiusFrac.coerceIn(0f, 0.72f)
        val wobble = 1f +
            0.08f * sin(rad * 3f + seed) +
            0.04f * cos(rad * 5f - seed * 0.8f)
        return Offset(
            x = cx + cos(rad) * rx * safeFrac * wobble,
            y = cy + sin(rad) * ry * safeFrac * wobble
        )
    }

    /**
     * Checks whether [pt] is safely inside this island's plateau with margin.
     */
    fun containsSafely(pt: Offset, marginFrac: Float = 0.78f): Boolean {
        val dx = (pt.x - cx) / (rx * marginFrac)
        val dy = (pt.y - cy) / (ry * marginFrac)
        return (dx * dx + dy * dy) <= 1f
    }
}

/**
 * Exact horizontal normalized X positions for stage nodes along the serpentine archipelago road.
 */
val ARCHIPELAGO_X_FRACTIONS = listOf(
    0.58f, // Node 0: Upper-right bend
    0.34f, // Node 1: Upper-left island
    0.52f, // Node 2: Center stepping islet
    0.70f, // Node 3: Lower-right island
    0.36f, // Node 4: Lower-left bend
    0.60f, // Node 5: Story island bend
    0.48f, // Node 6: Review & Checkpoint island
    0.50f  // Fallback
)

val ARCHIPELAGO_NODE_ROW_HEIGHT: Dp = 116.dp
val ARCHIPELAGO_CHAPTER_TOP_MARGIN: Dp = 28.dp
val ARCHIPELAGO_CHAPTER_BOTTOM_MARGIN: Dp = 28.dp

/**
 * Crisp 6-sided vertical-pointy rounded hexagon shape for stage nodes.
 */
val RoundedHexagonShape = GenericShape { size, _ ->
    val w = size.width
    val h = size.height
    val cx = w / 2f
    val cy = h / 2f
    val rx = w * 0.48f
    val ry = h * 0.49f

    val vertices = List(6) { i ->
        val angleRad = (-90.0 + i * 60.0) * PI / 180.0
        Offset(
            x = cx + (rx * cos(angleRad)).toFloat(),
            y = cy + (ry * sin(angleRad)).toFloat()
        )
    }

    val cornerFrac = 0.18f
    for (i in vertices.indices) {
        val prev = vertices[(i + 5) % 6]
        val curr = vertices[i]
        val next = vertices[(i + 1) % 6]

        val pStart = Offset(
            curr.x + (prev.x - curr.x) * cornerFrac,
            curr.y + (prev.y - curr.y) * cornerFrac
        )
        val pEnd = Offset(
            curr.x + (next.x - curr.x) * cornerFrac,
            curr.y + (next.y - curr.y) * cornerFrac
        )
        if (i == 0) moveTo(pStart.x, pStart.y) else lineTo(pStart.x, pStart.y)
        quadraticTo(curr.x, curr.y, pEnd.x, pEnd.y)
    }
    close()
}

/**
 * Registry mapping every chapter (Bab 1..275) to a DISTINCT biome palette & Island World identity.
 */
object IslandWorldRegistry {

    private val curatedIslandNames: Map<Int, String> = mapOf(
        // HSK 1 — Era I: Alam Murni & Fajar Peradaban (Bab 1-16)
        1 to "Pulau Embun Pagi",
        2 to "Pulau Padang Rumput Hijau",
        3 to "Pulau Lembah Bambu",
        4 to "Pulau Sungai Jernih",
        5 to "Pulau Desa Kayu Perdana",
        6 to "Pulau Teluk Kelapa",
        7 to "Pulau Kebun Buah & Tomat",
        8 to "Pulau Pasar Perahu",
        9 to "Pulau Bukit Kincir Angin",
        10 to "Pulau Taman Bunga Sakura",
        11 to "Pulau Danau Teratai",
        12 to "Pulau Pantai Mercusuar",
        13 to "Pulau Dermaga Nelayan",
        14 to "Pulau Hutan Pinus Salju",
        15 to "Pulau Lembah Pelangi",
        16 to "Pulau Gerbang Fajar",

        // HSK 2 — Era II: Peradaban Purba & Megalitikum (Bab 17-30)
        17 to "Pulau Gua Lukisan Purba",
        18 to "Pulau Lembah Megalit",
        19 to "Pulau Savana Prasejarah",
        20 to "Pulau Api Unggun Suku",
        21 to "Pulau Rawa Pakis Raksasa",
        22 to "Pulau Tebing Fosil",
        23 to "Pulau Desa Perunggu",
        24 to "Pulau Jembatan Akar",
        25 to "Pulau Mata Air Panas",
        26 to "Pulau Bukit Totem",
        27 to "Pulau Kawah Zamrud",
        28 to "Pulau Hutan Purba Kabut",
        29 to "Pulau Altar Matahari",
        30 to "Pulau Gerbang Zaman Kuno",

        // HSK 3 — Era III: Peradaban Kuno & Keajaiban Klasik (Bab 31-55)
        31 to "Pulau Gurun Sphinx & Oasis",
        32 to "Pulau Kafilah Jalur Sutra",
        33 to "Pulau Paviliun Sutra",
        34 to "Pulau Pasar Rempah Kuno",
        35 to "Pulau Kuil Gunung Berkabut",
        36 to "Pulau Taman Gantung",
        37 to "Pulau Pelabuhan Lentera",
        38 to "Pulau Benteng Tembok Batu",
        39 to "Pulau Perpustakaan Gulungan",
        40 to "Pulau Istana Porselen",
        41 to "Pulau Jembatan Giok",
        42 to "Pulau Menara Lonceng",
        43 to "Pulau Lembah Terakota",
        44 to "Pulau Taman Bonsai Dinasti",
        45 to "Pulau Kota Kanal Klasik",
        46 to "Pulau Observatorium Kuno",
        47 to "Pulau Teater Wayang Bayangan",
        48 to "Pulau Suaka Panda Bambu",
        49 to "Pulau Empat Musim Abadi",
        50 to "Pulau Jam Matahari Emas",
        51 to "Pulau Kolam Ikan Koi",
        52 to "Pulau Gerbang Naga Batu",
        53 to "Pulau Akademi Kaligrafi",
        54 to "Pulau Pelabuhan Jung Layar",
        55 to "Pulau Puncak Dinasti",

        // HSK 4 — Era IV: Maritim, Renaisans & Steampunk (Bab 56-105)
        56 to "Pulau Pelabuhan Galleon",
        60 to "Pulau Menara Jam Raksasa",
        65 to "Pulau Kota Kanal Batu",
        70 to "Pulau Bengkel Roda Gigi",
        75 to "Pulau Stasiun Kereta Uap",
        80 to "Pulau Lokomotif Tembaga",
        81 to "Pulau Pelabuhan Zeppelin",
        85 to "Pulau Observatorium Kuningan",
        90 to "Pulau Jembatan Besi Awan",
        95 to "Pulau Mercusuar Tesla",
        100 to "Pulau Menara Kronometer",
        105 to "Pulau Cakrawala Uap",

        // HSK 5 — Era V: Metropolis, Eko-Futuristik & Sci-Fi (Bab 106-185)
        106 to "Pulau Kota Neon Hujan",
        113 to "Pulau Menara Harmoni Kaca",
        120 to "Pulau Taman Vertikal Surya",
        135 to "Pulau Kubah Bawah Laut",
        150 to "Pulau Pelabuhan Antariksa",
        152 to "Pulau Laboratorium Kuantum",
        170 to "Pulau Stasiun Orbit Rendah",
        185 to "Pulau Gerbang Galaksi",

        // HSK 6 — Era VI: Fantasi Tinggi, Mitologi & Kosmos (Bab 186-275)
        186 to "Pulau Awan Melayang",
        200 to "Pulau Hutan Bioluminesensi",
        220 to "Pulau Istana Giok Surgawi",
        240 to "Pulau Dimensi Waktu",
        260 to "Pulau Nebula Kristal",
        275 to "Pulau Puncak Kosmik Abadi"
    )

    fun eraForUnit(unitNumber: Int): IslandEra = when (unitNumber) {
        in 1..16 -> IslandEra.ERA_1_NATURAL_DAWN
        in 17..30 -> IslandEra.ERA_2_ANCIENT_PREHISTORIC
        in 31..55 -> IslandEra.ERA_3_CLASSICAL_WONDERS
        in 56..105 -> IslandEra.ERA_4_STEAMPUNK_MARITIME
        in 106..185 -> IslandEra.ERA_5_FUTURISTIC_NEON
        else -> IslandEra.ERA_6_MYTHIC_COSMOS
    }

    fun eraForHsk(hskLevel: Int): IslandEra = when (hskLevel) {
        1 -> IslandEra.ERA_1_NATURAL_DAWN
        2 -> IslandEra.ERA_2_ANCIENT_PREHISTORIC
        3 -> IslandEra.ERA_3_CLASSICAL_WONDERS
        4 -> IslandEra.ERA_4_STEAMPUNK_MARITIME
        5 -> IslandEra.ERA_5_FUTURISTIC_NEON
        else -> IslandEra.ERA_6_MYTHIC_COSMOS
    }

    private data class BiomeSwatch(
        val bannerStart: Color,
        val bannerMid: Color,
        val bannerEnd: Color,
        val bannerAccent: Color,
        val landHighlight: Color,
        val landTop: Color,
        val landPatch: Color,
        val landDark: Color,
        val cliffLight: Color,
        val cliffFront: Color,
        val cliffShadow: Color,
        val propPrimary: Color,
        val propSecondary: Color,
        val treeLight: Color,
        val treeDark: Color
    )

    fun themeForUnit(
        unitNumber: Int,
        fallbackTitle: String = "Pulau Bab $unitNumber"
    ): IslandWorldTheme {
        val era = eraForUnit(unitNumber)
        val name = curatedIslandNames[unitNumber] ?: "Pulau $fallbackTitle"

        // Rich, unmistakably different biome swatch per chapter!
        val swatch = when (era) {
            IslandEra.ERA_1_NATURAL_DAWN -> when (unitNumber) {
                1 -> BiomeSwatch( // Embun Pagi — fresh lime meadow
                    Color(0xFF1F4A14), Color(0xFF285C1B), Color(0xFF347323), Color(0xFFA8F060),
                    Color(0xFFBBE665), Color(0xFF99CC3B), Color(0xFF84B82E), Color(0xFF6B9E1E),
                    Color(0xFFC48646), Color(0xFFA86E32), Color(0xFF7D4D1E),
                    Color(0xFFC86424), Color(0xFF7D8A99), Color(0xFF73A836), Color(0xFF4F7A22)
                )
                2 -> BiomeSwatch( // Padang Rumput Hijau — emerald mint pasture
                    Color(0xFF15523A), Color(0xFF1C6B4B), Color(0xFF24855E), Color(0xFF95F5C2),
                    Color(0xFF9FE38E), Color(0xFF74C967), Color(0xFF5EB354), Color(0xFF479440),
                    Color(0xFFC9A173), Color(0xFFA88055), Color(0xFF7D5C38),
                    Color(0xFFD96E32), Color(0xFF8C6239), Color(0xFF56B35F), Color(0xFF3A8542)
                )
                3 -> BiomeSwatch( // Lembah Bambu — deep jade bamboo valley
                    Color(0xFF164A32), Color(0xFF1F6344), Color(0xFF297D57), Color(0xFFB5F279),
                    Color(0xFF8AD47D), Color(0xFF5BB35E), Color(0xFF47964B), Color(0xFF367A3A),
                    Color(0xFF95A39B), Color(0xFF75857C), Color(0xFF536159),
                    Color(0xFF3A8536), Color(0xFF8C98A6), Color(0xFF49A84C), Color(0xFF2E7831)
                )
                4 -> BiomeSwatch( // Sungai Jernih — aqua teal riverlands
                    Color(0xFF124D5C), Color(0xFF19667A), Color(0xFF228199), Color(0xFF8CF0FF),
                    Color(0xFF9AE0B5), Color(0xFF6CC998), Color(0xFF53B082), Color(0xFF3E9169),
                    Color(0xFF8CA4B3), Color(0xFF6E8899), Color(0xFF4F6675),
                    Color(0xFFB8632C), Color(0xFF56C9F5), Color(0xFF4EB888), Color(0xFF338A64)
                )
                5 -> BiomeSwatch( // Desa Kayu Perdana — warm autumn ochre hills
                    Color(0xFF6B3E16), Color(0xFF874F1E), Color(0xFFA36126), Color(0xFFFFD875),
                    Color(0xFFE8D574), Color(0xFFD4BA50), Color(0xFFBFA13B), Color(0xFFA38529),
                    Color(0xFFC4794B), Color(0xFFA65E34), Color(0xFF7D4220),
                    Color(0xFFB55D28), Color(0xFFFF8C42), Color(0xFFCC7A29), Color(0xFF9E5518)
                )
                6 -> BiomeSwatch( // Teluk Kelapa — GOLDEN TROPICAL SAND BEACH!
                    Color(0xFF7A5314), Color(0xFF996A1C), Color(0xFFB88125), Color(0xFFFFE58F),
                    Color(0xFFFFEAB0), Color(0xFFF2D488), Color(0xFFE0BD6C), Color(0xFFC7A150),
                    Color(0xFFD9AE73), Color(0xFFBF9256), Color(0xFF966E3A),
                    Color(0xFFD9843B), Color(0xFF56CCF2), Color(0xFF5BB53C), Color(0xFF3E8526)
                )
                7 -> BiomeSwatch( // Kebun Buah & Tomat — RICH RED-SOIL ORCHARD & TOMATO FARM!
                    Color(0xFF7D241C), Color(0xFF9E2F24), Color(0xFFBF3B2E), Color(0xFFFFD166),
                    Color(0xFFAED95B), Color(0xFF8BBF3B), Color(0xFFD97254), Color(0xFF6A9428),
                    Color(0xFFC76B4B), Color(0xFFA85236), Color(0xFF7D3822),
                    Color(0xFFE63946), Color(0xFFFF9F1C), Color(0xFF69A832), Color(0xFF46781E)
                )
                8 -> BiomeSwatch( // Pasar Perahu — warm terracotta Mediterranean plaza
                    Color(0xFF7A351E), Color(0xFF994528), Color(0xFFB85633), Color(0xFFFFD685),
                    Color(0xFFF5D5A6), Color(0xFFE3BA84), Color(0xFFCCA06A), Color(0xFFB08450),
                    Color(0xFFB39B84), Color(0xFF947D68), Color(0xFF6E5A49),
                    Color(0xFFE94F37), Color(0xFF3A86FF), Color(0xFF68A347), Color(0xFF48782E)
                )
                9 -> BiomeSwatch( // Bukit Kincir Angin — GOLDEN WHEAT & SUNFLOWER HILLS!
                    Color(0xFF785A10), Color(0xFF967216), Color(0xFFB58C1E), Color(0xFFFFF08A),
                    Color(0xFFFFEA8A), Color(0xFFEBC954), Color(0xFFD6B13E), Color(0xFFBA962B),
                    Color(0xFFC98A4E), Color(0xFFAD6F36), Color(0xFF855222),
                    Color(0xFFC84B31), Color(0xFFFFD166), Color(0xFF78A83B), Color(0xFF547D26)
                )
                10 -> BiomeSwatch( // Taman Bunga Sakura — SAKURA PINK & LAVENDER MEADOW!
                    Color(0xFF6E2B5B), Color(0xFF8C3975), Color(0xFFAB498F), Color(0xFFFFCCE5),
                    Color(0xFFFAD4E8), Color(0xFFEBB4D2), Color(0xFFD998BE), Color(0xFFC27CA6),
                    Color(0xFFC9A6B5), Color(0xFFA88595), Color(0xFF826271),
                    Color(0xFFE06D94), Color(0xFFB388FF), Color(0xFFFF85B3), Color(0xFFD95B8A)
                )
                11 -> BiomeSwatch( // Danau Teratai — serene turquoise lotus sanctuary
                    Color(0xFF14544E), Color(0xFF1B6E66), Color(0xFF248A80), Color(0xFFFFB8D6),
                    Color(0xFF8AE0C8), Color(0xFF5DC4AA), Color(0xFF47A890), Color(0xFF358A75),
                    Color(0xFF78A199), Color(0xFF5C827B), Color(0xFF42635D),
                    Color(0xFFFF85B3), Color(0xFF47C5EC), Color(0xFF46A884), Color(0xFF2E7D60)
                )
                12 -> BiomeSwatch( // Pantai Mercusuar — bright ivory sand & coral cliffs
                    Color(0xFF802B26), Color(0xFFA13832), Color(0xFFC2463E), Color(0xFFFFE599),
                    Color(0xFFFFF2CC), Color(0xFFF2DDA6), Color(0xFFDFC588), Color(0xFFC7AA6D),
                    Color(0xFFD9876C), Color(0xFFBA6B52), Color(0xFF8F4C38),
                    Color(0xFFE0483E), Color(0xFFFFE066), Color(0xFF5EA844), Color(0xFF407D2B)
                )
                13 -> BiomeSwatch( // Dermaga Nelayan — Nordic slate coastal cliffs
                    Color(0xFF1E4363), Color(0xFF275880), Color(0xFF326E9E), Color(0xFFA6E1FF),
                    Color(0xFFA9D1AE), Color(0xFF86B88E), Color(0xFF6FA178), Color(0xFF588761),
                    Color(0xFF8C9BA8), Color(0xFF6D7D8C), Color(0xFF505E6B),
                    Color(0xFF3A7CA5), Color(0xFFFF9F1C), Color(0xFF548A62), Color(0xFF3A6646)
                )
                14 -> BiomeSwatch( // Hutan Pinus Salju — FROSTED SNOWY ALPINE ISLAND!
                    Color(0xFF1D4961), Color(0xFF265F7D), Color(0xFF327699), Color(0xFFD4F5FF),
                    Color(0xFFF2FAFF), Color(0xFFD8EFF7), Color(0xFFBEDEEB), Color(0xFF9EC7D9),
                    Color(0xFF8A9BA8), Color(0xFF697B8A), Color(0xFF4C5B69),
                    Color(0xFF9C5221), Color(0xFFE0F7FA), Color(0xFF4D947E), Color(0xFF326B5A)
                )
                15 -> BiomeSwatch( // Lembah Pelangi — vivid pastel spring crystal meadow
                    Color(0xFF4A2B7A), Color(0xFF613B9C), Color(0xFF794CBD), Color(0xFFFFE66D),
                    Color(0xFFC2F09C), Color(0xFF99DE73), Color(0xFF82C961), Color(0xFF69B04A),
                    Color(0xFFA898C4), Color(0xFF8A7AA6), Color(0xFF695A82),
                    Color(0xFFFF595E), Color(0xFF9B5DE5), Color(0xFF66C76B), Color(0xFF469E4B)
                )
                else -> BiomeSwatch( // Bab 16 Gerbang Fajar — sunrise imperial amber-gold
                    Color(0xFF802A1B), Color(0xFFA33724), Color(0xFFC4462F), Color(0xFFFFE07D),
                    Color(0xFFFFD89C), Color(0xFFF0BC73), Color(0xFFDBA056), Color(0xFFBF833D),
                    Color(0xFFC97255), Color(0xFFA8583B), Color(0xFF7D3C25),
                    Color(0xFFC83E31), Color(0xFFF2C14E), Color(0xFFD97C32), Color(0xFFA6551B)
                )
            }

            IslandEra.ERA_2_ANCIENT_PREHISTORIC -> when (unitNumber % 5) {
                0 -> BiomeSwatch( // Warm Savana Orange
                    Color(0xFF6E3814), Color(0xFF8C491B), Color(0xFFA85B24), Color(0xFFFFD57A),
                    Color(0xFFF0C975), Color(0xFFDEB057), Color(0xFFC9963E), Color(0xFFAD7C2A),
                    Color(0xFFC97B47), Color(0xFFA85E30), Color(0xFF7D411D),
                    Color(0xFFD4742E), Color(0xFFFFD166), Color(0xFF87A836), Color(0xFF628022)
                )
                1 -> BiomeSwatch( // Volcanic Basalt & Ember
                    Color(0xFF4A2522), Color(0xFF63322D), Color(0xFF7D403A), Color(0xFFFF9E5E),
                    Color(0xFFA89B96), Color(0xFF8C7E79), Color(0xFF736560), Color(0xFF5C4F4B),
                    Color(0xFF756864), Color(0xFF594D4A), Color(0xFF3E3533),
                    Color(0xFFFF6D00), Color(0xFFFFD166), Color(0xFF6D8C46), Color(0xFF4E6930)
                )
                2 -> BiomeSwatch( // Megalithic Mossy Stone
                    Color(0xFF3B4D36), Color(0xFF4D6646), Color(0xFF618059), Color(0xFFD4F29E),
                    Color(0xFFB5CF7E), Color(0xFF95B35D), Color(0xFF7E9C48), Color(0xFF668236),
                    Color(0xFFA3A8A1), Color(0xFF838A81), Color(0xFF60665E),
                    Color(0xFF8A95A2), Color(0xFFD4742E), Color(0xFF6A943E), Color(0xFF4B6E29)
                )
                3 -> BiomeSwatch( // Prehistoric Canyon Red-Sand
                    Color(0xFF75301C), Color(0xFF943E25), Color(0xFFB34D2F), Color(0xFFFFCF87),
                    Color(0xFFF2BE96), Color(0xFFE09F72), Color(0xFFC98457), Color(0xFFAD6B42),
                    Color(0xFFC4684B), Color(0xFFA34F36), Color(0xFF7A3622),
                    Color(0xFFA65E2E), Color(0xFF3FA7D6), Color(0xFF7CA344), Color(0xFF587A2C)
                )
                else -> BiomeSwatch( // Jungle Fern Swamp
                    Color(0xFF1F4F38), Color(0xFF29694B), Color(0xFF34825E), Color(0xFFA6F5B8),
                    Color(0xFF94D685), Color(0xFF6CB865), Color(0xFF559E50), Color(0xFF40823C),
                    Color(0xFF8C7B65), Color(0xFF6E5E4B), Color(0xFF4F4234),
                    Color(0xFFD98236), Color(0xFF52D1F2), Color(0xFF48A352), Color(0xFF2E7537)
                )
            }

            IslandEra.ERA_3_CLASSICAL_WONDERS -> when (unitNumber % 5) {
                1 -> BiomeSwatch( // Golden Sphinx Desert
                    Color(0xFF7A4B12), Color(0xFF996018), Color(0xFFB57622), Color(0xFFFFE082),
                    Color(0xFFFFE49E), Color(0xFFF0C973), Color(0xFFDDB154), Color(0xFFC4963B),
                    Color(0xFFD49650), Color(0xFFB5783A), Color(0xFF875321),
                    Color(0xFFE5B552), Color(0xFF52D1F2), Color(0xFF6FA84B), Color(0xFF4A7F2E)
                )
                2 -> BiomeSwatch( // Imperial Crimson & Jade Dynasty
                    Color(0xFF7A1F1F), Color(0xFF9C2929), Color(0xFFBD3535), Color(0xFFFFE082),
                    Color(0xFFAEE092), Color(0xFF87C46C), Color(0xFF6FA856), Color(0xFF568C40),
                    Color(0xFFC49B7A), Color(0xFFA37B5C), Color(0xFF7A593F),
                    Color(0xFFC83E31), Color(0xFFF2C14E), Color(0xFF5EA853), Color(0xFF3D7D35)
                )
                3 -> BiomeSwatch( // Misty Mountain Monastery (Cool Silver-Green)
                    Color(0xFF2B4A54), Color(0xFF39616E), Color(0xFF487A8A), Color(0xFFC4F0FF),
                    Color(0xFFB8DED0), Color(0xFF92C4B4), Color(0xFF78AB9B), Color(0xFF5E8F80),
                    Color(0xFF95A3AD), Color(0xFF758591), Color(0xFF54636E),
                    Color(0xFFC84B31), Color(0xFFF2C14E), Color(0xFF58997B), Color(0xFF3A7057)
                )
                4 -> BiomeSwatch( // Terracotta & Silk Bazaar
                    Color(0xFF7D3A21), Color(0xFF9E4B2C), Color(0xFFBF5D39), Color(0xFFFFD88A),
                    Color(0xFFF5D2A4), Color(0xFFE3B67D), Color(0xFFCC9B60), Color(0xFFB08048),
                    Color(0xFFC47F5A), Color(0xFFA36240), Color(0xFF784429),
                    Color(0xFFD9534F), Color(0xFFF0AD4E), Color(0xFF6CA348), Color(0xFF4A782D)
                )
                else -> BiomeSwatch( // Porcelain Palace & Blossom Garden
                    Color(0xFF28467A), Color(0xFF355C9E), Color(0xFF4372C2), Color(0xFFFFCCE0),
                    Color(0xFFE8E4F7), Color(0xFFD2CEF0), Color(0xFFB8B3DE), Color(0xFF9D97C7),
                    Color(0xFFA3A8BD), Color(0xFF8389A1), Color(0xFF61677D),
                    Color(0xFF3A7CA5), Color(0xFFFF85B3), Color(0xFFFF85B3), Color(0xFFD45B89)
                )
            }

            IslandEra.ERA_4_STEAMPUNK_MARITIME -> when (unitNumber % 4) {
                0 -> BiomeSwatch( // Copper Brass Shipyard
                    Color(0xFF14423C), Color(0xFF1C5A52), Color(0xFF247066), Color(0xFFF5C156),
                    Color(0xFFAAD96A), Color(0xFF84BE44), Color(0xFF6FA334), Color(0xFF578524),
                    Color(0xFFD18A52), Color(0xFFBA733E), Color(0xFF874D24),
                    Color(0xFFC85A32), Color(0xFFE0A938), Color(0xFF619C42), Color(0xFF3E6E28)
                )
                1 -> BiomeSwatch( // Iron & Cobblestone Clockwork City
                    Color(0xFF2A3B4D), Color(0xFF384F66), Color(0xFF476380), Color(0xFFFFD166),
                    Color(0xFFD6CFC4), Color(0xFFBFB6A8), Color(0xFFA69C8E), Color(0xFF8C8274),
                    Color(0xFF968577), Color(0xFF78685B), Color(0xFF574A40),
                    Color(0xFFD99A2B), Color(0xFF3AAFA9), Color(0xFF5E8C61), Color(0xFF3F6642)
                )
                2 -> BiomeSwatch( // Golden Steam-Train Canyon
                    Color(0xFF6B3A19), Color(0xFF8A4C22), Color(0xFFA85E2C), Color(0xFFFFE082),
                    Color(0xFFF2D08C), Color(0xFFDFB567), Color(0xFFC79B4C), Color(0xFFAD8136),
                    Color(0xFFC47A4B), Color(0xFFA35D33), Color(0xFF784020),
                    Color(0xFFB83B28), Color(0xFFE0A938), Color(0xFF749E44), Color(0xFF51752B)
                )
                else -> BiomeSwatch( // Emerald Airship Highlands
                    Color(0xFF174A47), Color(0xFF1F635F), Color(0xFF297D78), Color(0xFFFFD670),
                    Color(0xFF94DBA8), Color(0xFF69BF84), Color(0xFF52A36C), Color(0xFF3D8554),
                    Color(0xFFB5865E), Color(0xFF966945), Color(0xFF6E4B2E),
                    Color(0xFFE05D44), Color(0xFFF5C758), Color(0xFF4EA66B), Color(0xFF32784A)
                )
            }

            IslandEra.ERA_5_FUTURISTIC_NEON -> when (unitNumber % 4) {
                0 -> BiomeSwatch( // Eco-Cyber Mint Metropolis
                    Color(0xFF122645), Color(0xFF193763), Color(0xFF1F4B7E), Color(0xFF5CE1E6),
                    Color(0xFF8EE0B8), Color(0xFF66C79A), Color(0xFF52B286), Color(0xFF3B946B),
                    Color(0xFF7894B2), Color(0xFF5C7794), Color(0xFF3C526B),
                    Color(0xFFE2F1F8), Color(0xFF22C3D6), Color(0xFF52BF98), Color(0xFF338C6D)
                )
                1 -> BiomeSwatch( // Solar Desert Tech Hub
                    Color(0xFF1C3559), Color(0xFF264878), Color(0xFF315B96), Color(0xFFFFD166),
                    Color(0xFFFFE5A6), Color(0xFFEEC975), Color(0xFFD9B159), Color(0xFFBF9640),
                    Color(0xFF8599B2), Color(0xFF667B94), Color(0xFF485A70),
                    Color(0xFF1E88E5), Color(0xFF5CE1E6), Color(0xFF54B89B), Color(0xFF368A72)
                )
                2 -> BiomeSwatch( // Glacial Quantum Ice Lab
                    Color(0xFF163A5F), Color(0xFF1E4F80), Color(0xFF2865A1), Color(0xFF99F3FF),
                    Color(0xFFEBF7FF), Color(0xFFCDE8FA), Color(0xFFAED4F0), Color(0xFF8DBBE0),
                    Color(0xFF7D9BB8), Color(0xFF5F7D99), Color(0xFF415B75),
                    Color(0xFFFFFFFF), Color(0xFF00D4FF), Color(0xFF4EB8CC), Color(0xFF318699)
                )
                else -> BiomeSwatch( // Neon Violet Spaceport
                    Color(0xFF251A4D), Color(0xFF34256B), Color(0xFF45328A), Color(0xFF66F7FF),
                    Color(0xFFC4B8F2), Color(0xFFA294DE), Color(0xFF8878C7), Color(0xFF6E5EAD),
                    Color(0xFF7D78A6), Color(0xFF5E5A85), Color(0xFF423F63),
                    Color(0xFFFFFFFF), Color(0xFFFF5E99), Color(0xFF5CE1E6), Color(0xFF38A6B0)
                )
            }

            IslandEra.ERA_6_MYTHIC_COSMOS -> when (unitNumber % 4) {
                0 -> BiomeSwatch( // Jade Celestial Cloud Palace
                    Color(0xFF2C1B54), Color(0xFF3E2773), Color(0xFF513494), Color(0xFFFFD875),
                    Color(0xFF9EE3C4), Color(0xFF78CCA6), Color(0xFF62B590), Color(0xFF4A9674),
                    Color(0xFF9E89C9), Color(0xFF846EB0), Color(0xFF5D4885),
                    Color(0xFFFFD166), Color(0xFF9B72E0), Color(0xFF5FC4A0), Color(0xFF3E9475)
                )
                1 -> BiomeSwatch( // Bioluminescent Amethyst Forest
                    Color(0xFF3B185F), Color(0xFF512282), Color(0xFF682EA6), Color(0xFF80FFEA),
                    Color(0xFFD6B3FF), Color(0xFFB58AF2), Color(0xFF9A6CD9), Color(0xFF7F52BD),
                    Color(0xFF8C73B8), Color(0xFF6D5499), Color(0xFF4E3A73),
                    Color(0xFF64FFDA), Color(0xFFFFD166), Color(0xFF64DFDF), Color(0xFF42A8B5)
                )
                2 -> BiomeSwatch( // Golden Phoenix Sun-Cloud Realm
                    Color(0xFF6E2236), Color(0xFF8F2E47), Color(0xFFB03B59), Color(0xFFFFE58F),
                    Color(0xFFFFE8B8), Color(0xFFF5CC84), Color(0xFFE0B163), Color(0xFFC79648),
                    Color(0xFFC98B7D), Color(0xFFA86C5E), Color(0xFF7D4B40),
                    Color(0xFFFF6B6B), Color(0xFFFFD166), Color(0xFFFF9F68), Color(0xFFD46A42)
                )
                else -> BiomeSwatch( // Starlight Ivory Sanctuary
                    Color(0xFF1F2B5E), Color(0xFF2B3C80), Color(0xFF384EA3), Color(0xFFFFE599),
                    Color(0xFFF5F2FF), Color(0xFFDFDAF5), Color(0xFFC7C0E8), Color(0xFFACA4D6),
                    Color(0xFF9B9AC4), Color(0xFF7B7AA6), Color(0xFF5A5982),
                    Color(0xFFFFD166), Color(0xFF7C4DFF), Color(0xFF78B7FA), Color(0xFF4E86C7)
                )
            }
        }

        val (ocean, wave, halo, hexTint, hexIcon) = when (era) {
            IslandEra.ERA_1_NATURAL_DAWN -> Quintuple(Color(0xFF29ACE6), Color(0xFF1D96CF), Color(0xFF56C9F5), Color(0xFFF3E8FF), Color(0xFF7C3AED))
            IslandEra.ERA_2_ANCIENT_PREHISTORIC -> Quintuple(Color(0xFF2BA8D8), Color(0xFF1F92BF), Color(0xFF62C8EB), Color(0xFFFFF1E0), Color(0xFFD97706))
            IslandEra.ERA_3_CLASSICAL_WONDERS -> Quintuple(Color(0xFF28A4DC), Color(0xFF1D8EC4), Color(0xFF5ECAF2), Color(0xFFFFF6DC), Color(0xFFD97706))
            IslandEra.ERA_4_STEAMPUNK_MARITIME -> Quintuple(Color(0xFF2598CC), Color(0xFF1B82B3), Color(0xFF59BFE8), Color(0xFFE3F7F4), Color(0xFF0F766E))
            IslandEra.ERA_5_FUTURISTIC_NEON -> Quintuple(Color(0xFF2288C8), Color(0xFF1873AD), Color(0xFF54B6EB), Color(0xFFE0F7FA), Color(0xFF0284C7))
            IslandEra.ERA_6_MYTHIC_COSMOS -> Quintuple(Color(0xFF497AD8), Color(0xFF3A67BF), Color(0xFF7CA7F2), Color(0xFFF3EBFF), Color(0xFF7C3AED))
        }

        return IslandWorldTheme(
            unitNumber = unitNumber,
            islandName = name,
            era = era,
            bannerStart = swatch.bannerStart,
            bannerMid = swatch.bannerMid,
            bannerEnd = swatch.bannerEnd,
            bannerAccent = swatch.bannerAccent,
            bannerSubtitleColor = Color(0xFFF2F7F5),
            oceanColor = ocean,
            oceanWaveColor = wave,
            shallowHaloColor = halo,
            landHighlight = swatch.landHighlight,
            landTop = swatch.landTop,
            landPatch = swatch.landPatch,
            landDark = swatch.landDark,
            cliffLight = swatch.cliffLight,
            cliffFront = swatch.cliffFront,
            cliffShadow = swatch.cliffShadow,
            roadFill = Color(0xFFF7E5CB),
            roadBorder = Color(0xFFDFC49E),
            roadDash = Color(0xFFB58A5E),
            bridgeWood = Color(0xFFB87643),
            bridgeRail = Color(0xFF8C5226),
            propPrimary = swatch.propPrimary,
            propSecondary = swatch.propSecondary,
            treeLight = swatch.treeLight,
            treeDark = swatch.treeDark,
            activeHexTint = hexTint,
            activeHexIconTint = hexIcon
        )
    }

    private data class Quintuple<A, B, C, D, E>(val first: A, val second: B, val third: C, val fourth: D, val fifth: E)
}

/**
 * Continuous seamless bright azure ocean canvas behind the LazyColumn.
 */
@Composable
fun IslandEraSkyOceanBackdrop(
    era: IslandEra,
    modifier: Modifier = Modifier
) {
    val theme = remember(era) {
        val sampleUnit = when (era) {
            IslandEra.ERA_1_NATURAL_DAWN -> 1
            IslandEra.ERA_2_ANCIENT_PREHISTORIC -> 17
            IslandEra.ERA_3_CLASSICAL_WONDERS -> 31
            IslandEra.ERA_4_STEAMPUNK_MARITIME -> 81
            IslandEra.ERA_5_FUTURISTIC_NEON -> 106
            IslandEra.ERA_6_MYTHIC_COSMOS -> 186
        }
        IslandWorldRegistry.themeForUnit(sampleUnit)
    }

    val infiniteTransition = rememberInfiniteTransition(label = "oceanWaveDrift")
    val waveDrift = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "waveDrift"
    )

    Canvas(modifier = modifier.background(theme.oceanColor)) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas

        val driftPx = (waveDrift.value - 0.5f) * 14.dp.toPx()
        val strokeW = 2.4.dp.toPx()
        val dashPositions = listOf(
            Triple(0.08f, 0.14f, 26f),
            Triple(0.84f, 0.18f, 22f),
            Triple(0.14f, 0.28f, 18f),
            Triple(0.78f, 0.33f, 28f),
            Triple(0.06f, 0.46f, 24f),
            Triple(0.86f, 0.51f, 20f),
            Triple(0.16f, 0.62f, 28f),
            Triple(0.80f, 0.69f, 22f),
            Triple(0.09f, 0.78f, 24f),
            Triple(0.85f, 0.84f, 26f)
        )
        dashPositions.forEachIndexed { idx, (fx, fy, lenDp) ->
            val dir = if (idx % 2 == 0) 1f else -1f
            val x = w * fx + driftPx * dir
            val y = h * fy
            drawLine(
                color = theme.oceanWaveColor.copy(alpha = 0.45f),
                start = Offset(x, y),
                end = Offset(x + lenDp.dp.toPx(), y),
                strokeWidth = strokeW,
                cap = StrokeCap.Round
            )
        }
    }
}

/**
 * Rich 2.5D Flat-Vector Archipelago Canvas for a single Bab (Chapter):
 * Every land asset is anchored mathematically inside its [IslandBody] (zero floating houses/bushes on water!)
 * and every Bab displays its own distinct biome palette & rich themed landmark set!
 */
@Composable
fun ArchipelagoChapterCanvas(
    theme: IslandWorldTheme,
    nodeCount: Int,
    hasPreviousChapter: Boolean,
    hasNextChapter: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val safeNodeCount = nodeCount.coerceAtLeast(1)
    val totalHeight = ARCHIPELAGO_CHAPTER_TOP_MARGIN +
        (ARCHIPELAGO_NODE_ROW_HEIGHT * safeNodeCount) +
        ARCHIPELAGO_CHAPTER_BOTTOM_MARGIN

    val infiniteTransition = rememberInfiniteTransition(label = "islandLife_${theme.unitNumber}")
    val animCycle = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 10000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "animCycle"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(totalHeight)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            if (w <= 0f || h <= 0f) return@Canvas

            val phase = animCycle.value
            val topMarginPx = ARCHIPELAGO_CHAPTER_TOP_MARGIN.toPx()
            val rowHeightPx = ARCHIPELAGO_NODE_ROW_HEIGHT.toPx()

            val nodePoints = List(safeNodeCount) { idx ->
                val xFrac = ARCHIPELAGO_X_FRACTIONS.getOrElse(idx) { 0.50f }
                Offset(
                    x = w * xFrac,
                    y = topMarginPx + idx * rowHeightPx + rowHeightPx * 0.5f
                )
            }

            // Define exact geometric IslandBody instances so ALL land props sit strictly inside land!
            val upperPts = nodePoints.take(2)
            val upperIsland = IslandBody(
                cx = upperPts.map { it.x }.average().toFloat().coerceIn(w * 0.40f, w * 0.56f),
                cy = upperPts.map { it.y }.average().toFloat(),
                rx = w * 0.44f,
                ry = rowHeightPx * 1.12f,
                seed = theme.unitNumber * 1.1f + 0.3f,
                cliffDepthDp = 25f
            )

            val sideIslet = IslandBody(
                cx = w * 0.88f,
                cy = topMarginPx + rowHeightPx * 1.58f,
                rx = w * 0.19f,
                ry = rowHeightPx * 0.42f,
                seed = theme.unitNumber * 1.7f + 2.1f,
                cliffDepthDp = 21f
            )

            val midIsland = if (safeNodeCount >= 3) {
                val midPt = nodePoints[2]
                IslandBody(
                    cx = midPt.x - w * 0.02f,
                    cy = midPt.y + 4.dp.toPx(),
                    rx = w * 0.25f,
                    ry = rowHeightPx * 0.58f,
                    seed = theme.unitNumber * 2.3f + 0.9f,
                    cliffDepthDp = 20f
                )
            } else null

            val lowerIsland = if (safeNodeCount >= 4) {
                val lowerPts = nodePoints.drop(3)
                val lowerMinY = lowerPts.first().y
                val lowerMaxY = lowerPts.last().y
                IslandBody(
                    cx = w * 0.50f,
                    cy = (lowerMinY + lowerMaxY) / 2f,
                    rx = w * 0.46f,
                    ry = (lowerMaxY - lowerMinY) / 2f + rowHeightPx * 0.64f,
                    seed = theme.unitNumber * 3.1f + 1.4f,
                    cliffDepthDp = 26f
                )
            } else null

            // 1. Open ocean wave dashes & sparkles
            drawChapterWaterDetails(theme, w, h, phase)

            // 2. Render all 2.5D layered islands
            drawLayeredArchipelagoIsland(theme, upperIsland)
            drawLayeredArchipelagoIsland(theme, sideIslet)
            midIsland?.let {
                drawLayeredArchipelagoIsland(theme, it)
                drawSeaRockIslet(theme, w * 0.87f, it.cy - 6.dp.toPx(), 16.dp.toPx())
            }
            lowerIsland?.let {
                drawLayeredArchipelagoIsland(theme, it)
                drawSeaRockIslet(theme, w * 0.08f, nodePoints[3].y - rowHeightPx * 0.28f, 17.dp.toPx())
            }

            // 3. Micro-terrain details anchored STRICTLY inside each island's safe interior!
            drawIslandMicroTerrainDetails(theme, upperIsland, midIsland, lowerIsland, nodePoints)

            // 4. Continuous winding cream road with soft drop shadow & dashed center line
            val fullPathPoints = buildList {
                add(Offset(if (hasPreviousChapter) w * 0.50f else w * 0.54f, 0f))
                addAll(nodePoints)
                if (hasNextChapter) {
                    add(Offset(w * 0.50f, h))
                } else {
                    add(Offset(nodePoints.last().x, (nodePoints.last().y + rowHeightPx * 0.42f).coerceAtMost(h - 12.dp.toPx())))
                }
            }

            val roadPath = buildSmoothSplinePath(fullPathPoints)
            drawPath(path = roadPath, color = Color(0x223B260E), style = Stroke(width = 38.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(path = roadPath, color = theme.roadBorder, style = Stroke(width = 34.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(path = roadPath, color = theme.roadFill, style = Stroke(width = 28.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(
                path = roadPath,
                color = theme.roadDash.copy(alpha = 0.72f),
                style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round, pathEffect = PathEffect.dashPathEffect(floatArrayOf(9.dp.toPx(), 10.dp.toPx()), 0f))
            )

            // 5. Arched wooden plank bridges & stepping stones over water crossings
            if (hasPreviousChapter) {
                drawWoodenPlankBridge(theme, Offset(w * 0.50f, 0f), nodePoints.first())
            }
            if (safeNodeCount >= 3) {
                drawSteppingStones(nodePoints[1], nodePoints[2])
            }
            if (safeNodeCount >= 4) {
                drawWoodenPlankBridge(theme, nodePoints[2], nodePoints[3])
            }

            // 6. Rich, Multi-Layered 2.5D Chapter-Themed Landmarks anchored STRICTLY inside islands!
            drawChapterThemedLandmarks(
                theme = theme,
                w = w,
                upperIsland = upperIsland,
                sideIslet = sideIslet,
                midIsland = midIsland,
                lowerIsland = lowerIsland,
                nodePoints = nodePoints,
                animPhase = phase
            )

            // 7. Ambient sky life: tiny soaring seagulls & soft drifting clouds
            drawAmbientSkyAndSeaLife(w, h, theme.unitNumber, phase)
        }

        // Foreground native Compose Hexagon stage nodes
        content()
    }
}

/**
 * Helper to nudge a land prop slightly away from any stage node if needed, while keeping it strictly inside [island].
 */
private fun safeIslandPoint(
    island: IslandBody,
    angleDeg: Float,
    radiusFrac: Float,
    nodePoints: List<Offset>,
    minNodeDistPx: Float
): Offset {
    val candidate = island.pointInside(angleDeg, radiusFrac)
    val tooClose = nodePoints.any { hypot((it.x - candidate.x).toDouble(), (it.y - candidate.y).toDouble()) < minNodeDistPx }
    if (!tooClose) return candidate
    // Try slightly adjusted angle still inside the island
    val alt1 = island.pointInside(angleDeg + 18f, (radiusFrac + 0.05f).coerceAtMost(0.68f))
    if (nodePoints.none { hypot((it.x - alt1.x).toDouble(), (it.y - alt1.y).toDouble()) < minNodeDistPx }) return alt1
    return island.pointInside(angleDeg - 18f, (radiusFrac + 0.05f).coerceAtMost(0.68f))
}

private fun DrawScope.drawChapterWaterDetails(theme: IslandWorldTheme, w: Float, h: Float, phase: Float) {
    val strokeW = 2.2.dp.toPx()
    val seed = theme.unitNumber
    val sway = sin(phase * 2f * PI.toFloat()) * 4.dp.toPx()
    val positions = listOf(
        Offset(w * 0.05f, h * 0.14f),
        Offset(w * 0.80f, h * 0.08f),
        Offset(w * 0.08f, h * 0.38f),
        Offset(w * 0.78f, h * 0.44f),
        Offset(w * 0.06f, h * 0.72f),
        Offset(w * 0.82f, h * 0.78f),
        Offset(w * 0.10f, h * 0.92f)
    )
    positions.forEachIndexed { idx, p ->
        val len = (18f + ((seed + idx * 7) % 14)).dp.toPx()
        val dx = if (idx % 2 == 0) sway else -sway
        drawLine(color = theme.oceanWaveColor.copy(alpha = 0.55f), start = Offset(p.x + dx, p.y), end = Offset(p.x + dx + len, p.y), strokeWidth = strokeW, cap = StrokeCap.Round)
        drawLine(color = Color.White.copy(alpha = 0.45f), start = Offset(p.x + dx + 4.dp.toPx(), p.y - 4.dp.toPx()), end = Offset(p.x + dx + 12.dp.toPx(), p.y - 4.dp.toPx()), strokeWidth = 1.6.dp.toPx(), cap = StrokeCap.Round)
    }
}

private fun DrawScope.buildOrganicBlobPath(cx: Float, cy: Float, rx: Float, ry: Float, seed: Float): Path {
    val steps = 28
    val pts = List(steps) { idx ->
        val a = (idx.toFloat() / steps) * (2f * PI.toFloat())
        val wobble = 1f +
            0.09f * sin(a * 3f + seed) +
            0.05f * cos(a * 5f - seed * 0.8f) +
            0.03f * sin(a * 2f + seed * 1.4f)
        Offset(x = cx + cos(a) * rx * wobble, y = cy + sin(a) * ry * wobble)
    }
    return Path().apply {
        moveTo(pts.first().x, pts.first().y)
        for (i in pts.indices) {
            val curr = pts[i]
            val next = pts[(i + 1) % pts.size]
            val mid = Offset((curr.x + next.x) / 2f, (curr.y + next.y) / 2f)
            quadraticTo(curr.x, curr.y, mid.x, mid.y)
        }
        close()
    }
}

private fun DrawScope.drawLayeredArchipelagoIsland(theme: IslandWorldTheme, body: IslandBody) {
    val cx = body.cx
    val cy = body.cy
    val rx = body.rx
    val ry = body.ry
    val seed = body.seed
    val cliffPx = body.cliffDepthDp.dp.toPx()

    // 1. Outer lagoon halo + crisp white coastal foam ring
    drawPath(path = buildOrganicBlobPath(cx, cy + cliffPx * 0.86f, rx * 1.12f, ry * 1.09f, seed), color = theme.shallowHaloColor.copy(alpha = 0.56f))
    drawPath(path = buildOrganicBlobPath(cx, cy + cliffPx * 0.82f, rx * 1.055f, ry * 1.045f, seed), color = Color.White.copy(alpha = 0.44f), style = Stroke(width = 2.4.dp.toPx()))

    // 2. Deep water shadow under cliff base
    drawPath(path = buildOrganicBlobPath(cx, cy + cliffPx * 1.12f, rx * 1.01f, ry * 1.01f, seed), color = Color(0x320A324D))

    // 3. 3-tone beveled vertical cliff face
    drawPath(path = buildOrganicBlobPath(cx, cy + cliffPx, rx, ry, seed), color = theme.cliffShadow)
    drawPath(path = buildOrganicBlobPath(cx, cy + cliffPx * 0.68f, rx, ry, seed), color = theme.cliffFront)
    drawPath(path = buildOrganicBlobPath(cx - rx * 0.03f, cy + cliffPx * 0.34f, rx * 0.99f, ry * 0.99f, seed), color = theme.cliffLight.copy(alpha = 0.72f))

    for (k in -4..4) {
        val sx = cx + k * (rx * 0.19f)
        val sy = cy + ry * 0.80f
        val isLight = k % 2 == 0
        drawLine(
            color = if (isLight) theme.cliffLight.copy(alpha = 0.48f) else theme.cliffShadow.copy(alpha = 0.62f),
            start = Offset(sx, sy),
            end = Offset(sx + (if (isLight) 1.dp.toPx() else -1.dp.toPx()), sy + cliffPx * 0.78f),
            strokeWidth = if (isLight) 3.dp.toPx() else 2.dp.toPx(),
            cap = StrokeCap.Round
        )
    }

    // 4. Grass/terrain overhang lip right under plateau edge
    drawPath(path = buildOrganicBlobPath(cx, cy + 4.dp.toPx(), rx * 1.005f, ry * 1.005f, seed), color = theme.landDark.copy(alpha = 0.85f))

    // 5. Primary sunlit plateau with vertical sun gradient
    drawPath(
        path = buildOrganicBlobPath(cx, cy, rx, ry, seed),
        brush = Brush.verticalGradient(
            0.0f to theme.landHighlight,
            0.35f to theme.landTop,
            1.0f to theme.landPatch,
            startY = cy - ry,
            endY = cy + ry
        )
    )

    // 6. Sculpted terraced elevation hills inside the plateau
    drawPath(path = buildOrganicBlobPath(cx - rx * 0.16f, cy - ry * 0.14f, rx * 0.62f, ry * 0.56f, seed + 1.2f), color = theme.landPatch.copy(alpha = 0.42f))
    drawPath(path = buildOrganicBlobPath(cx - rx * 0.18f, cy - ry * 0.18f, rx * 0.44f, ry * 0.38f, seed + 1.9f), color = theme.landHighlight.copy(alpha = 0.34f))
    drawPath(path = buildOrganicBlobPath(cx + rx * 0.20f, cy + ry * 0.18f, rx * 0.38f, ry * 0.32f, seed + 2.7f), color = theme.landDark.copy(alpha = 0.22f))
}

/**
 * Anchors bushes, grass tufts, pebbles, & signposts STRICTLY inside each island's plateau!
 */
private fun DrawScope.drawIslandMicroTerrainDetails(
    theme: IslandWorldTheme,
    upperIsland: IslandBody,
    midIsland: IslandBody?,
    lowerIsland: IslandBody?,
    nodePoints: List<Offset>
) {
    val minDist = 44.dp.toPx()
    // Upper island micro-details (all radiusFrac <= 0.62 -> 100% on land!)
    drawDetailedBush(theme, safeIslandPoint(upperIsland, 228f, 0.58f, nodePoints, minDist), 0.95f)
    drawGrassTuft(theme.treeDark, safeIslandPoint(upperIsland, 315f, 0.56f, nodePoints, minDist))
    drawGrassTuft(theme.treeDark, safeIslandPoint(upperIsland, 138f, 0.56f, nodePoints, minDist))
    drawPebbleCluster(safeIslandPoint(upperIsland, 28f, 0.58f, nodePoints, minDist))
    drawRoadSignpost(safeIslandPoint(upperIsland, 260f, 0.44f, nodePoints, minDist))

    midIsland?.let { mid ->
        drawDetailedBush(theme, safeIslandPoint(mid, 175f, 0.54f, nodePoints, 34.dp.toPx()), 0.78f)
        drawGrassTuft(theme.treeDark, safeIslandPoint(mid, 35f, 0.52f, nodePoints, 34.dp.toPx()))
    }

    lowerIsland?.let { low ->
        drawDetailedBush(theme, safeIslandPoint(low, 222f, 0.58f, nodePoints, minDist), 0.95f)
        drawRoadSignpost(safeIslandPoint(low, 312f, 0.50f, nodePoints, minDist))
        drawPebbleCluster(safeIslandPoint(low, 175f, 0.58f, nodePoints, minDist))
        drawDetailedBush(theme, safeIslandPoint(low, 12f, 0.58f, nodePoints, minDist), 0.92f)
        drawGrassTuft(theme.treeDark, safeIslandPoint(low, 142f, 0.56f, nodePoints, minDist))
        drawDetailedBush(theme, safeIslandPoint(low, 58f, 0.58f, nodePoints, minDist), 0.86f)
    }
}

private fun DrawScope.drawDetailedBush(theme: IslandWorldTheme, center: Offset, scale: Float) {
    val r = 7.dp.toPx() * scale
    drawOval(color = Color(0x2E1D380C), topLeft = Offset(center.x - r * 1.55f, center.y + r * 0.10f), size = Size(r * 3.1f, r * 0.9f))
    drawCircle(color = theme.treeDark, radius = r * 0.95f, center = Offset(center.x - r * 0.72f, center.y))
    drawCircle(color = theme.treeDark, radius = r * 0.90f, center = Offset(center.x + r * 0.74f, center.y + r * 0.06f))
    drawCircle(color = theme.treeDark, radius = r * 1.10f, center = Offset(center.x, center.y - r * 0.25f))
    drawCircle(color = theme.treeLight, radius = r * 0.78f, center = Offset(center.x - r * 0.14f, center.y - r * 0.42f))
    drawCircle(color = theme.landHighlight.copy(alpha = 0.65f), radius = r * 0.36f, center = Offset(center.x - r * 0.32f, center.y - r * 0.65f))
}

private fun DrawScope.drawGrassTuft(color: Color, base: Offset) {
    val s = 5.dp.toPx()
    val strokeW = 1.8.dp.toPx()
    drawLine(color = color.copy(alpha = 0.65f), start = base, end = Offset(base.x - s * 0.7f, base.y - s), strokeWidth = strokeW, cap = StrokeCap.Round)
    drawLine(color = color.copy(alpha = 0.75f), start = base, end = Offset(base.x, base.y - s * 1.25f), strokeWidth = strokeW, cap = StrokeCap.Round)
    drawLine(color = color.copy(alpha = 0.65f), start = base, end = Offset(base.x + s * 0.7f, base.y - s), strokeWidth = strokeW, cap = StrokeCap.Round)
}

private fun DrawScope.drawPebbleCluster(center: Offset) {
    drawOval(color = Color(0xFF7B8996), topLeft = Offset(center.x - 6.dp.toPx(), center.y - 2.dp.toPx()), size = Size(9.dp.toPx(), 5.dp.toPx()))
    drawOval(color = Color(0xFFAAB7C4), topLeft = Offset(center.x - 5.dp.toPx(), center.y - 3.dp.toPx()), size = Size(7.dp.toPx(), 3.5.dp.toPx()))
    drawOval(color = Color(0xFF8B99A6), topLeft = Offset(center.x + 4.dp.toPx(), center.y + 1.dp.toPx()), size = Size(6.dp.toPx(), 4.dp.toPx()))
}

private fun DrawScope.drawRoadSignpost(base: Offset) {
    drawOval(color = Color(0x2A1E330E), topLeft = Offset(base.x - 5.dp.toPx(), base.y - 2.dp.toPx()), size = Size(10.dp.toPx(), 4.dp.toPx()))
    drawLine(color = Color(0xFF7A4B22), start = base, end = Offset(base.x, base.y - 14.dp.toPx()), strokeWidth = 2.6.dp.toPx(), cap = StrokeCap.Round)
    val sign = Path().apply {
        moveTo(base.x - 6.dp.toPx(), base.y - 13.dp.toPx())
        lineTo(base.x + 7.dp.toPx(), base.y - 13.dp.toPx())
        lineTo(base.x + 10.dp.toPx(), base.y - 10.dp.toPx())
        lineTo(base.x + 7.dp.toPx(), base.y - 7.dp.toPx())
        lineTo(base.x - 6.dp.toPx(), base.y - 7.dp.toPx())
        close()
    }
    drawPath(path = sign, color = Color(0xFFD99A52))
    drawPath(path = sign, color = Color(0xFF8C5824), style = Stroke(width = 1.dp.toPx()))
}

private fun DrawScope.drawAmbientSkyAndSeaLife(w: Float, h: Float, unitNumber: Int, phase: Float) {
    val drift = sin(phase * 2f * PI.toFloat()) * 10.dp.toPx()
    drawMiniCloud(Offset(w * 0.08f + drift, h * 0.22f), 0.9f)
    drawMiniCloud(Offset(w * 0.90f - drift, h * 0.64f), 0.85f)

    val flap = sin(phase * 4f * PI.toFloat()) * 1.8.dp.toPx()
    val birds = listOf(
        Offset(w * 0.86f, h * 0.11f),
        Offset(w * 0.91f, h * 0.13f),
        Offset(w * 0.08f, h * 0.54f + (unitNumber % 3) * 14.dp.toPx())
    )
    birds.forEach { b ->
        val p = Path().apply {
            moveTo(b.x - 5.dp.toPx(), b.y - flap)
            quadraticTo(b.x - 2.dp.toPx(), b.y - 3.dp.toPx(), b.x, b.y)
            quadraticTo(b.x + 2.dp.toPx(), b.y - 3.dp.toPx(), b.x + 5.dp.toPx(), b.y - flap)
        }
        drawPath(path = p, color = Color.White.copy(alpha = 0.85f), style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round))
    }
}

private fun DrawScope.drawMiniCloud(center: Offset, scale: Float) {
    val r = 10.dp.toPx() * scale
    val c = Color.White.copy(alpha = 0.34f)
    drawCircle(color = c, radius = r, center = center)
    drawCircle(color = c, radius = r * 0.78f, center = Offset(center.x - r * 0.85f, center.y + r * 0.22f))
    drawCircle(color = c, radius = r * 0.72f, center = Offset(center.x + r * 0.82f, center.y + r * 0.25f))
}

private fun DrawScope.drawSeaRockIslet(theme: IslandWorldTheme, cx: Float, cy: Float, radius: Float) {
    drawOval(color = theme.shallowHaloColor.copy(alpha = 0.62f), topLeft = Offset(cx - radius * 1.48f, cy - radius * 0.52f), size = Size(radius * 2.96f, radius * 1.60f))
    drawOval(color = Color.White.copy(alpha = 0.45f), topLeft = Offset(cx - radius * 1.24f, cy - radius * 0.36f), size = Size(radius * 2.48f, radius * 1.28f), style = Stroke(width = 1.8.dp.toPx()))
    val leftRock = Path().apply {
        moveTo(cx - radius, cy + radius * 0.45f)
        lineTo(cx - radius * 0.55f, cy - radius * 0.62f)
        lineTo(cx + radius * 0.12f, cy - radius * 0.72f)
        lineTo(cx, cy + radius * 0.50f)
        close()
    }
    val rightRock = Path().apply {
        moveTo(cx, cy + radius * 0.50f)
        lineTo(cx + radius * 0.12f, cy - radius * 0.72f)
        lineTo(cx + radius * 0.68f, cy - radius * 0.35f)
        lineTo(cx + radius, cy + radius * 0.45f)
        close()
    }
    drawPath(path = leftRock, color = theme.cliffLight)
    drawPath(path = rightRock, color = theme.cliffShadow)
    drawOval(color = theme.landHighlight, topLeft = Offset(cx - radius * 0.54f, cy - radius * 0.76f), size = Size(radius * 1.04f, radius * 0.44f))
}

private fun buildSmoothSplinePath(points: List<Offset>): Path {
    return Path().apply {
        if (points.isEmpty()) return@apply
        moveTo(points.first().x, points.first().y)
        if (points.size == 2) {
            lineTo(points[1].x, points[1].y)
            return@apply
        }
        for (i in 0 until points.lastIndex) {
            val p0 = points[i]
            val p1 = points[i + 1]
            val midY = (p0.y + p1.y) / 2f
            cubicTo(p0.x, midY, p1.x, midY, p1.x, p1.y)
        }
    }
}

private fun DrawScope.drawWoodenPlankBridge(theme: IslandWorldTheme, from: Offset, to: Offset) {
    val midX = (from.x + to.x) / 2f
    val midY = (from.y + to.y) / 2f
    val dx = to.x - from.x
    val dy = to.y - from.y
    val len = hypot(dx.toDouble(), dy.toDouble()).toFloat().coerceAtLeast(1f)
    val ux = dx / len
    val uy = dy / len
    val px = -uy
    val py = ux

    val halfBridgeLen = (len * 0.28f).coerceIn(19.dp.toPx(), 34.dp.toPx())
    val halfWidth = 15.5.dp.toPx()

    val start = Offset(midX - ux * halfBridgeLen, midY - uy * halfBridgeLen)
    val end = Offset(midX + ux * halfBridgeLen, midY + uy * halfBridgeLen)

    drawLine(color = Color(0x42082B42), start = Offset(start.x, start.y + 7.dp.toPx()), end = Offset(end.x, end.y + 7.dp.toPx()), strokeWidth = halfWidth * 2.15f, cap = StrokeCap.Butt)
    drawLine(color = theme.bridgeRail, start = start, end = end, strokeWidth = halfWidth * 2.12f, cap = StrokeCap.Butt)
    drawLine(color = theme.bridgeWood, start = start, end = end, strokeWidth = halfWidth * 1.72f, cap = StrokeCap.Butt)

    val planks = 6
    for (i in 1 until planks) {
        val t = i.toFloat() / planks
        val cx = start.x + (end.x - start.x) * t
        val cy = start.y + (end.y - start.y) * t
        drawLine(color = theme.bridgeRail.copy(alpha = 0.72f), start = Offset(cx - px * halfWidth * 0.86f, cy - py * halfWidth * 0.86f), end = Offset(cx + px * halfWidth * 0.86f, cy + py * halfWidth * 0.86f), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
    }
    listOf(start, end).forEach { postEnd ->
        drawCircle(color = theme.bridgeRail, radius = 3.5.dp.toPx(), center = Offset(postEnd.x - px * halfWidth, postEnd.y - py * halfWidth))
        drawCircle(color = theme.bridgeRail, radius = 3.5.dp.toPx(), center = Offset(postEnd.x + px * halfWidth, postEnd.y + py * halfWidth))
    }
}

private fun DrawScope.drawSteppingStones(from: Offset, to: Offset) {
    for (i in 1..3) {
        val t = 0.34f + i * 0.11f
        val x = from.x + (to.x - from.x) * t
        val y = from.y + (to.y - from.y) * t
        drawOval(color = Color(0x400A324D), topLeft = Offset(x - 8.dp.toPx(), y - 2.dp.toPx()), size = Size(16.dp.toPx(), 8.dp.toPx()))
        drawOval(color = Color(0xFF6F808D), topLeft = Offset(x - 7.5.dp.toPx(), y - 3.5.dp.toPx()), size = Size(15.dp.toPx(), 7.5.dp.toPx()))
        drawOval(color = Color(0xFFB5C4CF), topLeft = Offset(x - 6.dp.toPx(), y - 4.8.dp.toPx()), size = Size(12.dp.toPx(), 5.5.dp.toPx()))
    }
}

/**
 * Rich, chapter-tailored 2.5D Flat-Vector Landmark Dispatcher:
 * EVERY land landmark uses [safeIslandPoint] on its [IslandBody] (radiusFrac <= 0.62)
 * so ZERO houses, huts, trees, or props can EVER float off the island onto the ocean!
 */
private fun DrawScope.drawChapterThemedLandmarks(
    theme: IslandWorldTheme,
    w: Float,
    upperIsland: IslandBody,
    sideIslet: IslandBody,
    midIsland: IslandBody?,
    lowerIsland: IslandBody?,
    nodePoints: List<Offset>,
    animPhase: Float
) {
    val minDist = 52.dp.toPx()
    val boatBob = sin(animPhase * 2f * PI.toFloat()) * 2.5.dp.toPx()

    // Guaranteed ON-LAND anchors inside upperIsland & sideIslet
    val upLeft = safeIslandPoint(upperIsland, 200f, 0.58f, nodePoints, minDist)
    val upLeft2 = safeIslandPoint(upperIsland, 152f, 0.54f, nodePoints, minDist)
    val upRight = safeIslandPoint(upperIsland, 336f, 0.56f, nodePoints, minDist)
    val upRight2 = safeIslandPoint(upperIsland, 24f, 0.54f, nodePoints, minDist)
    val sideCenter = Offset(sideIslet.cx - 4.dp.toPx(), sideIslet.cy)

    // Guaranteed ON-WATER anchors strictly outside the islands
    val waterRight = Offset(w * 0.85f, (midIsland?.cy ?: (upperIsland.cy + 140.dp.toPx())) + 26.dp.toPx())
    val waterLeft = Offset(w * 0.11f, (midIsland?.cy ?: (upperIsland.cy + 140.dp.toPx())) - 12.dp.toPx())

    // Guaranteed ON-LAND anchors inside lowerIsland (strictly radiusFrac <= 0.58!)
    val lowLeftTop = lowerIsland?.let { safeIslandPoint(it, 202f, 0.54f, nodePoints, minDist) }
    val lowLeftMid = lowerIsland?.let { safeIslandPoint(it, 168f, 0.56f, nodePoints, minDist) }
    val lowLeftBot = lowerIsland?.let { safeIslandPoint(it, 134f, 0.54f, nodePoints, minDist) }
    val lowRightTop = lowerIsland?.let { safeIslandPoint(it, 334f, 0.54f, nodePoints, minDist) }
    val lowRightMid = lowerIsland?.let { safeIslandPoint(it, 16f, 0.56f, nodePoints, minDist) }
    val lowRightBot = lowerIsland?.let { safeIslandPoint(it, 52f, 0.54f, nodePoints, minDist) }

    when (theme.era) {
        IslandEra.ERA_1_NATURAL_DAWN -> {
            when (theme.unitNumber) {
                1 -> { // Pulau Embun Pagi
                    drawFlatWaterfallCliff(upLeft.x, upLeft.y, 1.05f)
                    drawFlatHut(theme.propPrimary, upLeft2, 0.98f)
                    drawFlatPineTree(theme, upRight, 1.08f)
                    drawFlatFlowerCluster(upRight2)
                    drawFlatStoneArch(sideCenter)
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF7A59))
                    if (lowerIsland != null) {
                        drawFlatCabin(Color(0xFFC86424), lowLeftTop!!, 1.0f, animPhase)
                        drawFlatHut(Color(0xFFD97834), lowLeftMid!!, 0.88f)
                        drawFlatRoundTree(theme, lowLeftBot!!, 1.06f)
                        drawFlatPineTree(theme, lowRightTop!!, 1.10f)
                        drawFlatFlowerCluster(lowRightMid!!)
                        drawFlatHut(theme.propPrimary, lowRightBot!!, 0.94f)
                    }
                }
                2 -> { // Pulau Padang Rumput Hijau
                    drawFlatCabin(Color(0xFFC86A32), upLeft, 1.04f, animPhase)
                    drawFlatWoodenFence(upLeft2)
                    drawFlatRoundTree(theme, upRight, 1.02f)
                    drawFlatFlowerCluster(upRight2)
                    drawFlatRoundTree(theme, sideCenter, 0.95f)
                    if (lowerIsland != null) {
                        drawFlatWoodenFence(lowLeftTop!!)
                        drawFlatFlowerCluster(lowLeftMid!!)
                        drawFlatPineTree(theme, lowLeftBot!!, 1.06f)
                        drawFlatCabin(Color(0xFFD97B38), lowRightTop!!, 0.98f, animPhase)
                        drawFlatRoundTree(theme, lowRightMid!!, 0.98f)
                        drawFlatFlowerCluster(lowRightBot!!)
                    }
                }
                3 -> { // Pulau Lembah Bambu
                    drawFlatBambooGrove(upLeft, 1.12f)
                    drawFlatStoneLantern(upLeft2)
                    drawFlatBambooGrove(upRight, 1.04f)
                    drawFlatBambooGrove(upRight2, 0.90f)
                    drawFlatStoneLantern(sideCenter)
                    if (lowerIsland != null) {
                        drawFlatLotusPond(lowLeftTop!!, hasPinkLotus = false)
                        drawFlatBambooGrove(lowLeftMid!!, 1.06f)
                        drawFlatStoneLantern(lowLeftBot!!)
                        drawFlatBambooGrove(lowRightTop!!, 1.12f)
                        drawFlatPagoda(lowRightMid!!, Color(0xFF3E8E3A), Color(0xFFFFD166), 0.85f)
                        drawFlatBambooGrove(lowRightBot!!, 0.98f)
                    }
                }
                4 -> { // Pulau Sungai Jernih
                    drawFlatWaterfallCliff(upLeft.x, upLeft.y, 1.08f)
                    drawFlatCabin(Color(0xFFB8632C), upLeft2, 0.94f, animPhase)
                    drawFlatPineTree(theme, upRight, 1.04f)
                    drawFlatStoneArch(sideCenter)
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF6B57))
                    drawFlatWoodenPier(waterLeft)
                    if (lowerIsland != null) {
                        drawFlatCabin(Color(0xFF3A7CA5), lowLeftTop!!, 1.0f, animPhase)
                        drawFlatRoundTree(theme, lowLeftMid!!, 1.02f)
                        drawFlatPineTree(theme, lowLeftBot!!, 1.06f)
                        drawFlatLotusPond(lowRightTop!!, hasPinkLotus = false)
                        drawFlatRoundTree(theme, lowRightMid!!, 1.04f)
                        drawFlatFlowerCluster(lowRightBot!!)
                    }
                }
                5 -> { // Pulau Desa Kayu Perdana (Autumn ochre hills + log cabins + campfires)
                    drawFlatCabin(Color(0xFFB55D28), upLeft, 1.06f, animPhase)
                    drawFlatCampfire(upLeft2)
                    drawFlatPineTree(theme, upRight, 1.10f)
                    drawFlatHut(theme.propPrimary, upRight2, 0.90f)
                    drawFlatHut(theme.propPrimary, sideCenter, 0.88f)
                    if (lowerIsland != null) {
                        drawFlatCampfire(lowLeftTop!!)
                        drawFlatCabin(Color(0xFFA85422), lowLeftMid!!, 0.98f, animPhase)
                        drawFlatPineTree(theme, lowLeftBot!!, 1.08f)
                        drawFlatCabin(Color(0xFFC86B32), lowRightTop!!, 1.02f, animPhase)
                        drawFlatWoodenFence(lowRightMid!!)
                        drawFlatHut(theme.propPrimary, lowRightBot!!, 0.92f)
                    }
                }
                6 -> { // Pulau Teluk Kelapa (Golden Sand Beach + Coconut Palms + Sailboats!)
                    drawFlatPalmTree(upLeft, 1.14f)
                    drawFlatHut(Color(0xFFD9843B), upLeft2, 0.96f)
                    drawFlatPalmTree(upRight, 1.06f)
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF8C42))
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFF56CCF2))
                    drawFlatPalmTree(sideCenter, 0.96f)
                    if (lowerIsland != null) {
                        drawFlatPalmTree(lowLeftTop!!, 1.08f)
                        drawFlatHut(Color(0xFFD9843B), lowLeftMid!!, 0.92f)
                        drawFlatPalmTree(lowLeftBot!!, 1.02f)
                        drawFlatPalmTree(lowRightTop!!, 1.08f)
                        drawFlatOasisPool(lowRightMid!!)
                        drawFlatPalmTree(lowRightBot!!, 0.96f)
                    }
                }
                7 -> { // Pulau Kebun Buah & Tomat (Red Barn + Tomato Garden Patch + Apple/Orange Orchard!)
                    drawFlatCabin(Color(0xFFD6382E), upLeft, 1.08f, animPhase) // Red Farm Barn
                    drawFlatTomatoPatch(upLeft2)
                    drawFlatFruitTree(theme, upRight, Color(0xFFE63946), 1.10f)
                    drawFlatFruitTree(theme, upRight2, Color(0xFFFF9F1C), 0.96f)
                    drawFlatFruitTree(theme, sideCenter, Color(0xFFE63946), 0.94f)
                    if (lowerIsland != null) {
                        drawFlatTomatoPatch(lowLeftTop!!)
                        drawFlatFruitTree(theme, lowLeftMid!!, Color(0xFFFF9F1C), 1.08f)
                        drawFlatWoodenFence(lowLeftBot!!)
                        drawFlatFruitTree(theme, lowRightTop!!, Color(0xFFE63946), 1.08f)
                        drawFlatTomatoPatch(lowRightMid!!)
                        drawFlatFruitTree(theme, lowRightBot!!, Color(0xFFFF9F1C), 1.02f)
                    }
                }
                8 -> { // Pulau Pasar Perahu (Terracotta Plaza + Striped Market Stalls + Sailboat Fleet!)
                    drawFlatMarketStall(upLeft, Color(0xFFE94F37))
                    drawFlatMarketStall(upLeft2, Color(0xFF3A86FF))
                    drawFlatRoundTree(theme, upRight, 1.0f)
                    drawFlatMarketStall(sideCenter, Color(0xFFFF9F1C))
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFFC145))
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFE94F37))
                    if (lowerIsland != null) {
                        drawFlatMarketStall(lowLeftTop!!, Color(0xFF2EC4B6))
                        drawFlatCabin(Color(0xFFC85A32), lowLeftMid!!, 0.96f, animPhase)
                        drawFlatPineTree(theme, lowLeftBot!!, 1.0f)
                        drawFlatMarketStall(lowRightTop!!, Color(0xFFE94F37))
                        drawFlatMarketStall(lowRightMid!!, Color(0xFFFF9F1C))
                        drawFlatRoundTree(theme, lowRightBot!!, 0.98f)
                    }
                }
                9 -> { // Pulau Bukit Kincir Angin (Golden Wheat Hills + Spinning Windmills + Tulip Beds!)
                    drawFlatWindmill(upLeft, 1.14f, animPhase)
                    drawFlatWoodenFence(upLeft2)
                    drawFlatFlowerCluster(upRight)
                    drawFlatRoundTree(theme, sideCenter, 0.96f)
                    if (lowerIsland != null) {
                        drawFlatFlowerCluster(lowLeftTop!!)
                        drawFlatCabin(Color(0xFFC86424), lowLeftMid!!, 0.98f, animPhase)
                        drawFlatWoodenFence(lowLeftBot!!)
                        drawFlatWindmill(lowRightTop!!, 1.06f, animPhase + 0.3f)
                        drawFlatFlowerCluster(lowRightMid!!)
                        drawFlatPineTree(theme, lowRightBot!!, 1.04f)
                    }
                }
                10 -> { // Pulau Taman Bunga Sakura (Sakura Pink Trees + Gazebos + Flowerbeds!)
                    drawFlatSakuraTree(upLeft, 1.12f)
                    drawFlatFlowerCluster(upLeft2)
                    drawFlatSakuraTree(upRight, 1.04f)
                    drawFlatGazebo(sideCenter)
                    if (lowerIsland != null) {
                        drawFlatGazebo(lowLeftTop!!)
                        drawFlatSakuraTree(lowLeftMid!!, 1.08f)
                        drawFlatFlowerCluster(lowLeftBot!!)
                        drawFlatSakuraTree(lowRightTop!!, 1.06f)
                        drawFlatFlowerCluster(lowRightMid!!)
                        drawFlatSakuraTree(lowRightBot!!, 0.98f)
                    }
                }
                11 -> { // Pulau Danau Teratai (Turquoise Lotus Ponds + Bamboo + Stone Lanterns!)
                    drawFlatLotusPond(upLeft, hasPinkLotus = true)
                    drawFlatStoneLantern(upLeft2)
                    drawFlatBambooGrove(upRight, 1.02f)
                    drawFlatStoneArch(sideCenter)
                    if (lowerIsland != null) {
                        drawFlatRoundTree(theme, lowLeftTop!!, 1.04f)
                        drawFlatLotusPond(lowLeftMid!!, hasPinkLotus = true)
                        drawFlatBambooGrove(lowLeftBot!!, 1.02f)
                        drawFlatLotusPond(lowRightTop!!, hasPinkLotus = true)
                        drawFlatStoneLantern(lowRightMid!!)
                        drawFlatBambooGrove(lowRightBot!!, 0.96f)
                    }
                }
                12 -> { // Pulau Pantai Mercusuar (Ivory Sand + Striped Lighthouses + Sailboats!)
                    drawFlatLighthouse(upLeft, 1.14f)
                    drawFlatPalmTree(upLeft2, 1.0f)
                    drawFlatPalmTree(upRight, 1.02f)
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF6B57))
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFFFC145))
                    drawFlatPalmTree(sideCenter, 0.95f)
                    if (lowerIsland != null) {
                        drawFlatCabin(Color(0xFFC86424), lowLeftTop!!, 0.98f, animPhase)
                        drawFlatPalmTree(lowLeftMid!!, 1.04f)
                        drawFlatPalmTree(lowLeftBot!!, 0.98f)
                        drawFlatLighthouse(lowRightTop!!, 1.0f)
                        drawFlatPalmTree(lowRightMid!!, 0.96f)
                        drawFlatHut(Color(0xFFD9843B), lowRightBot!!, 0.92f)
                    }
                }
                13 -> { // Pulau Dermaga Nelayan (Nordic Blue Cabins + Wooden Piers + Sailboats!)
                    drawFlatCabin(Color(0xFF3A7CA5), upLeft, 1.06f, animPhase)
                    drawFlatPineTree(theme, upLeft2, 1.02f)
                    drawFlatPineTree(theme, upRight, 1.04f)
                    drawFlatWoodenPier(waterRight)
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFE94F37))
                    drawFlatHut(Color(0xFF3A7CA5), sideCenter, 0.90f)
                    if (lowerIsland != null) {
                        drawFlatPineTree(theme, lowLeftTop!!, 1.06f)
                        drawFlatCabin(Color(0xFF2F6690), lowLeftMid!!, 1.0f, animPhase)
                        drawFlatWoodenFence(lowLeftBot!!)
                        drawFlatCabin(Color(0xFF3A7CA5), lowRightTop!!, 0.98f, animPhase)
                        drawFlatPineTree(theme, lowRightMid!!, 1.02f)
                        drawFlatHut(Color(0xFF2F6690), lowRightBot!!, 0.90f)
                    }
                }
                14 -> { // Pulau Hutan Pinus Salju (Snow-capped Alpine Pines + Warm Log Cabins!)
                    drawFlatSnowyPineTree(upLeft, 1.18f)
                    drawFlatSnowyPineTree(upLeft2, 1.02f)
                    drawFlatSnowyPineTree(upRight, 1.12f)
                    drawFlatCabin(Color(0xFF9C5221), sideCenter, 0.92f, animPhase)
                    if (lowerIsland != null) {
                        drawFlatCabin(Color(0xFF9C5221), lowLeftTop!!, 1.04f, animPhase)
                        drawFlatSnowyPineTree(lowLeftMid!!, 1.10f)
                        drawFlatSnowyPineTree(lowLeftBot!!, 1.04f)
                        drawFlatSnowyPineTree(lowRightTop!!, 1.16f)
                        drawFlatSnowyPineTree(lowRightMid!!, 1.0f)
                        drawFlatCabin(Color(0xFF8C461B), lowRightBot!!, 0.94f, animPhase)
                    }
                }
                15 -> { // Pulau Lembah Pelangi (Vivid Rainbow Arcs + Waterfall + Wildflowers!)
                    drawFlatRainbowArc(Offset(upLeft.x + 8.dp.toPx(), upLeft.y + 4.dp.toPx()), 32.dp.toPx())
                    drawFlatWaterfallCliff(upLeft.x, upLeft.y + 8.dp.toPx(), 0.98f)
                    drawFlatFlowerCluster(upLeft2)
                    drawFlatFlowerCluster(upRight)
                    drawFlatStoneArch(sideCenter)
                    if (lowerIsland != null) {
                        drawFlatRoundTree(theme, lowLeftTop!!, 1.06f)
                        drawFlatFlowerCluster(lowLeftMid!!)
                        drawFlatPineTree(theme, lowLeftBot!!, 1.02f)
                        drawFlatRainbowArc(lowRightTop!!, 26.dp.toPx())
                        drawFlatFlowerCluster(lowRightMid!!)
                        drawFlatGazebo(lowRightBot!!)
                    }
                }
                else -> { // Bab 16 Pulau Gerbang Fajar (Imperial Red-Gold Paifang Gate + Lanterns!)
                    drawFlatPaifangGate(upLeft, 1.10f)
                    drawFlatStoneLantern(upLeft2)
                    drawFlatPineTree(theme, upRight, 1.06f)
                    drawFlatStoneLantern(sideCenter)
                    if (lowerIsland != null) {
                        drawFlatStoneLantern(lowLeftTop!!)
                        drawFlatCabin(Color(0xFFC84B31), lowLeftMid!!, 0.98f, animPhase)
                        drawFlatPineTree(theme, lowLeftBot!!, 1.06f)
                        drawFlatPaifangGate(lowRightTop!!, 1.0f)
                        drawFlatFlowerCluster(lowRightMid!!)
                        drawFlatStoneLantern(lowRightBot!!)
                    }
                }
            }
        }

        IslandEra.ERA_2_ANCIENT_PREHISTORIC -> {
            when (theme.unitNumber % 4) {
                0 -> {
                    drawFlatCampfire(upLeft); drawFlatHut(theme.propPrimary, upLeft2, 1.04f)
                    drawFlatPineTree(theme, upRight, 1.02f); drawFlatMegalithArch(sideCenter)
                }
                1 -> {
                    drawFlatVolcanoPeak(upLeft, 1.10f, animPhase); drawFlatCampfire(upLeft2)
                    drawFlatPineTree(theme, upRight, 1.02f); drawFlatHut(theme.propPrimary, sideCenter, 0.92f)
                }
                2 -> {
                    drawFlatMegalithArch(upLeft); drawFlatHut(theme.propPrimary, upLeft2, 0.96f)
                    drawFlatRoundTree(theme, upRight, 1.04f); drawFlatTotemPole(sideCenter)
                }
                else -> {
                    drawFlatTotemPole(upLeft); drawFlatCampfire(upLeft2)
                    drawFlatPineTree(theme, upRight, 1.0f); drawFlatMegalithArch(sideCenter)
                }
            }
            if (lowerIsland != null) {
                drawFlatHut(theme.propPrimary, lowLeftTop!!, 1.0f)
                drawFlatCampfire(lowLeftMid!!)
                drawFlatTotemPole(lowLeftBot!!)
                drawFlatMegalithArch(lowRightTop!!)
                drawFlatRoundTree(theme, lowRightMid!!, 1.0f)
                drawFlatHut(theme.propPrimary, lowRightBot!!, 0.94f)
            }
        }

        IslandEra.ERA_3_CLASSICAL_WONDERS -> {
            when (theme.unitNumber % 4) {
                3 -> { // Desert Pyramids + Oasis + Palms
                    drawFlatPyramid(upLeft, 34.dp.toPx())
                    drawFlatPyramid(upLeft2, 24.dp.toPx())
                    drawFlatPalmTree(upRight, 1.04f)
                    drawFlatOasisPool(sideCenter)
                }
                0 -> {
                    drawFlatPaifangGate(upLeft, 1.08f); drawFlatStoneLantern(upLeft2)
                    drawFlatBambooGrove(upRight, 1.04f); drawFlatLotusPond(sideCenter, hasPinkLotus = true)
                }
                1 -> {
                    drawFlatPagoda(upLeft, Color(0xFFC84B31), Color(0xFFF2C14E), 1.06f)
                    drawFlatLotusPond(upLeft2, hasPinkLotus = true)
                    drawFlatPineTree(theme, upRight, 1.04f); drawFlatStoneLantern(sideCenter)
                }
                else -> {
                    drawFlatGreatWallTower(upLeft); drawFlatStoneLantern(upLeft2)
                    drawFlatPalmTree(upRight, 1.02f); drawFlatPaifangGate(sideCenter, 0.88f)
                }
            }
            if (lowerIsland != null) {
                drawFlatOasisPool(lowLeftTop!!)
                drawFlatPyramid(lowLeftMid!!, 26.dp.toPx())
                drawFlatPalmTree(lowLeftBot!!, 1.0f)
                drawFlatPagoda(lowRightTop!!, Color(0xFFC84B31), Color(0xFFF2C14E), 0.98f)
                drawFlatStoneLantern(lowRightMid!!)
                drawFlatGreatWallTower(lowRightBot!!)
            }
        }

        IslandEra.ERA_4_STEAMPUNK_MARITIME -> {
            drawFlatSteampunkWorkshop(theme, upLeft, animPhase)
            drawFlatBrassGear(upLeft2, 14.dp.toPx(), animPhase)
            if (theme.unitNumber % 2 == 0) {
                drawFlatZeppelin(Offset(upRight.x - 6.dp.toPx(), upRight.y + boatBob))
            } else {
                drawFlatLighthouse(upRight, 1.02f)
            }
            drawFlatBrassGear(sideCenter, 15.dp.toPx(), -animPhase)
            drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFE0A938))
            if (lowerIsland != null) {
                drawFlatBrassGear(lowLeftTop!!, 17.dp.toPx(), animPhase)
                drawFlatZeppelin(Offset(lowLeftMid!!.x + 4.dp.toPx(), lowLeftMid.y - boatBob))
                drawFlatPineTree(theme, lowLeftBot!!, 1.02f)
                drawFlatSteampunkWorkshop(theme, lowRightTop!!, animPhase + 0.4f)
                drawFlatBrassGear(lowRightMid!!, 13.dp.toPx(), -animPhase)
                drawFlatLighthouse(lowRightBot!!, 0.92f)
            }
        }

        IslandEra.ERA_5_FUTURISTIC_NEON -> {
            drawFlatFutureDome(theme, upLeft, 24.dp.toPx())
            drawFlatNeonTower(theme, upLeft2)
            drawFlatRoundTree(theme, upRight, 1.02f)
            if (theme.unitNumber % 2 == 0) drawFlatRocketPad(sideCenter) else drawFlatNeonTower(theme, sideCenter)
            if (lowerIsland != null) {
                drawFlatFutureDome(theme, lowLeftTop!!, 20.dp.toPx())
                drawFlatRocketPad(lowLeftMid!!)
                drawFlatRoundTree(theme, lowLeftBot!!, 0.98f)
                drawFlatNeonTower(theme, lowRightTop!!)
                drawFlatFutureDome(theme, lowRightMid!!, 18.dp.toPx())
                drawFlatNeonTower(theme, lowRightBot!!)
            }
        }

        IslandEra.ERA_6_MYTHIC_COSMOS -> {
            drawFlatPagoda(upLeft, Color(0xFF3E9C82), Color(0xFFFFD166), 1.08f)
            drawFlatCrystalSpire(theme, upLeft2)
            drawFlatRainbowArc(upRight, 24.dp.toPx())
            drawFlatCrystalSpire(theme, sideCenter)
            if (lowerIsland != null) {
                drawFlatPagoda(lowLeftTop!!, Color(0xFF5B4B9E), Color(0xFFFFD166), 0.98f)
                drawFlatCrystalSpire(theme, lowLeftMid!!)
                drawFlatLotusPond(lowLeftBot!!, hasPinkLotus = true)
                drawFlatCrystalSpire(theme, lowRightTop!!)
                drawFlatSakuraTree(lowRightMid!!, 1.04f)
                drawFlatPagoda(lowRightBot!!, Color(0xFF3E9C82), Color(0xFFFFD166), 0.90f)
            }
        }
    }
}

// =========================================================================
// MULTI-LAYERED 2.5D ILLUSTRATED LANDMARK PRIMITIVES
// =========================================================================

private fun DrawScope.drawFlatTomatoPatch(center: Offset) {
    // Rich soil garden bed with neat rows of red tomatoes & leafy vines
    drawRoundRect(
        color = Color(0xFF7D4827),
        topLeft = Offset(center.x - 16.dp.toPx(), center.y - 9.dp.toPx()),
        size = Size(32.dp.toPx(), 18.dp.toPx()),
        cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx())
    )
    drawRoundRect(
        color = Color(0xFF9C5D34),
        topLeft = Offset(center.x - 14.dp.toPx(), center.y - 7.dp.toPx()),
        size = Size(28.dp.toPx(), 14.dp.toPx()),
        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
    )
    val rows = listOf(-3.5f, 3.5f)
    val cols = listOf(-9f, 0f, 9f)
    rows.forEach { dy ->
        cols.forEach { dx ->
            val p = Offset(center.x + dx.dp.toPx(), center.y + dy.dp.toPx())
            drawCircle(color = Color(0xFF4CAF50), radius = 4.2.dp.toPx(), center = p)
            drawCircle(color = Color(0xFFE63946), radius = 2.6.dp.toPx(), center = Offset(p.x + 1.dp.toPx(), p.y - 0.8.dp.toPx()))
            drawCircle(color = Color.White.copy(alpha = 0.7f), radius = 0.8.dp.toPx(), center = Offset(p.x + 0.3.dp.toPx(), p.y - 1.5.dp.toPx()))
        }
    }
}

private fun DrawScope.drawFlatSakuraTree(baseCenter: Offset, scale: Float) {
    val r = 12.5.dp.toPx() * scale
    drawOval(color = Color(0x28542642), topLeft = Offset(baseCenter.x - r * 0.90f, baseCenter.y - 3.dp.toPx()), size = Size(r * 1.8f, 6.5.dp.toPx() * scale))
    drawRect(color = Color(0xFF6B3E2E), topLeft = Offset(baseCenter.x - 2.4.dp.toPx() * scale, baseCenter.y - r * 0.95f), size = Size(4.8.dp.toPx() * scale, r * 0.95f))
    drawCircle(color = Color(0xFFE87EA8), radius = r, center = Offset(baseCenter.x, baseCenter.y - r * 1.32f))
    drawCircle(color = Color(0xFFE87EA8), radius = r * 0.72f, center = Offset(baseCenter.x + r * 0.56f, baseCenter.y - r * 1.15f))
    drawCircle(color = Color(0xFFFFA8CC), radius = r * 0.84f, center = Offset(baseCenter.x - r * 0.22f, baseCenter.y - r * 1.48f))
    drawCircle(color = Color(0xFFFFD6E8), radius = r * 0.40f, center = Offset(baseCenter.x - r * 0.42f, baseCenter.y - r * 1.72f))
}

private fun DrawScope.drawFlatSnowyPineTree(baseCenter: Offset, scale: Float) {
    val w = 24.dp.toPx() * scale
    val h = 34.dp.toPx() * scale
    drawOval(color = Color(0x28294A5C), topLeft = Offset(baseCenter.x - w * 0.50f, baseCenter.y - 3.dp.toPx()), size = Size(w, 7.5.dp.toPx() * scale))
    drawRect(color = Color(0xFF6B4226), topLeft = Offset(baseCenter.x - 2.6.dp.toPx() * scale, baseCenter.y - 7.dp.toPx() * scale), size = Size(5.2.dp.toPx() * scale, 7.dp.toPx() * scale))
    val tiers = listOf(Triple(0.16f, 0.54f, 0.72f), Triple(0.40f, 0.44f, 0.88f), Triple(0.64f, 0.34f, 1.04f))
    tiers.forEach { (botF, halfWF, topF) ->
        val pine = Path().apply {
            moveTo(baseCenter.x, baseCenter.y - h * topF)
            lineTo(baseCenter.x - w * halfWF, baseCenter.y - h * botF)
            lineTo(baseCenter.x + w * halfWF, baseCenter.y - h * botF)
            close()
        }
        drawPath(path = pine, color = Color(0xFF3E7D6A))
        // Crisp white snow cap on top of each pine tier
        val snow = Path().apply {
            moveTo(baseCenter.x, baseCenter.y - h * topF)
            lineTo(baseCenter.x - w * halfWF * 0.52f, baseCenter.y - h * (topF - (topF - botF) * 0.46f))
            lineTo(baseCenter.x + w * halfWF * 0.52f, baseCenter.y - h * (topF - (topF - botF) * 0.46f))
            close()
        }
        drawPath(path = snow, color = Color(0xFFF5FBFF))
    }
}

private fun DrawScope.drawFlatHut(hutColor: Color, baseCenter: Offset, scale: Float) {
    val w = 26.dp.toPx() * scale
    val h = 23.dp.toPx() * scale
    drawOval(color = Color(0x34213B0E), topLeft = Offset(baseCenter.x - w * 0.62f, baseCenter.y - h * 0.12f), size = Size(w * 1.24f, h * 0.36f))
    val body = Path().apply {
        moveTo(baseCenter.x - w * 0.5f, baseCenter.y)
        cubicTo(baseCenter.x - w * 0.48f, baseCenter.y - h * 1.08f, baseCenter.x + w * 0.48f, baseCenter.y - h * 1.08f, baseCenter.x + w * 0.5f, baseCenter.y)
        close()
    }
    drawPath(path = body, color = hutColor)
    val shade = Path().apply {
        moveTo(baseCenter.x + w * 0.08f, baseCenter.y)
        cubicTo(baseCenter.x + w * 0.20f, baseCenter.y - h * 0.72f, baseCenter.x + w * 0.44f, baseCenter.y - h * 0.76f, baseCenter.x + w * 0.50f, baseCenter.y)
        close()
    }
    drawPath(path = shade, color = Color(0x284D1F06))
    drawLine(color = Color(0x38FFF1D6), start = Offset(baseCenter.x - w * 0.32f, baseCenter.y - h * 0.58f), end = Offset(baseCenter.x + w * 0.28f, baseCenter.y - h * 0.58f), strokeWidth = 1.6.dp.toPx() * scale, cap = StrokeCap.Round)
    drawRoundRect(color = Color(0xFF4D240B), topLeft = Offset(baseCenter.x - w * 0.16f, baseCenter.y - h * 0.44f), size = Size(w * 0.32f, h * 0.44f), cornerRadius = CornerRadius(w * 0.16f, w * 0.16f))
    drawCircle(color = Color(0x80FFD166), radius = w * 0.07f, center = Offset(baseCenter.x, baseCenter.y - h * 0.20f))
}

private fun DrawScope.drawFlatCabin(roofColor: Color, baseCenter: Offset, scale: Float, animPhase: Float) {
    val w = 30.dp.toPx() * scale
    val h = 19.dp.toPx() * scale
    drawOval(color = Color(0x30213B0E), topLeft = Offset(baseCenter.x - w * 0.62f, baseCenter.y - 3.dp.toPx()), size = Size(w * 1.24f, 8.dp.toPx() * scale))
    val chimneyX = baseCenter.x + w * 0.28f
    drawRect(color = Color(0xFF8C5824), topLeft = Offset(chimneyX - 3.dp.toPx() * scale, baseCenter.y - h * 1.62f), size = Size(6.dp.toPx() * scale, 10.dp.toPx() * scale))
    val rise = (animPhase * 8f).dp.toPx() * scale
    drawCircle(color = Color.White.copy(alpha = 0.72f * (1f - animPhase * 0.5f)), radius = 3.2.dp.toPx() * scale, center = Offset(chimneyX + 2.dp.toPx() * scale, baseCenter.y - h * 1.82f - rise * 0.5f))
    drawCircle(color = Color.White.copy(alpha = 0.48f * (1f - animPhase * 0.5f)), radius = 4.4.dp.toPx() * scale, center = Offset(chimneyX + 5.dp.toPx() * scale, baseCenter.y - h * 2.15f - rise))

    drawRoundRect(color = Color(0xFFF6E6CC), topLeft = Offset(baseCenter.x - w * 0.46f, baseCenter.y - h), size = Size(w * 0.92f, h), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRect(color = Color(0xFFE0CAA8), topLeft = Offset(baseCenter.x + w * 0.16f, baseCenter.y - h), size = Size(w * 0.30f, h))
    val roofLeft = Path().apply {
        moveTo(baseCenter.x - w * 0.60f, baseCenter.y - h + 2.dp.toPx())
        lineTo(baseCenter.x, baseCenter.y - h * 1.78f)
        lineTo(baseCenter.x, baseCenter.y - h + 2.dp.toPx())
        close()
    }
    val roofRight = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - h * 1.78f)
        lineTo(baseCenter.x + w * 0.60f, baseCenter.y - h + 2.dp.toPx())
        lineTo(baseCenter.x, baseCenter.y - h + 2.dp.toPx())
        close()
    }
    drawPath(path = roofLeft, color = roofColor)
    drawPath(path = roofRight, color = Color(roofColor.red * 0.82f, roofColor.green * 0.82f, roofColor.blue * 0.82f, 1f))
    drawRoundRect(color = Color(0xFF6B3C1B), topLeft = Offset(baseCenter.x - w * 0.28f, baseCenter.y - h * 0.58f), size = Size(w * 0.24f, h * 0.58f), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawRoundRect(color = Color(0xFFFFD166), topLeft = Offset(baseCenter.x + w * 0.08f, baseCenter.y - h * 0.66f), size = Size(w * 0.24f, h * 0.34f), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
}

private fun DrawScope.drawFlatPineTree(theme: IslandWorldTheme, baseCenter: Offset, scale: Float) {
    val w = 24.dp.toPx() * scale
    val h = 34.dp.toPx() * scale
    drawOval(color = Color(0x301E380C), topLeft = Offset(baseCenter.x - w * 0.50f, baseCenter.y - 3.dp.toPx()), size = Size(w, 7.5.dp.toPx() * scale))
    drawRect(color = Color(0xFF6E431D), topLeft = Offset(baseCenter.x - 2.6.dp.toPx() * scale, baseCenter.y - 7.dp.toPx() * scale), size = Size(5.2.dp.toPx() * scale, 7.dp.toPx() * scale))
    val tiers = listOf(Triple(0.16f, 0.54f, 0.72f), Triple(0.40f, 0.44f, 0.88f), Triple(0.64f, 0.34f, 1.04f))
    tiers.forEachIndexed { idx, (botF, halfWF, topF) ->
        val leftTri = Path().apply {
            moveTo(baseCenter.x, baseCenter.y - h * topF)
            lineTo(baseCenter.x - w * halfWF, baseCenter.y - h * botF)
            lineTo(baseCenter.x, baseCenter.y - h * botF)
            close()
        }
        val rightTri = Path().apply {
            moveTo(baseCenter.x, baseCenter.y - h * topF)
            lineTo(baseCenter.x + w * halfWF, baseCenter.y - h * botF)
            lineTo(baseCenter.x, baseCenter.y - h * botF)
            close()
        }
        drawPath(path = leftTri, color = if (idx == 2) theme.landHighlight else theme.treeLight)
        drawPath(path = rightTri, color = theme.treeDark)
    }
}

private fun DrawScope.drawFlatRoundTree(theme: IslandWorldTheme, baseCenter: Offset, scale: Float) {
    val r = 12.dp.toPx() * scale
    drawOval(color = Color(0x301E380C), topLeft = Offset(baseCenter.x - r * 0.90f, baseCenter.y - 3.dp.toPx()), size = Size(r * 1.8f, 6.5.dp.toPx() * scale))
    drawRect(color = Color(0xFF6E431D), topLeft = Offset(baseCenter.x - 2.4.dp.toPx() * scale, baseCenter.y - r * 0.95f), size = Size(4.8.dp.toPx() * scale, r * 0.95f))
    drawCircle(color = theme.treeDark, radius = r, center = Offset(baseCenter.x, baseCenter.y - r * 1.32f))
    drawCircle(color = theme.treeDark, radius = r * 0.72f, center = Offset(baseCenter.x + r * 0.56f, baseCenter.y - r * 1.15f))
    drawCircle(color = theme.treeLight, radius = r * 0.82f, center = Offset(baseCenter.x - r * 0.22f, baseCenter.y - r * 1.48f))
    drawCircle(color = theme.landHighlight.copy(alpha = 0.72f), radius = r * 0.36f, center = Offset(baseCenter.x - r * 0.42f, baseCenter.y - r * 1.72f))
}

private fun DrawScope.drawFlatFruitTree(theme: IslandWorldTheme, baseCenter: Offset, fruitColor: Color, scale: Float) {
    drawFlatRoundTree(theme, baseCenter, scale)
    val r = 12.dp.toPx() * scale
    val cy = baseCenter.y - r * 1.40f
    listOf(
        Offset(baseCenter.x - r * 0.38f, cy - r * 0.16f),
        Offset(baseCenter.x + r * 0.36f, cy + r * 0.08f),
        Offset(baseCenter.x + r * 0.04f, cy - r * 0.46f),
        Offset(baseCenter.x - r * 0.12f, cy + r * 0.26f)
    ).forEach { fp ->
        drawCircle(color = fruitColor, radius = 2.7.dp.toPx() * scale, center = fp)
        drawCircle(color = Color.White.copy(alpha = 0.7f), radius = 0.9.dp.toPx() * scale, center = Offset(fp.x - 0.8.dp.toPx(), fp.y - 0.8.dp.toPx()))
    }
}

private fun DrawScope.drawFlatPalmTree(baseCenter: Offset, scale: Float) {
    val h = 30.dp.toPx() * scale
    drawOval(color = Color(0x281E380C), topLeft = Offset(baseCenter.x - 10.dp.toPx() * scale, baseCenter.y - 3.dp.toPx()), size = Size(20.dp.toPx() * scale, 6.dp.toPx() * scale))
    val trunk = Path().apply {
        moveTo(baseCenter.x, baseCenter.y)
        quadraticTo(baseCenter.x - 7.dp.toPx() * scale, baseCenter.y - h * 0.5f, baseCenter.x + 3.dp.toPx() * scale, baseCenter.y - h)
    }
    drawPath(path = trunk, color = Color(0xFF9C6639), style = Stroke(width = 4.4.dp.toPx() * scale, cap = StrokeCap.Round))
    val crown = Offset(baseCenter.x + 3.dp.toPx() * scale, baseCenter.y - h)
    drawCircle(color = Color(0xFF6B3C1B), radius = 2.4.dp.toPx() * scale, center = Offset(crown.x - 2.dp.toPx() * scale, crown.y + 2.dp.toPx() * scale))
    drawCircle(color = Color(0xFF6B3C1B), radius = 2.4.dp.toPx() * scale, center = Offset(crown.x + 2.5.dp.toPx() * scale, crown.y + 2.5.dp.toPx() * scale))
    listOf(-160f, -118f, -65f, -18f, 32f, 70f).forEachIndexed { idx, deg ->
        val rad = deg * PI / 180.0
        val end = Offset(crown.x + (15.dp.toPx() * scale * cos(rad)).toFloat(), crown.y + (12.dp.toPx() * scale * sin(rad)).toFloat())
        drawLine(color = if (idx % 2 == 0) Color(0xFF5FB539) else Color(0xFF428228), start = crown, end = end, strokeWidth = 4.2.dp.toPx() * scale, cap = StrokeCap.Round)
    }
}

private fun DrawScope.drawFlatBambooGrove(baseCenter: Offset, scale: Float) {
    val stalks = listOf(-9f to 30f, -1f to 36f, 7f to 27f)
    stalks.forEach { (dxDp, hDp) ->
        val x = baseCenter.x + dxDp.dp.toPx() * scale
        val h = hDp.dp.toPx() * scale
        drawLine(color = Color(0xFF3A8536), start = Offset(x, baseCenter.y), end = Offset(x, baseCenter.y - h), strokeWidth = 3.8.dp.toPx() * scale, cap = StrokeCap.Round)
        drawLine(color = Color(0xFFA8E66E), start = Offset(x - 2.dp.toPx() * scale, baseCenter.y - h * 0.4f), end = Offset(x + 2.dp.toPx() * scale, baseCenter.y - h * 0.4f), strokeWidth = 1.4.dp.toPx())
        drawLine(color = Color(0xFFA8E66E), start = Offset(x - 2.dp.toPx() * scale, baseCenter.y - h * 0.72f), end = Offset(x + 2.dp.toPx() * scale, baseCenter.y - h * 0.72f), strokeWidth = 1.4.dp.toPx())
        drawOval(color = Color(0xFF6CC24A), topLeft = Offset(x + 1.dp.toPx(), baseCenter.y - h * 0.78f), size = Size(9.dp.toPx() * scale, 3.8.dp.toPx() * scale))
        drawOval(color = Color(0xFF8BE05E), topLeft = Offset(x - 10.dp.toPx() * scale, baseCenter.y - h * 0.96f), size = Size(9.dp.toPx() * scale, 3.8.dp.toPx() * scale))
    }
}

private fun DrawScope.drawFlatFlowerCluster(center: Offset) {
    val flowers = listOf(
        Triple(-9f, 2f, Color(0xFFFF6B9D)),
        Triple(0f, -6f, Color(0xFFFFD166)),
        Triple(10f, 1f, Color(0xFFB388FF)),
        Triple(3f, 7f, Color(0xFFFF8C42)),
        Triple(-5f, -3f, Color(0xFFFFF59D))
    )
    flowers.forEach { (dx, dy, c) ->
        val p = Offset(center.x + dx.dp.toPx(), center.y + dy.dp.toPx())
        drawCircle(color = Color(0xFF4F7A22), radius = 4.4.dp.toPx(), center = Offset(p.x, p.y + 1.5.dp.toPx()))
        drawCircle(color = c, radius = 3.8.dp.toPx(), center = p)
        drawCircle(color = Color.White, radius = 1.4.dp.toPx(), center = p)
    }
}

private fun DrawScope.drawFlatWoodenFence(center: Offset) {
    val leftStart = Offset(center.x - 13.dp.toPx(), center.y)
    val postColor = Color(0xFF8C5628)
    for (i in 0..3) {
        val px = leftStart.x + i * 9.dp.toPx()
        drawLine(color = postColor, start = Offset(px, leftStart.y), end = Offset(px, leftStart.y - 11.dp.toPx()), strokeWidth = 2.8.dp.toPx(), cap = StrokeCap.Round)
    }
    drawLine(color = Color(0xFFC98D52), start = Offset(leftStart.x, leftStart.y - 8.dp.toPx()), end = Offset(leftStart.x + 27.dp.toPx(), leftStart.y - 8.dp.toPx()), strokeWidth = 2.4.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color = Color(0xFFC98D52), start = Offset(leftStart.x, leftStart.y - 3.5.dp.toPx()), end = Offset(leftStart.x + 27.dp.toPx(), leftStart.y - 3.5.dp.toPx()), strokeWidth = 2.4.dp.toPx(), cap = StrokeCap.Round)
}

private fun DrawScope.drawFlatWindmill(baseCenter: Offset, scale: Float, animPhase: Float) {
    val h = 34.dp.toPx() * scale
    drawOval(color = Color(0x301E380C), topLeft = Offset(baseCenter.x - 13.dp.toPx() * scale, baseCenter.y - 3.dp.toPx()), size = Size(26.dp.toPx() * scale, 7.dp.toPx() * scale))
    val bodyLeft = Path().apply {
        moveTo(baseCenter.x - 10.dp.toPx() * scale, baseCenter.y)
        lineTo(baseCenter.x - 6.dp.toPx() * scale, baseCenter.y - h)
        lineTo(baseCenter.x, baseCenter.y - h)
        lineTo(baseCenter.x, baseCenter.y)
        close()
    }
    val bodyRight = Path().apply {
        moveTo(baseCenter.x, baseCenter.y)
        lineTo(baseCenter.x, baseCenter.y - h)
        lineTo(baseCenter.x + 6.dp.toPx() * scale, baseCenter.y - h)
        lineTo(baseCenter.x + 10.dp.toPx() * scale, baseCenter.y)
        close()
    }
    drawPath(path = bodyLeft, color = Color(0xFFFFF4E3))
    drawPath(path = bodyRight, color = Color(0xFFE6D2B5))
    drawRoundRect(color = Color(0xFF7D4E24), topLeft = Offset(baseCenter.x - 3.dp.toPx() * scale, baseCenter.y - 9.dp.toPx() * scale), size = Size(6.dp.toPx() * scale, 9.dp.toPx() * scale), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawArc(color = Color(0xFFC84B31), startAngle = 180f, sweepAngle = 180f, useCenter = true, topLeft = Offset(baseCenter.x - 7.5.dp.toPx() * scale, baseCenter.y - h - 6.dp.toPx() * scale), size = Size(15.dp.toPx() * scale, 12.dp.toPx() * scale))
    val hub = Offset(baseCenter.x, baseCenter.y - h + 2.dp.toPx() * scale)
    val bladeLen = 16.dp.toPx() * scale
    val rotOffset = animPhase * 360f
    listOf(0f, 90f, 180f, 270f).forEach { deg ->
        val rad = (deg + rotOffset) * PI / 180.0
        val end = Offset(hub.x + (bladeLen * cos(rad)).toFloat(), hub.y + (bladeLen * sin(rad)).toFloat())
        drawLine(color = Color(0xFF6E431D), start = hub, end = end, strokeWidth = 3.8.dp.toPx() * scale, cap = StrokeCap.Round)
        drawLine(color = Color(0xFFFFF6E5), start = Offset(hub.x + (bladeLen * 0.35f * cos(rad)).toFloat(), hub.y + (bladeLen * 0.35f * sin(rad)).toFloat()), end = end, strokeWidth = 2.dp.toPx() * scale, cap = StrokeCap.Round)
    }
    drawCircle(color = Color(0xFFFFD166), radius = 3.2.dp.toPx() * scale, center = hub)
}

private fun DrawScope.drawFlatLighthouse(baseCenter: Offset, scale: Float) {
    val h = 38.dp.toPx() * scale
    drawOval(color = Color(0x301E380C), topLeft = Offset(baseCenter.x - 12.dp.toPx() * scale, baseCenter.y - 3.dp.toPx()), size = Size(24.dp.toPx() * scale, 7.dp.toPx() * scale))
    val beam = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - h - 2.dp.toPx() * scale)
        lineTo(baseCenter.x + 28.dp.toPx() * scale, baseCenter.y - h - 12.dp.toPx() * scale)
        lineTo(baseCenter.x + 28.dp.toPx() * scale, baseCenter.y - h + 6.dp.toPx() * scale)
        close()
    }
    drawPath(path = beam, color = Color(0x45FFE066))
    val tower = Path().apply {
        moveTo(baseCenter.x - 9.5.dp.toPx() * scale, baseCenter.y)
        lineTo(baseCenter.x - 5.dp.toPx() * scale, baseCenter.y - h)
        lineTo(baseCenter.x + 5.dp.toPx() * scale, baseCenter.y - h)
        lineTo(baseCenter.x + 9.5.dp.toPx() * scale, baseCenter.y)
        close()
    }
    drawPath(path = tower, color = Color.White)
    drawRect(color = Color(0xFFE0483E), topLeft = Offset(baseCenter.x - 8.dp.toPx() * scale, baseCenter.y - h * 0.42f), size = Size(16.dp.toPx() * scale, 6.5.dp.toPx() * scale))
    drawRect(color = Color(0xFFE0483E), topLeft = Offset(baseCenter.x - 6.4.dp.toPx() * scale, baseCenter.y - h * 0.80f), size = Size(12.8.dp.toPx() * scale, 5.5.dp.toPx() * scale))
    drawLine(color = Color(0xFF2B3A4A), start = Offset(baseCenter.x - 7.dp.toPx() * scale, baseCenter.y - h), end = Offset(baseCenter.x + 7.dp.toPx() * scale, baseCenter.y - h), strokeWidth = 2.6.dp.toPx() * scale, cap = StrokeCap.Round)
    drawCircle(color = Color(0xFFFFE066), radius = 4.8.dp.toPx() * scale, center = Offset(baseCenter.x, baseCenter.y - h - 2.5.dp.toPx() * scale))
    val cap = Path().apply {
        moveTo(baseCenter.x - 6.5.dp.toPx() * scale, baseCenter.y - h - 5.dp.toPx() * scale)
        lineTo(baseCenter.x, baseCenter.y - h - 12.dp.toPx() * scale)
        lineTo(baseCenter.x + 6.5.dp.toPx() * scale, baseCenter.y - h - 5.dp.toPx() * scale)
        close()
    }
    drawPath(path = cap, color = Color(0xFFE0483E))
}

private fun DrawScope.drawFlatSailboat(center: Offset, sailColor: Color) {
    drawOval(color = Color(0x68FFFFFF), topLeft = Offset(center.x - 15.dp.toPx(), center.y + 3.dp.toPx()), size = Size(30.dp.toPx(), 6.5.dp.toPx()))
    val hull = Path().apply {
        moveTo(center.x - 13.dp.toPx(), center.y)
        lineTo(center.x + 13.dp.toPx(), center.y)
        lineTo(center.x + 9.dp.toPx(), center.y + 6.5.dp.toPx())
        lineTo(center.x - 9.dp.toPx(), center.y + 6.5.dp.toPx())
        close()
    }
    drawPath(path = hull, color = Color(0xFF8C5226))
    drawLine(color = Color(0xFFEBD2B0), start = Offset(center.x - 11.dp.toPx(), center.y + 2.dp.toPx()), end = Offset(center.x + 11.dp.toPx(), center.y + 2.dp.toPx()), strokeWidth = 1.6.dp.toPx())
    val sail = Path().apply {
        moveTo(center.x, center.y - 19.dp.toPx())
        quadraticTo(center.x + 9.dp.toPx(), center.y - 10.dp.toPx(), center.x + 11.dp.toPx(), center.y - 1.dp.toPx())
        lineTo(center.x, center.y - 1.dp.toPx())
        close()
    }
    drawPath(path = sail, color = sailColor)
    val sailLeft = Path().apply {
        moveTo(center.x - 1.dp.toPx(), center.y - 15.dp.toPx())
        lineTo(center.x - 8.5.dp.toPx(), center.y - 1.dp.toPx())
        lineTo(center.x - 1.dp.toPx(), center.y - 1.dp.toPx())
        close()
    }
    drawPath(path = sailLeft, color = Color.White)
    drawLine(color = Color(0xFFFFD166), start = Offset(center.x, center.y - 19.dp.toPx()), end = Offset(center.x + 5.dp.toPx(), center.y - 17.5.dp.toPx()), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
}

private fun DrawScope.drawFlatWoodenPier(center: Offset) {
    drawRoundRect(color = Color(0x380A324D), topLeft = Offset(center.x - 14.dp.toPx(), center.y - 1.dp.toPx()), size = Size(28.dp.toPx(), 10.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawRoundRect(color = Color(0xFFA66B38), topLeft = Offset(center.x - 14.dp.toPx(), center.y - 4.dp.toPx()), size = Size(28.dp.toPx(), 9.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    for (i in -2..2) {
        val x = center.x + i * 5.dp.toPx()
        drawLine(color = Color(0xFF6E411E), start = Offset(x, center.y - 4.dp.toPx()), end = Offset(x, center.y + 5.dp.toPx()), strokeWidth = 1.5.dp.toPx())
    }
}

private fun DrawScope.drawFlatMarketStall(baseCenter: Offset, stripeColor: Color) {
    val w = 26.dp.toPx()
    drawOval(color = Color(0x281E380C), topLeft = Offset(baseCenter.x - w * 0.58f, baseCenter.y - 2.dp.toPx()), size = Size(w * 1.16f, 6.dp.toPx()))
    drawRect(color = Color(0xFF8C5824), topLeft = Offset(baseCenter.x - w * 0.45f, baseCenter.y - 10.dp.toPx()), size = Size(w * 0.9f, 10.dp.toPx()))
    drawRoundRect(color = Color.White, topLeft = Offset(baseCenter.x - w * 0.56f, baseCenter.y - 20.dp.toPx()), size = Size(w * 1.12f, 10.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRect(color = stripeColor, topLeft = Offset(baseCenter.x - w * 0.50f, baseCenter.y - 20.dp.toPx()), size = Size(w * 0.30f, 10.dp.toPx()))
    drawRect(color = stripeColor, topLeft = Offset(baseCenter.x + w * 0.16f, baseCenter.y - 20.dp.toPx()), size = Size(w * 0.30f, 10.dp.toPx()))
}

private fun DrawScope.drawFlatGazebo(baseCenter: Offset) {
    drawOval(color = Color(0x281E380C), topLeft = Offset(baseCenter.x - 14.dp.toPx(), baseCenter.y - 3.dp.toPx()), size = Size(28.dp.toPx(), 7.dp.toPx()))
    drawRect(color = Color(0xFFF6EFE6), topLeft = Offset(baseCenter.x - 10.dp.toPx(), baseCenter.y - 14.dp.toPx()), size = Size(2.8.dp.toPx(), 14.dp.toPx()))
    drawRect(color = Color(0xFFF6EFE6), topLeft = Offset(baseCenter.x + 7.2.dp.toPx(), baseCenter.y - 14.dp.toPx()), size = Size(2.8.dp.toPx(), 14.dp.toPx()))
    val roof = Path().apply {
        moveTo(baseCenter.x - 16.dp.toPx(), baseCenter.y - 13.dp.toPx())
        lineTo(baseCenter.x, baseCenter.y - 26.dp.toPx())
        lineTo(baseCenter.x + 16.dp.toPx(), baseCenter.y - 13.dp.toPx())
        close()
    }
    drawPath(path = roof, color = Color(0xFFE06D94))
    drawCircle(color = Color(0xFFFFD166), radius = 2.2.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 27.dp.toPx()))
}

private fun DrawScope.drawFlatLotusPond(center: Offset, hasPinkLotus: Boolean) {
    drawOval(color = Color(0xFF33B2DE), topLeft = Offset(center.x - 22.dp.toPx(), center.y - 10.dp.toPx()), size = Size(44.dp.toPx(), 20.dp.toPx()))
    drawOval(color = Color(0xFF66DCFF), topLeft = Offset(center.x - 18.dp.toPx(), center.y - 7.dp.toPx()), size = Size(34.dp.toPx(), 14.dp.toPx()))
    drawCircle(color = Color(0xFF4CAF50), radius = 4.8.dp.toPx(), center = Offset(center.x - 7.dp.toPx(), center.y - 1.dp.toPx()))
    drawCircle(color = Color(0xFF4CAF50), radius = 4.2.dp.toPx(), center = Offset(center.x + 8.dp.toPx(), center.y + 2.dp.toPx()))
    if (hasPinkLotus) {
        drawCircle(color = Color(0xFFFF85B3), radius = 3.2.dp.toPx(), center = Offset(center.x - 7.dp.toPx(), center.y - 2.dp.toPx()))
        drawCircle(color = Color(0xFFFFE57F), radius = 1.2.dp.toPx(), center = Offset(center.x - 7.dp.toPx(), center.y - 2.dp.toPx()))
        drawCircle(color = Color(0xFFFF85B3), radius = 3.dp.toPx(), center = Offset(center.x + 8.dp.toPx(), center.y + 1.dp.toPx()))
    }
}

private fun DrawScope.drawFlatStoneLantern(baseCenter: Offset) {
    drawOval(color = Color(0x281E380C), topLeft = Offset(baseCenter.x - 7.dp.toPx(), baseCenter.y - 2.dp.toPx()), size = Size(14.dp.toPx(), 5.dp.toPx()))
    drawRect(color = Color(0xFF8C98A6), topLeft = Offset(baseCenter.x - 3.dp.toPx(), baseCenter.y - 12.dp.toPx()), size = Size(6.dp.toPx(), 12.dp.toPx()))
    drawCircle(color = Color(0x55FFD166), radius = 7.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 15.dp.toPx()))
    drawCircle(color = Color(0xFFFFD166), radius = 4.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 15.dp.toPx()))
    val cap = Path().apply {
        moveTo(baseCenter.x - 8.5.dp.toPx(), baseCenter.y - 17.dp.toPx())
        lineTo(baseCenter.x, baseCenter.y - 24.dp.toPx())
        lineTo(baseCenter.x + 8.5.dp.toPx(), baseCenter.y - 17.dp.toPx())
        close()
    }
    drawPath(path = cap, color = Color(0xFF6B7887))
}

private fun DrawScope.drawFlatCampfire(center: Offset) {
    drawCircle(color = Color(0x38FF9100), radius = 11.dp.toPx(), center = Offset(center.x, center.y - 2.dp.toPx()))
    drawLine(color = Color(0xFF6E431D), start = Offset(center.x - 8.dp.toPx(), center.y + 2.dp.toPx()), end = Offset(center.x + 8.dp.toPx(), center.y - 2.dp.toPx()), strokeWidth = 3.2.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color = Color(0xFF6E431D), start = Offset(center.x - 8.dp.toPx(), center.y - 2.dp.toPx()), end = Offset(center.x + 8.dp.toPx(), center.y + 2.dp.toPx()), strokeWidth = 3.2.dp.toPx(), cap = StrokeCap.Round)
    drawCircle(color = Color(0xFFFF6D00), radius = 6.dp.toPx(), center = Offset(center.x, center.y - 4.dp.toPx()))
    drawCircle(color = Color(0xFFFFD166), radius = 3.5.dp.toPx(), center = Offset(center.x, center.y - 3.dp.toPx()))
}

private fun DrawScope.drawFlatRainbowArc(center: Offset, radius: Float) {
    val colors = listOf(Color(0xFFFF595E), Color(0xFFFFCA3A), Color(0xFF8AC926), Color(0xFF1982C4), Color(0xFF9B5DE5))
    colors.forEachIndexed { idx, c ->
        val r = radius - idx * 3.dp.toPx()
        if (r > 4f) {
            drawArc(color = c.copy(alpha = 0.88f), startAngle = 180f, sweepAngle = 180f, useCenter = false, topLeft = Offset(center.x - r, center.y - r), size = Size(r * 2f, r * 2f), style = Stroke(width = 3.2.dp.toPx(), cap = StrokeCap.Round))
        }
    }
}

private fun DrawScope.drawFlatPaifangGate(baseCenter: Offset, scale: Float) {
    val w = 30.dp.toPx() * scale
    val h = 25.dp.toPx() * scale
    val red = Color(0xFFC83E31)
    drawOval(color = Color(0x281E380C), topLeft = Offset(baseCenter.x - w * 0.55f, baseCenter.y - 3.dp.toPx()), size = Size(w * 1.1f, 6.dp.toPx()))
    drawRect(color = red, topLeft = Offset(baseCenter.x - w * 0.40f, baseCenter.y - h), size = Size(4.2.dp.toPx() * scale, h))
    drawRect(color = red, topLeft = Offset(baseCenter.x + w * 0.40f - 4.2.dp.toPx() * scale, baseCenter.y - h), size = Size(4.2.dp.toPx() * scale, h))
    drawRoundRect(color = red, topLeft = Offset(baseCenter.x - w * 0.58f, baseCenter.y - h - 5.dp.toPx() * scale), size = Size(w * 1.16f, 6.dp.toPx() * scale), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRoundRect(color = Color(0xFFF2C14E), topLeft = Offset(baseCenter.x - w * 0.46f, baseCenter.y - h + 4.dp.toPx() * scale), size = Size(w * 0.92f, 3.2.dp.toPx() * scale), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawCircle(color = Color(0xFFFF595E), radius = 2.6.dp.toPx() * scale, center = Offset(baseCenter.x - w * 0.22f, baseCenter.y - h + 10.dp.toPx() * scale))
    drawCircle(color = Color(0xFFFF595E), radius = 2.6.dp.toPx() * scale, center = Offset(baseCenter.x + w * 0.22f, baseCenter.y - h + 10.dp.toPx() * scale))
}

private fun DrawScope.drawFlatPagoda(baseCenter: Offset, roofColor: Color, trimColor: Color, scale: Float) {
    drawOval(color = Color(0x2E1E380C), topLeft = Offset(baseCenter.x - 16.dp.toPx() * scale, baseCenter.y - 3.dp.toPx()), size = Size(32.dp.toPx() * scale, 7.dp.toPx() * scale))
    for (t in 0 until 3) {
        val w = (32f - t * 6.5f).dp.toPx() * scale
        val y = baseCenter.y - (t * 10.5f).dp.toPx() * scale
        drawRect(color = Color(0xFFF7EFE2), topLeft = Offset(baseCenter.x - w * 0.34f, y - 9.5.dp.toPx() * scale), size = Size(w * 0.68f, 9.5.dp.toPx() * scale))
        val roof = Path().apply {
            moveTo(baseCenter.x - w * 0.58f, y - 8.5.dp.toPx() * scale)
            quadraticTo(baseCenter.x, y - 16.dp.toPx() * scale, baseCenter.x + w * 0.58f, y - 8.5.dp.toPx() * scale)
            close()
        }
        drawPath(path = roof, color = roofColor)
    }
    drawCircle(color = trimColor, radius = 2.8.dp.toPx() * scale, center = Offset(baseCenter.x, baseCenter.y - 38.dp.toPx() * scale))
}

private fun DrawScope.drawFlatGreatWallTower(baseCenter: Offset) {
    drawOval(color = Color(0x2E1E380C), topLeft = Offset(baseCenter.x - 16.dp.toPx(), baseCenter.y - 3.dp.toPx()), size = Size(32.dp.toPx(), 7.dp.toPx()))
    drawRoundRect(color = Color(0xFFB5A898), topLeft = Offset(baseCenter.x - 14.dp.toPx(), baseCenter.y - 23.dp.toPx()), size = Size(28.dp.toPx(), 23.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawRect(color = Color(0xFF9C8F7E), topLeft = Offset(baseCenter.x + 4.dp.toPx(), baseCenter.y - 23.dp.toPx()), size = Size(10.dp.toPx(), 23.dp.toPx()))
    for (i in -1..1) {
        drawRect(color = Color(0xFF8C7E6D), topLeft = Offset(baseCenter.x + i * 9.dp.toPx() - 3.dp.toPx(), baseCenter.y - 27.dp.toPx()), size = Size(6.dp.toPx(), 5.dp.toPx()))
    }
    drawRoundRect(color = Color(0xFF4F473E), topLeft = Offset(baseCenter.x - 4.5.dp.toPx(), baseCenter.y - 11.dp.toPx()), size = Size(9.dp.toPx(), 11.dp.toPx()), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
}

private fun DrawScope.drawFlatMegalithArch(baseCenter: Offset) {
    drawOval(color = Color(0x2C1E380C), topLeft = Offset(baseCenter.x - 16.dp.toPx(), baseCenter.y - 3.dp.toPx()), size = Size(32.dp.toPx(), 7.dp.toPx()))
    drawRoundRect(color = Color(0xFF8A95A2), topLeft = Offset(baseCenter.x - 12.dp.toPx(), baseCenter.y - 22.dp.toPx()), size = Size(7.dp.toPx(), 22.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawRoundRect(color = Color(0xFF727E8C), topLeft = Offset(baseCenter.x + 5.dp.toPx(), baseCenter.y - 22.dp.toPx()), size = Size(7.dp.toPx(), 22.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawRoundRect(color = Color(0xFFA8B3BF), topLeft = Offset(baseCenter.x - 15.dp.toPx(), baseCenter.y - 28.dp.toPx()), size = Size(30.dp.toPx(), 7.5.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
}

private fun DrawScope.drawFlatTotemPole(baseCenter: Offset) {
    drawRoundRect(color = Color(0xFFA65E2E), topLeft = Offset(baseCenter.x - 4.8.dp.toPx(), baseCenter.y - 30.dp.toPx()), size = Size(9.6.dp.toPx(), 30.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRect(color = Color(0xFFFFD166), topLeft = Offset(baseCenter.x - 4.8.dp.toPx(), baseCenter.y - 23.dp.toPx()), size = Size(9.6.dp.toPx(), 3.2.dp.toPx()))
    drawRect(color = Color(0xFF3FA7D6), topLeft = Offset(baseCenter.x - 4.8.dp.toPx(), baseCenter.y - 13.dp.toPx()), size = Size(9.6.dp.toPx(), 3.2.dp.toPx()))
    drawLine(color = Color(0xFF8C4C22), start = Offset(baseCenter.x - 10.dp.toPx(), baseCenter.y - 21.dp.toPx()), end = Offset(baseCenter.x + 10.dp.toPx(), baseCenter.y - 21.dp.toPx()), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
}

private fun DrawScope.drawFlatVolcanoPeak(baseCenter: Offset, scale: Float, animPhase: Float) {
    val cone = Path().apply {
        moveTo(baseCenter.x - 24.dp.toPx() * scale, baseCenter.y)
        lineTo(baseCenter.x - 6.dp.toPx() * scale, baseCenter.y - 30.dp.toPx() * scale)
        lineTo(baseCenter.x + 6.dp.toPx() * scale, baseCenter.y - 30.dp.toPx() * scale)
        lineTo(baseCenter.x + 24.dp.toPx() * scale, baseCenter.y)
        close()
    }
    drawPath(path = cone, color = Color(0xFF6B5B57))
    drawOval(color = Color(0xFFFF6D00), topLeft = Offset(baseCenter.x - 6.dp.toPx() * scale, baseCenter.y - 32.dp.toPx() * scale), size = Size(12.dp.toPx() * scale, 4.5.dp.toPx() * scale))
    val puffY = (animPhase * 8f).dp.toPx() * scale
    drawCircle(color = Color.White.copy(alpha = 0.72f * (1f - animPhase * 0.5f)), radius = 5.5.dp.toPx() * scale, center = Offset(baseCenter.x + 3.dp.toPx() * scale, baseCenter.y - 38.dp.toPx() * scale - puffY))
}

private fun DrawScope.drawFlatWaterfallCliff(cx: Float, cy: Float, scale: Float) {
    val s = scale
    drawOval(color = Color(0xFF56C9F5), topLeft = Offset(cx - 26.dp.toPx() * s, cy + 4.dp.toPx() * s), size = Size(52.dp.toPx() * s, 18.dp.toPx() * s))
    drawOval(color = Color.White.copy(alpha = 0.55f), topLeft = Offset(cx - 14.dp.toPx() * s, cy + 8.dp.toPx() * s), size = Size(28.dp.toPx() * s, 9.dp.toPx() * s), style = Stroke(width = 1.6.dp.toPx()))
    val peak1L = Path().apply {
        moveTo(cx - 28.dp.toPx() * s, cy + 12.dp.toPx() * s)
        lineTo(cx - 16.dp.toPx() * s, cy - 24.dp.toPx() * s)
        lineTo(cx - 14.dp.toPx() * s, cy + 12.dp.toPx() * s)
        close()
    }
    val peak1R = Path().apply {
        moveTo(cx - 16.dp.toPx() * s, cy - 24.dp.toPx() * s)
        lineTo(cx - 2.dp.toPx() * s, cy + 12.dp.toPx() * s)
        lineTo(cx - 14.dp.toPx() * s, cy + 12.dp.toPx() * s)
        close()
    }
    drawPath(path = peak1L, color = Color(0xFF93A1B0))
    drawPath(path = peak1R, color = Color(0xFF6B7987))
    val peak2L = Path().apply {
        moveTo(cx - 4.dp.toPx() * s, cy + 12.dp.toPx() * s)
        lineTo(cx + 12.dp.toPx() * s, cy - 28.dp.toPx() * s)
        lineTo(cx + 12.dp.toPx() * s, cy + 12.dp.toPx() * s)
        close()
    }
    val peak2R = Path().apply {
        moveTo(cx + 12.dp.toPx() * s, cy - 28.dp.toPx() * s)
        lineTo(cx + 28.dp.toPx() * s, cy + 12.dp.toPx() * s)
        lineTo(cx + 12.dp.toPx() * s, cy + 12.dp.toPx() * s)
        close()
    }
    drawPath(path = peak2L, color = Color(0xFF8391A0))
    drawPath(path = peak2R, color = Color(0xFF5D6A78))
    drawRoundRect(color = Color(0xFF67D8FF), topLeft = Offset(cx - 4.5.dp.toPx() * s, cy - 13.dp.toPx() * s), size = Size(9.dp.toPx() * s, 25.dp.toPx() * s), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
    drawLine(color = Color.White.copy(alpha = 0.78f), start = Offset(cx - 1.5.dp.toPx() * s, cy - 10.dp.toPx() * s), end = Offset(cx - 1.5.dp.toPx() * s, cy + 9.dp.toPx() * s), strokeWidth = 2.dp.toPx() * s, cap = StrokeCap.Round)
    drawCircle(color = Color.White.copy(alpha = 0.88f), radius = 5.dp.toPx() * s, center = Offset(cx, cy + 11.dp.toPx() * s))
}

private fun DrawScope.drawFlatStoneArch(center: Offset) {
    drawOval(color = Color(0xFF56C9F5), topLeft = Offset(center.x - 19.dp.toPx(), center.y - 2.dp.toPx()), size = Size(38.dp.toPx(), 15.dp.toPx()))
    drawArc(color = Color(0xFF7B8999), startAngle = 180f, sweepAngle = 180f, useCenter = false, topLeft = Offset(center.x - 13.5.dp.toPx(), center.y - 15.dp.toPx()), size = Size(27.dp.toPx(), 25.dp.toPx()), style = Stroke(width = 6.5.dp.toPx(), cap = StrokeCap.Butt))
    drawArc(color = Color(0xFFA5B2C0), startAngle = 190f, sweepAngle = 80f, useCenter = false, topLeft = Offset(center.x - 13.5.dp.toPx(), center.y - 15.dp.toPx()), size = Size(27.dp.toPx(), 25.dp.toPx()), style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round))
}

private fun DrawScope.drawFlatPyramid(baseCenter: Offset, sizePx: Float) {
    val leftFace = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - sizePx)
        lineTo(baseCenter.x - sizePx * 0.78f, baseCenter.y)
        lineTo(baseCenter.x, baseCenter.y + sizePx * 0.14f)
        close()
    }
    val rightFace = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - sizePx)
        lineTo(baseCenter.x + sizePx * 0.78f, baseCenter.y)
        lineTo(baseCenter.x, baseCenter.y + sizePx * 0.14f)
        close()
    }
    drawPath(path = leftFace, color = Color(0xFFEDC15E))
    drawPath(path = rightFace, color = Color(0xFFC48C2E))
    val cap = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - sizePx)
        lineTo(baseCenter.x - sizePx * 0.18f, baseCenter.y - sizePx * 0.76f)
        lineTo(baseCenter.x + sizePx * 0.18f, baseCenter.y - sizePx * 0.76f)
        close()
    }
    drawPath(path = cap, color = Color(0xFFFFE57F))
}

private fun DrawScope.drawFlatOasisPool(center: Offset) {
    drawOval(color = Color(0xFF47C5EC), topLeft = Offset(center.x - 21.dp.toPx(), center.y - 9.5.dp.toPx()), size = Size(42.dp.toPx(), 19.dp.toPx()))
    drawOval(color = Color(0x88FFFFFF), topLeft = Offset(center.x - 11.dp.toPx(), center.y - 4.5.dp.toPx()), size = Size(16.dp.toPx(), 5.5.dp.toPx()))
}

private fun DrawScope.drawFlatSteampunkWorkshop(theme: IslandWorldTheme, baseCenter: Offset, animPhase: Float) {
    val w = 30.dp.toPx()
    val h = 19.dp.toPx()
    drawOval(color = Color(0x2E1E380C), topLeft = Offset(baseCenter.x - w * 0.62f, baseCenter.y - 3.dp.toPx()), size = Size(w * 1.24f, 7.dp.toPx()))
    drawRoundRect(color = Color(0xFFF2E2C9), topLeft = Offset(baseCenter.x - w / 2f, baseCenter.y - h), size = Size(w, h), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRect(color = Color(0xFFDDC7A6), topLeft = Offset(baseCenter.x + w * 0.18f, baseCenter.y - h), size = Size(w * 0.32f, h))
    val roof = Path().apply {
        moveTo(baseCenter.x - w * 0.60f, baseCenter.y - h)
        lineTo(baseCenter.x, baseCenter.y - h * 1.78f)
        lineTo(baseCenter.x + w * 0.60f, baseCenter.y - h)
        close()
    }
    drawPath(path = roof, color = theme.propPrimary)
    drawCircle(color = Color(0xFFFFD166), radius = 3.2.dp.toPx(), center = Offset(baseCenter.x - w * 0.14f, baseCenter.y - h * 0.50f))
    val rise = (animPhase * 8f).dp.toPx()
    drawCircle(color = Color.White.copy(alpha = 0.85f * (1f - animPhase * 0.45f)), radius = 4.dp.toPx(), center = Offset(baseCenter.x + w * 0.25f, baseCenter.y - h * 1.95f - rise * 0.5f))
    drawCircle(color = Color.White.copy(alpha = 0.62f * (1f - animPhase * 0.45f)), radius = 5.5.dp.toPx(), center = Offset(baseCenter.x + w * 0.38f, baseCenter.y - h * 2.35f - rise))
}

private fun DrawScope.drawFlatZeppelin(center: Offset) {
    drawOval(color = Color(0x240A324D), topLeft = Offset(center.x - 14.dp.toPx(), center.y + 14.dp.toPx()), size = Size(28.dp.toPx(), 6.dp.toPx()))
    drawOval(color = Color(0xFFF6EFE2), topLeft = Offset(center.x - 19.dp.toPx(), center.y - 9.5.dp.toPx()), size = Size(38.dp.toPx(), 18.dp.toPx()))
    drawLine(color = Color(0xFFE05D44), start = Offset(center.x - 15.dp.toPx(), center.y), end = Offset(center.x + 15.dp.toPx(), center.y), strokeWidth = 3.2.dp.toPx(), cap = StrokeCap.Round)
    val fin = Path().apply {
        moveTo(center.x - 16.dp.toPx(), center.y - 4.dp.toPx())
        lineTo(center.x - 22.dp.toPx(), center.y - 11.dp.toPx())
        lineTo(center.x - 11.dp.toPx(), center.y - 7.dp.toPx())
        close()
    }
    drawPath(path = fin, color = Color(0xFFE05D44))
    drawRoundRect(color = Color(0xFF9C6234), topLeft = Offset(center.x - 6.dp.toPx(), center.y + 8.5.dp.toPx()), size = Size(12.dp.toPx(), 4.5.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
}

private fun DrawScope.drawFlatBrassGear(center: Offset, radius: Float, animPhase: Float) {
    val teeth = 8
    val rotOffset = animPhase * 360f
    for (i in 0 until teeth) {
        val rad = (i * (360f / teeth) + rotOffset) * PI / 180.0
        val tx = center.x + (radius * 1.05f * cos(rad)).toFloat()
        val ty = center.y + (radius * 1.05f * sin(rad)).toFloat()
        drawCircle(color = Color(0xFFC4841D), radius = radius * 0.24f, center = Offset(tx, ty))
    }
    drawCircle(color = Color(0xFFD99A2B), radius = radius, center = center)
    drawCircle(color = Color(0xFFF5C758), radius = radius * 0.72f, center = center)
    drawCircle(color = Color(0xFF945E12), radius = radius * 0.30f, center = center)
}

private fun DrawScope.drawFlatFutureDome(theme: IslandWorldTheme, baseCenter: Offset, radius: Float) {
    drawOval(color = Color(0x280E2C47), topLeft = Offset(baseCenter.x - radius * 1.05f, baseCenter.y - 3.dp.toPx()), size = Size(radius * 2.1f, 7.dp.toPx()))
    drawArc(color = theme.propPrimary, startAngle = 180f, sweepAngle = 180f, useCenter = true, topLeft = Offset(baseCenter.x - radius, baseCenter.y - radius), size = Size(radius * 2f, radius * 2f))
    drawArc(color = Color.White.copy(alpha = 0.75f), startAngle = 200f, sweepAngle = 55f, useCenter = false, topLeft = Offset(baseCenter.x - radius * 0.78f, baseCenter.y - radius * 0.78f), size = Size(radius * 1.56f, radius * 1.56f), style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round))
    drawLine(color = theme.propSecondary, start = Offset(baseCenter.x - radius * 0.92f, baseCenter.y), end = Offset(baseCenter.x + radius * 0.92f, baseCenter.y), strokeWidth = 3.2.dp.toPx(), cap = StrokeCap.Round)
}

private fun DrawScope.drawFlatNeonTower(theme: IslandWorldTheme, baseCenter: Offset) {
    drawRoundRect(color = Color(0xFF2B4C7E), topLeft = Offset(baseCenter.x - 9.5.dp.toPx(), baseCenter.y - 32.dp.toPx()), size = Size(19.dp.toPx(), 32.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawLine(color = theme.propSecondary, start = Offset(baseCenter.x, baseCenter.y - 28.dp.toPx()), end = Offset(baseCenter.x, baseCenter.y - 4.dp.toPx()), strokeWidth = 3.2.dp.toPx(), cap = StrokeCap.Round)
    drawCircle(color = Color(0xFF80F5FF), radius = 3.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 35.dp.toPx()))
}

private fun DrawScope.drawFlatRocketPad(baseCenter: Offset) {
    val body = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - 32.dp.toPx())
        quadraticTo(baseCenter.x + 8.5.dp.toPx(), baseCenter.y - 16.dp.toPx(), baseCenter.x + 6.5.dp.toPx(), baseCenter.y - 4.dp.toPx())
        lineTo(baseCenter.x - 6.5.dp.toPx(), baseCenter.y - 4.dp.toPx())
        quadraticTo(baseCenter.x - 8.5.dp.toPx(), baseCenter.y - 16.dp.toPx(), baseCenter.x, baseCenter.y - 32.dp.toPx())
        close()
    }
    drawPath(path = body, color = Color.White)
    drawCircle(color = Color(0xFF22C3D6), radius = 3.2.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 17.dp.toPx()))
    drawCircle(color = Color(0xFFFF6D00), radius = 4.5.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 1.dp.toPx()))
}

private fun DrawScope.drawFlatCrystalSpire(theme: IslandWorldTheme, baseCenter: Offset) {
    val spireL = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - 32.dp.toPx())
        lineTo(baseCenter.x - 10.dp.toPx(), baseCenter.y)
        lineTo(baseCenter.x, baseCenter.y)
        close()
    }
    val spireR = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - 32.dp.toPx())
        lineTo(baseCenter.x + 10.dp.toPx(), baseCenter.y)
        lineTo(baseCenter.x, baseCenter.y)
        close()
    }
    drawPath(path = spireL, color = Color(0xFFB894F2))
    drawPath(path = spireR, color = theme.propSecondary)
    drawCircle(color = theme.propPrimary, radius = 3.8.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 36.dp.toPx()))
}

/**
 * Hexagonal Stage Node sitting directly on the winding archipelago road.
 */
@Composable
fun HexagonStageNode(
    node: PathNode,
    shortLabel: String,
    theme: IslandWorldTheme,
    isCurrentActive: Boolean,
    isLockedVisual: Boolean,
    isPopupActive: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isCompletedGold = node.isCompleted && !isLockedVisual
    val isChest = node.iconType == NodeIconType.CHEST

    val outerBorderBrush = when {
        isCompletedGold || isChest -> Brush.linearGradient(
            listOf(Color(0xFFFFE57F), Color(0xFFFFC107), Color(0xFFE89B00))
        )
        else -> Brush.verticalGradient(listOf(Color.White, Color.White))
    }

    val innerFillColor = when {
        isCompletedGold || isChest -> Color(0xFFFFF7DB)
        isCurrentActive -> theme.activeHexTint
        isLockedVisual -> Color(0xFFDCE5EE)
        else -> Color(0xFFF3F6FA)
    }

    val iconTint = when {
        isCompletedGold || isChest -> Color(0xFFD98200)
        isCurrentActive -> theme.activeHexIconTint
        isLockedVisual -> Color(0xFF8393A4)
        else -> DeepNavy
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (isCurrentActive && !isPopupActive) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(bottom = 2.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFF2B2438),
                    shadowElevation = 4.dp
                ) {
                    Text(
                        text = "Mulai!",
                        fontFamily = NunitoFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 4.dp)
                    )
                }
                Canvas(modifier = Modifier.size(width = 10.dp, height = 5.dp)) {
                    val tri = Path().apply {
                        moveTo(0f, 0f)
                        lineTo(size.width, 0f)
                        lineTo(size.width / 2f, size.height)
                        close()
                    }
                    drawPath(path = tri, color = Color(0xFF2B2438))
                }
            }
        }

        Box(
            modifier = Modifier
                .size(width = 68.dp, height = 74.dp)
                .bouncyClick(scaleDown = 0.92f, onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .offset(y = 4.dp)
                    .size(width = 66.dp, height = 72.dp)
                    .clip(RoundedHexagonShape)
                    .background(Color(0x36123347))
            )

            Box(
                modifier = Modifier
                    .size(width = 66.dp, height = 72.dp)
                    .clip(RoundedHexagonShape)
                    .background(outerBorderBrush),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 56.dp, height = 62.dp)
                        .clip(RoundedHexagonShape)
                        .background(innerFillColor),
                    contentAlignment = Alignment.Center
                ) {
                    if (isCompletedGold || isChest) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .fillMaxWidth()
                                .height(22.dp)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.White.copy(alpha = 0.72f), Color.Transparent)
                                    )
                                )
                        )
                    }

                    when {
                        isLockedVisual -> Icon(Icons.Default.Lock, "Tahap Berikutnya", tint = iconTint, modifier = Modifier.size(24.dp))
                        node.iconType == NodeIconType.CHEST -> Icon(painterResource(R.drawable.ic_handshake), "Review & Checkpoint", tint = iconTint, modifier = Modifier.size(28.dp))
                        node.iconType == NodeIconType.CAP -> Icon(painterResource(R.drawable.ic_cap), "Belajar", tint = iconTint, modifier = Modifier.size(28.dp))
                        node.iconType == NodeIconType.DUMBBELL -> Icon(painterResource(R.drawable.ic_dumbbell), "Latihan", tint = iconTint, modifier = Modifier.size(26.dp))
                        node.iconType == NodeIconType.SHUFFLE -> Icon(painterResource(R.drawable.ic_shuffle), "Review", tint = iconTint, modifier = Modifier.size(26.dp))
                        else -> Icon(painterResource(R.drawable.ic_book), "Cerita", tint = iconTint, modifier = Modifier.size(26.dp))
                    }
                }
            }
        }

        Surface(
            modifier = Modifier.offset(y = (-8).dp),
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            shadowElevation = 3.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                if (isCompletedGold) {
                    Icon(Icons.Default.Check, "Selesai", tint = Color(0xFF7C3AED), modifier = Modifier.size(13.dp))
                }
                Text(
                    text = shortLabel,
                    fontFamily = NunitoFontFamily,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
