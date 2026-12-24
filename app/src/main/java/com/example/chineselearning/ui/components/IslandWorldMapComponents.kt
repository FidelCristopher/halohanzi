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
 * Flat-vector 2.5D archipelago palette & metadata for each chapter island.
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
    val landTop: Color,
    val landPatch: Color,
    val landDark: Color,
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
        if (i == 0) {
            moveTo(pStart.x, pStart.y)
        } else {
            lineTo(pStart.x, pStart.y)
        }
        quadraticTo(curr.x, curr.y, pEnd.x, pEnd.y)
    }
    close()
}

/**
 * Registry mapping every chapter (Bab 1..275) to its unique Island World identity & flat-vector biome palette.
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
        7 to "Pulau Kebun Buah Tropis",
        8 to "Pulau Pasar Perahu",
        9 to "Pulau Bukit Kincir Angin",
        10 to "Pulau Taman Bunga Liar",
        11 to "Pulau Danau Teratai",
        12 to "Pulau Pantai Mercusuar",
        13 to "Pulau Dermaga Nelayan",
        14 to "Pulau Hutan Pinus Muda",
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

    fun themeForUnit(
        unitNumber: Int,
        fallbackTitle: String = "Pulau Bab $unitNumber"
    ): IslandWorldTheme {
        val era = eraForUnit(unitNumber)
        val name = curatedIslandNames[unitNumber] ?: "Pulau $fallbackTitle"
        val variant = unitNumber % 3

        return when (era) {
            IslandEra.ERA_1_NATURAL_DAWN -> {
                // Subtle terrain accent per chapter theme (e.g. sandy beach for Bab 6/12, lush bamboo for Bab 3)
                val isCoastalSand = unitNumber == 6 || unitNumber == 12
                IslandWorldTheme(
                    unitNumber = unitNumber,
                    islandName = name,
                    era = era,
                    bannerStart = Color(0xFF1F4A14),
                    bannerMid = Color(0xFF285C1B),
                    bannerEnd = Color(0xFF347323),
                    bannerAccent = Color(0xFFA8F060),
                    bannerSubtitleColor = Color(0xFFD5E9CE),
                    oceanColor = Color(0xFF29ACE6),
                    oceanWaveColor = Color(0xFF1D96CF),
                    shallowHaloColor = Color(0xFF56C9F5),
                    landTop = when {
                        isCoastalSand -> Color(0xFFA7D449)
                        variant == 1 -> Color(0xFF9ED142)
                        else -> Color(0xFF99CC3B)
                    },
                    landPatch = if (isCoastalSand) Color(0xFFEBD08D) else Color(0xFF86BB2E),
                    landDark = Color(0xFF75AA24),
                    cliffFront = Color(0xFFA86E32),
                    cliffShadow = Color(0xFF8C5824),
                    roadFill = Color(0xFFF7E3C6),
                    roadBorder = Color(0xFFDFC39D),
                    roadDash = Color(0xFFB58A5E),
                    bridgeWood = Color(0xFFB87643),
                    bridgeRail = Color(0xFF8C5226),
                    propPrimary = Color(0xFFC86424),
                    propSecondary = Color(0xFF7D8A99),
                    treeLight = Color(0xFF6F9E34),
                    treeDark = Color(0xFF557D27),
                    activeHexTint = Color(0xFFF3E8FF),
                    activeHexIconTint = Color(0xFF7C3AED)
                )
            }

            IslandEra.ERA_2_ANCIENT_PREHISTORIC -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
                bannerStart = Color(0xFF5A3114),
                bannerMid = Color(0xFF73401B),
                bannerEnd = Color(0xFF8A4F22),
                bannerAccent = Color(0xFFFFCF6E),
                bannerSubtitleColor = Color(0xFFF2DEC8),
                oceanColor = Color(0xFF2BA8D8),
                oceanWaveColor = Color(0xFF1F92BF),
                shallowHaloColor = Color(0xFF62C8EB),
                landTop = if (variant == 1) Color(0xFFA9C94A) else Color(0xFF9DC244),
                landPatch = Color(0xFF88AB34),
                landDark = Color(0xFF729129),
                cliffFront = Color(0xFFB36B3B),
                cliffShadow = Color(0xFF8F5129),
                roadFill = Color(0xFFF6E2BE),
                roadBorder = Color(0xFFDDC091),
                roadDash = Color(0xFFAE7F4E),
                bridgeWood = Color(0xFFAD6C3A),
                bridgeRail = Color(0xFF7D4921),
                propPrimary = Color(0xFFD4742E),
                propSecondary = Color(0xFF8E939C),
                treeLight = Color(0xFF6C9A32),
                treeDark = Color(0xFF4F7822),
                activeHexTint = Color(0xFFFFF1E0),
                activeHexIconTint = Color(0xFFD97706)
            )

            IslandEra.ERA_3_CLASSICAL_WONDERS -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
                bannerStart = Color(0xFF7A4B12),
                bannerMid = Color(0xFF996018),
                bannerEnd = Color(0xFFB57622),
                bannerAccent = Color(0xFFFFE082),
                bannerSubtitleColor = Color(0xFFF7E7C8),
                oceanColor = Color(0xFF28A4DC),
                oceanWaveColor = Color(0xFF1D8EC4),
                shallowHaloColor = Color(0xFF5ECAF2),
                landTop = if (variant == 1) Color(0xFFEAC878) else Color(0xFFE6C16E),
                landPatch = Color(0xFFD9B058),
                landDark = Color(0xFFC79B44),
                cliffFront = Color(0xFFB5783A),
                cliffShadow = Color(0xFF945D28),
                roadFill = Color(0xFFFFF2D6),
                roadBorder = Color(0xFFE3C898),
                roadDash = Color(0xFFB88C50),
                bridgeWood = Color(0xFFC28240),
                bridgeRail = Color(0xFF915C26),
                propPrimary = Color(0xFFD9A243),
                propSecondary = Color(0xFFC84B31),
                treeLight = Color(0xFF6BA648),
                treeDark = Color(0xFF4F8533),
                activeHexTint = Color(0xFFFFF6DC),
                activeHexIconTint = Color(0xFFD97706)
            )

            IslandEra.ERA_4_STEAMPUNK_MARITIME -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
                bannerStart = Color(0xFF14423C),
                bannerMid = Color(0xFF1C5A52),
                bannerEnd = Color(0xFF247066),
                bannerAccent = Color(0xFFF5C156),
                bannerSubtitleColor = Color(0xFFCDE9E4),
                oceanColor = Color(0xFF2598CC),
                oceanWaveColor = Color(0xFF1B82B3),
                shallowHaloColor = Color(0xFF59BFE8),
                landTop = if (variant == 1) Color(0xFF8CC44B) else Color(0xFF84BE44),
                landPatch = Color(0xFF72A836),
                landDark = Color(0xFF60912B),
                cliffFront = Color(0xFFBA733E),
                cliffShadow = Color(0xFF94572B),
                roadFill = Color(0xFFF3E2C5),
                roadBorder = Color(0xFFD4BC96),
                roadDash = Color(0xFF9B764F),
                bridgeWood = Color(0xFF9C6639),
                bridgeRail = Color(0xFF6E4422),
                propPrimary = Color(0xFFC85A32),
                propSecondary = Color(0xFFE0A938),
                treeLight = Color(0xFF5D9640),
                treeDark = Color(0xFF42732B),
                activeHexTint = Color(0xFFE3F7F4),
                activeHexIconTint = Color(0xFF0F766E)
            )

            IslandEra.ERA_5_FUTURISTIC_NEON -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
                bannerStart = Color(0xFF122645),
                bannerMid = Color(0xFF193763),
                bannerEnd = Color(0xFF1F4B7E),
                bannerAccent = Color(0xFF5CE1E6),
                bannerSubtitleColor = Color(0xFFC5E4F7),
                oceanColor = Color(0xFF2288C8),
                oceanWaveColor = Color(0xFF1873AD),
                shallowHaloColor = Color(0xFF54B6EB),
                landTop = Color(0xFF66C79A),
                landPatch = Color(0xFF52B286),
                landDark = Color(0xFF3E9970),
                cliffFront = Color(0xFF5C7794),
                cliffShadow = Color(0xFF445C75),
                roadFill = Color(0xFFEAF7FA),
                roadBorder = Color(0xFFBDE0EB),
                roadDash = Color(0xFF63A8C4),
                bridgeWood = Color(0xFF6287A8),
                bridgeRail = Color(0xFF436382),
                propPrimary = Color(0xFFE2F1F8),
                propSecondary = Color(0xFF22C3D6),
                treeLight = Color(0xFF4CB590),
                treeDark = Color(0xFF359172),
                activeHexTint = Color(0xFFE0F7FA),
                activeHexIconTint = Color(0xFF0284C7)
            )

            IslandEra.ERA_6_MYTHIC_COSMOS -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
                bannerStart = Color(0xFF2C1B54),
                bannerMid = Color(0xFF3E2773),
                bannerEnd = Color(0xFF513494),
                bannerAccent = Color(0xFFFFD875),
                bannerSubtitleColor = Color(0xFFE0D4FA),
                oceanColor = Color(0xFF497AD8),
                oceanWaveColor = Color(0xFF3A67BF),
                shallowHaloColor = Color(0xFF7CA7F2),
                landTop = Color(0xFF78CCA6),
                landPatch = Color(0xFF62B590),
                landDark = Color(0xFF4E9C79),
                cliffFront = Color(0xFF846EB0),
                cliffShadow = Color(0xFF685391),
                roadFill = Color(0xFFF9F1FF),
                roadBorder = Color(0xFFDBC8F2),
                roadDash = Color(0xFF9F82C7),
                bridgeWood = Color(0xFFA388CC),
                bridgeRail = Color(0xFF7A5FA3),
                propPrimary = Color(0xFFFFD166),
                propSecondary = Color(0xFF9B72E0),
                treeLight = Color(0xFF5BBF9B),
                treeDark = Color(0xFF419B7B),
                activeHexTint = Color(0xFFF3EBFF),
                activeHexIconTint = Color(0xFF7C3AED)
            )
        }
    }
}

/**
 * Continuous seamless flat-vector sky-blue ocean canvas behind the entire LazyColumn.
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
 * 100% Native 2.5D Flat-Vector Archipelago Canvas for a single Bab (Chapter):
 * Draws 3 organic layered grass+cliff islands separated by open azure ocean,
 * connected by a seamless continuous winding cream dashed road, arched wooden bridges,
 * stepping stones, and rich per-chapter themed flat-vector landmarks.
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

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(totalHeight)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            if (w <= 0f || h <= 0f) return@Canvas

            val topMarginPx = ARCHIPELAGO_CHAPTER_TOP_MARGIN.toPx()
            val rowHeightPx = ARCHIPELAGO_NODE_ROW_HEIGHT.toPx()

            val nodePoints = List(safeNodeCount) { idx ->
                val xFrac = ARCHIPELAGO_X_FRACTIONS.getOrElse(idx) { 0.50f }
                Offset(
                    x = w * xFrac,
                    y = topMarginPx + idx * rowHeightPx + rowHeightPx * 0.5f
                )
            }

            // 1. Subtle local wave dashes in the open water around the islands
            drawChapterWaterDashes(theme, w, h)

            // 2. Group nodes into 3 calm, airy 2.5D archipelago islands + decorative side islets
            val upperPts = nodePoints.take(2)
            drawLayeredArchipelagoIsland(
                theme = theme,
                cx = upperPts.map { it.x }.average().toFloat().coerceIn(w * 0.34f, w * 0.60f),
                cy = upperPts.map { it.y }.average().toFloat(),
                rx = w * 0.42f,
                ry = rowHeightPx * 1.08f,
                seed = theme.unitNumber * 1.1f + 0.3f
            )

            // Decorative side mini-islet on the right opposite the upper island
            drawLayeredArchipelagoIsland(
                theme = theme,
                cx = w * 0.89f,
                cy = topMarginPx + rowHeightPx * 1.55f,
                rx = w * 0.19f,
                ry = rowHeightPx * 0.42f,
                seed = theme.unitNumber * 1.7f + 2.1f,
                cliffDepthDp = 20f
            )

            // Center compact stepping islet (node 2)
            if (safeNodeCount >= 3) {
                val midPt = nodePoints[2]
                drawLayeredArchipelagoIsland(
                    theme = theme,
                    cx = midPt.x - w * 0.03f,
                    cy = midPt.y + 4.dp.toPx(),
                    rx = w * 0.22f,
                    ry = rowHeightPx * 0.56f,
                    seed = theme.unitNumber * 2.3f + 0.9f,
                    cliffDepthDp = 18f
                )
                drawSeaRockIslet(
                    theme = theme,
                    cx = w * 0.84f,
                    cy = midPt.y - 6.dp.toPx(),
                    radius = 16.dp.toPx()
                )
            }

            // Lower main archipelago island (nodes 3..end)
            if (safeNodeCount >= 4) {
                val lowerPts = nodePoints.drop(3)
                val lowerMinY = lowerPts.first().y
                val lowerMaxY = lowerPts.last().y
                val lowerCenterY = (lowerMinY + lowerMaxY) / 2f
                val lowerHalfH = ((lowerMaxY - lowerMinY) / 2f + rowHeightPx * 0.62f)
                drawLayeredArchipelagoIsland(
                    theme = theme,
                    cx = w * 0.50f,
                    cy = lowerCenterY,
                    rx = w * 0.45f,
                    ry = lowerHalfH,
                    seed = theme.unitNumber * 3.1f + 1.4f,
                    cliffDepthDp = 24f
                )
                drawSeaRockIslet(
                    theme = theme,
                    cx = w * 0.11f,
                    cy = lowerMinY - rowHeightPx * 0.18f,
                    radius = 18.dp.toPx()
                )
            }

            // 3. Continuous winding cream dashed road
            val fullPathPoints = buildList {
                if (hasPreviousChapter) {
                    add(Offset(w * 0.50f, 0f))
                } else {
                    add(Offset(w * 0.54f, 0f))
                }
                addAll(nodePoints)
                if (hasNextChapter) {
                    add(Offset(w * 0.50f, h))
                } else {
                    add(
                        Offset(
                            nodePoints.last().x,
                            (nodePoints.last().y + rowHeightPx * 0.42f).coerceAtMost(h - 12.dp.toPx())
                        )
                    )
                }
            }

            val roadPath = buildSmoothSplinePath(fullPathPoints)
            drawPath(
                path = roadPath,
                color = theme.roadBorder,
                style = Stroke(width = 34.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            drawPath(
                path = roadPath,
                color = theme.roadFill,
                style = Stroke(width = 28.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            drawPath(
                path = roadPath,
                color = theme.roadDash.copy(alpha = 0.72f),
                style = Stroke(
                    width = 2.6.dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(9.dp.toPx(), 10.dp.toPx()), 0f)
                )
            )

            // 4. Bridges & stepping stones across water crossings
            if (hasPreviousChapter) {
                drawWoodenPlankBridge(theme, Offset(w * 0.50f, 0f), nodePoints.first())
            }
            if (safeNodeCount >= 3) {
                drawSteppingStones(nodePoints[1], nodePoints[2])
            }
            if (safeNodeCount >= 4) {
                drawWoodenPlankBridge(theme, nodePoints[2], nodePoints[3])
            }

            // 5. Rich Per-Chapter Themed Flat-Vector Landmarks!
            drawChapterThemedLandmarks(
                theme = theme,
                w = w,
                topMarginPx = topMarginPx,
                rowHeightPx = rowHeightPx,
                nodeCount = safeNodeCount
            )
        }

        // Foreground native Compose Hexagon stage nodes
        content()
    }
}

private fun DrawScope.drawChapterWaterDashes(
    theme: IslandWorldTheme,
    w: Float,
    h: Float
) {
    val strokeW = 2.2.dp.toPx()
    val seed = theme.unitNumber
    val positions = listOf(
        Offset(w * 0.06f, h * 0.16f),
        Offset(w * 0.80f, h * 0.08f),
        Offset(w * 0.10f, h * 0.40f),
        Offset(w * 0.78f, h * 0.44f),
        Offset(w * 0.07f, h * 0.72f),
        Offset(w * 0.82f, h * 0.78f),
        Offset(w * 0.12f, h * 0.92f)
    )
    positions.forEachIndexed { idx, p ->
        val len = (18f + ((seed + idx * 7) % 14)).dp.toPx()
        drawLine(
            color = theme.oceanWaveColor.copy(alpha = 0.52f),
            start = p,
            end = Offset(p.x + len, p.y),
            strokeWidth = strokeW,
            cap = StrokeCap.Round
        )
    }
}

private fun DrawScope.buildOrganicBlobPath(
    cx: Float,
    cy: Float,
    rx: Float,
    ry: Float,
    seed: Float
): Path {
    val steps = 26
    val pts = List(steps) { idx ->
        val a = (idx.toFloat() / steps) * (2f * PI.toFloat())
        val wobble = 1f +
            0.10f * sin(a * 3f + seed) +
            0.06f * cos(a * 5f - seed * 0.8f) +
            0.03f * sin(a * 2f + seed * 1.4f)
        Offset(
            x = cx + cos(a) * rx * wobble,
            y = cy + sin(a) * ry * wobble
        )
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

private fun DrawScope.drawLayeredArchipelagoIsland(
    theme: IslandWorldTheme,
    cx: Float,
    cy: Float,
    rx: Float,
    ry: Float,
    seed: Float,
    cliffDepthDp: Float = 22f
) {
    val cliffPx = cliffDepthDp.dp.toPx()

    // 1. Shallow cyan halo
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx * 0.75f, rx * 1.10f, ry * 1.07f, seed),
        color = theme.shallowHaloColor.copy(alpha = 0.55f)
    )
    // 2. Vertical cliff wall
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx, rx, ry, seed),
        color = theme.cliffShadow
    )
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx * 0.62f, rx, ry, seed),
        color = theme.cliffFront
    )
    val strataWidth = 1.6.dp.toPx()
    for (k in -3..3) {
        val sx = cx + k * (rx * 0.22f)
        val sy = cy + ry * 0.84f
        drawLine(
            color = theme.cliffShadow.copy(alpha = 0.55f),
            start = Offset(sx, sy),
            end = Offset(sx, sy + cliffPx * 0.72f),
            strokeWidth = strataWidth,
            cap = StrokeCap.Round
        )
    }
    // 3. Sunlit plateau
    drawPath(
        path = buildOrganicBlobPath(cx, cy, rx, ry, seed),
        color = theme.landTop
    )
    // 4. Contour patches
    drawPath(
        path = buildOrganicBlobPath(cx - rx * 0.14f, cy - ry * 0.08f, rx * 0.68f, ry * 0.62f, seed + 1.2f),
        color = theme.landPatch.copy(alpha = 0.55f)
    )
    drawPath(
        path = buildOrganicBlobPath(cx + rx * 0.18f, cy + ry * 0.16f, rx * 0.42f, ry * 0.36f, seed + 2.5f),
        color = theme.landDark.copy(alpha = 0.26f)
    )
}

private fun DrawScope.drawSeaRockIslet(
    theme: IslandWorldTheme,
    cx: Float,
    cy: Float,
    radius: Float
) {
    drawOval(
        color = theme.shallowHaloColor.copy(alpha = 0.6f),
        topLeft = Offset(cx - radius * 1.45f, cy - radius * 0.55f),
        size = Size(radius * 2.9f, radius * 1.55f)
    )
    val rockPath = Path().apply {
        moveTo(cx - radius, cy + radius * 0.45f)
        lineTo(cx - radius * 0.65f, cy - radius * 0.55f)
        lineTo(cx + radius * 0.35f, cy - radius * 0.72f)
        lineTo(cx + radius, cy + radius * 0.45f)
        close()
    }
    drawPath(path = rockPath, color = theme.cliffFront)
    drawOval(
        color = theme.landTop,
        topLeft = Offset(cx - radius * 0.58f, cy - radius * 0.72f),
        size = Size(radius * 1.12f, radius * 0.44f)
    )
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

private fun DrawScope.drawWoodenPlankBridge(
    theme: IslandWorldTheme,
    from: Offset,
    to: Offset
) {
    val midX = (from.x + to.x) / 2f
    val midY = (from.y + to.y) / 2f
    val dx = to.x - from.x
    val dy = to.y - from.y
    val len = kotlin.math.hypot(dx.toDouble(), dy.toDouble()).toFloat().coerceAtLeast(1f)
    val ux = dx / len
    val uy = dy / len
    val px = -uy
    val py = ux

    val halfBridgeLen = (len * 0.28f).coerceIn(18.dp.toPx(), 32.dp.toPx())
    val halfWidth = 15.dp.toPx()

    val start = Offset(midX - ux * halfBridgeLen, midY - uy * halfBridgeLen)
    val end = Offset(midX + ux * halfBridgeLen, midY + uy * halfBridgeLen)

    drawLine(
        color = Color(0x380A3654),
        start = Offset(start.x, start.y + 6.dp.toPx()),
        end = Offset(end.x, end.y + 6.dp.toPx()),
        strokeWidth = halfWidth * 2.15f,
        cap = StrokeCap.Butt
    )
    drawLine(color = theme.bridgeRail, start = start, end = end, strokeWidth = halfWidth * 2.1f, cap = StrokeCap.Butt)
    drawLine(color = theme.bridgeWood, start = start, end = end, strokeWidth = halfWidth * 1.72f, cap = StrokeCap.Butt)

    val planks = 5
    for (i in 1 until planks) {
        val t = i.toFloat() / planks
        val cx = start.x + (end.x - start.x) * t
        val cy = start.y + (end.y - start.y) * t
        drawLine(
            color = theme.bridgeRail.copy(alpha = 0.72f),
            start = Offset(cx - px * halfWidth * 0.85f, cy - py * halfWidth * 0.85f),
            end = Offset(cx + px * halfWidth * 0.85f, cy + py * halfWidth * 0.85f),
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

private fun DrawScope.drawSteppingStones(from: Offset, to: Offset) {
    for (i in 1..3) {
        val t = 0.34f + i * 0.11f
        val x = from.x + (to.x - from.x) * t
        val y = from.y + (to.y - from.y) * t
        drawOval(
            color = Color(0xFF7B8C99),
            topLeft = Offset(x - 7.dp.toPx(), y - 3.5.dp.toPx()),
            size = Size(14.dp.toPx(), 7.dp.toPx())
        )
        drawOval(
            color = Color(0xFFAAB8C2),
            topLeft = Offset(x - 6.dp.toPx(), y - 4.5.dp.toPx()),
            size = Size(12.dp.toPx(), 5.5.dp.toPx())
        )
    }
}

/**
 * Rich, chapter-tailored 2.5D Flat-Vector Landmark Dispatcher:
 * Every Bab gets distinct, charming, uncluttered flat-vector scenery matching its unique island name & theme!
 */
private fun DrawScope.drawChapterThemedLandmarks(
    theme: IslandWorldTheme,
    w: Float,
    topMarginPx: Float,
    rowHeightPx: Float,
    nodeCount: Int
) {
    // 6 clean anchor slots guaranteed to stay away from the winding road & hexagonal stage nodes
    val upperLeft = Offset(w * 0.18f, topMarginPx + rowHeightPx * 0.82f)
    val upperRight = Offset(w * 0.83f, topMarginPx + rowHeightPx * 0.48f)
    val sideIslet = Offset(w * 0.87f, topMarginPx + rowHeightPx * 1.48f)
    val midLeft = Offset(w * 0.17f, topMarginPx + rowHeightPx * 1.65f)
    val lowerLeft = Offset(w * 0.19f, topMarginPx + rowHeightPx * 3.72f)
    val lowerRight = Offset(w * 0.82f, topMarginPx + rowHeightPx * 3.85f)
    val bottomLeft = Offset(w * 0.18f, topMarginPx + rowHeightPx * 5.28f)
    val bottomRight = Offset(w * 0.81f, topMarginPx + rowHeightPx * 5.65f)
    val waterRight = Offset(w * 0.84f, topMarginPx + rowHeightPx * 2.58f)
    val waterLeft = Offset(w * 0.13f, topMarginPx + rowHeightPx * 2.65f)

    when (theme.era) {
        IslandEra.ERA_1_NATURAL_DAWN -> {
            when (theme.unitNumber) {
                1 -> { // Pulau Embun Pagi: Waterfall cliff, sunrise glow, village huts, wildflowers
                    drawFlatWaterfallCliff(upperLeft.x, upperLeft.y, 1.05f)
                    drawFlatPineTree(theme, upperRight, 1.0f)
                    drawFlatStoneArch(sideIslet)
                    drawFlatHut(theme.propPrimary, midLeft, 0.95f)
                    drawFlatFlowerCluster(Offset(w * 0.28f, topMarginPx + rowHeightPx * 1.25f))
                    if (nodeCount >= 4) {
                        drawFlatHut(theme.propPrimary, lowerLeft, 0.95f)
                        drawFlatHut(theme.propPrimary, Offset(lowerLeft.x + 22.dp.toPx(), lowerLeft.y + 12.dp.toPx()), 0.80f)
                        drawFlatPineTree(theme, lowerRight, 1.05f)
                        drawFlatFlowerCluster(Offset(w * 0.78f, topMarginPx + rowHeightPx * 4.45f))
                        drawFlatRoundTree(theme, bottomLeft, 1.0f)
                        drawFlatHut(theme.propPrimary, bottomRight, 0.90f)
                    }
                }
                2 -> { // Pulau Padang Rumput Hijau: Wooden fence, lush flowers, cozy cabin, trees
                    drawFlatCabin(Color(0xFFC86A32), upperLeft, 1.0f)
                    drawFlatWoodenFence(Offset(w * 0.14f, topMarginPx + rowHeightPx * 1.32f))
                    drawFlatFlowerCluster(upperRight)
                    drawFlatRoundTree(theme, sideIslet, 0.95f)
                    drawFlatFlowerCluster(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatWoodenFence(lowerLeft)
                        drawFlatFlowerCluster(Offset(lowerLeft.x + 6.dp.toPx(), lowerLeft.y + 24.dp.toPx()))
                        drawFlatCabin(Color(0xFFD97B38), lowerRight, 0.92f)
                        drawFlatPineTree(theme, bottomLeft, 1.0f)
                        drawFlatFlowerCluster(bottomRight)
                    }
                }
                3 -> { // Pulau Lembah Bambu: Tall bamboo groves + stone lantern + koi pond
                    drawFlatBambooGrove(upperLeft, 1.05f)
                    drawFlatBambooGrove(upperRight, 0.92f)
                    drawFlatStoneLantern(sideIslet)
                    drawFlatBambooGrove(midLeft, 0.95f)
                    if (nodeCount >= 4) {
                        drawFlatLotusPond(lowerLeft, hasPinkLotus = false)
                        drawFlatBambooGrove(lowerRight, 1.05f)
                        drawFlatStoneLantern(bottomLeft)
                        drawFlatBambooGrove(bottomRight, 0.95f)
                    }
                }
                4 -> { // Pulau Sungai Jernih: Waterfall cliff, sailboat, wooden pier, pines
                    drawFlatWaterfallCliff(upperLeft.x, upperLeft.y, 1.08f)
                    drawFlatSailboat(waterRight, Color(0xFFFF6B57))
                    drawFlatStoneArch(sideIslet)
                    drawFlatPineTree(theme, upperRight, 0.95f)
                    if (nodeCount >= 4) {
                        drawFlatWoodenPier(waterLeft)
                        drawFlatCabin(Color(0xFFB8632C), lowerLeft, 0.95f)
                        drawFlatRoundTree(theme, lowerRight, 1.0f)
                        drawFlatSailboat(Offset(w * 0.85f, topMarginPx + rowHeightPx * 6.05f), Color(0xFFFFC145))
                        drawFlatPineTree(theme, bottomLeft, 1.0f)
                    }
                }
                5 -> { // Pulau Desa Kayu Perdana: Log cabins, glowing campfires, pine cluster
                    drawFlatCabin(Color(0xFFB55D28), upperLeft, 1.05f)
                    drawFlatCampfire(Offset(w * 0.25f, topMarginPx + rowHeightPx * 1.28f))
                    drawFlatPineTree(theme, upperRight, 1.05f)
                    drawFlatHut(theme.propPrimary, sideIslet, 0.88f)
                    if (nodeCount >= 4) {
                        drawFlatCabin(Color(0xFFC86B32), lowerRight, 0.98f)
                        drawFlatCampfire(lowerLeft)
                        drawFlatPineTree(theme, bottomLeft, 1.05f)
                        drawFlatCabin(Color(0xFFA85422), bottomRight, 0.90f)
                    }
                }
                6 -> { // Pulau Teluk Kelapa: Coconut palm trees, sailboat, coastal hut
                    drawFlatPalmTree(upperLeft, 1.08f)
                    drawFlatPalmTree(Offset(upperLeft.x + 18.dp.toPx(), upperLeft.y + 14.dp.toPx()), 0.86f)
                    drawFlatSailboat(waterRight, Color(0xFFFF8C42))
                    drawFlatPalmTree(sideIslet, 0.92f)
                    drawFlatHut(Color(0xFFD9843B), midLeft, 0.92f)
                    if (nodeCount >= 4) {
                        drawFlatPalmTree(lowerLeft, 1.02f)
                        drawFlatPalmTree(lowerRight, 0.98f)
                        drawFlatSailboat(waterLeft, Color(0xFF56CCF2))
                        drawFlatHut(Color(0xFFD9843B), bottomRight, 0.90f)
                        drawFlatPalmTree(bottomLeft, 0.95f)
                    }
                }
                7 -> { // Pulau Kebun Buah Tropis: Fruit orchard trees (apples & oranges) + cabins
                    drawFlatFruitTree(theme, upperLeft, Color(0xFFE94F37), 1.05f)
                    drawFlatFruitTree(theme, upperRight, Color(0xFFFFA62B), 0.96f)
                    drawFlatFruitTree(theme, sideIslet, Color(0xFFE94F37), 0.88f)
                    drawFlatCabin(Color(0xFFC86424), midLeft, 0.92f)
                    if (nodeCount >= 4) {
                        drawFlatFruitTree(theme, lowerLeft, Color(0xFFFFA62B), 1.04f)
                        drawFlatFruitTree(theme, lowerRight, Color(0xFFE94F37), 1.0f)
                        drawFlatFlowerCluster(bottomLeft)
                        drawFlatFruitTree(theme, bottomRight, Color(0xFFFFA62B), 0.96f)
                    }
                }
                8 -> { // Pulau Pasar Perahu: Colorful sailboats, striped market stalls, wooden pier
                    drawFlatMarketStall(upperLeft, Color(0xFFE94F37))
                    drawFlatSailboat(waterRight, Color(0xFFFFC145))
                    drawFlatSailboat(waterLeft, Color(0xFFE94F37))
                    drawFlatMarketStall(sideIslet, Color(0xFF3A86FF))
                    drawFlatRoundTree(theme, upperRight, 0.95f)
                    if (nodeCount >= 4) {
                        drawFlatWoodenPier(Offset(w * 0.14f, topMarginPx + rowHeightPx * 3.35f))
                        drawFlatMarketStall(lowerRight, Color(0xFFFF9F1C))
                        drawFlatMarketStall(lowerLeft, Color(0xFF2EC4B6))
                        drawFlatPineTree(theme, bottomLeft, 0.95f)
                        drawFlatSailboat(Offset(w * 0.84f, topMarginPx + rowHeightPx * 5.95f), Color(0xFFFF6B57))
                    }
                }
                9 -> { // Pulau Bukit Kincir Angin: Iconic Windmills + flower meadows + fences
                    drawFlatWindmill(upperLeft, 1.05f)
                    drawFlatFlowerCluster(upperRight)
                    drawFlatRoundTree(theme, sideIslet, 0.92f)
                    drawFlatWoodenFence(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatWindmill(lowerRight, 0.95f)
                        drawFlatFlowerCluster(lowerLeft)
                        drawFlatCabin(Color(0xFFC86424), bottomLeft, 0.92f)
                        drawFlatPineTree(theme, bottomRight, 0.98f)
                    }
                }
                10 -> { // Pulau Taman Bunga Liar: Dense colorful flowerbeds + gazebo + round trees
                    drawFlatFlowerCluster(upperLeft)
                    drawFlatFlowerCluster(Offset(upperLeft.x + 18.dp.toPx(), upperLeft.y + 18.dp.toPx()))
                    drawFlatGazebo(sideIslet)
                    drawFlatRoundTree(theme, upperRight, 1.0f)
                    drawFlatFlowerCluster(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatGazebo(lowerLeft)
                        drawFlatFlowerCluster(lowerRight)
                        drawFlatRoundTree(theme, bottomLeft, 1.0f)
                        drawFlatFlowerCluster(bottomRight)
                    }
                }
                11 -> { // Pulau Danau Teratai: Turquoise lotus ponds with pink lotus blossoms + stone arch
                    drawFlatLotusPond(upperLeft, hasPinkLotus = true)
                    drawFlatStoneArch(sideIslet)
                    drawFlatBambooGrove(upperRight, 0.92f)
                    drawFlatStoneLantern(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatLotusPond(lowerRight, hasPinkLotus = true)
                        drawFlatRoundTree(theme, lowerLeft, 1.0f)
                        drawFlatBambooGrove(bottomLeft, 0.95f)
                        drawFlatLotusPond(bottomRight, hasPinkLotus = true)
                    }
                }
                12 -> { // Pulau Pantai Mercusuar: Red-white striped Lighthouse + sailboats + palms
                    drawFlatLighthouse(upperLeft, 1.08f)
                    drawFlatSailboat(waterRight, Color(0xFFFF6B57))
                    drawFlatPalmTree(sideIslet, 0.95f)
                    drawFlatPalmTree(upperRight, 0.92f)
                    if (nodeCount >= 4) {
                        drawFlatSailboat(waterLeft, Color(0xFFFFC145))
                        drawFlatLighthouse(lowerRight, 0.92f)
                        drawFlatCabin(Color(0xFFC86424), lowerLeft, 0.92f)
                        drawFlatPalmTree(bottomLeft, 0.96f)
                        drawFlatPalmTree(bottomRight, 0.92f)
                    }
                }
                13 -> { // Pulau Dermaga Nelayan: Wooden fishing piers, sailboats, coastal cabins
                    drawFlatCabin(Color(0xFF3A7CA5), upperLeft, 1.0f)
                    drawFlatWoodenPier(waterRight)
                    drawFlatSailboat(Offset(waterRight.x - 4.dp.toPx(), waterRight.y + 24.dp.toPx()), Color(0xFFFF9F1C))
                    drawFlatHut(theme.propPrimary, sideIslet, 0.86f)
                    drawFlatPineTree(theme, upperRight, 0.95f)
                    if (nodeCount >= 4) {
                        drawFlatWoodenPier(waterLeft)
                        drawFlatSailboat(Offset(w * 0.14f, topMarginPx + rowHeightPx * 3.15f), Color(0xFFE94F37))
                        drawFlatCabin(Color(0xFF2F6690), lowerRight, 0.95f)
                        drawFlatPineTree(theme, bottomLeft, 1.0f)
                        drawFlatHut(theme.propPrimary, bottomRight, 0.88f)
                    }
                }
                14 -> { // Pulau Hutan Pinus Muda: Dense pine forest + log cabins
                    drawFlatPineTree(theme, upperLeft, 1.12f)
                    drawFlatPineTree(theme, Offset(upperLeft.x + 18.dp.toPx(), upperLeft.y + 12.dp.toPx()), 0.92f)
                    drawFlatPineTree(theme, upperRight, 1.08f)
                    drawFlatCabin(Color(0xFF9C5221), sideIslet, 0.88f)
                    drawFlatPineTree(theme, midLeft, 1.02f)
                    if (nodeCount >= 4) {
                        drawFlatCabin(Color(0xFF9C5221), lowerLeft, 0.98f)
                        drawFlatPineTree(theme, lowerRight, 1.10f)
                        drawFlatPineTree(theme, Offset(lowerRight.x - 16.dp.toPx(), lowerRight.y + 14.dp.toPx()), 0.90f)
                        drawFlatPineTree(theme, bottomLeft, 1.05f)
                        drawFlatPineTree(theme, bottomRight, 0.98f)
                    }
                }
                15 -> { // Pulau Lembah Pelangi: Vibrant 5-color rainbow arc + waterfall + wildflowers
                    drawFlatRainbowArc(Offset(upperLeft.x + 10.dp.toPx(), upperLeft.y + 6.dp.toPx()), 32.dp.toPx())
                    drawFlatWaterfallCliff(upperLeft.x, upperLeft.y + 8.dp.toPx(), 0.95f)
                    drawFlatFlowerCluster(upperRight)
                    drawFlatStoneArch(sideIslet)
                    drawFlatFlowerCluster(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatRainbowArc(lowerRight, 26.dp.toPx())
                        drawFlatRoundTree(theme, lowerLeft, 1.0f)
                        drawFlatFlowerCluster(bottomLeft)
                        drawFlatPineTree(theme, bottomRight, 0.96f)
                    }
                }
                else -> { // Bab 16: Pulau Gerbang Fajar: Classic red-gold Paifang sunrise gate + lanterns
                    drawFlatPaifangGate(upperLeft, 1.05f)
                    drawFlatPineTree(theme, upperRight, 1.0f)
                    drawFlatStoneLantern(sideIslet)
                    drawFlatFlowerCluster(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatPaifangGate(lowerRight, 0.95f)
                        drawFlatStoneLantern(lowerLeft)
                        drawFlatPineTree(theme, bottomLeft, 1.0f)
                        drawFlatCabin(Color(0xFFC84B31), bottomRight, 0.92f)
                    }
                }
            }
        }

        IslandEra.ERA_2_ANCIENT_PREHISTORIC -> {
            // Varied prehistoric themes per chapter: Megaliths, Volcano/Geyser, Tribal Campfire, Totems
            val mode = theme.unitNumber % 4
            when (mode) {
                0 -> {
                    drawFlatCampfire(upperLeft)
                    drawFlatHut(theme.propPrimary, midLeft, 1.0f)
                    drawFlatMegalithArch(sideIslet)
                }
                1 -> {
                    drawFlatVolcanoPeak(upperLeft, 1.05f)
                    drawFlatPineTree(theme, upperRight, 0.95f)
                    drawFlatHut(theme.propPrimary, sideIslet, 0.88f)
                }
                2 -> {
                    drawFlatMegalithArch(upperLeft)
                    drawFlatTotemPole(sideIslet)
                    drawFlatRoundTree(theme, upperRight, 1.0f)
                }
                else -> {
                    drawFlatTotemPole(upperLeft)
                    drawFlatCampfire(midLeft)
                    drawFlatMegalithArch(sideIslet)
                }
            }
            if (nodeCount >= 4) {
                drawFlatMegalithArch(lowerRight)
                drawFlatHut(theme.propPrimary, lowerLeft, 0.95f)
                drawFlatCampfire(bottomLeft)
                drawFlatTotemPole(bottomRight)
            }
        }

        IslandEra.ERA_3_CLASSICAL_WONDERS -> {
            // Varied classical wonders per chapter: Pyramids+Oasis, Red Pavilion, Great Wall Tower, Lanterns
            val mode = theme.unitNumber % 4
            when (mode) {
                3 -> { // Bab 31 Gurun Sphinx & Oasis, etc.
                    drawFlatPyramid(upperLeft, 34.dp.toPx())
                    drawFlatPyramid(Offset(upperLeft.x + 26.dp.toPx(), upperLeft.y + 10.dp.toPx()), 22.dp.toPx())
                    drawFlatOasisPool(sideIslet)
                    drawFlatPalmTree(upperRight, 0.96f)
                }
                0 -> {
                    drawFlatPaifangGate(upperLeft, 1.05f)
                    drawFlatLotusPond(sideIslet, hasPinkLotus = true)
                    drawFlatBambooGrove(upperRight, 0.95f)
                }
                1 -> {
                    drawFlatPagoda(upperLeft, Color(0xFFC84B31), Color(0xFFF2C14E), 1.0f)
                    drawFlatStoneLantern(sideIslet)
                    drawFlatPineTree(theme, upperRight, 0.95f)
                }
                else -> {
                    drawFlatGreatWallTower(upperLeft)
                    drawFlatPaifangGate(sideIslet, 0.85f)
                    drawFlatPalmTree(upperRight, 0.95f)
                }
            }
            if (nodeCount >= 4) {
                drawFlatPagoda(lowerRight, Color(0xFFC84B31), Color(0xFFF2C14E), 0.92f)
                drawFlatOasisPool(lowerLeft)
                drawFlatPyramid(bottomLeft, 26.dp.toPx())
                drawFlatStoneLantern(bottomRight)
            }
        }

        IslandEra.ERA_4_STEAMPUNK_MARITIME -> {
            // Steampunk workshops, interlocking brass gears, Zeppelin airship, clocktower lighthouse
            val mode = theme.unitNumber % 3
            drawFlatSteampunkWorkshop(theme, upperLeft)
            if (mode == 0) {
                drawFlatZeppelin(Offset(upperRight.x - 10.dp.toPx(), upperRight.y + 4.dp.toPx()))
            } else {
                drawFlatLighthouse(upperRight, 0.95f)
            }
            drawFlatBrassGear(sideIslet, 16.dp.toPx())
            drawFlatSailboat(waterRight, Color(0xFFE0A938))
            if (nodeCount >= 4) {
                drawFlatSteampunkWorkshop(theme, lowerRight)
                drawFlatBrassGear(lowerLeft, 18.dp.toPx())
                drawFlatBrassGear(Offset(lowerLeft.x + 20.dp.toPx(), lowerLeft.y + 14.dp.toPx()), 11.dp.toPx())
                drawFlatZeppelin(bottomLeft)
                drawFlatPineTree(theme, bottomRight, 0.95f)
            }
        }

        IslandEra.ERA_5_FUTURISTIC_NEON -> {
            // Eco-futuristic glass domes, neon towers, solar panels, spaceport rocket
            val mode = theme.unitNumber % 3
            drawFlatFutureDome(theme, upperLeft, 24.dp.toPx())
            if (mode == 0) {
                drawFlatRocketPad(sideIslet)
            } else {
                drawFlatNeonTower(theme, sideIslet)
            }
            drawFlatRoundTree(theme, upperRight, 0.95f)
            if (nodeCount >= 4) {
                drawFlatNeonTower(theme, lowerRight)
                drawFlatFutureDome(theme, lowerLeft, 20.dp.toPx())
                drawFlatRocketPad(bottomLeft)
                drawFlatFutureDome(theme, bottomRight, 18.dp.toPx())
            }
        }

        IslandEra.ERA_6_MYTHIC_COSMOS -> {
            // Jade pagodas, crystal spires, glowing golden stars, floating cloud wisps
            drawFlatPagoda(upperLeft, Color(0xFF3E9C82), Color(0xFFFFD166), 1.0f)
            drawFlatCrystalSpire(theme, sideIslet)
            drawFlatRainbowArc(upperRight, 22.dp.toPx())
            if (nodeCount >= 4) {
                drawFlatCrystalSpire(theme, lowerRight)
                drawFlatPagoda(lowerLeft, Color(0xFF5B4B9E), Color(0xFFFFD166), 0.92f)
                drawFlatCrystalSpire(theme, bottomLeft)
                drawFlatLotusPond(bottomRight, hasPinkLotus = true)
            }
        }
    }
}

// =========================================================================
// FLAT-VECTOR 2.5D LANDMARK PRIMITIVES (Crisp, Calm, Zero-Clutter)
// =========================================================================

private fun DrawScope.drawFlatHut(hutColor: Color, baseCenter: Offset, scale: Float) {
    val w = 24.dp.toPx() * scale
    val h = 22.dp.toPx() * scale
    drawOval(
        color = Color(0x30264212),
        topLeft = Offset(baseCenter.x - w * 0.62f, baseCenter.y - h * 0.12f),
        size = Size(w * 1.24f, h * 0.34f)
    )
    val body = Path().apply {
        moveTo(baseCenter.x - w * 0.5f, baseCenter.y)
        cubicTo(
            baseCenter.x - w * 0.48f, baseCenter.y - h * 1.08f,
            baseCenter.x + w * 0.48f, baseCenter.y - h * 1.08f,
            baseCenter.x + w * 0.5f, baseCenter.y
        )
        close()
    }
    drawPath(path = body, color = hutColor)
    drawRoundRect(
        color = Color(0xFF4D240B),
        topLeft = Offset(baseCenter.x - w * 0.15f, baseCenter.y - h * 0.42f),
        size = Size(w * 0.30f, h * 0.42f),
        cornerRadius = CornerRadius(w * 0.15f, w * 0.15f)
    )
}

private fun DrawScope.drawFlatCabin(roofColor: Color, baseCenter: Offset, scale: Float) {
    val w = 28.dp.toPx() * scale
    val h = 18.dp.toPx() * scale
    drawOval(
        color = Color(0x28264212),
        topLeft = Offset(baseCenter.x - w * 0.6f, baseCenter.y - 3.dp.toPx()),
        size = Size(w * 1.2f, 7.dp.toPx() * scale)
    )
    drawRoundRect(
        color = Color(0xFFF6E6CC),
        topLeft = Offset(baseCenter.x - w * 0.46f, baseCenter.y - h),
        size = Size(w * 0.92f, h),
        cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
    )
    val roof = Path().apply {
        moveTo(baseCenter.x - w * 0.60f, baseCenter.y - h + 2.dp.toPx())
        lineTo(baseCenter.x, baseCenter.y - h * 1.75f)
        lineTo(baseCenter.x + w * 0.60f, baseCenter.y - h + 2.dp.toPx())
        close()
    }
    drawPath(path = roof, color = roofColor)
    // Door + warm window
    drawRoundRect(
        color = Color(0xFF6B3C1B),
        topLeft = Offset(baseCenter.x - w * 0.12f, baseCenter.y - h * 0.55f),
        size = Size(w * 0.24f, h * 0.55f),
        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
    )
    drawCircle(
        color = Color(0xFFFFD166),
        radius = 2.8.dp.toPx() * scale,
        center = Offset(baseCenter.x + w * 0.24f, baseCenter.y - h * 0.52f)
    )
}

private fun DrawScope.drawFlatPineTree(theme: IslandWorldTheme, baseCenter: Offset, scale: Float) {
    val w = 22.dp.toPx() * scale
    val h = 30.dp.toPx() * scale
    drawOval(
        color = Color(0x2A233D10),
        topLeft = Offset(baseCenter.x - w * 0.48f, baseCenter.y - 3.dp.toPx()),
        size = Size(w * 0.96f, 7.dp.toPx() * scale)
    )
    drawRect(
        color = Color(0xFF6E431D),
        topLeft = Offset(baseCenter.x - 2.5.dp.toPx() * scale, baseCenter.y - 7.dp.toPx() * scale),
        size = Size(5.dp.toPx() * scale, 7.dp.toPx() * scale)
    )
    val lower = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - h * 0.72f)
        lineTo(baseCenter.x - w * 0.52f, baseCenter.y - 5.dp.toPx() * scale)
        lineTo(baseCenter.x + w * 0.52f, baseCenter.y - 5.dp.toPx() * scale)
        close()
    }
    drawPath(path = lower, color = theme.treeDark)
    val upper = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - h)
        lineTo(baseCenter.x - w * 0.40f, baseCenter.y - h * 0.42f)
        lineTo(baseCenter.x + w * 0.40f, baseCenter.y - h * 0.42f)
        close()
    }
    drawPath(path = upper, color = theme.treeLight)
}

private fun DrawScope.drawFlatRoundTree(theme: IslandWorldTheme, baseCenter: Offset, scale: Float) {
    val r = 11.dp.toPx() * scale
    drawOval(
        color = Color(0x28233D10),
        topLeft = Offset(baseCenter.x - r * 0.85f, baseCenter.y - 3.dp.toPx()),
        size = Size(r * 1.7f, 6.dp.toPx() * scale)
    )
    drawRect(
        color = Color(0xFF6E431D),
        topLeft = Offset(baseCenter.x - 2.2.dp.toPx() * scale, baseCenter.y - r * 0.9f),
        size = Size(4.4.dp.toPx() * scale, r * 0.9f)
    )
    drawCircle(color = theme.treeDark, radius = r, center = Offset(baseCenter.x, baseCenter.y - r * 1.35f))
    drawCircle(color = theme.treeLight, radius = r * 0.78f, center = Offset(baseCenter.x - r * 0.14f, baseCenter.y - r * 1.50f))
}

private fun DrawScope.drawFlatFruitTree(theme: IslandWorldTheme, baseCenter: Offset, fruitColor: Color, scale: Float) {
    drawFlatRoundTree(theme, baseCenter, scale)
    val r = 11.dp.toPx() * scale
    val cy = baseCenter.y - r * 1.40f
    drawCircle(color = fruitColor, radius = 2.6.dp.toPx() * scale, center = Offset(baseCenter.x - r * 0.35f, cy - r * 0.15f))
    drawCircle(color = fruitColor, radius = 2.6.dp.toPx() * scale, center = Offset(baseCenter.x + r * 0.32f, cy + r * 0.10f))
    drawCircle(color = fruitColor, radius = 2.4.dp.toPx() * scale, center = Offset(baseCenter.x + r * 0.02f, cy - r * 0.42f))
}

private fun DrawScope.drawFlatPalmTree(baseCenter: Offset, scale: Float) {
    val h = 28.dp.toPx() * scale
    val trunk = Path().apply {
        moveTo(baseCenter.x, baseCenter.y)
        quadraticTo(baseCenter.x - 6.dp.toPx() * scale, baseCenter.y - h * 0.5f, baseCenter.x + 3.dp.toPx() * scale, baseCenter.y - h)
    }
    drawPath(path = trunk, color = Color(0xFF9C6639), style = Stroke(width = 4.dp.toPx() * scale, cap = StrokeCap.Round))
    val crown = Offset(baseCenter.x + 3.dp.toPx() * scale, baseCenter.y - h)
    val angles = listOf(-155f, -110f, -40f, 15f, 55f)
    angles.forEach { deg ->
        val rad = deg * PI / 180.0
        val end = Offset(
            crown.x + (14.dp.toPx() * scale * cos(rad)).toFloat(),
            crown.y + (11.dp.toPx() * scale * sin(rad)).toFloat()
        )
        drawLine(color = Color(0xFF4D9436), start = crown, end = end, strokeWidth = 4.2.dp.toPx() * scale, cap = StrokeCap.Round)
    }
}

private fun DrawScope.drawFlatBambooGrove(baseCenter: Offset, scale: Float) {
    val stalks = listOf(-8f to 28f, -1f to 34f, 7f to 25f)
    stalks.forEach { (dxDp, hDp) ->
        val x = baseCenter.x + dxDp.dp.toPx() * scale
        val h = hDp.dp.toPx() * scale
        drawLine(
            color = Color(0xFF3E8E3A),
            start = Offset(x, baseCenter.y),
            end = Offset(x, baseCenter.y - h),
            strokeWidth = 3.5.dp.toPx() * scale,
            cap = StrokeCap.Round
        )
        // Bamboo leaves
        drawOval(
            color = Color(0xFF6CC24A),
            topLeft = Offset(x + 1.dp.toPx(), baseCenter.y - h * 0.78f),
            size = Size(8.dp.toPx() * scale, 3.5.dp.toPx() * scale)
        )
        drawOval(
            color = Color(0xFF6CC24A),
            topLeft = Offset(x - 9.dp.toPx() * scale, baseCenter.y - h * 0.95f),
            size = Size(8.dp.toPx() * scale, 3.5.dp.toPx() * scale)
        )
    }
}

private fun DrawScope.drawFlatFlowerCluster(center: Offset) {
    val flowers = listOf(
        Triple(-8f, 2f, Color(0xFFFF6B9D)),
        Triple(0f, -5f, Color(0xFFFFD166)),
        Triple(9f, 1f, Color(0xFFB388FF)),
        Triple(3f, 6f, Color(0xFFFF8C42))
    )
    flowers.forEach { (dx, dy, c) ->
        val p = Offset(center.x + dx.dp.toPx(), center.y + dy.dp.toPx())
        drawCircle(color = c, radius = 3.6.dp.toPx(), center = p)
        drawCircle(color = Color.White, radius = 1.4.dp.toPx(), center = p)
    }
}

private fun DrawScope.drawFlatWoodenFence(leftStart: Offset) {
    val postColor = Color(0xFFA66B38)
    for (i in 0..3) {
        val px = leftStart.x + i * 9.dp.toPx()
        drawLine(color = postColor, start = Offset(px, leftStart.y), end = Offset(px, leftStart.y - 10.dp.toPx()), strokeWidth = 2.6.dp.toPx(), cap = StrokeCap.Round)
    }
    drawLine(color = Color(0xFFC2854C), start = Offset(leftStart.x, leftStart.y - 7.dp.toPx()), end = Offset(leftStart.x + 27.dp.toPx(), leftStart.y - 7.dp.toPx()), strokeWidth = 2.2.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color = Color(0xFFC2854C), start = Offset(leftStart.x, leftStart.y - 3.dp.toPx()), end = Offset(leftStart.x + 27.dp.toPx(), leftStart.y - 3.dp.toPx()), strokeWidth = 2.2.dp.toPx(), cap = StrokeCap.Round)
}

private fun DrawScope.drawFlatWindmill(baseCenter: Offset, scale: Float) {
    val h = 32.dp.toPx() * scale
    val body = Path().apply {
        moveTo(baseCenter.x - 10.dp.toPx() * scale, baseCenter.y)
        lineTo(baseCenter.x - 6.dp.toPx() * scale, baseCenter.y - h)
        lineTo(baseCenter.x + 6.dp.toPx() * scale, baseCenter.y - h)
        lineTo(baseCenter.x + 10.dp.toPx() * scale, baseCenter.y)
        close()
    }
    drawPath(path = body, color = Color(0xFFF6E8D5))
    drawArc(
        color = Color(0xFFC84B31),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(baseCenter.x - 7.dp.toPx() * scale, baseCenter.y - h - 6.dp.toPx() * scale),
        size = Size(14.dp.toPx() * scale, 12.dp.toPx() * scale)
    )
    // 4 crisp windmill blades
    val hub = Offset(baseCenter.x, baseCenter.y - h + 2.dp.toPx() * scale)
    val bladeLen = 15.dp.toPx() * scale
    listOf(45f, 135f, 225f, 315f).forEach { deg ->
        val rad = deg * PI / 180.0
        val end = Offset(hub.x + (bladeLen * cos(rad)).toFloat(), hub.y + (bladeLen * sin(rad)).toFloat())
        drawLine(color = Color(0xFF7D4E24), start = hub, end = end, strokeWidth = 3.5.dp.toPx() * scale, cap = StrokeCap.Round)
    }
    drawCircle(color = Color(0xFFFFD166), radius = 3.dp.toPx() * scale, center = hub)
}

private fun DrawScope.drawFlatLighthouse(baseCenter: Offset, scale: Float) {
    val h = 36.dp.toPx() * scale
    val tower = Path().apply {
        moveTo(baseCenter.x - 9.dp.toPx() * scale, baseCenter.y)
        lineTo(baseCenter.x - 5.dp.toPx() * scale, baseCenter.y - h)
        lineTo(baseCenter.x + 5.dp.toPx() * scale, baseCenter.y - h)
        lineTo(baseCenter.x + 9.dp.toPx() * scale, baseCenter.y)
        close()
    }
    drawPath(path = tower, color = Color.White)
    // Red stripes
    drawRect(
        color = Color(0xFFE0483E),
        topLeft = Offset(baseCenter.x - 7.5.dp.toPx() * scale, baseCenter.y - h * 0.42f),
        size = Size(15.dp.toPx() * scale, 6.dp.toPx() * scale)
    )
    drawRect(
        color = Color(0xFFE0483E),
        topLeft = Offset(baseCenter.x - 6.2.dp.toPx() * scale, baseCenter.y - h * 0.80f),
        size = Size(12.4.dp.toPx() * scale, 5.5.dp.toPx() * scale)
    )
    // Lantern glow & cap
    drawCircle(color = Color(0xFFFFE066), radius = 4.5.dp.toPx() * scale, center = Offset(baseCenter.x, baseCenter.y - h - 2.dp.toPx() * scale))
    val cap = Path().apply {
        moveTo(baseCenter.x - 6.dp.toPx() * scale, baseCenter.y - h - 4.dp.toPx() * scale)
        lineTo(baseCenter.x, baseCenter.y - h - 11.dp.toPx() * scale)
        lineTo(baseCenter.x + 6.dp.toPx() * scale, baseCenter.y - h - 4.dp.toPx() * scale)
        close()
    }
    drawPath(path = cap, color = Color(0xFFE0483E))
}

private fun DrawScope.drawFlatSailboat(center: Offset, sailColor: Color) {
    // Soft ripple under boat
    drawOval(
        color = Color(0x70FFFFFF),
        topLeft = Offset(center.x - 14.dp.toPx(), center.y + 3.dp.toPx()),
        size = Size(28.dp.toPx(), 6.dp.toPx())
    )
    // Wooden hull
    val hull = Path().apply {
        moveTo(center.x - 12.dp.toPx(), center.y)
        lineTo(center.x + 12.dp.toPx(), center.y)
        lineTo(center.x + 8.dp.toPx(), center.y + 6.dp.toPx())
        lineTo(center.x - 8.dp.toPx(), center.y + 6.dp.toPx())
        close()
    }
    drawPath(path = hull, color = Color(0xFF8C5226))
    // Crisp triangular sail
    val sail = Path().apply {
        moveTo(center.x, center.y - 18.dp.toPx())
        lineTo(center.x + 11.dp.toPx(), center.y - 1.dp.toPx())
        lineTo(center.x, center.y - 1.dp.toPx())
        close()
    }
    drawPath(path = sail, color = sailColor)
    val sailLeft = Path().apply {
        moveTo(center.x - 1.dp.toPx(), center.y - 14.dp.toPx())
        lineTo(center.x - 8.dp.toPx(), center.y - 1.dp.toPx())
        lineTo(center.x - 1.dp.toPx(), center.y - 1.dp.toPx())
        close()
    }
    drawPath(path = sailLeft, color = Color.White)
}

private fun DrawScope.drawFlatWoodenPier(center: Offset) {
    drawRoundRect(
        color = Color(0xFF9C6234),
        topLeft = Offset(center.x - 14.dp.toPx(), center.y - 4.dp.toPx()),
        size = Size(28.dp.toPx(), 9.dp.toPx()),
        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
    )
    for (i in -2..2) {
        val x = center.x + i * 5.dp.toPx()
        drawLine(color = Color(0xFF6E411E), start = Offset(x, center.y - 4.dp.toPx()), end = Offset(x, center.y + 5.dp.toPx()), strokeWidth = 1.4.dp.toPx())
    }
}

private fun DrawScope.drawFlatMarketStall(baseCenter: Offset, stripeColor: Color) {
    val w = 24.dp.toPx()
    drawRect(color = Color(0xFF8C5824), topLeft = Offset(baseCenter.x - w * 0.45f, baseCenter.y - 10.dp.toPx()), size = Size(w * 0.9f, 10.dp.toPx()))
    drawRoundRect(color = Color.White, topLeft = Offset(baseCenter.x - w * 0.55f, baseCenter.y - 19.dp.toPx()), size = Size(w * 1.1f, 9.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRect(color = stripeColor, topLeft = Offset(baseCenter.x - w * 0.50f, baseCenter.y - 19.dp.toPx()), size = Size(w * 0.30f, 9.dp.toPx()))
    drawRect(color = stripeColor, topLeft = Offset(baseCenter.x + w * 0.16f, baseCenter.y - 19.dp.toPx()), size = Size(w * 0.30f, 9.dp.toPx()))
}

private fun DrawScope.drawFlatGazebo(baseCenter: Offset) {
    drawRect(color = Color(0xFFF6EFE6), topLeft = Offset(baseCenter.x - 10.dp.toPx(), baseCenter.y - 14.dp.toPx()), size = Size(2.5.dp.toPx(), 14.dp.toPx()))
    drawRect(color = Color(0xFFF6EFE6), topLeft = Offset(baseCenter.x + 7.5.dp.toPx(), baseCenter.y - 14.dp.toPx()), size = Size(2.5.dp.toPx(), 14.dp.toPx()))
    val roof = Path().apply {
        moveTo(baseCenter.x - 15.dp.toPx(), baseCenter.y - 13.dp.toPx())
        lineTo(baseCenter.x, baseCenter.y - 25.dp.toPx())
        lineTo(baseCenter.x + 15.dp.toPx(), baseCenter.y - 13.dp.toPx())
        close()
    }
    drawPath(path = roof, color = Color(0xFFE06D94))
}

private fun DrawScope.drawFlatLotusPond(center: Offset, hasPinkLotus: Boolean) {
    drawOval(
        color = Color(0xFF47C5EC),
        topLeft = Offset(center.x - 20.dp.toPx(), center.y - 9.dp.toPx()),
        size = Size(40.dp.toPx(), 18.dp.toPx())
    )
    drawCircle(color = Color(0xFF4CAF50), radius = 4.5.dp.toPx(), center = Offset(center.x - 7.dp.toPx(), center.y - 1.dp.toPx()))
    drawCircle(color = Color(0xFF4CAF50), radius = 4.dp.toPx(), center = Offset(center.x + 8.dp.toPx(), center.y + 2.dp.toPx()))
    if (hasPinkLotus) {
        drawCircle(color = Color(0xFFFF85B3), radius = 3.dp.toPx(), center = Offset(center.x - 7.dp.toPx(), center.y - 2.dp.toPx()))
        drawCircle(color = Color(0xFFFF85B3), radius = 2.8.dp.toPx(), center = Offset(center.x + 8.dp.toPx(), center.y + 1.dp.toPx()))
    }
}

private fun DrawScope.drawFlatStoneLantern(baseCenter: Offset) {
    drawRect(color = Color(0xFF8C98A6), topLeft = Offset(baseCenter.x - 3.dp.toPx(), baseCenter.y - 12.dp.toPx()), size = Size(6.dp.toPx(), 12.dp.toPx()))
    drawCircle(color = Color(0xFFFFD166), radius = 4.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 15.dp.toPx()))
    val cap = Path().apply {
        moveTo(baseCenter.x - 8.dp.toPx(), baseCenter.y - 17.dp.toPx())
        lineTo(baseCenter.x, baseCenter.y - 24.dp.toPx())
        lineTo(baseCenter.x + 8.dp.toPx(), baseCenter.y - 17.dp.toPx())
        close()
    }
    drawPath(path = cap, color = Color(0xFF707D8C))
}

private fun DrawScope.drawFlatCampfire(center: Offset) {
    drawLine(color = Color(0xFF6E431D), start = Offset(center.x - 8.dp.toPx(), center.y + 2.dp.toPx()), end = Offset(center.x + 8.dp.toPx(), center.y - 2.dp.toPx()), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color = Color(0xFF6E431D), start = Offset(center.x - 8.dp.toPx(), center.y - 2.dp.toPx()), end = Offset(center.x + 8.dp.toPx(), center.y + 2.dp.toPx()), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
    drawCircle(color = Color(0xFFFF6D00), radius = 6.dp.toPx(), center = Offset(center.x, center.y - 4.dp.toPx()))
    drawCircle(color = Color(0xFFFFD166), radius = 3.5.dp.toPx(), center = Offset(center.x, center.y - 3.dp.toPx()))
}

private fun DrawScope.drawFlatRainbowArc(center: Offset, radius: Float) {
    val colors = listOf(Color(0xFFFF595E), Color(0xFFFFCA3A), Color(0xFF8AC926), Color(0xFF1982C4), Color(0xFF9B5DE5))
    colors.forEachIndexed { idx, c ->
        val r = radius - idx * 3.dp.toPx()
        if (r > 4f) {
            drawArc(
                color = c.copy(alpha = 0.88f),
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(center.x - r, center.y - r),
                size = Size(r * 2f, r * 2f),
                style = Stroke(width = 3.2.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}

private fun DrawScope.drawFlatPaifangGate(baseCenter: Offset, scale: Float) {
    val w = 28.dp.toPx() * scale
    val h = 24.dp.toPx() * scale
    val red = Color(0xFFC83E31)
    drawRect(color = red, topLeft = Offset(baseCenter.x - w * 0.40f, baseCenter.y - h), size = Size(4.dp.toPx() * scale, h))
    drawRect(color = red, topLeft = Offset(baseCenter.x + w * 0.40f - 4.dp.toPx() * scale, baseCenter.y - h), size = Size(4.dp.toPx() * scale, h))
    drawRoundRect(color = red, topLeft = Offset(baseCenter.x - w * 0.56f, baseCenter.y - h - 4.dp.toPx() * scale), size = Size(w * 1.12f, 5.dp.toPx() * scale), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRoundRect(color = Color(0xFFF2C14E), topLeft = Offset(baseCenter.x - w * 0.46f, baseCenter.y - h + 4.dp.toPx() * scale), size = Size(w * 0.92f, 3.dp.toPx() * scale), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
}

private fun DrawScope.drawFlatPagoda(baseCenter: Offset, roofColor: Color, trimColor: Color, scale: Float) {
    val tiers = 3
    for (t in 0 until tiers) {
        val w = (30f - t * 6f).dp.toPx() * scale
        val y = baseCenter.y - (t * 10f).dp.toPx() * scale
        drawRect(color = Color(0xFFF7EFE2), topLeft = Offset(baseCenter.x - w * 0.34f, y - 9.dp.toPx() * scale), size = Size(w * 0.68f, 9.dp.toPx() * scale))
        val roof = Path().apply {
            moveTo(baseCenter.x - w * 0.56f, y - 8.dp.toPx() * scale)
            lineTo(baseCenter.x, y - 15.dp.toPx() * scale)
            lineTo(baseCenter.x + w * 0.56f, y - 8.dp.toPx() * scale)
            close()
        }
        drawPath(path = roof, color = roofColor)
    }
    drawCircle(color = trimColor, radius = 2.6.dp.toPx() * scale, center = Offset(baseCenter.x, baseCenter.y - 36.dp.toPx() * scale))
}

private fun DrawScope.drawFlatGreatWallTower(baseCenter: Offset) {
    drawRoundRect(color = Color(0xFFB5A898), topLeft = Offset(baseCenter.x - 14.dp.toPx(), baseCenter.y - 22.dp.toPx()), size = Size(28.dp.toPx(), 22.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    for (i in -1..1) {
        drawRect(color = Color(0xFF9C8F7E), topLeft = Offset(baseCenter.x + i * 9.dp.toPx() - 3.dp.toPx(), baseCenter.y - 26.dp.toPx()), size = Size(6.dp.toPx(), 5.dp.toPx()))
    }
    drawRoundRect(color = Color(0xFF5A5248), topLeft = Offset(baseCenter.x - 4.dp.toPx(), baseCenter.y - 10.dp.toPx()), size = Size(8.dp.toPx(), 10.dp.toPx()), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
}

private fun DrawScope.drawFlatMegalithArch(baseCenter: Offset) {
    val stone = Color(0xFF8A95A2)
    drawRoundRect(color = stone, topLeft = Offset(baseCenter.x - 12.dp.toPx(), baseCenter.y - 22.dp.toPx()), size = Size(7.dp.toPx(), 22.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawRoundRect(color = stone, topLeft = Offset(baseCenter.x + 5.dp.toPx(), baseCenter.y - 22.dp.toPx()), size = Size(7.dp.toPx(), 22.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawRoundRect(color = Color(0xFF9FAAB6), topLeft = Offset(baseCenter.x - 15.dp.toPx(), baseCenter.y - 28.dp.toPx()), size = Size(30.dp.toPx(), 7.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
}

private fun DrawScope.drawFlatTotemPole(baseCenter: Offset) {
    drawRoundRect(color = Color(0xFFA65E2E), topLeft = Offset(baseCenter.x - 4.5.dp.toPx(), baseCenter.y - 28.dp.toPx()), size = Size(9.dp.toPx(), 28.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRect(color = Color(0xFFFFD166), topLeft = Offset(baseCenter.x - 4.5.dp.toPx(), baseCenter.y - 22.dp.toPx()), size = Size(9.dp.toPx(), 3.dp.toPx()))
    drawRect(color = Color(0xFF3FA7D6), topLeft = Offset(baseCenter.x - 4.5.dp.toPx(), baseCenter.y - 13.dp.toPx()), size = Size(9.dp.toPx(), 3.dp.toPx()))
}

private fun DrawScope.drawFlatVolcanoPeak(baseCenter: Offset, scale: Float) {
    val cone = Path().apply {
        moveTo(baseCenter.x - 22.dp.toPx() * scale, baseCenter.y)
        lineTo(baseCenter.x - 6.dp.toPx() * scale, baseCenter.y - 28.dp.toPx() * scale)
        lineTo(baseCenter.x + 6.dp.toPx() * scale, baseCenter.y - 28.dp.toPx() * scale)
        lineTo(baseCenter.x + 22.dp.toPx() * scale, baseCenter.y)
        close()
    }
    drawPath(path = cone, color = Color(0xFF6B5B57))
    drawOval(color = Color(0xFFFF6D00), topLeft = Offset(baseCenter.x - 6.dp.toPx() * scale, baseCenter.y - 30.dp.toPx() * scale), size = Size(12.dp.toPx() * scale, 4.dp.toPx() * scale))
    drawCircle(color = Color.White.copy(alpha = 0.72f), radius = 5.dp.toPx() * scale, center = Offset(baseCenter.x + 3.dp.toPx() * scale, baseCenter.y - 36.dp.toPx() * scale))
}

private fun DrawScope.drawFlatWaterfallCliff(cx: Float, cy: Float, scale: Float) {
    val s = scale
    drawOval(
        color = Color(0xFF56C9F5),
        topLeft = Offset(cx - 24.dp.toPx() * s, cy + 4.dp.toPx() * s),
        size = Size(48.dp.toPx() * s, 16.dp.toPx() * s)
    )
    val peak1 = Path().apply {
        moveTo(cx - 26.dp.toPx() * s, cy + 12.dp.toPx() * s)
        lineTo(cx - 16.dp.toPx() * s, cy - 22.dp.toPx() * s)
        lineTo(cx - 2.dp.toPx() * s, cy + 12.dp.toPx() * s)
        close()
    }
    drawPath(path = peak1, color = Color(0xFF7D8A99))
    val peak2 = Path().apply {
        moveTo(cx - 4.dp.toPx() * s, cy + 12.dp.toPx() * s)
        lineTo(cx + 12.dp.toPx() * s, cy - 26.dp.toPx() * s)
        lineTo(cx + 26.dp.toPx() * s, cy + 12.dp.toPx() * s)
        close()
    }
    drawPath(path = peak2, color = Color(0xFF667382))
    drawRoundRect(
        color = Color(0xFF67D8FF),
        topLeft = Offset(cx - 4.dp.toPx() * s, cy - 12.dp.toPx() * s),
        size = Size(8.dp.toPx() * s, 24.dp.toPx() * s),
        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
    )
    drawCircle(color = Color.White.copy(alpha = 0.85f), radius = 4.5.dp.toPx() * s, center = Offset(cx, cy + 11.dp.toPx() * s))
}

private fun DrawScope.drawFlatStoneArch(center: Offset) {
    drawOval(
        color = Color(0xFF56C9F5),
        topLeft = Offset(center.x - 18.dp.toPx(), center.y - 2.dp.toPx()),
        size = Size(36.dp.toPx(), 14.dp.toPx())
    )
    drawArc(
        color = Color(0xFF7B8999),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = Offset(center.x - 13.dp.toPx(), center.y - 14.dp.toPx()),
        size = Size(26.dp.toPx(), 24.dp.toPx()),
        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Butt)
    )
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
    drawPath(path = leftFace, color = Color(0xFFE5B552))
    drawPath(path = rightFace, color = Color(0xFFC89235))
}

private fun DrawScope.drawFlatOasisPool(center: Offset) {
    drawOval(color = Color(0xFF52D1F2), topLeft = Offset(center.x - 20.dp.toPx(), center.y - 9.dp.toPx()), size = Size(40.dp.toPx(), 18.dp.toPx()))
    drawOval(color = Color(0x80FFFFFF), topLeft = Offset(center.x - 10.dp.toPx(), center.y - 4.dp.toPx()), size = Size(14.dp.toPx(), 5.dp.toPx()))
}

private fun DrawScope.drawFlatSteampunkWorkshop(theme: IslandWorldTheme, baseCenter: Offset) {
    val w = 28.dp.toPx()
    val h = 18.dp.toPx()
    drawRoundRect(color = Color(0xFFF2E2C9), topLeft = Offset(baseCenter.x - w / 2f, baseCenter.y - h), size = Size(w, h), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    val roof = Path().apply {
        moveTo(baseCenter.x - w * 0.6f, baseCenter.y - h)
        lineTo(baseCenter.x, baseCenter.y - h * 1.75f)
        lineTo(baseCenter.x + w * 0.6f, baseCenter.y - h)
        close()
    }
    drawPath(path = roof, color = theme.propPrimary)
    drawCircle(color = Color.White.copy(alpha = 0.85f), radius = 4.dp.toPx(), center = Offset(baseCenter.x + w * 0.25f, baseCenter.y - h * 1.95f))
    drawCircle(color = Color.White.copy(alpha = 0.68f), radius = 5.5.dp.toPx(), center = Offset(baseCenter.x + w * 0.38f, baseCenter.y - h * 2.35f))
}

private fun DrawScope.drawFlatZeppelin(center: Offset) {
    drawOval(color = Color(0xFFF6EFE2), topLeft = Offset(center.x - 18.dp.toPx(), center.y - 9.dp.toPx()), size = Size(36.dp.toPx(), 17.dp.toPx()))
    drawLine(color = Color(0xFFE05D44), start = Offset(center.x - 14.dp.toPx(), center.y), end = Offset(center.x + 14.dp.toPx(), center.y), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
    drawRoundRect(color = Color(0xFF9C6234), topLeft = Offset(center.x - 5.dp.toPx(), center.y + 8.dp.toPx()), size = Size(10.dp.toPx(), 4.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
}

private fun DrawScope.drawFlatBrassGear(center: Offset, radius: Float) {
    drawCircle(color = Color(0xFFD99A2B), radius = radius, center = center)
    drawCircle(color = Color(0xFFF5C758), radius = radius * 0.72f, center = center)
    drawCircle(color = Color(0xFF945E12), radius = radius * 0.30f, center = center)
}

private fun DrawScope.drawFlatFutureDome(theme: IslandWorldTheme, baseCenter: Offset, radius: Float) {
    drawArc(
        color = theme.propPrimary,
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(baseCenter.x - radius, baseCenter.y - radius),
        size = Size(radius * 2f, radius * 2f)
    )
    drawLine(
        color = theme.propSecondary,
        start = Offset(baseCenter.x - radius * 0.9f, baseCenter.y),
        end = Offset(baseCenter.x + radius * 0.9f, baseCenter.y),
        strokeWidth = 3.dp.toPx(),
        cap = StrokeCap.Round
    )
}

private fun DrawScope.drawFlatNeonTower(theme: IslandWorldTheme, baseCenter: Offset) {
    drawRoundRect(color = Color(0xFF2B4C7E), topLeft = Offset(baseCenter.x - 9.dp.toPx(), baseCenter.y - 30.dp.toPx()), size = Size(18.dp.toPx(), 30.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawLine(color = theme.propSecondary, start = Offset(baseCenter.x, baseCenter.y - 26.dp.toPx()), end = Offset(baseCenter.x, baseCenter.y - 4.dp.toPx()), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
}

private fun DrawScope.drawFlatRocketPad(baseCenter: Offset) {
    val body = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - 30.dp.toPx())
        quadraticTo(baseCenter.x + 8.dp.toPx(), baseCenter.y - 16.dp.toPx(), baseCenter.x + 6.dp.toPx(), baseCenter.y - 4.dp.toPx())
        lineTo(baseCenter.x - 6.dp.toPx(), baseCenter.y - 4.dp.toPx())
        quadraticTo(baseCenter.x - 8.dp.toPx(), baseCenter.y - 16.dp.toPx(), baseCenter.x, baseCenter.y - 30.dp.toPx())
        close()
    }
    drawPath(path = body, color = Color.White)
    drawCircle(color = Color(0xFF22C3D6), radius = 3.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 16.dp.toPx()))
    drawCircle(color = Color(0xFFFF6D00), radius = 4.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 1.dp.toPx()))
}

private fun DrawScope.drawFlatCrystalSpire(theme: IslandWorldTheme, baseCenter: Offset) {
    val spire = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - 30.dp.toPx())
        lineTo(baseCenter.x - 10.dp.toPx(), baseCenter.y)
        lineTo(baseCenter.x + 10.dp.toPx(), baseCenter.y)
        close()
    }
    drawPath(path = spire, color = theme.propSecondary)
    drawCircle(color = theme.propPrimary, radius = 3.5.dp.toPx(), center = Offset(baseCenter.x, baseCenter.y - 34.dp.toPx()))
}

/**
 * Hexagonal Stage Node sitting directly on the winding archipelago road:
 * - Rounded 6-sided Hexagon with crisp thick white border (or Bright Glossy Gold when Completed!)
 * - Dark charcoal rounded speech bubble "Mulai!" above the active stage
 * - Crisp white pill label underneath with optional checkmark when completed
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
                        isLockedVisual -> {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Tahap Berikutnya",
                                tint = iconTint,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        node.iconType == NodeIconType.CHEST -> {
                            Icon(
                                painter = painterResource(R.drawable.ic_handshake),
                                contentDescription = "Review & Checkpoint",
                                tint = iconTint,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        node.iconType == NodeIconType.CAP -> {
                            Icon(
                                painter = painterResource(R.drawable.ic_cap),
                                contentDescription = "Belajar",
                                tint = iconTint,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        node.iconType == NodeIconType.DUMBBELL -> {
                            Icon(
                                painter = painterResource(R.drawable.ic_dumbbell),
                                contentDescription = "Latihan",
                                tint = iconTint,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        node.iconType == NodeIconType.SHUFFLE -> {
                            Icon(
                                painter = painterResource(R.drawable.ic_shuffle),
                                contentDescription = "Review",
                                tint = iconTint,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        else -> {
                            Icon(
                                painter = painterResource(R.drawable.ic_book),
                                contentDescription = "Cerita",
                                tint = iconTint,
                                modifier = Modifier.size(26.dp)
                            )
                        }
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
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selesai",
                        tint = Color(0xFF7C3AED),
                        modifier = Modifier.size(13.dp)
                    )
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
