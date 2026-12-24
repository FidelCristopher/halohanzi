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
 * Rich 2.5D archipelago palette & metadata for each chapter island.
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
 * Registry mapping every chapter (Bab 1..275) to its unique Island World identity & biome palette.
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
                    landHighlight = Color(0xFFBBE665),
                    landTop = when {
                        isCoastalSand -> Color(0xFFA7D449)
                        variant == 1 -> Color(0xFF9ED142)
                        else -> Color(0xFF99CC3B)
                    },
                    landPatch = if (isCoastalSand) Color(0xFFEBD08D) else Color(0xFF86BB2E),
                    landDark = Color(0xFF6FA320),
                    cliffLight = Color(0xFFC48646),
                    cliffFront = Color(0xFFA86E32),
                    cliffShadow = Color(0xFF7D4D1E),
                    roadFill = Color(0xFFF7E3C6),
                    roadBorder = Color(0xFFDFC39D),
                    roadDash = Color(0xFFB58A5E),
                    bridgeWood = Color(0xFFB87643),
                    bridgeRail = Color(0xFF8C5226),
                    propPrimary = Color(0xFFC86424),
                    propSecondary = Color(0xFF7D8A99),
                    treeLight = Color(0xFF73A836),
                    treeDark = Color(0xFF4F7A22),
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
                landHighlight = Color(0xFFC2DC6A),
                landTop = if (variant == 1) Color(0xFFA9C94A) else Color(0xFF9DC244),
                landPatch = Color(0xFF88AB34),
                landDark = Color(0xFF6E8F24),
                cliffLight = Color(0xFFCE8450),
                cliffFront = Color(0xFFB36B3B),
                cliffShadow = Color(0xFF824822),
                roadFill = Color(0xFFF6E2BE),
                roadBorder = Color(0xFFDDC091),
                roadDash = Color(0xFFAE7F4E),
                bridgeWood = Color(0xFFAD6C3A),
                bridgeRail = Color(0xFF7D4921),
                propPrimary = Color(0xFFD4742E),
                propSecondary = Color(0xFF8E939C),
                treeLight = Color(0xFF72A336),
                treeDark = Color(0xFF4D7520),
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
                landHighlight = Color(0xFFF7DC99),
                landTop = if (variant == 1) Color(0xFFEAC878) else Color(0xFFE6C16E),
                landPatch = Color(0xFFD9B058),
                landDark = Color(0xFFC2953E),
                cliffLight = Color(0xFFCF914F),
                cliffFront = Color(0xFFB5783A),
                cliffShadow = Color(0xFF875321),
                roadFill = Color(0xFFFFF2D6),
                roadBorder = Color(0xFFE3C898),
                roadDash = Color(0xFFB88C50),
                bridgeWood = Color(0xFFC28240),
                bridgeRail = Color(0xFF915C26),
                propPrimary = Color(0xFFD9A243),
                propSecondary = Color(0xFFC84B31),
                treeLight = Color(0xFF6FA84B),
                treeDark = Color(0xFF4A7F2E),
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
                landHighlight = Color(0xFFAAD96A),
                landTop = if (variant == 1) Color(0xFF8CC44B) else Color(0xFF84BE44),
                landPatch = Color(0xFF72A836),
                landDark = Color(0xFF5B8C28),
                cliffLight = Color(0xFFD18A52),
                cliffFront = Color(0xFFBA733E),
                cliffShadow = Color(0xFF874D24),
                roadFill = Color(0xFFF3E2C5),
                roadBorder = Color(0xFFD4BC96),
                roadDash = Color(0xFF9B764F),
                bridgeWood = Color(0xFF9C6639),
                bridgeRail = Color(0xFF6E4422),
                propPrimary = Color(0xFFC85A32),
                propSecondary = Color(0xFFE0A938),
                treeLight = Color(0xFF619C42),
                treeDark = Color(0xFF3E6E28),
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
                landHighlight = Color(0xFF8EE0B8),
                landTop = Color(0xFF66C79A),
                landPatch = Color(0xFF52B286),
                landDark = Color(0xFF3B946B),
                cliffLight = Color(0xFF7894B2),
                cliffFront = Color(0xFF5C7794),
                cliffShadow = Color(0xFF3C526B),
                roadFill = Color(0xFFEAF7FA),
                roadBorder = Color(0xFFBDE0EB),
                roadDash = Color(0xFF63A8C4),
                bridgeWood = Color(0xFF6287A8),
                bridgeRail = Color(0xFF436382),
                propPrimary = Color(0xFFE2F1F8),
                propSecondary = Color(0xFF22C3D6),
                treeLight = Color(0xFF52BF98),
                treeDark = Color(0xFF338C6D),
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
                landHighlight = Color(0xFF9EE3C4),
                landTop = Color(0xFF78CCA6),
                landPatch = Color(0xFF62B590),
                landDark = Color(0xFF4A9674),
                cliffLight = Color(0xFF9E89C9),
                cliffFront = Color(0xFF846EB0),
                cliffShadow = Color(0xFF5D4885),
                roadFill = Color(0xFFF9F1FF),
                roadBorder = Color(0xFFDBC8F2),
                roadDash = Color(0xFF9F82C7),
                bridgeWood = Color(0xFFA388CC),
                bridgeRail = Color(0xFF7A5FA3),
                propPrimary = Color(0xFFFFD166),
                propSecondary = Color(0xFF9B72E0),
                treeLight = Color(0xFF5FC4A0),
                treeDark = Color(0xFF3E9475),
                activeHexTint = Color(0xFFF3EBFF),
                activeHexIconTint = Color(0xFF7C3AED)
            )
        }
    }
}

/**
 * Continuous seamless bright azure ocean canvas with gentle animated wave dashes behind the LazyColumn.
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
 * Features dimensional beveled cliffs with grass overhang, coastal foam rings, micro-terrain hills,
 * grass tufts, bushes, pebbles, roadside signposts, sea birds, drifting clouds, and animated landmarks!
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

    // Lightweight 60fps animation phase for windmill blades, Steampunk gears, clouds, and bobbing boats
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

            // 1. Subtle local wave dashes & foam sparkles in the open ocean
            drawChapterWaterDetails(theme, w, h, phase)

            // 2. Dimensional 2.5D archipelago islands with beveled cliffs, foam rings, & grass overhang
            val upperPts = nodePoints.take(2)
            drawLayeredArchipelagoIsland(
                theme = theme,
                cx = upperPts.map { it.x }.average().toFloat().coerceIn(w * 0.34f, w * 0.60f),
                cy = upperPts.map { it.y }.average().toFloat(),
                rx = w * 0.43f,
                ry = rowHeightPx * 1.10f,
                seed = theme.unitNumber * 1.1f + 0.3f,
                cliffDepthDp = 25f
            )

            // Decorative side mini-islet on the right opposite the upper island
            drawLayeredArchipelagoIsland(
                theme = theme,
                cx = w * 0.89f,
                cy = topMarginPx + rowHeightPx * 1.55f,
                rx = w * 0.20f,
                ry = rowHeightPx * 0.44f,
                seed = theme.unitNumber * 1.7f + 2.1f,
                cliffDepthDp = 21f
            )

            // Center stepping islet (node 2)
            if (safeNodeCount >= 3) {
                val midPt = nodePoints[2]
                drawLayeredArchipelagoIsland(
                    theme = theme,
                    cx = midPt.x - w * 0.03f,
                    cy = midPt.y + 4.dp.toPx(),
                    rx = w * 0.23f,
                    ry = rowHeightPx * 0.58f,
                    seed = theme.unitNumber * 2.3f + 0.9f,
                    cliffDepthDp = 20f
                )
                drawSeaRockIslet(
                    theme = theme,
                    cx = w * 0.85f,
                    cy = midPt.y - 6.dp.toPx(),
                    radius = 17.dp.toPx()
                )
            }

            // Lower main archipelago island (nodes 3..end)
            if (safeNodeCount >= 4) {
                val lowerPts = nodePoints.drop(3)
                val lowerMinY = lowerPts.first().y
                val lowerMaxY = lowerPts.last().y
                val lowerCenterY = (lowerMinY + lowerMaxY) / 2f
                val lowerHalfH = ((lowerMaxY - lowerMinY) / 2f + rowHeightPx * 0.64f)
                drawLayeredArchipelagoIsland(
                    theme = theme,
                    cx = w * 0.50f,
                    cy = lowerCenterY,
                    rx = w * 0.46f,
                    ry = lowerHalfH,
                    seed = theme.unitNumber * 3.1f + 1.4f,
                    cliffDepthDp = 26f
                )
                drawSeaRockIslet(
                    theme = theme,
                    cx = w * 0.10f,
                    cy = lowerMinY - rowHeightPx * 0.16f,
                    radius = 19.dp.toPx()
                )
            }

            // 3. Rich surface micro-details (grass tufts, layered bushes, pebbles, roadside signposts)
            drawIslandMicroTerrainDetails(theme, w, topMarginPx, rowHeightPx, safeNodeCount)

            // 4. Continuous winding cream road with soft drop shadow & crisp dashed center line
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
            // Soft ambient road curb shadow
            drawPath(
                path = roadPath,
                color = Color(0x223B260E),
                style = Stroke(width = 38.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            // Outer warm tan road border
            drawPath(
                path = roadPath,
                color = theme.roadBorder,
                style = Stroke(width = 34.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            // Sunlit cream road surface
            drawPath(
                path = roadPath,
                color = theme.roadFill,
                style = Stroke(width = 28.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            // Crisp dashed brown center guide line
            drawPath(
                path = roadPath,
                color = theme.roadDash.copy(alpha = 0.72f),
                style = Stroke(
                    width = 2.6.dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(9.dp.toPx(), 10.dp.toPx()), 0f)
                )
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

            // 6. Rich, Multi-Layered 2.5D Chapter-Themed Landmarks (with subtle live motion!)
            drawChapterThemedLandmarks(
                theme = theme,
                w = w,
                topMarginPx = topMarginPx,
                rowHeightPx = rowHeightPx,
                nodeCount = safeNodeCount,
                animPhase = phase
            )

            // 7. Ambient sky life: tiny soaring seagulls & soft translucent drifting cloud wisps at edges
            drawAmbientSkyAndSeaLife(w, h, theme.unitNumber, phase)
        }

        // Foreground native Compose Hexagon stage nodes
        content()
    }
}

private fun DrawScope.drawChapterWaterDetails(
    theme: IslandWorldTheme,
    w: Float,
    h: Float,
    phase: Float
) {
    val strokeW = 2.2.dp.toPx()
    val seed = theme.unitNumber
    val sway = sin(phase * 2f * PI.toFloat()) * 4.dp.toPx()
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
        val dx = if (idx % 2 == 0) sway else -sway
        drawLine(
            color = theme.oceanWaveColor.copy(alpha = 0.55f),
            start = Offset(p.x + dx, p.y),
            end = Offset(p.x + dx + len, p.y),
            strokeWidth = strokeW,
            cap = StrokeCap.Round
        )
        // Tiny white ocean glint sparkle nearby
        drawLine(
            color = Color.White.copy(alpha = 0.45f),
            start = Offset(p.x + dx + 4.dp.toPx(), p.y - 4.dp.toPx()),
            end = Offset(p.x + dx + 12.dp.toPx(), p.y - 4.dp.toPx()),
            strokeWidth = 1.6.dp.toPx(),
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
    val steps = 28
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

/**
 * Dimensional 2.5D island renderer with:
 * - Outer turquoise lagoon + crisp white coastal foam ring
 * - Deep cast water shadow beneath cliff
 * - 3-tone beveled vertical rock cliff with shadow striations & cliff rocks
 * - Sunlit top rim highlight + layered elevation hills on grass plateau
 */
private fun DrawScope.drawLayeredArchipelagoIsland(
    theme: IslandWorldTheme,
    cx: Float,
    cy: Float,
    rx: Float,
    ry: Float,
    seed: Float,
    cliffDepthDp: Float = 24f
) {
    val cliffPx = cliffDepthDp.dp.toPx()

    // 1. Deep turquoise lagoon ring + crisp white surf foam outline
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx * 0.86f, rx * 1.12f, ry * 1.09f, seed),
        color = theme.shallowHaloColor.copy(alpha = 0.56f)
    )
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx * 0.82f, rx * 1.055f, ry * 1.045f, seed),
        color = Color.White.copy(alpha = 0.42f),
        style = Stroke(width = 2.4.dp.toPx())
    )

    // 2. Soft water drop-shadow under the cliff base
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx * 1.12f, rx * 1.01f, ry * 1.01f, seed),
        color = Color(0x300A324D)
    )

    // 3. Multi-layered 2.5D beveled cliff face (dark base -> mid front -> sunlit upper rock rim)
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx, rx, ry, seed),
        color = theme.cliffShadow
    )
    drawPath(
        path = buildOrganicBlobPath(cx, cy + cliffPx * 0.68f, rx, ry, seed),
        color = theme.cliffFront
    )
    drawPath(
        path = buildOrganicBlobPath(cx - rx * 0.03f, cy + cliffPx * 0.34f, rx * 0.99f, ry * 0.99f, seed),
        color = theme.cliffLight.copy(alpha = 0.72f)
    )

    // Vertical cliff rock facets & crevices along southern rim
    for (k in -4..4) {
        val sx = cx + k * (rx * 0.19f)
        val sy = cy + ry * 0.80f
        val isLight = k % 2 == 0
        drawLine(
            color = if (isLight) theme.cliffLight.copy(alpha = 0.48f) else theme.cliffShadow.copy(alpha = 0.62f),
            start = Offset(sx, sy),
            end = Offset(sx + (if (isLight) 1.dp.toPx() else -1.dp.toPx()), sy + cliffPx * 0.78f),
            strokeWidth = (if (isLight) 3.dp.toPx() else 2.dp.toPx()),
            cap = StrokeCap.Round
        )
    }

    // 4. Grass overhang shadowlip right under the plateau edge (makes top terrain pop in 2.5D!)
    drawPath(
        path = buildOrganicBlobPath(cx, cy + 4.dp.toPx(), rx * 1.005f, ry * 1.005f, seed),
        color = theme.landDark.copy(alpha = 0.85f)
    )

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

    // 6. Sculpted terraced elevation mounds inside the island for depth (no flat slab look!)
    drawPath(
        path = buildOrganicBlobPath(cx - rx * 0.16f, cy - ry * 0.14f, rx * 0.62f, ry * 0.56f, seed + 1.2f),
        color = theme.landPatch.copy(alpha = 0.42f)
    )
    drawPath(
        path = buildOrganicBlobPath(cx - rx * 0.18f, cy - ry * 0.18f, rx * 0.44f, ry * 0.38f, seed + 1.9f),
        color = theme.landHighlight.copy(alpha = 0.34f)
    )
    drawPath(
        path = buildOrganicBlobPath(cx + rx * 0.20f, cy + ry * 0.18f, rx * 0.38f, ry * 0.32f, seed + 2.7f),
        color = theme.landDark.copy(alpha = 0.22f)
    )
}

/**
 * Adds organic life across the island surface: layered bushes, grass tufts, stepping pebbles,
 * and wooden trail signposts (strictly positioned away from road & stage nodes).
 */
private fun DrawScope.drawIslandMicroTerrainDetails(
    theme: IslandWorldTheme,
    w: Float,
    topMarginPx: Float,
    rowHeightPx: Float,
    nodeCount: Int
) {
    // Layered bushes & grass tufts on upper island
    drawDetailedBush(theme, Offset(w * 0.28f, topMarginPx + rowHeightPx * 0.36f), 1.0f)
    drawGrassTuft(theme.treeDark, Offset(w * 0.74f, topMarginPx + rowHeightPx * 0.28f))
    drawGrassTuft(theme.treeDark, Offset(w * 0.24f, topMarginPx + rowHeightPx * 1.48f))
    drawPebbleCluster(Offset(w * 0.72f, topMarginPx + rowHeightPx * 1.02f))
    drawRoadSignpost(Offset(w * 0.42f, topMarginPx + rowHeightPx * 0.74f))

    if (nodeCount >= 3) {
        drawDetailedBush(theme, Offset(w * 0.36f, topMarginPx + rowHeightPx * 2.55f), 0.78f)
        drawGrassTuft(theme.treeDark, Offset(w * 0.64f, topMarginPx + rowHeightPx * 2.72f))
    }
    if (nodeCount >= 4) {
        drawDetailedBush(theme, Offset(w * 0.26f, topMarginPx + rowHeightPx * 3.32f), 0.95f)
        drawRoadSignpost(Offset(w * 0.76f, topMarginPx + rowHeightPx * 3.22f))
        drawPebbleCluster(Offset(w * 0.28f, topMarginPx + rowHeightPx * 4.55f))
        drawDetailedBush(theme, Offset(w * 0.78f, topMarginPx + rowHeightPx * 4.92f), 0.92f)
        drawGrassTuft(theme.treeDark, Offset(w * 0.26f, topMarginPx + rowHeightPx * 5.82f))
        drawDetailedBush(theme, Offset(w * 0.74f, topMarginPx + rowHeightPx * 6.12f), 0.85f)
    }
}

private fun DrawScope.drawDetailedBush(theme: IslandWorldTheme, center: Offset, scale: Float) {
    val r = 7.dp.toPx() * scale
    // Contact shadow
    drawOval(
        color = Color(0x2E1D380C),
        topLeft = Offset(center.x - r * 1.55f, center.y + r * 0.10f),
        size = Size(r * 3.1f, r * 0.9f)
    )
    // Back dark foliage puffs
    drawCircle(color = theme.treeDark, radius = r * 0.95f, center = Offset(center.x - r * 0.72f, center.y))
    drawCircle(color = theme.treeDark, radius = r * 0.90f, center = Offset(center.x + r * 0.74f, center.y + r * 0.06f))
    drawCircle(color = theme.treeDark, radius = r * 1.10f, center = Offset(center.x, center.y - r * 0.25f))
    // Sunlit top highlights
    drawCircle(color = theme.treeLight, radius = r * 0.78f, center = Offset(center.x - r * 0.14f, center.y - r * 0.42f))
    drawCircle(color = theme.landHighlight.copy(alpha = 0.65f), radius = r * 0.36f, center = Offset(center.x - r * 0.32f, center.y - r * 0.65f))
}

private fun DrawScope.drawGrassTuft(color: Color, base: Offset) {
    val s = 5.dp.toPx()
    val stroke = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color = color.copy(alpha = 0.65f), start = base, end = Offset(base.x - s * 0.7f, base.y - s), strokeWidth = stroke.width, cap = StrokeCap.Round)
    drawLine(color = color.copy(alpha = 0.75f), start = base, end = Offset(base.x, base.y - s * 1.25f), strokeWidth = stroke.width, cap = StrokeCap.Round)
    drawLine(color = color.copy(alpha = 0.65f), start = base, end = Offset(base.x + s * 0.7f, base.y - s), strokeWidth = stroke.width, cap = StrokeCap.Round)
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
    // Soft translucent stylized clouds drifting gently along outer margins
    val drift = sin(phase * 2f * PI.toFloat()) * 10.dp.toPx()
    drawMiniCloud(Offset(w * 0.08f + drift, h * 0.22f), 0.9f)
    drawMiniCloud(Offset(w * 0.90f - drift, h * 0.64f), 0.85f)

    // Tiny soaring seagulls ("v" silhouettes) over the ocean
    val flap = sin(phase * 4f * PI.toFloat()) * 1.8.dp.toPx()
    val birds = listOf(
        Offset(w * 0.86f, h * 0.11f),
        Offset(w * 0.91f, h * 0.13f),
        Offset(w * 0.09f, h * 0.56f + (unitNumber % 3) * 14.dp.toPx())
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

private fun DrawScope.drawSeaRockIslet(
    theme: IslandWorldTheme,
    cx: Float,
    cy: Float,
    radius: Float
) {
    drawOval(
        color = theme.shallowHaloColor.copy(alpha = 0.62f),
        topLeft = Offset(cx - radius * 1.48f, cy - radius * 0.52f),
        size = Size(radius * 2.96f, radius * 1.60f)
    )
    drawOval(
        color = Color.White.copy(alpha = 0.45f),
        topLeft = Offset(cx - radius * 1.24f, cy - radius * 0.36f),
        size = Size(radius * 2.48f, radius * 1.28f),
        style = Stroke(width = 1.8.dp.toPx())
    )
    // Two-tone faceted sea rock (sunlit left + shaded right)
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
    drawOval(
        color = theme.landHighlight,
        topLeft = Offset(cx - radius * 0.54f, cy - radius * 0.76f),
        size = Size(radius * 1.04f, radius * 0.44f)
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

    val halfBridgeLen = (len * 0.28f).coerceIn(19.dp.toPx(), 34.dp.toPx())
    val halfWidth = 15.5.dp.toPx()

    val start = Offset(midX - ux * halfBridgeLen, midY - uy * halfBridgeLen)
    val end = Offset(midX + ux * halfBridgeLen, midY + uy * halfBridgeLen)

    // Deep water shadow under bridge
    drawLine(
        color = Color(0x42082B42),
        start = Offset(start.x, start.y + 7.dp.toPx()),
        end = Offset(end.x, end.y + 7.dp.toPx()),
        strokeWidth = halfWidth * 2.15f,
        cap = StrokeCap.Butt
    )
    drawLine(color = theme.bridgeRail, start = start, end = end, strokeWidth = halfWidth * 2.12f, cap = StrokeCap.Butt)
    drawLine(color = theme.bridgeWood, start = start, end = end, strokeWidth = halfWidth * 1.72f, cap = StrokeCap.Butt)

    // Individual wooden planks + corner posts
    val planks = 6
    for (i in 1 until planks) {
        val t = i.toFloat() / planks
        val cx = start.x + (end.x - start.x) * t
        val cy = start.y + (end.y - start.y) * t
        drawLine(
            color = theme.bridgeRail.copy(alpha = 0.72f),
            start = Offset(cx - px * halfWidth * 0.86f, cy - py * halfWidth * 0.86f),
            end = Offset(cx + px * halfWidth * 0.86f, cy + py * halfWidth * 0.86f),
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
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
        drawOval(
            color = Color(0x400A324D),
            topLeft = Offset(x - 8.dp.toPx(), y - 2.dp.toPx()),
            size = Size(16.dp.toPx(), 8.dp.toPx())
        )
        drawOval(
            color = Color(0xFF6F808D),
            topLeft = Offset(x - 7.5.dp.toPx(), y - 3.5.dp.toPx()),
            size = Size(15.dp.toPx(), 7.5.dp.toPx())
        )
        drawOval(
            color = Color(0xFFB5C4CF),
            topLeft = Offset(x - 6.dp.toPx(), y - 4.8.dp.toPx()),
            size = Size(12.dp.toPx(), 5.5.dp.toPx())
        )
    }
}

/**
 * Rich, chapter-tailored 2.5D Flat-Vector Landmark Dispatcher:
 * Every Bab gets a multi-asset diorama matching its unique island name & theme!
 */
private fun DrawScope.drawChapterThemedLandmarks(
    theme: IslandWorldTheme,
    w: Float,
    topMarginPx: Float,
    rowHeightPx: Float,
    nodeCount: Int,
    animPhase: Float
) {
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
    val boatBob = sin(animPhase * 2f * PI.toFloat()) * 2.5.dp.toPx()

    when (theme.era) {
        IslandEra.ERA_1_NATURAL_DAWN -> {
            when (theme.unitNumber) {
                1 -> { // Pulau Embun Pagi: Waterfall cliff, cozy village huts, pine grove, wildflowers, sailboat
                    drawFlatWaterfallCliff(upperLeft.x, upperLeft.y, 1.08f)
                    drawFlatPineTree(theme, upperRight, 1.08f)
                    drawFlatPineTree(theme, Offset(upperRight.x - 16.dp.toPx(), upperRight.y + 10.dp.toPx()), 0.82f)
                    drawFlatStoneArch(sideIslet)
                    drawFlatHut(theme.propPrimary, midLeft, 1.0f)
                    drawFlatHut(Color(0xFFD97834), Offset(midLeft.x + 22.dp.toPx(), midLeft.y + 8.dp.toPx()), 0.82f)
                    drawFlatFlowerCluster(Offset(w * 0.28f, topMarginPx + rowHeightPx * 1.25f))
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF7A59))
                    if (nodeCount >= 4) {
                        drawFlatCabin(Color(0xFFC86424), lowerLeft, 1.0f, animPhase)
                        drawFlatHut(theme.propPrimary, Offset(lowerLeft.x + 24.dp.toPx(), lowerLeft.y + 14.dp.toPx()), 0.80f)
                        drawFlatPineTree(theme, lowerRight, 1.12f)
                        drawFlatFlowerCluster(Offset(w * 0.78f, topMarginPx + rowHeightPx * 4.45f))
                        drawFlatRoundTree(theme, bottomLeft, 1.08f)
                        drawFlatHut(theme.propPrimary, bottomRight, 0.96f)
                        drawFlatFlowerCluster(Offset(bottomRight.x - 18.dp.toPx(), bottomRight.y + 10.dp.toPx()))
                    }
                }
                2 -> { // Pulau Padang Rumput Hijau: Cozy farmhouse, wooden fences, wildflowers, grazing hills
                    drawFlatCabin(Color(0xFFC86A32), upperLeft, 1.06f, animPhase)
                    drawFlatWoodenFence(Offset(w * 0.12f, topMarginPx + rowHeightPx * 1.32f))
                    drawFlatFlowerCluster(upperRight)
                    drawFlatRoundTree(theme, Offset(upperRight.x - 14.dp.toPx(), upperRight.y + 14.dp.toPx()), 0.92f)
                    drawFlatRoundTree(theme, sideIslet, 1.02f)
                    drawFlatFlowerCluster(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatWoodenFence(lowerLeft)
                        drawFlatFlowerCluster(Offset(lowerLeft.x + 8.dp.toPx(), lowerLeft.y + 22.dp.toPx()))
                        drawFlatCabin(Color(0xFFD97B38), lowerRight, 0.98f, animPhase)
                        drawFlatPineTree(theme, bottomLeft, 1.08f)
                        drawFlatRoundTree(theme, Offset(bottomLeft.x + 18.dp.toPx(), bottomLeft.y + 10.dp.toPx()), 0.88f)
                        drawFlatFlowerCluster(bottomRight)
                    }
                }
                3 -> { // Pulau Lembah Bambu: Dense emerald bamboo groves + stone lanterns + serene pond
                    drawFlatBambooGrove(upperLeft, 1.12f)
                    drawFlatBambooGrove(Offset(upperLeft.x + 18.dp.toPx(), upperLeft.y + 12.dp.toPx()), 0.86f)
                    drawFlatBambooGrove(upperRight, 1.02f)
                    drawFlatStoneLantern(sideIslet)
                    drawFlatBambooGrove(midLeft, 1.0f)
                    drawFlatStoneLantern(Offset(midLeft.x + 18.dp.toPx(), midLeft.y + 8.dp.toPx()))
                    if (nodeCount >= 4) {
                        drawFlatLotusPond(lowerLeft, hasPinkLotus = false)
                        drawFlatBambooGrove(lowerRight, 1.12f)
                        drawFlatStoneLantern(bottomLeft)
                        drawFlatBambooGrove(bottomRight, 1.02f)
                    }
                }
                4 -> { // Pulau Sungai Jernih: Waterfall cliff, sailboats, wooden piers, lakeside cabin
                    drawFlatWaterfallCliff(upperLeft.x, upperLeft.y, 1.12f)
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF6B57))
                    drawFlatStoneArch(sideIslet)
                    drawFlatPineTree(theme, upperRight, 1.02f)
                    if (nodeCount >= 4) {
                        drawFlatWoodenPier(waterLeft)
                        drawFlatCabin(Color(0xFFB8632C), lowerLeft, 1.0f, animPhase)
                        drawFlatRoundTree(theme, lowerRight, 1.08f)
                        drawFlatSailboat(Offset(w * 0.85f, topMarginPx + rowHeightPx * 6.05f - boatBob), Color(0xFFFFC145))
                        drawFlatPineTree(theme, bottomLeft, 1.08f)
                    }
                }
                5 -> { // Pulau Desa Kayu Perdana: Log cabins with smoking chimneys, campfires, pine forest
                    drawFlatCabin(Color(0xFFB55D28), upperLeft, 1.08f, animPhase)
                    drawFlatCampfire(Offset(w * 0.25f, topMarginPx + rowHeightPx * 1.28f))
                    drawFlatPineTree(theme, upperRight, 1.12f)
                    drawFlatHut(theme.propPrimary, sideIslet, 0.92f)
                    drawFlatPineTree(theme, midLeft, 0.95f)
                    if (nodeCount >= 4) {
                        drawFlatCabin(Color(0xFFC86B32), lowerRight, 1.02f, animPhase)
                        drawFlatCampfire(lowerLeft)
                        drawFlatPineTree(theme, bottomLeft, 1.12f)
                        drawFlatCabin(Color(0xFFA85422), bottomRight, 0.94f, animPhase)
                    }
                }
                6 -> { // Pulau Teluk Kelapa: Swaying coconut palms, sailboats, beach huts
                    drawFlatPalmTree(upperLeft, 1.14f)
                    drawFlatPalmTree(Offset(upperLeft.x + 20.dp.toPx(), upperLeft.y + 14.dp.toPx()), 0.90f)
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF8C42))
                    drawFlatPalmTree(sideIslet, 0.98f)
                    drawFlatHut(Color(0xFFD9843B), midLeft, 0.96f)
                    if (nodeCount >= 4) {
                        drawFlatPalmTree(lowerLeft, 1.08f)
                        drawFlatPalmTree(lowerRight, 1.04f)
                        drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFF56CCF2))
                        drawFlatHut(Color(0xFFD9843B), bottomRight, 0.94f)
                        drawFlatPalmTree(bottomLeft, 1.02f)
                    }
                }
                7 -> { // Pulau Kebun Buah Tropis: Rich fruit orchard trees + wooden fence + farm cabin
                    drawFlatFruitTree(theme, upperLeft, Color(0xFFE94F37), 1.12f)
                    drawFlatFruitTree(theme, Offset(upperLeft.x + 20.dp.toPx(), upperLeft.y + 12.dp.toPx()), Color(0xFFFFA62B), 0.92f)
                    drawFlatFruitTree(theme, upperRight, Color(0xFFFFA62B), 1.02f)
                    drawFlatFruitTree(theme, sideIslet, Color(0xFFE94F37), 0.94f)
                    drawFlatCabin(Color(0xFFC86424), midLeft, 0.96f, animPhase)
                    if (nodeCount >= 4) {
                        drawFlatFruitTree(theme, lowerLeft, Color(0xFFFFA62B), 1.10f)
                        drawFlatFruitTree(theme, lowerRight, Color(0xFFE94F37), 1.06f)
                        drawFlatWoodenFence(bottomLeft)
                        drawFlatFruitTree(theme, bottomRight, Color(0xFFFFA62B), 1.02f)
                    }
                }
                8 -> { // Pulau Pasar Perahu: Colorful sailboats, striped market stalls, piers
                    drawFlatMarketStall(upperLeft, Color(0xFFE94F37))
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFFC145))
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFE94F37))
                    drawFlatMarketStall(sideIslet, Color(0xFF3A86FF))
                    drawFlatRoundTree(theme, upperRight, 1.02f)
                    if (nodeCount >= 4) {
                        drawFlatWoodenPier(Offset(w * 0.14f, topMarginPx + rowHeightPx * 3.35f))
                        drawFlatMarketStall(lowerRight, Color(0xFFFF9F1C))
                        drawFlatMarketStall(lowerLeft, Color(0xFF2EC4B6))
                        drawFlatPineTree(theme, bottomLeft, 1.02f)
                        drawFlatSailboat(Offset(w * 0.84f, topMarginPx + rowHeightPx * 5.95f + boatBob), Color(0xFFFF6B57))
                    }
                }
                9 -> { // Pulau Bukit Kincir Angin: Spinning windmills + flowerbeds + fences
                    drawFlatWindmill(upperLeft, 1.12f, animPhase)
                    drawFlatFlowerCluster(upperRight)
                    drawFlatRoundTree(theme, sideIslet, 0.96f)
                    drawFlatWoodenFence(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatWindmill(lowerRight, 1.02f, animPhase + 0.3f)
                        drawFlatFlowerCluster(lowerLeft)
                        drawFlatCabin(Color(0xFFC86424), bottomLeft, 0.96f, animPhase)
                        drawFlatPineTree(theme, bottomRight, 1.04f)
                    }
                }
                10 -> { // Pulau Taman Bunga Liar: Lush flowerbeds + pink gazebos + flowering trees
                    drawFlatFlowerCluster(upperLeft)
                    drawFlatFlowerCluster(Offset(upperLeft.x + 18.dp.toPx(), upperLeft.y + 18.dp.toPx()))
                    drawFlatGazebo(sideIslet)
                    drawFlatRoundTree(theme, upperRight, 1.06f)
                    drawFlatFlowerCluster(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatGazebo(lowerLeft)
                        drawFlatFlowerCluster(lowerRight)
                        drawFlatRoundTree(theme, bottomLeft, 1.06f)
                        drawFlatFlowerCluster(bottomRight)
                    }
                }
                11 -> { // Pulau Danau Teratai: Lotus ponds with pink blossoms + bamboo + stone arch
                    drawFlatLotusPond(upperLeft, hasPinkLotus = true)
                    drawFlatStoneArch(sideIslet)
                    drawFlatBambooGrove(upperRight, 1.0f)
                    drawFlatStoneLantern(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatLotusPond(lowerRight, hasPinkLotus = true)
                        drawFlatRoundTree(theme, lowerLeft, 1.04f)
                        drawFlatBambooGrove(bottomLeft, 1.02f)
                        drawFlatLotusPond(bottomRight, hasPinkLotus = true)
                    }
                }
                12 -> { // Pulau Pantai Mercusuar: Striped lighthouses with warm beam + sailboats + palms
                    drawFlatLighthouse(upperLeft, 1.14f)
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF6B57))
                    drawFlatPalmTree(sideIslet, 1.02f)
                    drawFlatPalmTree(upperRight, 0.98f)
                    if (nodeCount >= 4) {
                        drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFFFC145))
                        drawFlatLighthouse(lowerRight, 0.98f)
                        drawFlatCabin(Color(0xFFC86424), lowerLeft, 0.96f, animPhase)
                        drawFlatPalmTree(bottomLeft, 1.02f)
                        drawFlatPalmTree(bottomRight, 0.96f)
                    }
                }
                13 -> { // Pulau Dermaga Nelayan: Wooden fishing piers, sailboats, blue-roof cabins
                    drawFlatCabin(Color(0xFF3A7CA5), upperLeft, 1.06f, animPhase)
                    drawFlatWoodenPier(waterRight)
                    drawFlatSailboat(Offset(waterRight.x - 4.dp.toPx(), waterRight.y + 24.dp.toPx() + boatBob), Color(0xFFFF9F1C))
                    drawFlatHut(theme.propPrimary, sideIslet, 0.90f)
                    drawFlatPineTree(theme, upperRight, 1.02f)
                    if (nodeCount >= 4) {
                        drawFlatWoodenPier(waterLeft)
                        drawFlatSailboat(Offset(w * 0.14f, topMarginPx + rowHeightPx * 3.15f - boatBob), Color(0xFFE94F37))
                        drawFlatCabin(Color(0xFF2F6690), lowerRight, 1.0f, animPhase)
                        drawFlatPineTree(theme, bottomLeft, 1.06f)
                        drawFlatHut(theme.propPrimary, bottomRight, 0.92f)
                    }
                }
                14 -> { // Pulau Hutan Pinus Muda: Dense multi-tier alpine pine forest + log cabins
                    drawFlatPineTree(theme, upperLeft, 1.18f)
                    drawFlatPineTree(theme, Offset(upperLeft.x + 20.dp.toPx(), upperLeft.y + 12.dp.toPx()), 0.96f)
                    drawFlatPineTree(theme, upperRight, 1.14f)
                    drawFlatCabin(Color(0xFF9C5221), sideIslet, 0.92f, animPhase)
                    drawFlatPineTree(theme, midLeft, 1.06f)
                    if (nodeCount >= 4) {
                        drawFlatCabin(Color(0xFF9C5221), lowerLeft, 1.04f, animPhase)
                        drawFlatPineTree(theme, lowerRight, 1.16f)
                        drawFlatPineTree(theme, Offset(lowerRight.x - 16.dp.toPx(), lowerRight.y + 14.dp.toPx()), 0.94f)
                        drawFlatPineTree(theme, bottomLeft, 1.10f)
                        drawFlatPineTree(theme, bottomRight, 1.02f)
                    }
                }
                15 -> { // Pulau Lembah Pelangi: Vivid rainbow arcs + waterfall + wildflowers
                    drawFlatRainbowArc(Offset(upperLeft.x + 10.dp.toPx(), upperLeft.y + 6.dp.toPx()), 34.dp.toPx())
                    drawFlatWaterfallCliff(upperLeft.x, upperLeft.y + 8.dp.toPx(), 1.0f)
                    drawFlatFlowerCluster(upperRight)
                    drawFlatStoneArch(sideIslet)
                    drawFlatFlowerCluster(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatRainbowArc(lowerRight, 28.dp.toPx())
                        drawFlatRoundTree(theme, lowerLeft, 1.06f)
                        drawFlatFlowerCluster(bottomLeft)
                        drawFlatPineTree(theme, bottomRight, 1.02f)
                    }
                }
                else -> { // Bab 16: Pulau Gerbang Fajar: Red-gold Paifang sunrise gates + lanterns
                    drawFlatPaifangGate(upperLeft, 1.10f)
                    drawFlatPineTree(theme, upperRight, 1.06f)
                    drawFlatStoneLantern(sideIslet)
                    drawFlatFlowerCluster(midLeft)
                    if (nodeCount >= 4) {
                        drawFlatPaifangGate(lowerRight, 1.0f)
                        drawFlatStoneLantern(lowerLeft)
                        drawFlatPineTree(theme, bottomLeft, 1.06f)
                        drawFlatCabin(Color(0xFFC84B31), bottomRight, 0.96f, animPhase)
                    }
                }
            }
        }

        IslandEra.ERA_2_ANCIENT_PREHISTORIC -> {
            val mode = theme.unitNumber % 4
            when (mode) {
                0 -> {
                    drawFlatCampfire(upperLeft)
                    drawFlatHut(theme.propPrimary, midLeft, 1.04f)
                    drawFlatMegalithArch(sideIslet)
                    drawFlatPineTree(theme, upperRight, 1.02f)
                }
                1 -> {
                    drawFlatVolcanoPeak(upperLeft, 1.12f, animPhase)
                    drawFlatPineTree(theme, upperRight, 1.02f)
                    drawFlatHut(theme.propPrimary, sideIslet, 0.92f)
                    drawFlatCampfire(midLeft)
                }
                2 -> {
                    drawFlatMegalithArch(upperLeft)
                    drawFlatTotemPole(sideIslet)
                    drawFlatRoundTree(theme, upperRight, 1.06f)
                    drawFlatHut(theme.propPrimary, midLeft, 0.96f)
                }
                else -> {
                    drawFlatTotemPole(upperLeft)
                    drawFlatCampfire(midLeft)
                    drawFlatMegalithArch(sideIslet)
                    drawFlatPineTree(theme, upperRight, 1.0f)
                }
            }
            if (nodeCount >= 4) {
                drawFlatMegalithArch(lowerRight)
                drawFlatHut(theme.propPrimary, lowerLeft, 1.0f)
                drawFlatCampfire(bottomLeft)
                drawFlatTotemPole(bottomRight)
            }
        }

        IslandEra.ERA_3_CLASSICAL_WONDERS -> {
            val mode = theme.unitNumber % 4
            when (mode) {
                3 -> { // Desert Pyramids + Sphinx + Oasis
                    drawFlatPyramid(upperLeft, 36.dp.toPx())
                    drawFlatPyramid(Offset(upperLeft.x + 26.dp.toPx(), upperLeft.y + 10.dp.toPx()), 24.dp.toPx())
                    drawFlatOasisPool(sideIslet)
                    drawFlatPalmTree(upperRight, 1.04f)
                    drawFlatPalmTree(midLeft, 0.96f)
                }
                0 -> {
                    drawFlatPaifangGate(upperLeft, 1.10f)
                    drawFlatLotusPond(sideIslet, hasPinkLotus = true)
                    drawFlatBambooGrove(upperRight, 1.04f)
                    drawFlatStoneLantern(midLeft)
                }
                1 -> {
                    drawFlatPagoda(upperLeft, Color(0xFFC84B31), Color(0xFFF2C14E), 1.08f)
                    drawFlatStoneLantern(sideIslet)
                    drawFlatPineTree(theme, upperRight, 1.04f)
                    drawFlatLotusPond(midLeft, hasPinkLotus = true)
                }
                else -> {
                    drawFlatGreatWallTower(upperLeft)
                    drawFlatPaifangGate(sideIslet, 0.90f)
                    drawFlatPalmTree(upperRight, 1.02f)
                    drawFlatStoneLantern(midLeft)
                }
            }
            if (nodeCount >= 4) {
                drawFlatPagoda(lowerRight, Color(0xFFC84B31), Color(0xFFF2C14E), 0.98f)
                drawFlatOasisPool(lowerLeft)
                drawFlatPyramid(bottomLeft, 28.dp.toPx())
                drawFlatStoneLantern(bottomRight)
            }
        }

        IslandEra.ERA_4_STEAMPUNK_MARITIME -> {
            val mode = theme.unitNumber % 3
            drawFlatSteampunkWorkshop(theme, upperLeft, animPhase)
            if (mode == 0) {
                drawFlatZeppelin(Offset(upperRight.x - 10.dp.toPx(), upperRight.y + 4.dp.toPx() + boatBob))
            } else {
                drawFlatLighthouse(upperRight, 1.02f)
            }
            drawFlatBrassGear(sideIslet, 16.dp.toPx(), animPhase)
            drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFE0A938))
            if (nodeCount >= 4) {
                drawFlatSteampunkWorkshop(theme, lowerRight, animPhase + 0.4f)
                drawFlatBrassGear(lowerLeft, 18.dp.toPx(), animPhase)
                drawFlatBrassGear(Offset(lowerLeft.x + 21.dp.toPx(), lowerLeft.y + 14.dp.toPx()), 11.dp.toPx(), -animPhase)
                drawFlatZeppelin(Offset(bottomLeft.x + 6.dp.toPx(), bottomLeft.y - boatBob))
                drawFlatPineTree(theme, bottomRight, 1.02f)
            }
        }

        IslandEra.ERA_5_FUTURISTIC_NEON -> {
            val mode = theme.unitNumber % 3
            drawFlatFutureDome(theme, upperLeft, 25.dp.toPx())
            if (mode == 0) {
                drawFlatRocketPad(sideIslet)
            } else {
                drawFlatNeonTower(theme, sideIslet)
            }
            drawFlatRoundTree(theme, upperRight, 1.02f)
            drawFlatNeonTower(theme, midLeft)
            if (nodeCount >= 4) {
                drawFlatNeonTower(theme, lowerRight)
                drawFlatFutureDome(theme, lowerLeft, 21.dp.toPx())
                drawFlatRocketPad(bottomLeft)
                drawFlatFutureDome(theme, bottomRight, 19.dp.toPx())
            }
        }

        IslandEra.ERA_6_MYTHIC_COSMOS -> {
            drawFlatPagoda(upperLeft, Color(0xFF3E9C82), Color(0xFFFFD166), 1.08f)
            drawFlatCrystalSpire(theme, sideIslet)
            drawFlatRainbowArc(upperRight, 24.dp.toPx())
            drawFlatCrystalSpire(theme, midLeft)
            if (nodeCount >= 4) {
                drawFlatCrystalSpire(theme, lowerRight)
                drawFlatPagoda(lowerLeft, Color(0xFF5B4B9E), Color(0xFFFFD166), 0.98f)
                drawFlatCrystalSpire(theme, bottomLeft)
                drawFlatLotusPond(bottomRight, hasPinkLotus = true)
            }
        }
    }
}

// =========================================================================
// MULTI-LAYERED 2.5D ILLUSTRATED LANDMARK PRIMITIVES
// =========================================================================

private fun DrawScope.drawFlatHut(hutColor: Color, baseCenter: Offset, scale: Float) {
    val w = 26.dp.toPx() * scale
    val h = 23.dp.toPx() * scale
    drawOval(
        color = Color(0x34213B0E),
        topLeft = Offset(baseCenter.x - w * 0.62f, baseCenter.y - h * 0.12f),
        size = Size(w * 1.24f, h * 0.36f)
    )
    // Main dome body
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
    // Right-side 2.5D shadow crescent
    val shade = Path().apply {
        moveTo(baseCenter.x + w * 0.08f, baseCenter.y)
        cubicTo(
            baseCenter.x + w * 0.20f, baseCenter.y - h * 0.72f,
            baseCenter.x + w * 0.44f, baseCenter.y - h * 0.76f,
            baseCenter.x + w * 0.50f, baseCenter.y
        )
        close()
    }
    drawPath(path = shade, color = Color(0x284D1F06))
    // Thatch roof band line
    drawLine(
        color = Color(0x38FFF1D6),
        start = Offset(baseCenter.x - w * 0.32f, baseCenter.y - h * 0.58f),
        end = Offset(baseCenter.x + w * 0.28f, baseCenter.y - h * 0.58f),
        strokeWidth = 1.6.dp.toPx() * scale,
        cap = StrokeCap.Round
    )
    // Arched doorway with warm inner glow
    drawRoundRect(
        color = Color(0xFF4D240B),
        topLeft = Offset(baseCenter.x - w * 0.16f, baseCenter.y - h * 0.44f),
        size = Size(w * 0.32f, h * 0.44f),
        cornerRadius = CornerRadius(w * 0.16f, w * 0.16f)
    )
    drawCircle(
        color = Color(0x80FFD166),
        radius = w * 0.07f,
        center = Offset(baseCenter.x, baseCenter.y - h * 0.20f)
    )
}

private fun DrawScope.drawFlatCabin(roofColor: Color, baseCenter: Offset, scale: Float, animPhase: Float) {
    val w = 30.dp.toPx() * scale
    val h = 19.dp.toPx() * scale
    drawOval(
        color = Color(0x30213B0E),
        topLeft = Offset(baseCenter.x - w * 0.62f, baseCenter.y - 3.dp.toPx()),
        size = Size(w * 1.24f, 8.dp.toPx() * scale)
    )
    // Chimney + gently rising white steam puffs
    val chimneyX = baseCenter.x + w * 0.28f
    drawRect(
        color = Color(0xFF8C5824),
        topLeft = Offset(chimneyX - 3.dp.toPx() * scale, baseCenter.y - h * 1.62f),
        size = Size(6.dp.toPx() * scale, 10.dp.toPx() * scale)
    )
    val rise = (animPhase * 8f).dp.toPx() * scale
    drawCircle(
        color = Color.White.copy(alpha = 0.72f * (1f - animPhase * 0.5f)),
        radius = 3.2.dp.toPx() * scale,
        center = Offset(chimneyX + 2.dp.toPx() * scale, baseCenter.y - h * 1.82f - rise * 0.5f)
    )
    drawCircle(
        color = Color.White.copy(alpha = 0.48f * (1f - animPhase * 0.5f)),
        radius = 4.4.dp.toPx() * scale,
        center = Offset(chimneyX + 5.dp.toPx() * scale, baseCenter.y - h * 2.15f - rise)
    )

    // Two-tone cabin walls (sunlit front + shaded right corner)
    drawRoundRect(
        color = Color(0xFFF6E6CC),
        topLeft = Offset(baseCenter.x - w * 0.46f, baseCenter.y - h),
        size = Size(w * 0.92f, h),
        cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
    )
    drawRect(
        color = Color(0xFFE0CAA8),
        topLeft = Offset(baseCenter.x + w * 0.16f, baseCenter.y - h),
        size = Size(w * 0.30f, h)
    )
    // Pitched 2-tone roof with ridge highlight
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

    // Door & glowing paned window
    drawRoundRect(
        color = Color(0xFF6B3C1B),
        topLeft = Offset(baseCenter.x - w * 0.28f, baseCenter.y - h * 0.58f),
        size = Size(w * 0.24f, h * 0.58f),
        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
    )
    drawRoundRect(
        color = Color(0xFFFFD166),
        topLeft = Offset(baseCenter.x + w * 0.08f, baseCenter.y - h * 0.66f),
        size = Size(w * 0.24f, h * 0.34f),
        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
    )
}

private fun DrawScope.drawFlatPineTree(theme: IslandWorldTheme, baseCenter: Offset, scale: Float) {
    val w = 24.dp.toPx() * scale
    val h = 34.dp.toPx() * scale
    drawOval(
        color = Color(0x301E380C),
        topLeft = Offset(baseCenter.x - w * 0.50f, baseCenter.y - 3.dp.toPx()),
        size = Size(w, 7.5.dp.toPx() * scale)
    )
    drawRect(
        color = Color(0xFF6E431D),
        topLeft = Offset(baseCenter.x - 2.6.dp.toPx() * scale, baseCenter.y - 7.dp.toPx() * scale),
        size = Size(5.2.dp.toPx() * scale, 7.dp.toPx() * scale)
    )
    // 3-tier layered evergreen cone with sunlit left + shaded right faces
    val tiers = listOf(
        Triple(0.16f, 0.54f, 0.72f),
        Triple(0.40f, 0.44f, 0.88f),
        Triple(0.64f, 0.34f, 1.04f)
    )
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
    drawOval(
        color = Color(0x301E380C),
        topLeft = Offset(baseCenter.x - r * 0.90f, baseCenter.y - 3.dp.toPx()),
        size = Size(r * 1.8f, 6.5.dp.toPx() * scale)
    )
    drawRect(
        color = Color(0xFF6E431D),
        topLeft = Offset(baseCenter.x - 2.4.dp.toPx() * scale, baseCenter.y - r * 0.95f),
        size = Size(4.8.dp.toPx() * scale, r * 0.95f)
    )
    // Multi-puff dimensional canopy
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
    // Coconuts under crown
    drawCircle(color = Color(0xFF6B3C1B), radius = 2.4.dp.toPx() * scale, center = Offset(crown.x - 2.dp.toPx() * scale, crown.y + 2.dp.toPx() * scale))
    drawCircle(color = Color(0xFF6B3C1B), radius = 2.4.dp.toPx() * scale, center = Offset(crown.x + 2.5.dp.toPx() * scale, crown.y + 2.5.dp.toPx() * scale))
    listOf(-160f, -118f, -65f, -18f, 32f, 70f).forEachIndexed { idx, deg ->
        val rad = deg * PI / 180.0
        val end = Offset(crown.x + (15.dp.toPx() * scale * cos(rad)).toFloat(), crown.y + (12.dp.toPx() * scale * sin(rad)).toFloat())
        drawLine(
            color = if (idx % 2 == 0) Color(0xFF5FB539) else Color(0xFF428228),
            start = crown,
            end = end,
            strokeWidth = 4.2.dp.toPx() * scale,
            cap = StrokeCap.Round
        )
    }
}

private fun DrawScope.drawFlatBambooGrove(baseCenter: Offset, scale: Float) {
    val stalks = listOf(-9f to 30f, -1f to 36f, 7f to 27f)
    stalks.forEach { (dxDp, hDp) ->
        val x = baseCenter.x + dxDp.dp.toPx() * scale
        val h = hDp.dp.toPx() * scale
        drawLine(color = Color(0xFF3A8536), start = Offset(x, baseCenter.y), end = Offset(x, baseCenter.y - h), strokeWidth = 3.8.dp.toPx() * scale, cap = StrokeCap.Round)
        // Bamboo node rings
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

private fun DrawScope.drawFlatWoodenFence(leftStart: Offset) {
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
    drawArc(
        color = Color(0xFFC84B31),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(baseCenter.x - 7.5.dp.toPx() * scale, baseCenter.y - h - 6.dp.toPx() * scale),
        size = Size(15.dp.toPx() * scale, 12.dp.toPx() * scale)
    )
    // Smoothly rotating 4-blade windmill sails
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
    // Warm rotating light beam glow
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
    // Balcony rim + glowing lantern + pointed cap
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
    // Tiny pennant flag on top of mast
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
    val w = 30.dp.toPx() * scale
    val h = 25.dp.toPx() * scale
    val red = Color(0xFFC83E31)
    drawOval(color = Color(0x281E380C), topLeft = Offset(baseCenter.x - w * 0.55f, baseCenter.y - 3.dp.toPx()), size = Size(w * 1.1f, 6.dp.toPx()))
    drawRect(color = red, topLeft = Offset(baseCenter.x - w * 0.40f, baseCenter.y - h), size = Size(4.2.dp.toPx() * scale, h))
    drawRect(color = red, topLeft = Offset(baseCenter.x + w * 0.40f - 4.2.dp.toPx() * scale, baseCenter.y - h), size = Size(4.2.dp.toPx() * scale, h))
    drawRoundRect(color = red, topLeft = Offset(baseCenter.x - w * 0.58f, baseCenter.y - h - 5.dp.toPx() * scale), size = Size(w * 1.16f, 6.dp.toPx() * scale), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRoundRect(color = Color(0xFFF2C14E), topLeft = Offset(baseCenter.x - w * 0.46f, baseCenter.y - h + 4.dp.toPx() * scale), size = Size(w * 0.92f, 3.2.dp.toPx() * scale), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    // Hanging red lanterns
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
    // Splash lagoon + concentric white ripple
    drawOval(color = Color(0xFF56C9F5), topLeft = Offset(cx - 26.dp.toPx() * s, cy + 4.dp.toPx() * s), size = Size(52.dp.toPx() * s, 18.dp.toPx() * s))
    drawOval(color = Color.White.copy(alpha = 0.55f), topLeft = Offset(cx - 14.dp.toPx() * s, cy + 8.dp.toPx() * s), size = Size(28.dp.toPx() * s, 9.dp.toPx() * s), style = Stroke(width = 1.6.dp.toPx()))
    // Left two-tone faceted cliff peak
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
    // Right two-tone faceted cliff peak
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
    // Bright blue waterfall + white foam streak
    drawRoundRect(color = Color(0xFF67D8FF), topLeft = Offset(cx - 4.5.dp.toPx() * s, cy - 13.dp.toPx() * s), size = Size(9.dp.toPx() * s, 25.dp.toPx() * s), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
    drawLine(color = Color.White.copy(alpha = 0.78f), start = Offset(cx - 1.5.dp.toPx() * s, cy - 10.dp.toPx() * s), end = Offset(cx - 1.5.dp.toPx() * s, cy + 9.dp.toPx() * s), strokeWidth = 2.dp.toPx() * s, cap = StrokeCap.Round)
    drawCircle(color = Color.White.copy(alpha = 0.88f), radius = 5.dp.toPx() * s, center = Offset(cx, cy + 11.dp.toPx() * s))
}

private fun DrawScope.drawFlatStoneArch(center: Offset) {
    drawOval(color = Color(0xFF56C9F5), topLeft = Offset(center.x - 19.dp.toPx(), center.y - 2.dp.toPx()), size = Size(38.dp.toPx(), 15.dp.toPx()))
    drawArc(
        color = Color(0xFF7B8999),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = Offset(center.x - 13.5.dp.toPx(), center.y - 15.dp.toPx()),
        size = Size(27.dp.toPx(), 25.dp.toPx()),
        style = Stroke(width = 6.5.dp.toPx(), cap = StrokeCap.Butt)
    )
    drawArc(
        color = Color(0xFFA5B2C0),
        startAngle = 190f,
        sweepAngle = 80f,
        useCenter = false,
        topLeft = Offset(center.x - 13.5.dp.toPx(), center.y - 15.dp.toPx()),
        size = Size(27.dp.toPx(), 25.dp.toPx()),
        style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round)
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
    drawPath(path = leftFace, color = Color(0xFFEDC15E))
    drawPath(path = rightFace, color = Color(0xFFC48C2E))
    // Golden capstone highlight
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
    // Soft shadow below airship
    drawOval(color = Color(0x240A324D), topLeft = Offset(center.x - 14.dp.toPx(), center.y + 14.dp.toPx()), size = Size(28.dp.toPx(), 6.dp.toPx()))
    drawOval(color = Color(0xFFF6EFE2), topLeft = Offset(center.x - 19.dp.toPx(), center.y - 9.5.dp.toPx()), size = Size(38.dp.toPx(), 18.dp.toPx()))
    drawLine(color = Color(0xFFE05D44), start = Offset(center.x - 15.dp.toPx(), center.y), end = Offset(center.x + 15.dp.toPx(), center.y), strokeWidth = 3.2.dp.toPx(), cap = StrokeCap.Round)
    // Tail fin + wooden gondola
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
    // Outer gear teeth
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
    drawArc(
        color = theme.propPrimary,
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(baseCenter.x - radius, baseCenter.y - radius),
        size = Size(radius * 2f, radius * 2f)
    )
    // Specular glass reflection curve
    drawArc(
        color = Color.White.copy(alpha = 0.75f),
        startAngle = 200f,
        sweepAngle = 55f,
        useCenter = false,
        topLeft = Offset(baseCenter.x - radius * 0.78f, baseCenter.y - radius * 0.78f),
        size = Size(radius * 1.56f, radius * 1.56f),
        style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round)
    )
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
