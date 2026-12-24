package com.example.chineselearning.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.draw.shadow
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
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.ui.theme.AppFontFamily
import com.example.chineselearning.ui.theme.DeepNavy
import com.example.chineselearning.ui.theme.NunitoFontFamily
import com.example.chineselearning.ui.theme.SlateGray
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
    val accentButton: Color,
    val activeHexTint: Color,
    val activeHexIconTint: Color,
    val pillAccentText: Color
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
val ARCHIPELAGO_CHAPTER_TOP_MARGIN: Dp = 36.dp
val ARCHIPELAGO_CHAPTER_BOTTOM_MARGIN: Dp = 36.dp

/**
 * Crisp 6-sided vertical-pointy rounded hexagon shape for stage nodes and chapter emblems.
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
            IslandEra.ERA_1_NATURAL_DAWN -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
                oceanColor = Color(0xFF29ACE6),
                oceanWaveColor = Color(0xFF1D96CF),
                shallowHaloColor = Color(0xFF56C9F5),
                landTop = if (variant == 1) Color(0xFF9ED142) else Color(0xFF99CC3B),
                landPatch = Color(0xFF86BB2E),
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
                accentButton = Color(0xFFC8500A),
                activeHexTint = Color(0xFFF3E8FF),
                activeHexIconTint = Color(0xFF7C3AED),
                pillAccentText = Color(0xFFC8500A)
            )

            IslandEra.ERA_2_ANCIENT_PREHISTORIC -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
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
                accentButton = Color(0xFFB85418),
                activeHexTint = Color(0xFFFFF1E0),
                activeHexIconTint = Color(0xFFD97706),
                pillAccentText = Color(0xFFB85418)
            )

            IslandEra.ERA_3_CLASSICAL_WONDERS -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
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
                accentButton = Color(0xFFB56B14),
                activeHexTint = Color(0xFFFFF6DC),
                activeHexIconTint = Color(0xFFD97706),
                pillAccentText = Color(0xFFB56B14)
            )

            IslandEra.ERA_4_STEAMPUNK_MARITIME -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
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
                accentButton = Color(0xFF1A6E65),
                activeHexTint = Color(0xFFE3F7F4),
                activeHexIconTint = Color(0xFF0F766E),
                pillAccentText = Color(0xFF1A6E65)
            )

            IslandEra.ERA_5_FUTURISTIC_NEON -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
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
                accentButton = Color(0xFF0D7C96),
                activeHexTint = Color(0xFFE0F7FA),
                activeHexIconTint = Color(0xFF0284C7),
                pillAccentText = Color(0xFF0D7C96)
            )

            IslandEra.ERA_6_MYTHIC_COSMOS -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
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
                accentButton = Color(0xFF6D42B8),
                activeHexTint = Color(0xFFF3EBFF),
                activeHexIconTint = Color(0xFF7C3AED),
                pillAccentText = Color(0xFF6D42B8)
            )
        }
    }
}

/**
 * Continuous seamless flat-vector sky-blue ocean canvas behind the entire LazyColumn.
 * Includes subtle horizontal flat-vector wave dashes so there are zero seams between chapters.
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
 * stepping stones, and uncluttered era-specific flat-vector landmarks.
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

            // Exact center coordinates of every stage node in this chapter
            val nodePoints = List(safeNodeCount) { idx ->
                val xFrac = ARCHIPELAGO_X_FRACTIONS.getOrElse(idx) { 0.50f }
                Offset(
                    x = w * xFrac,
                    y = topMarginPx + idx * rowHeightPx + rowHeightPx * 0.5f
                )
            }

            // 1. Subtle local wave dashes in the open water around the islands
            drawChapterWaterDashes(theme, w, h)

            // 2. Group nodes into 3 calm, airy 2.5D archipelago islands + decorative sea rocks
            // Island A: upper cluster (nodes 0..1)
            val upperPts = nodePoints.take(2)
            drawLayeredArchipelagoIsland(
                theme = theme,
                cx = upperPts.map { it.x }.average().toFloat().coerceIn(w * 0.34f, w * 0.60f),
                cy = upperPts.map { it.y }.average().toFloat(),
                rx = w * 0.42f,
                ry = rowHeightPx * 1.08f,
                seed = theme.unitNumber * 1.1f + 0.3f
            )

            // Decorative side mini-islet on the right opposite the upper island (just like the stone arch islet in reference!)
            drawLayeredArchipelagoIsland(
                theme = theme,
                cx = w * 0.89f,
                cy = topMarginPx + rowHeightPx * 1.55f,
                rx = w * 0.19f,
                ry = rowHeightPx * 0.42f,
                seed = theme.unitNumber * 1.7f + 2.1f,
                cliffDepthDp = 20f
            )

            // Island B: compact center stepping islet (node 2) surrounded by bright blue water!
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
                // Tiny sea rock floating in water to the right
                drawSeaRockIslet(
                    theme = theme,
                    cx = w * 0.84f,
                    cy = midPt.y - 6.dp.toPx(),
                    radius = 16.dp.toPx()
                )
            }

            // Island C: lower main archipelago island (nodes 3..end)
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
                // Left sea rock
                drawSeaRockIslet(
                    theme = theme,
                    cx = w * 0.11f,
                    cy = lowerMinY - rowHeightPx * 0.18f,
                    radius = 18.dp.toPx()
                )
            }

            // 3. Continuous winding cream dashed road from top entrance -> all nodes -> bottom exit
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
                    add(Offset(nodePoints.last().x, (nodePoints.last().y + rowHeightPx * 0.42f).coerceAtMost(h - 12.dp.toPx())))
                }
            }

            val roadPath = buildSmoothSplinePath(fullPathPoints)
            // Soft outer tan road border
            drawPath(
                path = roadPath,
                color = theme.roadBorder,
                style = Stroke(
                    width = 34.dp.toPx(),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
            // Warm cream road surface
            drawPath(
                path = roadPath,
                color = theme.roadFill,
                style = Stroke(
                    width = 28.dp.toPx(),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
            // Crisp dashed brown center guide line
            drawPath(
                path = roadPath,
                color = theme.roadDash.copy(alpha = 0.72f),
                style = Stroke(
                    width = 2.6.dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = PathEffect.dashPathEffect(
                        floatArrayOf(9.dp.toPx(), 10.dp.toPx()),
                        0f
                    )
                )
            )

            // 4. Arched Wooden Plank Bridges & Stepping Stones over water crossings
            if (hasPreviousChapter) {
                drawWoodenPlankBridge(
                    theme = theme,
                    from = Offset(w * 0.50f, 0f),
                    to = nodePoints.first()
                )
            }
            if (safeNodeCount >= 3) {
                // Stepping stones between Island A (node 1) and Center Islet (node 2)
                drawSteppingStones(
                    from = nodePoints[1],
                    to = nodePoints[2]
                )
            }
            if (safeNodeCount >= 4) {
                // Wooden plank bridge from Center Islet (node 2) to Island C (node 3)
                drawWoodenPlankBridge(
                    theme = theme,
                    from = nodePoints[2],
                    to = nodePoints[3]
                )
            }

            // 5. Minimalist, calm, uncluttered flat-vector props per Era (placed cleanly away from road/nodes)
            drawEraFlatVectorProps(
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

    // 1. Bright cyan shallow coastal water halo
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx * 0.75f, rx * 1.10f, ry * 1.07f, seed),
        color = theme.shallowHaloColor.copy(alpha = 0.55f)
    )

    // 2. Warm brown 2.5D vertical cliff wall (shadow base + front facet)
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx, rx * 1.00f, ry * 1.00f, seed),
        color = theme.cliffShadow
    )
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx * 0.62f, rx * 1.00f, ry * 1.00f, seed),
        color = theme.cliffFront
    )

    // Subtle vertical cliff strata lines along lower rim
    val strataStroke = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round)
    for (k in -3..3) {
        val sx = cx + k * (rx * 0.22f)
        val sy = cy + ry * 0.84f
        drawLine(
            color = theme.cliffShadow.copy(alpha = 0.55f),
            start = Offset(sx, sy),
            end = Offset(sx, sy + cliffPx * 0.72f),
            strokeWidth = strataStroke.width,
            cap = StrokeCap.Round
        )
    }

    // 3. Sunlit flat-vector grass plateau
    drawPath(
        path = buildOrganicBlobPath(cx, cy, rx, ry, seed),
        color = theme.landTop
    )

    // 4. Organic darker grass contour patch inside plateau for crisp layered look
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
    // Shallow cyan halo
    drawOval(
        color = theme.shallowHaloColor.copy(alpha = 0.6f),
        topLeft = Offset(cx - radius * 1.45f, cy - radius * 0.55f),
        size = Size(radius * 2.9f, radius * 1.55f)
    )
    // Brown rock body
    val rockPath = Path().apply {
        moveTo(cx - radius, cy + radius * 0.45f)
        lineTo(cx - radius * 0.65f, cy - radius * 0.55f)
        lineTo(cx + radius * 0.35f, cy - radius * 0.72f)
        lineTo(cx + radius, cy + radius * 0.45f)
        close()
    }
    drawPath(path = rockPath, color = theme.cliffFront)
    // Grass cap on top of rock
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
            cubicTo(
                p0.x, midY,
                p1.x, midY,
                p1.x, p1.y
            )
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

    // Bridge side shadow in water
    drawLine(
        color = Color(0x380A3654),
        start = Offset(start.x, start.y + 6.dp.toPx()),
        end = Offset(end.x, end.y + 6.dp.toPx()),
        strokeWidth = halfWidth * 2.15f,
        cap = StrokeCap.Butt
    )

    // Side rails
    drawLine(
        color = theme.bridgeRail,
        start = start,
        end = end,
        strokeWidth = halfWidth * 2.1f,
        cap = StrokeCap.Butt
    )
    // Main wooden deck
    drawLine(
        color = theme.bridgeWood,
        start = start,
        end = end,
        strokeWidth = halfWidth * 1.72f,
        cap = StrokeCap.Butt
    )

    // Individual horizontal wooden plank lines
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

private fun DrawScope.drawSteppingStones(
    from: Offset,
    to: Offset
) {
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
 * Uncluttered, charming flat-vector props placed cleanly on island margins
 * (zero overlap with stage nodes or winding road).
 */
private fun DrawScope.drawEraFlatVectorProps(
    theme: IslandWorldTheme,
    w: Float,
    topMarginPx: Float,
    rowHeightPx: Float,
    nodeCount: Int
) {
    when (theme.era) {
        IslandEra.ERA_1_NATURAL_DAWN, IslandEra.ERA_2_ANCIENT_PREHISTORIC -> {
            // Rocky grey waterfall cliff on upper-left of Island A (exact reference vibe!)
            drawFlatWaterfallCliff(
                cx = w * 0.20f,
                cy = topMarginPx + rowHeightPx * 0.55f,
                scale = 1.0f
            )
            // Cute rounded orange huts clustered on left grass
            drawFlatHut(theme.propPrimary, Offset(w * 0.15f, topMarginPx + rowHeightPx * 1.15f), 1.0f)
            drawFlatHut(theme.propPrimary, Offset(w * 0.22f, topMarginPx + rowHeightPx * 1.38f), 0.85f)
            // Pine trees & round trees
            drawFlatPineTree(theme, Offset(w * 0.82f, topMarginPx + rowHeightPx * 0.45f), 1.0f)
            drawFlatPineTree(theme, Offset(w * 0.16f, topMarginPx + rowHeightPx * 1.72f), 1.05f)
            // Stone arch ruin on right mini-islet
            drawFlatStoneArch(Offset(w * 0.87f, topMarginPx + rowHeightPx * 1.48f))

            if (nodeCount >= 3) {
                drawFlatHut(theme.propPrimary, Offset(w * 0.37f, topMarginPx + rowHeightPx * 2.42f), 0.78f)
            }
            if (nodeCount >= 4) {
                drawFlatPineTree(theme, Offset(w * 0.22f, topMarginPx + rowHeightPx * 3.55f), 1.05f)
                drawFlatPineTree(theme, Offset(w * 0.84f, topMarginPx + rowHeightPx * 4.35f), 0.95f)
                drawFlatHut(theme.propPrimary, Offset(w * 0.82f, topMarginPx + rowHeightPx * 3.72f), 0.92f)
                drawFlatRoundTree(theme, Offset(w * 0.16f, topMarginPx + rowHeightPx * 5.20f), 1.0f)
                drawFlatHut(theme.propPrimary, Offset(w * 0.80f, topMarginPx + rowHeightPx * 5.80f), 0.88f)
            }
        }

        IslandEra.ERA_3_CLASSICAL_WONDERS -> {
            // Twin flat-vector golden pyramids + turquoise oasis
            drawFlatPyramid(Offset(w * 0.19f, topMarginPx + rowHeightPx * 0.85f), 32.dp.toPx())
            drawFlatPyramid(Offset(w * 0.30f, topMarginPx + rowHeightPx * 0.96f), 22.dp.toPx())
            drawFlatOasisPool(Offset(w * 0.83f, topMarginPx + rowHeightPx * 1.48f))
            drawFlatPineTree(theme, Offset(w * 0.16f, topMarginPx + rowHeightPx * 1.58f), 0.95f)
            if (nodeCount >= 4) {
                drawFlatPyramid(Offset(w * 0.82f, topMarginPx + rowHeightPx * 3.75f), 28.dp.toPx())
                drawFlatRoundTree(theme, Offset(w * 0.18f, topMarginPx + rowHeightPx * 4.45f), 1.0f)
                drawFlatStoneArch(Offset(w * 0.82f, topMarginPx + rowHeightPx * 5.55f))
            }
        }

        IslandEra.ERA_4_STEAMPUNK_MARITIME -> {
            // Flat-vector Steampunk workshops, brass gears, & cute Zeppelin silhouette
            drawFlatSteampunkWorkshop(theme, Offset(w * 0.18f, topMarginPx + rowHeightPx * 0.88f))
            drawFlatBrassGear(Offset(w * 0.84f, topMarginPx + rowHeightPx * 1.50f), 16.dp.toPx())
            drawFlatPineTree(theme, Offset(w * 0.82f, topMarginPx + rowHeightPx * 0.45f), 0.95f)
            if (nodeCount >= 4) {
                drawFlatSteampunkWorkshop(theme, Offset(w * 0.80f, topMarginPx + rowHeightPx * 3.75f))
                drawFlatBrassGear(Offset(w * 0.18f, topMarginPx + rowHeightPx * 4.55f), 18.dp.toPx())
                drawFlatRoundTree(theme, Offset(w * 0.18f, topMarginPx + rowHeightPx * 5.65f), 0.95f)
            }
        }

        IslandEra.ERA_5_FUTURISTIC_NEON -> {
            // Sleek eco-futuristic white-cyan glass domes & neon pylons
            drawFlatFutureDome(theme, Offset(w * 0.19f, topMarginPx + rowHeightPx * 0.88f), 24.dp.toPx())
            drawFlatFutureDome(theme, Offset(w * 0.84f, topMarginPx + rowHeightPx * 1.50f), 18.dp.toPx())
            drawFlatRoundTree(theme, Offset(w * 0.82f, topMarginPx + rowHeightPx * 0.45f), 0.95f)
            if (nodeCount >= 4) {
                drawFlatFutureDome(theme, Offset(w * 0.80f, topMarginPx + rowHeightPx * 3.80f), 22.dp.toPx())
                drawFlatRoundTree(theme, Offset(w * 0.18f, topMarginPx + rowHeightPx * 4.60f), 1.0f)
            }
        }

        IslandEra.ERA_6_MYTHIC_COSMOS -> {
            // Jade pagodas & glowing crystal spires
            drawFlatCrystalSpire(theme, Offset(w * 0.19f, topMarginPx + rowHeightPx * 0.88f))
            drawFlatCrystalSpire(theme, Offset(w * 0.85f, topMarginPx + rowHeightPx * 1.48f))
            drawFlatRoundTree(theme, Offset(w * 0.82f, topMarginPx + rowHeightPx * 0.45f), 0.95f)
            if (nodeCount >= 4) {
                drawFlatCrystalSpire(theme, Offset(w * 0.82f, topMarginPx + rowHeightPx * 3.82f))
                drawFlatRoundTree(theme, Offset(w * 0.18f, topMarginPx + rowHeightPx * 4.65f), 1.0f)
            }
        }
    }
}

private fun DrawScope.drawFlatHut(hutColor: Color, baseCenter: Offset, scale: Float) {
    val w = 24.dp.toPx() * scale
    val h = 22.dp.toPx() * scale
    // Ground contact shadow
    drawOval(
        color = Color(0x30264212),
        topLeft = Offset(baseCenter.x - w * 0.62f, baseCenter.y - h * 0.12f),
        size = Size(w * 1.24f, h * 0.34f)
    )
    // Dome hut body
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
    // Dark doorway arch
    drawRoundRect(
        color = Color(0xFF4D240B),
        topLeft = Offset(baseCenter.x - w * 0.15f, baseCenter.y - h * 0.42f),
        size = Size(w * 0.30f, h * 0.42f),
        cornerRadius = CornerRadius(w * 0.15f, w * 0.15f)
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
    // Trunk
    drawRect(
        color = Color(0xFF6E431D),
        topLeft = Offset(baseCenter.x - 2.5.dp.toPx() * scale, baseCenter.y - 7.dp.toPx() * scale),
        size = Size(5.dp.toPx() * scale, 7.dp.toPx() * scale)
    )
    // Bottom foliage triangle
    val lower = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - h * 0.72f)
        lineTo(baseCenter.x - w * 0.52f, baseCenter.y - 5.dp.toPx() * scale)
        lineTo(baseCenter.x + w * 0.52f, baseCenter.y - 5.dp.toPx() * scale)
        close()
    }
    drawPath(path = lower, color = theme.treeDark)
    // Top sunlit foliage triangle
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

private fun DrawScope.drawFlatWaterfallCliff(cx: Float, cy: Float, scale: Float) {
    val s = scale
    // Splash pool
    drawOval(
        color = Color(0xFF56C9F5),
        topLeft = Offset(cx - 24.dp.toPx() * s, cy + 4.dp.toPx() * s),
        size = Size(48.dp.toPx() * s, 16.dp.toPx() * s)
    )
    // Left rocky peak
    val peak1 = Path().apply {
        moveTo(cx - 26.dp.toPx() * s, cy + 12.dp.toPx() * s)
        lineTo(cx - 16.dp.toPx() * s, cy - 22.dp.toPx() * s)
        lineTo(cx - 2.dp.toPx() * s, cy + 12.dp.toPx() * s)
        close()
    }
    drawPath(path = peak1, color = Color(0xFF7D8A99))
    // Right rocky peak
    val peak2 = Path().apply {
        moveTo(cx - 4.dp.toPx() * s, cy + 12.dp.toPx() * s)
        lineTo(cx + 12.dp.toPx() * s, cy - 26.dp.toPx() * s)
        lineTo(cx + 26.dp.toPx() * s, cy + 12.dp.toPx() * s)
        close()
    }
    drawPath(path = peak2, color = Color(0xFF667382))
    // Bright blue waterfall stream
    drawRoundRect(
        color = Color(0xFF67D8FF),
        topLeft = Offset(cx - 4.dp.toPx() * s, cy - 12.dp.toPx() * s),
        size = Size(8.dp.toPx() * s, 24.dp.toPx() * s),
        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
    )
    // White foam mist at bottom of waterfall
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
    drawOval(
        color = Color(0xFF52D1F2),
        topLeft = Offset(center.x - 20.dp.toPx(), center.y - 9.dp.toPx()),
        size = Size(40.dp.toPx(), 18.dp.toPx())
    )
    drawOval(
        color = Color(0x80FFFFFF),
        topLeft = Offset(center.x - 10.dp.toPx(), center.y - 4.dp.toPx()),
        size = Size(14.dp.toPx(), 5.dp.toPx())
    )
}

private fun DrawScope.drawFlatSteampunkWorkshop(theme: IslandWorldTheme, baseCenter: Offset) {
    val w = 28.dp.toPx()
    val h = 18.dp.toPx()
    drawRoundRect(
        color = Color(0xFFF2E2C9),
        topLeft = Offset(baseCenter.x - w / 2f, baseCenter.y - h),
        size = Size(w, h),
        cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
    )
    val roof = Path().apply {
        moveTo(baseCenter.x - w * 0.6f, baseCenter.y - h)
        lineTo(baseCenter.x, baseCenter.y - h * 1.75f)
        lineTo(baseCenter.x + w * 0.6f, baseCenter.y - h)
        close()
    }
    drawPath(path = roof, color = theme.propPrimary)
    // Cute white vector steam puffs
    drawCircle(color = Color.White.copy(alpha = 0.85f), radius = 4.dp.toPx(), center = Offset(baseCenter.x + w * 0.25f, baseCenter.y - h * 1.95f))
    drawCircle(color = Color.White.copy(alpha = 0.68f), radius = 5.5.dp.toPx(), center = Offset(baseCenter.x + w * 0.38f, baseCenter.y - h * 2.35f))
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
        // Dark charcoal rounded speech bubble "Mulai!" right above active hexagon (matching reference "Go!")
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

        // Hexagonal Stage Badge + subtle drop shadow
        Box(
            modifier = Modifier
                .size(width = 68.dp, height = 74.dp)
                .bouncyClick(scaleDown = 0.92f, onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            // Soft ground shadow beneath hexagon
            Box(
                modifier = Modifier
                    .offset(y = 4.dp)
                    .size(width = 66.dp, height = 72.dp)
                    .clip(RoundedHexagonShape)
                    .background(Color(0x36123347))
            )

            // Outer thick crisp border (White or Glossy Gold)
            Box(
                modifier = Modifier
                    .size(width = 66.dp, height = 72.dp)
                    .clip(RoundedHexagonShape)
                    .background(outerBorderBrush),
                contentAlignment = Alignment.Center
            ) {
                // Inner hexagon face
                Box(
                    modifier = Modifier
                        .size(width = 56.dp, height = 62.dp)
                        .clip(RoundedHexagonShape)
                        .background(innerFillColor),
                    contentAlignment = Alignment.Center
                ) {
                    // Subtle glossy sheen on Completed Gold or Chest hexagons
                    if (isCompletedGold || isChest) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .fillMaxWidth()
                                .height(22.dp)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.White.copy(alpha = 0.72f),
                                            Color.Transparent
                                        )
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

        // Crisp white pill label tucked right below the hexagon (matching "Intro", "Alphabet", "Greetings")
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

/**
 * Floating white bottom chapter overview card anchored cleanly above the untouched HaloHanziNavBar.
 * Mirrors the reference's crisp white card with hexagonal emblem, chapter title + HSK tag,
 * accent "Buka" button, and subtle rolling-hills & huts decorative strip along its bottom edge.
 */
@Composable
fun BottomActiveChapterCard(
    unit: UnitCourse,
    theme: IslandWorldTheme,
    selectedHskLevel: Int,
    onOpenClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 14.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = Color(0x28102A3A)
            ),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFEAF1F6))
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Subtle rolling-hills & miniature huts decorative strip along the bottom edge
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(26.dp)
                    .align(Alignment.BottomCenter)
            ) {
                val w = size.width
                val h = size.height
                // Soft warm sand dunes in background
                val dune = Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, h * 0.55f)
                    quadraticTo(w * 0.20f, h * 0.12f, w * 0.42f, h * 0.62f)
                    quadraticTo(w * 0.72f, h * 0.04f, w, h * 0.48f)
                    lineTo(w, h)
                    close()
                }
                drawPath(path = dune, color = theme.roadFill.copy(alpha = 0.65f))
                // Green meadow strip at bottom
                drawRect(
                    color = theme.landTop.copy(alpha = 0.85f),
                    topLeft = Offset(0f, h * 0.68f),
                    size = Size(w, h * 0.32f)
                )
                // Tiny huts sitting on the meadow strip
                drawFlatHut(theme.propPrimary, Offset(w * 0.14f, h * 0.82f), 0.52f)
                drawFlatHut(theme.propPrimary, Offset(w * 0.25f, h * 0.86f), 0.46f)
                drawFlatHut(theme.propPrimary, Offset(w * 0.34f, h * 0.88f), 0.56f)
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Subtle grabber bar at top center
                Box(
                    modifier = Modifier
                        .size(width = 30.dp, height = 3.5.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFDDE5EC))
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left: Golden-bordered Hexagonal Level Emblem
                    Box(
                        modifier = Modifier
                            .size(width = 50.dp, height = 54.dp)
                            .clip(RoundedHexagonShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(Color(0xFFE6A145), Color(0xFFC47A24))
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(width = 43.dp, height = 47.dp)
                                .clip(RoundedHexagonShape)
                                .background(Color(0xFFFFF6E3)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_book),
                                    contentDescription = null,
                                    tint = Color(0xFFB86B1A),
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "B${unit.unitNumber}",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 9.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF9C5410)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    // Middle: Chapter title + colored HSK level tag + Island subtitle
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Bab ${unit.unitNumber}",
                                fontFamily = NunitoFontFamily,
                                fontSize = 15.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = DeepNavy
                            )
                            Text(
                                text = "HSK $selectedHskLevel",
                                fontFamily = NunitoFontFamily,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = theme.pillAccentText
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${unit.bannerTitle} · ${theme.islandName}",
                            fontFamily = AppFontFamily,
                            fontSize = 12.sp,
                            color = SlateGray,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            lineHeight = 16.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    // Right: Bold rounded terracotta/era-accent "Buka" pill button
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = theme.accentButton,
                        shadowElevation = 2.dp,
                        modifier = Modifier.bouncyClick(scaleDown = 0.94f, onClick = onOpenClick)
                    ) {
                        Text(
                            text = "Buka",
                            fontFamily = NunitoFontFamily,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 9.dp)
                        )
                    }
                }
            }
        }
    }
}
