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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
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
import androidx.compose.ui.graphics.graphicsLayer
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
@Immutable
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
 * Distinct coastline contour profiles so every island has an organic, non-monotonous silhouette.
 */
private enum class IslandCoastShape {
    CLASSIC_ROUND,
    CRESCENT_COVE,
    STAR_PENINSULA,
    DIAGONAL_RIDGE,
    FJORD_BAY,
    TWIN_LOBED
}

/**
 * Geometric definition of a single sculpted archipelago island so every land prop
 * is mathematically guaranteed to sit INSIDE the island terrain (never floating on water!).
 */
@Immutable
private data class IslandBody(
    val cx: Float,
    val cy: Float,
    val rx: Float,
    val ry: Float,
    val seed: Float,
    val cliffDepthDp: Float,
    val coastShape: IslandCoastShape = IslandCoastShape.CLASSIC_ROUND,
    val rotationRad: Float = 0f
) {
    /**
     * Unified coastline radius multiplier shared by BOTH the island contour path and on-land prop placement.
     */
    fun radiusMultiplier(angleRad: Float): Float {
        return when (coastShape) {
            IslandCoastShape.CLASSIC_ROUND ->
                1f + 0.08f * sin(angleRad * 3f + seed) + 0.04f * cos(angleRad * 5f - seed * 0.8f)

            IslandCoastShape.CRESCENT_COVE ->
                // Carves a scenic bay cove on one side while bulging on the opposite arc
                (1f + 0.14f * cos(angleRad - seed) - 0.12f * cos(angleRad * 2f - seed) + 0.05f * sin(angleRad * 3f + seed))
                    .coerceIn(0.72f, 1.24f)

            IslandCoastShape.STAR_PENINSULA ->
                // Dramatic 4-to-5 cape peninsulas jutting into the ocean
                (1f + 0.16f * sin(angleRad * 4f + seed) + 0.07f * cos(angleRad * 3f - seed))
                    .coerceIn(0.76f, 1.24f)

            IslandCoastShape.DIAGONAL_RIDGE ->
                // Elongated diagonal cape with tapered tips
                (1f + 0.16f * cos(angleRad * 2f + seed) + 0.06f * sin(angleRad * 3f))
                    .coerceIn(0.76f, 1.22f)

            IslandCoastShape.FJORD_BAY ->
                // Deep coastal indentations on left & right flanks like a fjord continent
                (1f - 0.15f * cos(angleRad * 2f) + 0.11f * sin(angleRad * 5f + seed))
                    .coerceIn(0.72f, 1.22f)

            IslandCoastShape.TWIN_LOBED ->
                // Peanut / twin-lobe organic archipelago silhouette
                (1f + 0.14f * sin(angleRad * 2f + seed * 0.5f) + 0.08f * cos(angleRad * 4f - seed))
                    .coerceIn(0.76f, 1.22f)
        }
    }

    fun boundaryPoint(angleRad: Float, scaleX: Float = 1f, scaleY: Float = 1f, offsetY: Float = 0f): Offset {
        val m = radiusMultiplier(angleRad)
        val lx = cos(angleRad) * rx * scaleX * m
        val ly = sin(angleRad) * ry * scaleY * m
        val cosR = cos(rotationRad)
        val sinR = sin(rotationRad)
        return Offset(
            x = cx + (lx * cosR - ly * sinR),
            y = cy + offsetY + (lx * sinR + ly * cosR)
        )
    }

    fun pointInside(angleDeg: Float, radiusFrac: Float): Offset {
        val rad = angleDeg * PI.toFloat() / 180f
        val safeFrac = radiusFrac.coerceIn(0f, 0.68f)
        return boundaryPoint(rad, scaleX = safeFrac, scaleY = safeFrac)
    }

    /**
     * Checks whether [pt] lies on top of this island's land plateau (accounting for rotation & coastline shape).
     */
    fun containsPoint(pt: Offset, marginScale: Float = 1.04f): Boolean {
        val dx = pt.x - cx
        val dy = pt.y - cy
        val cosR = cos(-rotationRad)
        val sinR = sin(-rotationRad)
        val lx = dx * cosR - dy * sinR
        val ly = dx * sinR + dy * cosR
        val angle = kotlin.math.atan2((ly / ry).toDouble(), (lx / rx).toDouble()).toFloat()
        val m = radiusMultiplier(angle) * marginScale
        val nx = lx / (rx * m)
        val ny = ly / (ry * m)
        return (nx * nx + ny * ny) <= 1f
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
val ARCHIPELAGO_CHAPTER_TOP_MARGIN: Dp = 64.dp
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

        // HSK 5 — Era V: Metropolis, Eko-Futuristik, Cyberpunk & Sci-Fi (Bab 106-185: 80 Pulau Unik)
        106 to "Pulau Kota Neon Hujan",
        107 to "Pulau Plaza Lentera Kaca",
        108 to "Pulau Teluk Cahaya Senja",
        109 to "Pulau Monumen Integritas Baja",
        110 to "Pulau Jembatan Solidaritas Neon",
        111 to "Pulau Paviliun Cinta Kaca",
        112 to "Pulau Balai Etika Futuristik",
        113 to "Pulau Menara Harmoni Kaca",
        114 to "Pulau Taman Empati Surya",
        115 to "Pulau Distrik Kafe Hologram",
        116 to "Pulau Menara Siaran Langit",
        117 to "Pulau Galeri Media Kristal",
        118 to "Pulau Pusat Arsip Awan",
        119 to "Pulau Stasiun Maglev Pesisir",
        120 to "Pulau Taman Vertikal Surya",
        121 to "Pulau Teras Hidroponik Hijau",
        122 to "Pulau Menara Turbin Angin",
        123 to "Pulau Kanal Energi Biru",
        124 to "Pulau Kota Kaca Tropis",
        125 to "Pulau Dermaga Kapal Surya",
        126 to "Pulau Plaza Pasar Drone",
        127 to "Pulau Menara Bursa Digital",
        128 to "Pulau Distrik Inovasi Robot",
        129 to "Pulau Pabrik Otomasi Bersih",
        130 to "Pulau Hub Logistik Melayang",
        131 to "Pulau Menara Korporasi Kaca",
        132 to "Pulau Balai Konferensi Global",
        133 to "Pulau Jembatan Cahaya Kota",
        134 to "Pulau Teluk Marina Futuristik",
        135 to "Pulau Kubah Bawah Laut",
        136 to "Pulau Terumbu Kaca Akuatik",
        137 to "Pulau Stasiun Riset Samudra",
        138 to "Pulau Mercusuar Laser Biru",
        139 to "Pulau Taman Bio-Koral",
        140 to "Pulau Klinik Nanoteknologi",
        141 to "Pulau Sanatorium Kubah Udara",
        142 to "Pulau Arena Olahraga Holo",
        143 to "Pulau Stadion Kubah Cahaya",
        144 to "Pulau Kebun Gizi Masa Depan",
        145 to "Pulau Menara Kuliner Langit",
        146 to "Pulau Kampus Riset Kaca",
        147 to "Pulau Perpustakaan Hologram",
        148 to "Pulau Balai Retorika Cahaya",
        149 to "Pulau Menara Logika Prismatik",
        150 to "Pulau Pelabuhan Antariksa",
        151 to "Pulau Taman Zen Futuristik",
        152 to "Pulau Laboratorium Kuantum",
        153 to "Pulau Kubah Matriks Data",
        154 to "Pulau Gurun Panel Surya",
        155 to "Pulau Menara Cermin Termal",
        156 to "Pulau Cagar Biosfer Kubah",
        157 to "Pulau Hutan Kaca Ekologi",
        158 to "Pulau Stasiun Cuaca Satelit",
        159 to "Pulau Puncak Radar Awan",
        160 to "Pulau Teater Proyeksi 3D",
        161 to "Pulau Museum Seni Digital",
        162 to "Pulau Plaza Musik Sintesis",
        163 to "Pulau Distrik Mode Neon",
        164 to "Pulau Menara Desain Kinetik",
        165 to "Pulau Balai Diplomasi Dunia",
        166 to "Pulau Istana Hukum Kristal",
        167 to "Pulau Forum Warga Global",
        168 to "Pulau Pusat Keamanan Siber",
        169 to "Pulau Menara Jaringan Serat",
        170 to "Pulau Stasiun Orbit Rendah",
        171 to "Pulau Landasan Roket Timur",
        172 to "Pulau Kubah Gravitasi Nol",
        173 to "Pulau Dek Pengamat Komet",
        174 to "Pulau Galangan Pesawat Ion",
        175 to "Pulau Menara Transmisi Bintang",
        176 to "Pulau Kristal Kuantum",
        177 to "Pulau Terowongan Cahaya Waktu",
        178 to "Pulau Jembatan Plasma Biru",
        179 to "Pulau Benteng Reaktor Fusi",
        180 to "Pulau Cakrawala Metropolis",
        181 to "Pulau Menara Cakrawala Awan",
        182 to "Pulau Koloni Kubah Es",
        183 to "Pulau Pelabuhan Bintang Utara",
        184 to "Pulau Gerbang Stratosfer",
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

    @Immutable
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

        val swatch = when (era) {
            IslandEra.ERA_1_NATURAL_DAWN -> when (unitNumber) {
                1 -> BiomeSwatch(
                    Color(0xFF1F4A14), Color(0xFF285C1B), Color(0xFF347323), Color(0xFFA8F060),
                    Color(0xFFBBE665), Color(0xFF99CC3B), Color(0xFF84B82E), Color(0xFF6B9E1E),
                    Color(0xFFC48646), Color(0xFFA86E32), Color(0xFF7D4D1E),
                    Color(0xFFC86424), Color(0xFF7D8A99), Color(0xFF73A836), Color(0xFF4F7A22)
                )
                2 -> BiomeSwatch(
                    Color(0xFF15523A), Color(0xFF1C6B4B), Color(0xFF24855E), Color(0xFF95F5C2),
                    Color(0xFF9FE38E), Color(0xFF74C967), Color(0xFF5EB354), Color(0xFF479440),
                    Color(0xFFC9A173), Color(0xFFA88055), Color(0xFF7D5C38),
                    Color(0xFFD96E32), Color(0xFF8C6239), Color(0xFF56B35F), Color(0xFF3A8542)
                )
                3 -> BiomeSwatch(
                    Color(0xFF164A32), Color(0xFF1F6344), Color(0xFF297D57), Color(0xFFB5F279),
                    Color(0xFF8AD47D), Color(0xFF5BB35E), Color(0xFF47964B), Color(0xFF367A3A),
                    Color(0xFF95A39B), Color(0xFF75857C), Color(0xFF536159),
                    Color(0xFF3A8536), Color(0xFF8C98A6), Color(0xFF49A84C), Color(0xFF2E7831)
                )
                4 -> BiomeSwatch(
                    Color(0xFF124D5C), Color(0xFF19667A), Color(0xFF228199), Color(0xFF8CF0FF),
                    Color(0xFF9AE0B5), Color(0xFF6CC998), Color(0xFF53B082), Color(0xFF3E9169),
                    Color(0xFF8CA4B3), Color(0xFF6E8899), Color(0xFF4F6675),
                    Color(0xFFB8632C), Color(0xFF56C9F5), Color(0xFF4EB888), Color(0xFF338A64)
                )
                5 -> BiomeSwatch(
                    Color(0xFF6B3E16), Color(0xFF874F1E), Color(0xFFA36126), Color(0xFFFFD875),
                    Color(0xFFE8D574), Color(0xFFD4BA50), Color(0xFFBFA13B), Color(0xFFA38529),
                    Color(0xFFC4794B), Color(0xFFA65E34), Color(0xFF7D4220),
                    Color(0xFFB55D28), Color(0xFFFF8C42), Color(0xFFCC7A29), Color(0xFF9E5518)
                )
                6 -> BiomeSwatch(
                    Color(0xFF7A5314), Color(0xFF996A1C), Color(0xFFB88125), Color(0xFFFFE58F),
                    Color(0xFFFFEAB0), Color(0xFFF2D488), Color(0xFFE0BD6C), Color(0xFFC7A150),
                    Color(0xFFD9AE73), Color(0xFFBF9256), Color(0xFF966E3A),
                    Color(0xFFD9843B), Color(0xFF56CCF2), Color(0xFF5BB53C), Color(0xFF3E8526)
                )
                7 -> BiomeSwatch(
                    Color(0xFF7D241C), Color(0xFF9E2F24), Color(0xFFBF3B2E), Color(0xFFFFD166),
                    Color(0xFFAED95B), Color(0xFF8BBF3B), Color(0xFFD97254), Color(0xFF6A9428),
                    Color(0xFFC76B4B), Color(0xFFA85236), Color(0xFF7D3822),
                    Color(0xFFE63946), Color(0xFFFF9F1C), Color(0xFF69A832), Color(0xFF46781E)
                )
                8 -> BiomeSwatch(
                    Color(0xFF7A351E), Color(0xFF994528), Color(0xFFB85633), Color(0xFFFFD685),
                    Color(0xFFF5D5A6), Color(0xFFE3BA84), Color(0xFFCCA06A), Color(0xFFB08450),
                    Color(0xFFB39B84), Color(0xFF947D68), Color(0xFF6E5A49),
                    Color(0xFFE94F37), Color(0xFF3A86FF), Color(0xFF68A347), Color(0xFF48782E)
                )
                9 -> BiomeSwatch(
                    Color(0xFF785A10), Color(0xFF967216), Color(0xFFB58C1E), Color(0xFFFFF08A),
                    Color(0xFFFFEA8A), Color(0xFFEBC954), Color(0xFFD6B13E), Color(0xFFBA962B),
                    Color(0xFFC98A4E), Color(0xFFAD6F36), Color(0xFF855222),
                    Color(0xFFC84B31), Color(0xFFFFD166), Color(0xFF78A83B), Color(0xFF547D26)
                )
                10 -> BiomeSwatch(
                    Color(0xFF6E2B5B), Color(0xFF8C3975), Color(0xFFAB498F), Color(0xFFFFCCE5),
                    Color(0xFFFAD4E8), Color(0xFFEBB4D2), Color(0xFFD998BE), Color(0xFFC27CA6),
                    Color(0xFFC9A6B5), Color(0xFFA88595), Color(0xFF826271),
                    Color(0xFFE06D94), Color(0xFFB388FF), Color(0xFFFF85B3), Color(0xFFD95B8A)
                )
                11 -> BiomeSwatch(
                    Color(0xFF14544E), Color(0xFF1B6E66), Color(0xFF248A80), Color(0xFFFFB8D6),
                    Color(0xFF8AE0C8), Color(0xFF5DC4AA), Color(0xFF47A890), Color(0xFF358A75),
                    Color(0xFF78A199), Color(0xFF5C827B), Color(0xFF42635D),
                    Color(0xFFFF85B3), Color(0xFF47C5EC), Color(0xFF46A884), Color(0xFF2E7D60)
                )
                12 -> BiomeSwatch(
                    Color(0xFF802B26), Color(0xFFA13832), Color(0xFFC2463E), Color(0xFFFFE599),
                    Color(0xFFFFF2CC), Color(0xFFF2DDA6), Color(0xFFDFC588), Color(0xFFC7AA6D),
                    Color(0xFFD9876C), Color(0xFFBA6B52), Color(0xFF8F4C38),
                    Color(0xFFE0483E), Color(0xFFFFE066), Color(0xFF5EA844), Color(0xFF407D2B)
                )
                13 -> BiomeSwatch(
                    Color(0xFF1E4363), Color(0xFF275880), Color(0xFF326E9E), Color(0xFFA6E1FF),
                    Color(0xFFA9D1AE), Color(0xFF86B88E), Color(0xFF6FA178), Color(0xFF588761),
                    Color(0xFF8C9BA8), Color(0xFF6D7D8C), Color(0xFF505E6B),
                    Color(0xFF3A7CA5), Color(0xFFFF9F1C), Color(0xFF548A62), Color(0xFF3A6646)
                )
                14 -> BiomeSwatch(
                    Color(0xFF1D4961), Color(0xFF265F7D), Color(0xFF327699), Color(0xFFD4F5FF),
                    Color(0xFFF2FAFF), Color(0xFFD8EFF7), Color(0xFFBEDEEB), Color(0xFF9EC7D9),
                    Color(0xFF8A9BA8), Color(0xFF697B8A), Color(0xFF4C5B69),
                    Color(0xFF9C5221), Color(0xFFE0F7FA), Color(0xFF4D947E), Color(0xFF326B5A)
                )
                15 -> BiomeSwatch(
                    Color(0xFF4A2B7A), Color(0xFF613B9C), Color(0xFF794CBD), Color(0xFFFFE66D),
                    Color(0xFFC2F09C), Color(0xFF99DE73), Color(0xFF82C961), Color(0xFF69B04A),
                    Color(0xFFA898C4), Color(0xFF8A7AA6), Color(0xFF695A82),
                    Color(0xFFFF595E), Color(0xFF9B5DE5), Color(0xFF66C76B), Color(0xFF469E4B)
                )
                else -> BiomeSwatch(
                    Color(0xFF802A1B), Color(0xFFA33724), Color(0xFFC4462F), Color(0xFFFFE07D),
                    Color(0xFFFFD89C), Color(0xFFF0BC73), Color(0xFFDBA056), Color(0xFFBF833D),
                    Color(0xFFC97255), Color(0xFFA8583B), Color(0xFF7D3C25),
                    Color(0xFFC83E31), Color(0xFFF2C14E), Color(0xFFD97C32), Color(0xFFA6551B)
                )
            }

            IslandEra.ERA_2_ANCIENT_PREHISTORIC -> when (unitNumber % 5) {
                0 -> BiomeSwatch(
                    Color(0xFF6E3814), Color(0xFF8C491B), Color(0xFFA85B24), Color(0xFFFFD57A),
                    Color(0xFFF0C975), Color(0xFFDEB057), Color(0xFFC9963E), Color(0xFFAD7C2A),
                    Color(0xFFC97B47), Color(0xFFA85E30), Color(0xFF7D411D),
                    Color(0xFFD4742E), Color(0xFFFFD166), Color(0xFF87A836), Color(0xFF628022)
                )
                1 -> BiomeSwatch(
                    Color(0xFF4A2522), Color(0xFF63322D), Color(0xFF7D403A), Color(0xFFFF9E5E),
                    Color(0xFFA89B96), Color(0xFF8C7E79), Color(0xFF736560), Color(0xFF5C4F4B),
                    Color(0xFF756864), Color(0xFF594D4A), Color(0xFF3E3533),
                    Color(0xFFFF6D00), Color(0xFFFFD166), Color(0xFF6D8C46), Color(0xFF4E6930)
                )
                2 -> BiomeSwatch(
                    Color(0xFF3B4D36), Color(0xFF4D6646), Color(0xFF618059), Color(0xFFD4F29E),
                    Color(0xFFB5CF7E), Color(0xFF95B35D), Color(0xFF7E9C48), Color(0xFF668236),
                    Color(0xFFA3A8A1), Color(0xFF838A81), Color(0xFF60665E),
                    Color(0xFF8A95A2), Color(0xFFD4742E), Color(0xFF6A943E), Color(0xFF4B6E29)
                )
                3 -> BiomeSwatch(
                    Color(0xFF75301C), Color(0xFF943E25), Color(0xFFB34D2F), Color(0xFFFFCF87),
                    Color(0xFFF2BE96), Color(0xFFE09F72), Color(0xFFC98457), Color(0xFFAD6B42),
                    Color(0xFFC4684B), Color(0xFFA34F36), Color(0xFF7A3622),
                    Color(0xFFA65E2E), Color(0xFF3FA7D6), Color(0xFF7CA344), Color(0xFF587A2C)
                )
                else -> BiomeSwatch(
                    Color(0xFF1F4F38), Color(0xFF29694B), Color(0xFF34825E), Color(0xFFA6F5B8),
                    Color(0xFF94D685), Color(0xFF6CB865), Color(0xFF559E50), Color(0xFF40823C),
                    Color(0xFF8C7B65), Color(0xFF6E5E4B), Color(0xFF4F4234),
                    Color(0xFFD98236), Color(0xFF52D1F2), Color(0xFF48A352), Color(0xFF2E7537)
                )
            }

            IslandEra.ERA_3_CLASSICAL_WONDERS -> when (unitNumber % 5) {
                1 -> BiomeSwatch(
                    Color(0xFF7A4B12), Color(0xFF996018), Color(0xFFB57622), Color(0xFFFFE082),
                    Color(0xFFFFE49E), Color(0xFFF0C973), Color(0xFFDDB154), Color(0xFFC4963B),
                    Color(0xFFD49650), Color(0xFFB5783A), Color(0xFF875321),
                    Color(0xFFE5B552), Color(0xFF52D1F2), Color(0xFF6FA84B), Color(0xFF4A7F2E)
                )
                2 -> BiomeSwatch(
                    Color(0xFF7A1F1F), Color(0xFF9C2929), Color(0xFFBD3535), Color(0xFFFFE082),
                    Color(0xFFAEE092), Color(0xFF87C46C), Color(0xFF6FA856), Color(0xFF568C40),
                    Color(0xFFC49B7A), Color(0xFFA37B5C), Color(0xFF7A593F),
                    Color(0xFFC83E31), Color(0xFFF2C14E), Color(0xFF5EA853), Color(0xFF3D7D35)
                )
                3 -> BiomeSwatch(
                    Color(0xFF2B4A54), Color(0xFF39616E), Color(0xFF487A8A), Color(0xFFC4F0FF),
                    Color(0xFFB8DED0), Color(0xFF92C4B4), Color(0xFF78AB9B), Color(0xFF5E8F80),
                    Color(0xFF95A3AD), Color(0xFF758591), Color(0xFF54636E),
                    Color(0xFFC84B31), Color(0xFFF2C14E), Color(0xFF58997B), Color(0xFF3A7057)
                )
                4 -> BiomeSwatch(
                    Color(0xFF7D3A21), Color(0xFF9E4B2C), Color(0xFFBF5D39), Color(0xFFFFD88A),
                    Color(0xFFF5D2A4), Color(0xFFE3B67D), Color(0xFFCC9B60), Color(0xFFB08048),
                    Color(0xFFC47F5A), Color(0xFFA36240), Color(0xFF784429),
                    Color(0xFFD9534F), Color(0xFFF0AD4E), Color(0xFF6CA348), Color(0xFF4A782D)
                )
                else -> BiomeSwatch(
                    Color(0xFF28467A), Color(0xFF355C9E), Color(0xFF4372C2), Color(0xFFFFCCE0),
                    Color(0xFFE8E4F7), Color(0xFFD2CEF0), Color(0xFFB8B3DE), Color(0xFF9D97C7),
                    Color(0xFFA3A8BD), Color(0xFF8389A1), Color(0xFF61677D),
                    Color(0xFF3A7CA5), Color(0xFFFF85B3), Color(0xFFFF85B3), Color(0xFFD45B89)
                )
            }

            IslandEra.ERA_4_STEAMPUNK_MARITIME -> when (unitNumber % 4) {
                0 -> BiomeSwatch(
                    Color(0xFF14423C), Color(0xFF1C5A52), Color(0xFF247066), Color(0xFFF5C156),
                    Color(0xFFAAD96A), Color(0xFF84BE44), Color(0xFF6FA334), Color(0xFF578524),
                    Color(0xFFD18A52), Color(0xFFBA733E), Color(0xFF874D24),
                    Color(0xFFC85A32), Color(0xFFE0A938), Color(0xFF619C42), Color(0xFF3E6E28)
                )
                1 -> BiomeSwatch(
                    Color(0xFF2A3B4D), Color(0xFF384F66), Color(0xFF476380), Color(0xFFFFD166),
                    Color(0xFFD6CFC4), Color(0xFFBFB6A8), Color(0xFFA69C8E), Color(0xFF8C8274),
                    Color(0xFF968577), Color(0xFF78685B), Color(0xFF574A40),
                    Color(0xFFD99A2B), Color(0xFF3AAFA9), Color(0xFF5E8C61), Color(0xFF3F6642)
                )
                2 -> BiomeSwatch(
                    Color(0xFF6B3A19), Color(0xFF8A4C22), Color(0xFFA85E2C), Color(0xFFFFE082),
                    Color(0xFFF2D08C), Color(0xFFDFB567), Color(0xFFC79B4C), Color(0xFFAD8136),
                    Color(0xFFC47A4B), Color(0xFFA35D33), Color(0xFF784020),
                    Color(0xFFB83B28), Color(0xFFE0A938), Color(0xFF749E44), Color(0xFF51752B)
                )
                else -> BiomeSwatch(
                    Color(0xFF174A47), Color(0xFF1F635F), Color(0xFF297D78), Color(0xFFFFD670),
                    Color(0xFF94DBA8), Color(0xFF69BF84), Color(0xFF52A36C), Color(0xFF3D8554),
                    Color(0xFFB5865E), Color(0xFF966945), Color(0xFF6E4B2E),
                    Color(0xFFE05D44), Color(0xFFF5C758), Color(0xFF4EA66B), Color(0xFF32784A)
                )
            }

            IslandEra.ERA_5_FUTURISTIC_NEON -> when (unitNumber % 8) {
                0 -> BiomeSwatch(
                    // Eco-Mint Solar Metropolis
                    Color(0xFF122645), Color(0xFF193763), Color(0xFF1F4B7E), Color(0xFF5CE1E6),
                    Color(0xFF8EE0B8), Color(0xFF66C79A), Color(0xFF52B286), Color(0xFF3B946B),
                    Color(0xFF7894B2), Color(0xFF5C7794), Color(0xFF3C526B),
                    Color(0xFFE2F1F8), Color(0xFF22C3D6), Color(0xFF52BF98), Color(0xFF338C6D)
                )
                1 -> BiomeSwatch(
                    // Golden Solar-Desert Array
                    Color(0xFF1C3559), Color(0xFF264878), Color(0xFF315B96), Color(0xFFFFD166),
                    Color(0xFFFFE5A6), Color(0xFFEEC975), Color(0xFFD9B159), Color(0xFFBF9640),
                    Color(0xFF8599B2), Color(0xFF667B94), Color(0xFF485A70),
                    Color(0xFF1E88E5), Color(0xFF5CE1E6), Color(0xFF54B89B), Color(0xFF368A72)
                )
                2 -> BiomeSwatch(
                    // Arctic Cryo-Quantum Lab
                    Color(0xFF163A5F), Color(0xFF1E4F80), Color(0xFF2865A1), Color(0xFF99F3FF),
                    Color(0xFFEBF7FF), Color(0xFFCDE8FA), Color(0xFFAED4F0), Color(0xFF8DBBE0),
                    Color(0xFF7D9BB8), Color(0xFF5F7D99), Color(0xFF415B75),
                    Color(0xFFFFFFFF), Color(0xFF00D4FF), Color(0xFF4EB8CC), Color(0xFF318699)
                )
                3 -> BiomeSwatch(
                    // Cyberpunk Neon-Violet Plaza
                    Color(0xFF251A4D), Color(0xFF34256B), Color(0xFF45328A), Color(0xFF66F7FF),
                    Color(0xFFC4B8F2), Color(0xFFA294DE), Color(0xFF8878C7), Color(0xFF6E5EAD),
                    Color(0xFF7D78A6), Color(0xFF5E5A85), Color(0xFF423F63),
                    Color(0xFFFFFFFF), Color(0xFFFF5E99), Color(0xFF5CE1E6), Color(0xFF38A6B0)
                )
                4 -> BiomeSwatch(
                    // Underwater Coral-Teal Biodome
                    Color(0xFF0D3B4C), Color(0xFF13546B), Color(0xFF1A6D8A), Color(0xFF7FFFD4),
                    Color(0xFF9AF0E4), Color(0xFF69D4C8), Color(0xFF4EBAB0), Color(0xFF359990),
                    Color(0xFF5A8DA6), Color(0xFF417087), Color(0xFF2A5063),
                    Color(0xFFE6FAFC), Color(0xFF00E5FF), Color(0xFF4CD4B0), Color(0xFF2C9C82)
                )
                5 -> BiomeSwatch(
                    // Emerald Vertical-Garden Eco City
                    Color(0xFF144536), Color(0xFF1C5E4A), Color(0xFF25785F), Color(0xFF9BF6B0),
                    Color(0xFFB4F09C), Color(0xFF88D46E), Color(0xFF6EB856), Color(0xFF51993D),
                    Color(0xFF8DA399), Color(0xFF6E857B), Color(0xFF4E635A),
                    Color(0xFFF4FAFC), Color(0xFF26D6A8), Color(0xFF57C978), Color(0xFF359454)
                )
                6 -> BiomeSwatch(
                    // Titanium Orbital-Port Slate
                    Color(0xFF1E293B), Color(0xFF2B3B52), Color(0xFF3A4E6B), Color(0xFF38BDF8),
                    Color(0xFFDCE6F2), Color(0xFFBACBE0), Color(0xFF9CB2CC), Color(0xFF7E96B5),
                    Color(0xFF64748B), Color(0xFF475569), Color(0xFF334155),
                    Color(0xFFF8FAFC), Color(0xFF38BDF8), Color(0xFF4DB6AC), Color(0xFF2D8A82)
                )
                else -> BiomeSwatch(
                    // Twilight Rose-Cyan Hologram District
                    Color(0xFF311B47), Color(0xFF472766), Color(0xFF5E3585), Color(0xFFFFB3D9),
                    Color(0xFFF5D0E6), Color(0xFFE3A8CC), Color(0xFFCC8AB3), Color(0xFFB06D97),
                    Color(0xFF876E9C), Color(0xFF69527D), Color(0xFF4B385C),
                    Color(0xFFFFFFFF), Color(0xFF5CE1E6), Color(0xFF70D6E0), Color(0xFF42A1B0)
                )
            }

            IslandEra.ERA_6_MYTHIC_COSMOS -> when (unitNumber % 4) {
                0 -> BiomeSwatch(
                    Color(0xFF2C1B54), Color(0xFF3E2773), Color(0xFF513494), Color(0xFFFFD875),
                    Color(0xFF9EE3C4), Color(0xFF78CCA6), Color(0xFF62B590), Color(0xFF4A9674),
                    Color(0xFF9E89C9), Color(0xFF846EB0), Color(0xFF5D4885),
                    Color(0xFFFFD166), Color(0xFF9B72E0), Color(0xFF5FC4A0), Color(0xFF3E9475)
                )
                1 -> BiomeSwatch(
                    Color(0xFF3B185F), Color(0xFF512282), Color(0xFF682EA6), Color(0xFF80FFEA),
                    Color(0xFFD6B3FF), Color(0xFFB58AF2), Color(0xFF9A6CD9), Color(0xFF7F52BD),
                    Color(0xFF8C73B8), Color(0xFF6D5499), Color(0xFF4E3A73),
                    Color(0xFF64FFDA), Color(0xFFFFD166), Color(0xFF64DFDF), Color(0xFF42A8B5)
                )
                2 -> BiomeSwatch(
                    Color(0xFF6E2236), Color(0xFF8F2E47), Color(0xFFB03B59), Color(0xFFFFE58F),
                    Color(0xFFFFE8B8), Color(0xFFF5CC84), Color(0xFFE0B163), Color(0xFFC79648),
                    Color(0xFFC98B7D), Color(0xFFA86C5E), Color(0xFF7D4B40),
                    Color(0xFFFF6B6B), Color(0xFFFFD166), Color(0xFFFF9F68), Color(0xFFD46A42)
                )
                else -> BiomeSwatch(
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

    @Immutable
    private data class Quintuple<A, B, C, D, E>(val first: A, val second: B, val third: C, val fourth: D, val fifth: E)
}

private val OCEAN_DASH_POSITIONS = listOf(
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

/**
 * Continuous seamless bright azure ocean canvas behind the LazyColumn.
 * Uses drawBehind so ambient wave drift reads strictly in draw phase (zero recomposition).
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

    Spacer(
        modifier = modifier
            .background(theme.oceanColor)
            .drawBehind {
                val w = size.width
                val h = size.height
                if (w <= 0f || h <= 0f) return@drawBehind

                val driftPx = (waveDrift.value - 0.5f) * 14.dp.toPx()
                val strokeW = 2.4.dp.toPx()
                val waveColor = theme.oceanWaveColor.copy(alpha = 0.45f)
                OCEAN_DASH_POSITIONS.forEachIndexed { idx, (fx, fy, lenDp) ->
                    val dir = if (idx % 2 == 0) 1f else -1f
                    val x = w * fx + driftPx * dir
                    val y = h * fy
                    drawLine(
                        color = waveColor,
                        start = Offset(x, y),
                        end = Offset(x + lenDp.dp.toPx(), y),
                        strokeWidth = strokeW,
                        cap = StrokeCap.Round
                    )
                }
            }
    )
}

/**
 * Rich, Lively 2.5D Flat-Vector Archipelago Canvas for a single Bab (Chapter):
 * Packed with 22-28 crisp layered props strictly anchored INSIDE each [IslandBody]
 * + vibrant open-ocean sailboats, sea rocks, driftwood, birds, and animated landmarks!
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
        // LAYER 1 (STATIC 60FPS CACHED LAYER):
        // Pre-computes all island bodies, node points, road Paths, Strokes, and bridge exclusions
        // ONCE per size/theme via drawWithCache and NEVER reads animCycle, eliminating per-frame redraws!
        Spacer(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer()
                .drawWithCache {
                    val w = size.width
                    val h = size.height
                    if (w <= 0f || h <= 0f) {
                        return@drawWithCache onDrawBehind {}
                    }

                    val topMarginPx = ARCHIPELAGO_CHAPTER_TOP_MARGIN.toPx()
                    val rowHeightPx = ARCHIPELAGO_NODE_ROW_HEIGHT.toPx()

                    val nodePoints = List(safeNodeCount) { idx ->
                        val xFrac = ARCHIPELAGO_X_FRACTIONS.getOrElse(idx) { 0.50f }
                        Offset(
                            x = w * xFrac,
                            y = topMarginPx + idx * rowHeightPx + rowHeightPx * 0.5f
                        )
                    }

                    // 6 Distinct Archipelago Layouts & Coastline Silhouettes rotating per Bab!
                    val layoutStyle = theme.unitNumber % 6
                    val extraIslands = mutableListOf<IslandBody>()
                    val bridgePairs = mutableListOf<Pair<Int, Int>>()
                    val steppingPairs = mutableListOf<Pair<Int, Int>>()

                    val upperIsland: IslandBody
                    val sideIslet: IslandBody
                    val midIsland: IslandBody?
                    val lowerIsland: IslandBody?

            when (layoutStyle) {
                1 -> { // STEPPING_CHAIN: 4-island chain hopping across the ocean with multiple bridges!
                    val upPts = nodePoints.take(2)
                    upperIsland = IslandBody(
                        cx = upPts.map { it.x }.average().toFloat().coerceIn(w * 0.42f, w * 0.54f),
                        cy = upPts.map { it.y }.average().toFloat(),
                        rx = w * 0.41f,
                        ry = rowHeightPx * 0.96f,
                        seed = theme.unitNumber * 1.1f + 0.4f,
                        cliffDepthDp = 24f,
                        coastShape = IslandCoastShape.DIAGONAL_RIDGE,
                        rotationRad = -0.14f
                    )
                    sideIslet = IslandBody(
                        cx = w * 0.12f,
                        cy = topMarginPx + rowHeightPx * 2.55f,
                        rx = w * 0.17f,
                        ry = rowHeightPx * 0.36f,
                        seed = theme.unitNumber * 1.9f,
                        cliffDepthDp = 19f,
                        coastShape = IslandCoastShape.STAR_PENINSULA
                    )
                    midIsland = if (safeNodeCount >= 4) {
                        IslandBody(
                            cx = (nodePoints[2].x + nodePoints[3].x) / 2f,
                            cy = (nodePoints[2].y + nodePoints[3].y) / 2f,
                            rx = w * 0.36f,
                            ry = rowHeightPx * 0.94f,
                            seed = theme.unitNumber * 2.3f,
                            cliffDepthDp = 22f,
                            coastShape = IslandCoastShape.TWIN_LOBED,
                            rotationRad = 0.16f
                        )
                    } else null
                    lowerIsland = if (safeNodeCount >= 5) {
                        val lowPts = nodePoints.drop(4)
                        IslandBody(
                            cx = w * 0.48f,
                            cy = (lowPts.first().y + lowPts.last().y) / 2f,
                            rx = w * 0.44f,
                            ry = (lowPts.last().y - lowPts.first().y) / 2f + rowHeightPx * 0.58f,
                            seed = theme.unitNumber * 3.1f,
                            cliffDepthDp = 25f,
                            coastShape = IslandCoastShape.CRESCENT_COVE,
                            rotationRad = 0.10f
                        )
                    } else null
                    if (safeNodeCount >= 3) bridgePairs.add(1 to 2)
                    if (safeNodeCount >= 5) steppingPairs.add(3 to 4)
                }

                2 -> { // GRAND_FJORD_CONTINENT: Large fjord-indented upper landmass + bridge to southern peninsula!
                    val upPts = nodePoints.take(4.coerceAtMost(safeNodeCount))
                    upperIsland = IslandBody(
                        cx = w * 0.50f,
                        cy = (upPts.first().y + upPts.last().y) / 2f,
                        rx = w * 0.46f,
                        ry = (upPts.last().y - upPts.first().y) / 2f + rowHeightPx * 0.62f,
                        seed = theme.unitNumber * 1.3f,
                        cliffDepthDp = 26f,
                        coastShape = IslandCoastShape.FJORD_BAY
                    )
                    sideIslet = IslandBody(
                        cx = w * 0.89f,
                        cy = topMarginPx + rowHeightPx * 1.45f,
                        rx = w * 0.17f,
                        ry = rowHeightPx * 0.38f,
                        seed = theme.unitNumber * 2.1f,
                        cliffDepthDp = 20f,
                        coastShape = IslandCoastShape.CLASSIC_ROUND
                    )
                    midIsland = null
                    lowerIsland = if (safeNodeCount >= 5) {
                        val lowPts = nodePoints.drop(4)
                        IslandBody(
                            cx = w * 0.49f,
                            cy = (lowPts.first().y + lowPts.last().y) / 2f,
                            rx = w * 0.44f,
                            ry = (lowPts.last().y - lowPts.first().y) / 2f + rowHeightPx * 0.62f,
                            seed = theme.unitNumber * 2.9f,
                            cliffDepthDp = 25f,
                            coastShape = IslandCoastShape.STAR_PENINSULA
                        )
                    } else null
                    if (safeNodeCount >= 5) bridgePairs.add(3 to 4)
                }

                3 -> { // TWIN_CRESCENT_ATOLL: Curved crescent upper island + twin coral islets + inverted crescent lower!
                    val upPts = nodePoints.take(3.coerceAtMost(safeNodeCount))
                    upperIsland = IslandBody(
                        cx = w * 0.47f,
                        cy = (upPts.first().y + upPts.last().y) / 2f,
                        rx = w * 0.44f,
                        ry = (upPts.last().y - upPts.first().y) / 2f + rowHeightPx * 0.58f,
                        seed = theme.unitNumber * 1.5f + 1.0f,
                        cliffDepthDp = 25f,
                        coastShape = IslandCoastShape.CRESCENT_COVE,
                        rotationRad = -0.12f
                    )
                    sideIslet = IslandBody(
                        cx = w * 0.89f,
                        cy = topMarginPx + rowHeightPx * 2.15f,
                        rx = w * 0.18f,
                        ry = rowHeightPx * 0.42f,
                        seed = theme.unitNumber * 2.4f,
                        cliffDepthDp = 20f,
                        coastShape = IslandCoastShape.CRESCENT_COVE
                    )
                    extraIslands.add(
                        IslandBody(
                            cx = w * 0.11f,
                            cy = topMarginPx + rowHeightPx * 3.10f,
                            rx = w * 0.16f,
                            ry = rowHeightPx * 0.34f,
                            seed = theme.unitNumber * 3.3f,
                            cliffDepthDp = 18f,
                            coastShape = IslandCoastShape.CLASSIC_ROUND
                        )
                    )
                    midIsland = null
                    lowerIsland = if (safeNodeCount >= 4) {
                        val lowPts = nodePoints.drop(3)
                        IslandBody(
                            cx = w * 0.51f,
                            cy = (lowPts.first().y + lowPts.last().y) / 2f,
                            rx = w * 0.45f,
                            ry = (lowPts.last().y - lowPts.first().y) / 2f + rowHeightPx * 0.62f,
                            seed = theme.unitNumber * 3.7f,
                            cliffDepthDp = 26f,
                            coastShape = IslandCoastShape.CRESCENT_COVE,
                            rotationRad = 0.14f
                        )
                    } else null
                    if (safeNodeCount >= 4) bridgePairs.add(2 to 3)
                }

                4 -> { // STAR_PENINSULA_CLUSTER: Star-shaped peninsulas with dramatic capes + tilted center island!
                    val upPts = nodePoints.take(2)
                    upperIsland = IslandBody(
                        cx = upPts.map { it.x }.average().toFloat().coerceIn(w * 0.42f, w * 0.54f),
                        cy = upPts.map { it.y }.average().toFloat(),
                        rx = w * 0.43f,
                        ry = rowHeightPx * 1.06f,
                        seed = theme.unitNumber * 1.2f,
                        cliffDepthDp = 25f,
                        coastShape = IslandCoastShape.STAR_PENINSULA
                    )
                    sideIslet = IslandBody(
                        cx = w * 0.88f,
                        cy = topMarginPx + rowHeightPx * 1.55f,
                        rx = w * 0.19f,
                        ry = rowHeightPx * 0.40f,
                        seed = theme.unitNumber * 2.0f,
                        cliffDepthDp = 20f,
                        coastShape = IslandCoastShape.STAR_PENINSULA
                    )
                    midIsland = if (safeNodeCount >= 3) {
                        IslandBody(
                            cx = nodePoints[2].x,
                            cy = nodePoints[2].y + 4.dp.toPx(),
                            rx = w * 0.30f,
                            ry = rowHeightPx * 0.58f,
                            seed = theme.unitNumber * 2.5f,
                            cliffDepthDp = 20f,
                            coastShape = IslandCoastShape.DIAGONAL_RIDGE,
                            rotationRad = -0.18f
                        )
                    } else null
                    lowerIsland = if (safeNodeCount >= 4) {
                        val lowPts = nodePoints.drop(3)
                        IslandBody(
                            cx = w * 0.50f,
                            cy = (lowPts.first().y + lowPts.last().y) / 2f,
                            rx = w * 0.45f,
                            ry = (lowPts.last().y - lowPts.first().y) / 2f + rowHeightPx * 0.62f,
                            seed = theme.unitNumber * 3.4f,
                            cliffDepthDp = 26f,
                            coastShape = IslandCoastShape.STAR_PENINSULA
                        )
                    } else null
                    if (safeNodeCount >= 3) steppingPairs.add(1 to 2)
                    if (safeNodeCount >= 4) bridgePairs.add(2 to 3)
                }

                5 -> { // DIAGONAL_ISLAND_HOP: Top cape -> bridge -> wide tilted middle island -> stepping stones -> lower cape!
                    upperIsland = IslandBody(
                        cx = nodePoints[0].x - w * 0.04f,
                        cy = nodePoints[0].y + 6.dp.toPx(),
                        rx = w * 0.36f,
                        ry = rowHeightPx * 0.62f,
                        seed = theme.unitNumber * 1.4f,
                        cliffDepthDp = 22f,
                        coastShape = IslandCoastShape.DIAGONAL_RIDGE,
                        rotationRad = 0.14f
                    )
                    sideIslet = IslandBody(
                        cx = w * 0.12f,
                        cy = topMarginPx + rowHeightPx * 0.72f,
                        rx = w * 0.16f,
                        ry = rowHeightPx * 0.34f,
                        seed = theme.unitNumber * 2.2f,
                        cliffDepthDp = 18f,
                        coastShape = IslandCoastShape.CLASSIC_ROUND
                    )
                    midIsland = if (safeNodeCount >= 4) {
                        val midPts = nodePoints.subList(1, 4)
                        IslandBody(
                            cx = w * 0.51f,
                            cy = (midPts.first().y + midPts.last().y) / 2f,
                            rx = w * 0.44f,
                            ry = (midPts.last().y - midPts.first().y) / 2f + rowHeightPx * 0.58f,
                            seed = theme.unitNumber * 2.7f,
                            cliffDepthDp = 25f,
                            coastShape = IslandCoastShape.TWIN_LOBED,
                            rotationRad = -0.10f
                        )
                    } else null
                    lowerIsland = if (safeNodeCount >= 5) {
                        val lowPts = nodePoints.drop(4)
                        IslandBody(
                            cx = w * 0.48f,
                            cy = (lowPts.first().y + lowPts.last().y) / 2f,
                            rx = w * 0.43f,
                            ry = (lowPts.last().y - lowPts.first().y) / 2f + rowHeightPx * 0.60f,
                            seed = theme.unitNumber * 3.5f,
                            cliffDepthDp = 25f,
                            coastShape = IslandCoastShape.FJORD_BAY
                        )
                    } else null
                    if (safeNodeCount >= 2) bridgePairs.add(0 to 1)
                    if (safeNodeCount >= 5) steppingPairs.add(3 to 4)
                }

                else -> { // 0: CLASSIC_ARCHIPELAGO (3 organic islands + side islet)
                    val upPts = nodePoints.take(2)
                    upperIsland = IslandBody(
                        cx = upPts.map { it.x }.average().toFloat().coerceIn(w * 0.41f, w * 0.55f),
                        cy = upPts.map { it.y }.average().toFloat(),
                        rx = w * 0.45f,
                        ry = rowHeightPx * 1.13f,
                        seed = theme.unitNumber * 1.1f + 0.3f,
                        cliffDepthDp = 25f,
                        coastShape = IslandCoastShape.CLASSIC_ROUND
                    )
                    sideIslet = IslandBody(
                        cx = w * 0.88f,
                        cy = topMarginPx + rowHeightPx * 1.58f,
                        rx = w * 0.20f,
                        ry = rowHeightPx * 0.44f,
                        seed = theme.unitNumber * 1.7f + 2.1f,
                        cliffDepthDp = 21f,
                        coastShape = IslandCoastShape.TWIN_LOBED
                    )
                    midIsland = if (safeNodeCount >= 3) {
                        IslandBody(
                            cx = nodePoints[2].x - w * 0.02f,
                            cy = nodePoints[2].y + 4.dp.toPx(),
                            rx = w * 0.28f,
                            ry = rowHeightPx * 0.60f,
                            seed = theme.unitNumber * 2.3f + 0.9f,
                            cliffDepthDp = 20f,
                            coastShape = IslandCoastShape.CLASSIC_ROUND
                        )
                    } else null
                    lowerIsland = if (safeNodeCount >= 4) {
                        val lowerPts = nodePoints.drop(3)
                        IslandBody(
                            cx = w * 0.50f,
                            cy = (lowerPts.first().y + lowerPts.last().y) / 2f,
                            rx = w * 0.47f,
                            ry = (lowerPts.last().y - lowerPts.first().y) / 2f + rowHeightPx * 0.65f,
                            seed = theme.unitNumber * 3.1f + 1.4f,
                            cliffDepthDp = 26f,
                            coastShape = IslandCoastShape.TWIN_LOBED
                        )
                    } else null
                    if (safeNodeCount >= 3) steppingPairs.add(1 to 2)
                    if (safeNodeCount >= 4) bridgePairs.add(2 to 3)
                }
            }

            // Seamless northern entry headland so IslandChapterSignboard's twin posts plant firmly on land!
            val signboardPromontory = IslandBody(
                cx = w * 0.50f,
                cy = 44.dp.toPx(),
                rx = w * 0.43f,
                ry = 38.dp.toPx(),
                seed = theme.unitNumber * 0.9f + 0.3f,
                cliffDepthDp = 18f,
                coastShape = IslandCoastShape.CLASSIC_ROUND
            )

            // Pre-compute island membership, bridge/stepping pairs, and cached cream road Paths ONCE!
            val allChapterIslands = buildList {
                add(upperIsland)
                add(sideIslet)
                addAll(extraIslands)
                midIsland?.let { add(it) }
                lowerIsland?.let { add(it) }
            }
            fun isCrossingOpenWater(a: Offset, b: Offset): Boolean {
                val mid = Offset((a.x + b.x) / 2f, (a.y + b.y) / 2f)
                return allChapterIslands.none { it.containsPoint(mid, marginScale = 1.02f) }
            }

            val activeBridgeNodePairs = bridgePairs.filter { (a, b) ->
                b < nodePoints.size && isCrossingOpenWater(nodePoints[a], nodePoints[b])
            }.toSet()
            val activeSteppingNodePairs = steppingPairs.filter { (a, b) ->
                b < nodePoints.size && isCrossingOpenWater(nodePoints[a], nodePoints[b])
            }.toSet()

            fun buildRoadPath(p0: Offset, p1: Offset): Path = Path().apply {
                moveTo(p0.x, p0.y)
                val midY = (p0.y + p1.y) / 2f
                cubicTo(p0.x, midY, p1.x, midY, p1.x, p1.y)
            }

            val cachedRoadPaths = buildList {
                if (hasPreviousChapter && nodePoints.isNotEmpty()) {
                    val entryPt = Offset(w * 0.50f, 0f)
                    if (!isCrossingOpenWater(entryPt, nodePoints.first())) {
                        add(buildRoadPath(entryPt, nodePoints.first()))
                    }
                }
                for (i in 0 until nodePoints.lastIndex) {
                    val pair = i to (i + 1)
                    if (pair !in activeBridgeNodePairs && pair !in activeSteppingNodePairs) {
                        add(buildRoadPath(nodePoints[i], nodePoints[i + 1]))
                    }
                }
                if (nodePoints.isNotEmpty()) {
                    val exitPt = if (hasNextChapter) {
                        Offset(w * 0.50f, h)
                    } else {
                        Offset(nodePoints.last().x, (nodePoints.last().y + rowHeightPx * 0.42f).coerceAtMost(h - 12.dp.toPx()))
                    }
                    if (!isCrossingOpenWater(nodePoints.last(), exitPt)) {
                        add(buildRoadPath(nodePoints.last(), exitPt))
                    }
                }
            }

            val roadShadowStroke = Stroke(width = 38.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            val roadBorderStroke = Stroke(width = 34.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            val roadFillStroke = Stroke(width = 28.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            val roadDashStroke = Stroke(
                width = 2.6.dp.toPx(),
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(9.dp.toPx(), 10.dp.toPx()), 0f)
            )
            val roadDashColor = theme.roadDash.copy(alpha = 0.72f)

            onDrawBehind {
                // 1. Open ocean waves, foam glints, & rocky islets
                drawChapterWaterDetails(theme, w, h, 0f)

                // 2. Render all 2.5D layered islands with their unique coastline profiles
                drawLayeredArchipelagoIsland(theme, signboardPromontory)
                drawLayeredArchipelagoIsland(theme, upperIsland)
                drawLayeredArchipelagoIsland(theme, sideIslet)
                extraIslands.forEach { drawLayeredArchipelagoIsland(theme, it) }
                midIsland?.let {
                    drawLayeredArchipelagoIsland(theme, it)
                    drawSeaRockIslet(theme, w * 0.88f, it.cy - 10.dp.toPx(), 15.dp.toPx())
                    drawSeaRockIslet(theme, w * 0.08f, it.cy + 14.dp.toPx(), 13.dp.toPx())
                }
                lowerIsland?.let {
                    drawLayeredArchipelagoIsland(theme, it)
                    drawSeaRockIslet(theme, w * 0.08f, it.cy - it.ry * 0.65f, 16.dp.toPx())
                    drawSeaRockIslet(theme, w * 0.92f, nodePoints.last().y + 18.dp.toPx(), 14.dp.toPx())
                }

                // 3. Dense micro-terrain life (bushes, mushrooms, flowers, pebbles, grass tufts, roadside lamps!)
                drawIslandMicroTerrainDetails(theme, upperIsland, sideIslet, midIsland, lowerIsland, nodePoints)

                // 4 & 5. Mutually-Exclusive Path Renderer using pre-cached Paths & Strokes!
                cachedRoadPaths.forEach { segPath ->
                    drawPath(path = segPath, color = Color(0x223B260E), style = roadShadowStroke)
                    drawPath(path = segPath, color = theme.roadBorder, style = roadBorderStroke)
                    drawPath(path = segPath, color = theme.roadFill, style = roadFillStroke)
                    drawPath(path = segPath, color = roadDashColor, style = roadDashStroke)
                }
                for (i in 0 until nodePoints.lastIndex) {
                    val pair = i to (i + 1)
                    val p0 = nodePoints[i]
                    val p1 = nodePoints[i + 1]
                    when {
                        pair in activeBridgeNodePairs -> drawWoodenPlankBridge(theme, p0, p1)
                        pair in activeSteppingNodePairs -> drawSteppingStones(p0, p1)
                    }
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
                    animPhase = 0f
                )
            }
        }
        )

        // LAYER 2 (LIGHTWEIGHT 60FPS AMBIENT OVERLAY):
        // Isolated from static island geometry so animCycle only redraws drifting clouds, birds & sparkles!
        Spacer(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    if (size.width > 0f && size.height > 0f) {
                        drawAmbientSkyAndSeaLife(size.width, size.height, theme.unitNumber, animCycle.value)
                    }
                }
        )

        // Foreground native Compose Hexagon stage nodes
        content()
    }
}

/**
 * Guarantees a land prop stays strictly inside [island] while nudging away from any stage node.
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
    val alt1 = island.pointInside(angleDeg + 18f, (radiusFrac + 0.05f).coerceAtMost(0.68f))
    if (nodePoints.none { hypot((it.x - alt1.x).toDouble(), (it.y - alt1.y).toDouble()) < minNodeDistPx }) return alt1
    return island.pointInside(angleDeg - 18f, (radiusFrac + 0.05f).coerceAtMost(0.68f))
}

private fun DrawScope.drawChapterWaterDetails(theme: IslandWorldTheme, w: Float, h: Float, phase: Float) {
    val strokeW = 2.2.dp.toPx()
    val seed = theme.unitNumber
    val sway = sin(phase * 2f * PI.toFloat()) * 4.dp.toPx()
    val positions = listOf(
        Offset(w * 0.05f, h * 0.12f),
        Offset(w * 0.80f, h * 0.07f),
        Offset(w * 0.07f, h * 0.36f),
        Offset(w * 0.78f, h * 0.42f),
        Offset(w * 0.05f, h * 0.68f),
        Offset(w * 0.82f, h * 0.76f),
        Offset(w * 0.09f, h * 0.91f),
        Offset(w * 0.84f, h * 0.94f)
    )
    positions.forEachIndexed { idx, p ->
        val len = (18f + ((seed + idx * 7) % 14)).dp.toPx()
        val dx = if (idx % 2 == 0) sway else -sway
        drawLine(color = theme.oceanWaveColor.copy(alpha = 0.55f), start = Offset(p.x + dx, p.y), end = Offset(p.x + dx + len, p.y), strokeWidth = strokeW, cap = StrokeCap.Round)
        drawLine(color = Color.White.copy(alpha = 0.48f), start = Offset(p.x + dx + 4.dp.toPx(), p.y - 4.dp.toPx()), end = Offset(p.x + dx + 12.dp.toPx(), p.y - 4.dp.toPx()), strokeWidth = 1.6.dp.toPx(), cap = StrokeCap.Round)
    }
}

private fun buildIslandShapePath(
    body: IslandBody,
    scaleX: Float = 1f,
    scaleY: Float = 1f,
    offsetY: Float = 0f
): Path {
    val steps = 32
    val pts = List(steps) { idx ->
        val a = (idx.toFloat() / steps) * (2f * PI.toFloat())
        body.boundaryPoint(a, scaleX = scaleX, scaleY = scaleY, offsetY = offsetY)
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
    val cliffPx = body.cliffDepthDp.dp.toPx()

    // 1. Outer lagoon halo + crisp white coastal foam ring matching this island's exact coastline
    drawPath(path = buildIslandShapePath(body, 1.12f, 1.09f, cliffPx * 0.86f), color = theme.shallowHaloColor.copy(alpha = 0.56f))
    drawPath(path = buildIslandShapePath(body, 1.055f, 1.045f, cliffPx * 0.82f), color = Color.White.copy(alpha = 0.44f), style = Stroke(width = 2.4.dp.toPx()))

    // 2. Deep water shadow under cliff base
    drawPath(path = buildIslandShapePath(body, 1.01f, 1.01f, cliffPx * 1.12f), color = Color(0x320A324D))

    // 3. 3-tone beveled vertical cliff face
    drawPath(path = buildIslandShapePath(body, 1.0f, 1.0f, cliffPx), color = theme.cliffShadow)
    drawPath(path = buildIslandShapePath(body, 1.0f, 1.0f, cliffPx * 0.68f), color = theme.cliffFront)
    drawPath(path = buildIslandShapePath(body, 0.99f, 0.99f, cliffPx * 0.34f), color = theme.cliffLight.copy(alpha = 0.72f))

    // Vertical cliff rock facets following this island's southern shoreline!
    for (k in -4..4) {
        val deg = 90f + k * 14f
        val shorePt = body.boundaryPoint(deg * PI.toFloat() / 180f, scaleX = 0.96f, scaleY = 0.96f)
        val isLight = k % 2 == 0
        drawLine(
            color = if (isLight) theme.cliffLight.copy(alpha = 0.48f) else theme.cliffShadow.copy(alpha = 0.62f),
            start = shorePt,
            end = Offset(shorePt.x + (if (isLight) 1.dp.toPx() else -1.dp.toPx()), shorePt.y + cliffPx * 0.72f),
            strokeWidth = if (isLight) 3.dp.toPx() else 2.dp.toPx(),
            cap = StrokeCap.Round
        )
    }

    // 4. Grass/terrain overhang lip right under plateau edge
    drawPath(path = buildIslandShapePath(body, 1.005f, 1.005f, 4.dp.toPx()), color = theme.landDark.copy(alpha = 0.85f))

    // 5. Primary sunlit plateau with vertical sun gradient
    drawPath(
        path = buildIslandShapePath(body, 1.0f, 1.0f, 0f),
        brush = Brush.verticalGradient(
            0.0f to theme.landHighlight,
            0.35f to theme.landTop,
            1.0f to theme.landPatch,
            startY = cy - ry,
            endY = cy + ry
        )
    )

    // 6. Sculpted terraced elevation hills conforming strictly inside this island's silhouette
    drawPath(path = buildIslandShapePath(body, 0.66f, 0.62f, (-ry * 0.08f)), color = theme.landPatch.copy(alpha = 0.42f))
    drawPath(path = buildIslandShapePath(body, 0.46f, 0.42f, (-ry * 0.12f)), color = theme.landHighlight.copy(alpha = 0.34f))
    drawPath(path = buildIslandShapePath(body, 0.36f, 0.32f, (ry * 0.14f)), color = theme.landDark.copy(alpha = 0.22f))
}

/**
 * Rich micro-terrain layer: dense layered bushes, cute mushrooms, grass tufts, pebble clusters,
 * roadside lamps, & wooden signposts — 100% locked inside each island's safe interior!
 */
private fun DrawScope.drawIslandMicroTerrainDetails(
    theme: IslandWorldTheme,
    upperIsland: IslandBody,
    sideIslet: IslandBody,
    midIsland: IslandBody?,
    lowerIsland: IslandBody?,
    nodePoints: List<Offset>
) {
    val minDist = 42.dp.toPx()
    // Upper island micro-life
    drawDetailedBush(theme, safeIslandPoint(upperIsland, 234f, 0.62f, nodePoints, minDist), 0.96f)
    drawDetailedBush(theme, safeIslandPoint(upperIsland, 48f, 0.60f, nodePoints, minDist), 0.86f)
    drawGrassTuft(theme.treeDark, safeIslandPoint(upperIsland, 305f, 0.56f, nodePoints, minDist))
    drawGrassTuft(theme.treeDark, safeIslandPoint(upperIsland, 128f, 0.56f, nodePoints, minDist))
    drawPebbleCluster(safeIslandPoint(upperIsland, 12f, 0.58f, nodePoints, minDist))
    drawMushroomPair(safeIslandPoint(upperIsland, 178f, 0.52f, nodePoints, minDist))
    drawRoadSignpost(safeIslandPoint(upperIsland, 258f, 0.44f, nodePoints, minDist))
    drawRoadLanternPost(safeIslandPoint(upperIsland, 86f, 0.52f, nodePoints, minDist))

    // Side islet micro-bush
    drawDetailedBush(theme, sideIslet.pointInside(140f, 0.55f), 0.72f)
    drawPebbleCluster(sideIslet.pointInside(45f, 0.52f))

    // Mid stepping islet micro-life (so center islet feels lively!)
    midIsland?.let { mid ->
        drawDetailedBush(theme, safeIslandPoint(mid, 185f, 0.58f, nodePoints, 34.dp.toPx()), 0.82f)
        drawDetailedBush(theme, safeIslandPoint(mid, 22f, 0.56f, nodePoints, 34.dp.toPx()), 0.76f)
        drawFlowerMiniDots(safeIslandPoint(mid, 138f, 0.54f, nodePoints, 32.dp.toPx()))
        drawRoadLanternPost(safeIslandPoint(mid, 322f, 0.54f, nodePoints, 34.dp.toPx()))
    }

    // Lower island dense micro-life
    lowerIsland?.let { low ->
        drawDetailedBush(theme, safeIslandPoint(low, 228f, 0.60f, nodePoints, minDist), 0.96f)
        drawDetailedBush(theme, safeIslandPoint(low, 152f, 0.62f, nodePoints, minDist), 0.88f)
        drawDetailedBush(theme, safeIslandPoint(low, 8f, 0.60f, nodePoints, minDist), 0.92f)
        drawDetailedBush(theme, safeIslandPoint(low, 66f, 0.60f, nodePoints, minDist), 0.86f)
        drawRoadSignpost(safeIslandPoint(low, 308f, 0.50f, nodePoints, minDist))
        drawRoadLanternPost(safeIslandPoint(low, 190f, 0.48f, nodePoints, minDist))
        drawRoadLanternPost(safeIslandPoint(low, 32f, 0.50f, nodePoints, minDist))
        drawPebbleCluster(safeIslandPoint(low, 174f, 0.56f, nodePoints, minDist))
        drawMushroomPair(safeIslandPoint(low, 118f, 0.58f, nodePoints, minDist))
        drawFlowerMiniDots(safeIslandPoint(low, 245f, 0.54f, nodePoints, minDist))
        drawGrassTuft(theme.treeDark, safeIslandPoint(low, 290f, 0.58f, nodePoints, minDist))
        drawGrassTuft(theme.treeDark, safeIslandPoint(low, 96f, 0.56f, nodePoints, minDist))
    }
}

private fun DrawScope.drawDetailedBush(theme: IslandWorldTheme, center: Offset, scale: Float) {
    val r = 7.2.dp.toPx() * scale
    drawOval(color = Color(0x321D380C), topLeft = Offset(center.x - r * 1.55f, center.y + r * 0.12f), size = Size(r * 3.1f, r * 0.92f))
    drawCircle(color = theme.treeDark, radius = r * 0.95f, center = Offset(center.x - r * 0.72f, center.y))
    drawCircle(color = theme.treeDark, radius = r * 0.90f, center = Offset(center.x + r * 0.74f, center.y + r * 0.06f))
    drawCircle(color = theme.treeDark, radius = r * 1.12f, center = Offset(center.x, center.y - r * 0.25f))
    drawCircle(color = theme.treeLight, radius = r * 0.80f, center = Offset(center.x - r * 0.14f, center.y - r * 0.42f))
    drawCircle(color = theme.landHighlight.copy(alpha = 0.70f), radius = r * 0.36f, center = Offset(center.x - r * 0.32f, center.y - r * 0.65f))
    // Tiny berry/blossom accents on bush
    drawCircle(color = Color(0xFFFFD166), radius = 1.4.dp.toPx() * scale, center = Offset(center.x + r * 0.28f, center.y - r * 0.22f))
    drawCircle(color = Color(0xFFFF6B9D), radius = 1.3.dp.toPx() * scale, center = Offset(center.x - r * 0.42f, center.y - r * 0.12f))
}

private fun DrawScope.drawMushroomPair(center: Offset) {
    listOf(0f to 1.0f, 6.5f to 0.72f).forEach { (dxDp, s) ->
        val x = center.x + dxDp.dp.toPx()
        val y = center.y + (if (dxDp > 0f) 1.5.dp.toPx() else 0f)
        drawRect(color = Color(0xFFFFF4E3), topLeft = Offset(x - 1.5.dp.toPx() * s, y - 4.dp.toPx() * s), size = Size(3.dp.toPx() * s, 4.dp.toPx() * s))
        drawArc(color = Color(0xFFE63946), startAngle = 180f, sweepAngle = 180f, useCenter = true, topLeft = Offset(x - 4.5.dp.toPx() * s, y - 7.5.dp.toPx() * s), size = Size(9.dp.toPx() * s, 7.dp.toPx() * s))
        drawCircle(color = Color.White, radius = 0.9.dp.toPx() * s, center = Offset(x - 1.2.dp.toPx() * s, y - 5.5.dp.toPx() * s))
        drawCircle(color = Color.White, radius = 0.8.dp.toPx() * s, center = Offset(x + 1.5.dp.toPx() * s, y - 4.8.dp.toPx() * s))
    }
}

private fun DrawScope.drawFlowerMiniDots(center: Offset) {
    listOf(
        Triple(-5f, -2f, Color(0xFFFFE066)),
        Triple(4f, 1f, Color(0xFFFF85B3)),
        Triple(-1f, 4f, Color.White)
    ).forEach { (dx, dy, c) ->
        drawCircle(color = c, radius = 2.2.dp.toPx(), center = Offset(center.x + dx.dp.toPx(), center.y + dy.dp.toPx()))
    }
}

private fun DrawScope.drawRoadLanternPost(base: Offset) {
    drawOval(color = Color(0x281E330E), topLeft = Offset(base.x - 4.dp.toPx(), base.y - 1.5.dp.toPx()), size = Size(8.dp.toPx(), 3.5.dp.toPx()))
    drawLine(color = Color(0xFF4A3D36), start = base, end = Offset(base.x, base.y - 14.dp.toPx()), strokeWidth = 2.2.dp.toPx(), cap = StrokeCap.Round)
    drawLine(color = Color(0xFF4A3D36), start = Offset(base.x, base.y - 13.dp.toPx()), end = Offset(base.x + 4.dp.toPx(), base.y - 13.dp.toPx()), strokeWidth = 1.8.dp.toPx(), cap = StrokeCap.Round)
    drawCircle(color = Color(0x55FFD166), radius = 5.5.dp.toPx(), center = Offset(base.x + 4.dp.toPx(), base.y - 10.5.dp.toPx()))
    drawCircle(color = Color(0xFFFFE57F), radius = 2.4.dp.toPx(), center = Offset(base.x + 4.dp.toPx(), base.y - 10.5.dp.toPx()))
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
    drawMiniCloud(Offset(w * 0.08f + drift, h * 0.22f), 0.92f)
    drawMiniCloud(Offset(w * 0.90f - drift, h * 0.64f), 0.88f)
    drawMiniCloud(Offset(w * 0.12f + drift * 0.7f, h * 0.86f), 0.76f)

    val flap = sin(phase * 4f * PI.toFloat()) * 1.8.dp.toPx()
    val birds = listOf(
        Offset(w * 0.85f, h * 0.10f),
        Offset(w * 0.91f, h * 0.12f),
        Offset(w * 0.08f, h * 0.52f + (unitNumber % 3) * 14.dp.toPx()),
        Offset(w * 0.13f, h * 0.54f + (unitNumber % 3) * 14.dp.toPx())
    )
    birds.forEach { b ->
        val p = Path().apply {
            moveTo(b.x - 5.dp.toPx(), b.y - flap)
            quadraticTo(b.x - 2.dp.toPx(), b.y - 3.dp.toPx(), b.x, b.y)
            quadraticTo(b.x + 2.dp.toPx(), b.y - 3.dp.toPx(), b.x + 5.dp.toPx(), b.y - flap)
        }
        drawPath(path = p, color = Color.White.copy(alpha = 0.88f), style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round))
    }
}

private fun DrawScope.drawMiniCloud(center: Offset, scale: Float) {
    val r = 10.dp.toPx() * scale
    val c = Color.White.copy(alpha = 0.36f)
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

    val halfBridgeLen = (len * 0.34f).coerceIn(22.dp.toPx(), 38.dp.toPx())
    val halfWidth = 14.5.dp.toPx()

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
 * Rich, Lively Multi-Asset 2.5D Flat-Vector Landmark Dispatcher:
 * Places 16-22 detailed themed landmarks strictly inside each [IslandBody] + animated boats on water!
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
    val minDist = 48.dp.toPx()
    val boatBob = sin(animPhase * 2f * PI.toFloat()) * 2.5.dp.toPx()

    // Upper Island: 6 guaranteed ON-LAND slots
    val upLeft = safeIslandPoint(upperIsland, 204f, 0.58f, nodePoints, minDist)
    val upLeftMid = safeIslandPoint(upperIsland, 174f, 0.56f, nodePoints, minDist)
    val upLeftBot = safeIslandPoint(upperIsland, 144f, 0.54f, nodePoints, minDist)
    val upRight = safeIslandPoint(upperIsland, 336f, 0.56f, nodePoints, minDist)
    val upRightMid = safeIslandPoint(upperIsland, 14f, 0.56f, nodePoints, minDist)
    val upRightBot = safeIslandPoint(upperIsland, 52f, 0.54f, nodePoints, minDist)

    // Side Islet & Mid Islet slots
    val sideCenter = Offset(sideIslet.cx - 4.dp.toPx(), sideIslet.cy)
    val midLeftSlot = midIsland?.let { safeIslandPoint(it, 162f, 0.56f, nodePoints, 34.dp.toPx()) }
    val midRightSlot = midIsland?.let { safeIslandPoint(it, 12f, 0.56f, nodePoints, 34.dp.toPx()) }

    // Open-water slots (strictly outside islands)
    val waterRight = Offset(w * 0.85f, (midIsland?.cy ?: (upperIsland.cy + 140.dp.toPx())) + 26.dp.toPx())
    val waterLeft = Offset(w * 0.11f, (midIsland?.cy ?: (upperIsland.cy + 140.dp.toPx())) - 12.dp.toPx())

    // Lower Island: 8 guaranteed ON-LAND slots (4 left column + 4 right column!)
    val lowL1 = lowerIsland?.let { safeIslandPoint(it, 212f, 0.56f, nodePoints, minDist) }
    val lowL2 = lowerIsland?.let { safeIslandPoint(it, 186f, 0.56f, nodePoints, minDist) }
    val lowL3 = lowerIsland?.let { safeIslandPoint(it, 160f, 0.56f, nodePoints, minDist) }
    val lowL4 = lowerIsland?.let { safeIslandPoint(it, 130f, 0.54f, nodePoints, minDist) }

    val lowR1 = lowerIsland?.let { safeIslandPoint(it, 332f, 0.56f, nodePoints, minDist) }
    val lowR2 = lowerIsland?.let { safeIslandPoint(it, 358f, 0.56f, nodePoints, minDist) }
    val lowR3 = lowerIsland?.let { safeIslandPoint(it, 26f, 0.56f, nodePoints, minDist) }
    val lowR4 = lowerIsland?.let { safeIslandPoint(it, 56f, 0.54f, nodePoints, minDist) }

    when (theme.era) {
        IslandEra.ERA_1_NATURAL_DAWN -> {
            when (theme.unitNumber) {
                1 -> { // Pulau Embun Pagi: Waterfall, cozy village cluster, pine forest, flowerbeds, sailboats
                    drawFlatWaterfallCliff(upLeft.x, upLeft.y, 1.08f)
                    drawFlatHut(theme.propPrimary, upLeftMid, 0.96f)
                    drawFlatFlowerCluster(upLeftBot)
                    drawFlatPineTree(theme, upRight, 1.12f)
                    drawFlatPineTree(theme, upRightMid, 0.90f)
                    drawFlatHut(Color(0xFFD97834), upRightBot, 0.84f)
                    drawFlatStoneArch(sideCenter)
                    midLeftSlot?.let { drawFlatHut(theme.propPrimary, it, 0.78f) }
                    midRightSlot?.let { drawFlatPineTree(theme, it, 0.82f) }
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF7A59))
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFFFC145))
                    if (lowerIsland != null) {
                        drawFlatCabin(Color(0xFFC86424), lowL1!!, 1.04f, animPhase)
                        drawFlatHut(Color(0xFFD97834), lowL2!!, 0.88f)
                        drawFlatFlowerCluster(lowL3!!)
                        drawFlatRoundTree(theme, lowL4!!, 1.08f)
                        drawFlatPineTree(theme, lowR1!!, 1.12f)
                        drawFlatCabin(Color(0xFFB55D28), lowR2!!, 0.94f, animPhase + 0.3f)
                        drawFlatFlowerCluster(lowR3!!)
                        drawFlatHut(theme.propPrimary, lowR4!!, 0.92f)
                    }
                }
                2 -> { // Pulau Padang Rumput Hijau: Farmhouses, grazing sheep, hay bales, wooden fences, wildflowers
                    drawFlatCabin(Color(0xFFC86A32), upLeft, 1.06f, animPhase)
                    drawFlatWoodenFence(upLeftMid)
                    drawFlatSheep(upLeftBot)
                    drawFlatRoundTree(theme, upRight, 1.08f)
                    drawFlatFlowerCluster(upRightMid)
                    drawFlatHayBale(upRightBot)
                    drawFlatRoundTree(theme, sideCenter, 0.98f)
                    midLeftSlot?.let { drawFlatSheep(it) }
                    midRightSlot?.let { drawFlatFlowerCluster(it) }
                    if (lowerIsland != null) {
                        drawFlatWoodenFence(lowL1!!)
                        drawFlatSheep(lowL2!!)
                        drawFlatFlowerCluster(lowL3!!)
                        drawFlatPineTree(theme, lowL4!!, 1.08f)
                        drawFlatCabin(Color(0xFFD97B38), lowR1!!, 1.02f, animPhase)
                        drawFlatHayBale(lowR2!!)
                        drawFlatRoundTree(theme, lowR3!!, 1.04f)
                        drawFlatSheep(lowR4!!)
                    }
                }
                3 -> { // Pulau Lembah Bambu: Dense emerald bamboo groves, pagoda, stone lanterns, serene pond
                    drawFlatBambooGrove(upLeft, 1.16f)
                    drawFlatStoneLantern(upLeftMid)
                    drawFlatBambooGrove(upLeftBot, 0.96f)
                    drawFlatBambooGrove(upRight, 1.08f)
                    drawFlatPagoda(upRightMid, Color(0xFF3A8536), Color(0xFFFFD166), 0.82f)
                    drawFlatBambooGrove(upRightBot, 0.92f)
                    drawFlatStoneLantern(sideCenter)
                    midLeftSlot?.let { drawFlatBambooGrove(it, 0.82f) }
                    midRightSlot?.let { drawFlatStoneLantern(it) }
                    if (lowerIsland != null) {
                        drawFlatLotusPond(lowL1!!, hasPinkLotus = false)
                        drawFlatBambooGrove(lowL2!!, 1.10f)
                        drawFlatStoneLantern(lowL3!!)
                        drawFlatBambooGrove(lowL4!!, 1.02f)
                        drawFlatBambooGrove(lowR1!!, 1.14f)
                        drawFlatPagoda(lowR2!!, Color(0xFF3E8E3A), Color(0xFFFFD166), 0.92f)
                        drawFlatStoneLantern(lowR3!!)
                        drawFlatBambooGrove(lowR4!!, 1.0f)
                    }
                }
                4 -> { // Pulau Sungai Jernih: Waterfall, spinning waterwheel mill, sailboats, piers
                    drawFlatWaterfallCliff(upLeft.x, upLeft.y, 1.10f)
                    drawFlatWaterwheelMill(upLeftMid, animPhase)
                    drawFlatPineTree(theme, upLeftBot, 0.96f)
                    drawFlatPineTree(theme, upRight, 1.06f)
                    drawFlatCabin(Color(0xFF3A7CA5), upRightMid, 0.92f, animPhase)
                    drawFlatFlowerCluster(upRightBot)
                    drawFlatStoneArch(sideCenter)
                    midLeftSlot?.let { drawFlatRoundTree(theme, it, 0.85f) }
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF6B57))
                    drawFlatWoodenPier(waterLeft)
                    if (lowerIsland != null) {
                        drawFlatWaterwheelMill(lowL1!!, animPhase + 0.4f)
                        drawFlatRoundTree(theme, lowL2!!, 1.04f)
                        drawFlatFlowerCluster(lowL3!!)
                        drawFlatPineTree(theme, lowL4!!, 1.08f)
                        drawFlatLotusPond(lowR1!!, hasPinkLotus = false)
                        drawFlatCabin(Color(0xFFB8632C), lowR2!!, 0.96f, animPhase)
                        drawFlatRoundTree(theme, lowR3!!, 1.04f)
                        drawFlatPineTree(theme, lowR4!!, 0.98f)
                    }
                }
                5 -> { // Pulau Desa Kayu Perdana: Autumn timber village, campfires, cabins, hay bales
                    drawFlatCabin(Color(0xFFB55D28), upLeft, 1.08f, animPhase)
                    drawFlatCampfire(upLeftMid)
                    drawFlatHayBale(upLeftBot)
                    drawFlatPineTree(theme, upRight, 1.12f)
                    drawFlatHut(theme.propPrimary, upRightMid, 0.92f)
                    drawFlatWoodenFence(upRightBot)
                    drawFlatHut(theme.propPrimary, sideCenter, 0.90f)
                    midLeftSlot?.let { drawFlatCampfire(it) }
                    midRightSlot?.let { drawFlatPineTree(theme, it, 0.85f) }
                    if (lowerIsland != null) {
                        drawFlatCampfire(lowL1!!)
                        drawFlatCabin(Color(0xFFA85422), lowL2!!, 1.02f, animPhase)
                        drawFlatHayBale(lowL3!!)
                        drawFlatPineTree(theme, lowL4!!, 1.10f)
                        drawFlatCabin(Color(0xFFC86B32), lowR1!!, 1.04f, animPhase + 0.3f)
                        drawFlatWoodenFence(lowR2!!)
                        drawFlatHut(theme.propPrimary, lowR3!!, 0.94f)
                        drawFlatCampfire(lowR4!!)
                    }
                }
                6 -> { // Pulau Teluk Kelapa: Golden beach, coconut palms, striped beach umbrellas, sailboats!
                    drawFlatPalmTree(upLeft, 1.16f)
                    drawFlatBeachUmbrella(upLeftMid, Color(0xFFFF6B57))
                    drawFlatHut(Color(0xFFD9843B), upLeftBot, 0.94f)
                    drawFlatPalmTree(upRight, 1.08f)
                    drawFlatBeachUmbrella(upRightMid, Color(0xFF3A86FF))
                    drawFlatPalmTree(upRightBot, 0.92f)
                    drawFlatPalmTree(sideCenter, 0.98f)
                    midLeftSlot?.let { drawFlatBeachUmbrella(it, Color(0xFFFFC145)) }
                    midRightSlot?.let { drawFlatPalmTree(it, 0.84f) }
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF8C42))
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFF56CCF2))
                    if (lowerIsland != null) {
                        drawFlatPalmTree(lowL1!!, 1.10f)
                        drawFlatBeachUmbrella(lowL2!!, Color(0xFFE94F37))
                        drawFlatHut(Color(0xFFD9843B), lowL3!!, 0.92f)
                        drawFlatPalmTree(lowL4!!, 1.04f)
                        drawFlatPalmTree(lowR1!!, 1.10f)
                        drawFlatOasisPool(lowR2!!)
                        drawFlatBeachUmbrella(lowR3!!, Color(0xFF2EC4B6))
                        drawFlatPalmTree(lowR4!!, 0.98f)
                    }
                }
                7 -> { // Pulau Kebun Buah & Tomat: Red Barn, dense tomato beds, apple & orange orchards, fences!
                    drawFlatCabin(Color(0xFFD6382E), upLeft, 1.10f, animPhase)
                    drawFlatTomatoPatch(upLeftMid)
                    drawFlatWoodenFence(upLeftBot)
                    drawFlatFruitTree(theme, upRight, Color(0xFFE63946), 1.12f)
                    drawFlatFruitTree(theme, upRightMid, Color(0xFFFF9F1C), 0.98f)
                    drawFlatTomatoPatch(upRightBot)
                    drawFlatFruitTree(theme, sideCenter, Color(0xFFE63946), 0.96f)
                    midLeftSlot?.let { drawFlatTomatoPatch(it) }
                    midRightSlot?.let { drawFlatFruitTree(theme, it, Color(0xFFFF9F1C), 0.84f) }
                    if (lowerIsland != null) {
                        drawFlatTomatoPatch(lowL1!!)
                        drawFlatFruitTree(theme, lowL2!!, Color(0xFFFF9F1C), 1.10f)
                        drawFlatHayBale(lowL3!!)
                        drawFlatWoodenFence(lowL4!!)
                        drawFlatFruitTree(theme, lowR1!!, Color(0xFFE63946), 1.10f)
                        drawFlatTomatoPatch(lowR2!!)
                        drawFlatCabin(Color(0xFFC83E31), lowR3!!, 0.94f, animPhase + 0.4f)
                        drawFlatFruitTree(theme, lowR4!!, Color(0xFFFF9F1C), 1.04f)
                    }
                }
                8 -> { // Pulau Pasar Perahu: Bustling harbor bazaar, striped market stalls, sailboats, piers
                    drawFlatMarketStall(upLeft, Color(0xFFE94F37))
                    drawFlatMarketStall(upLeftMid, Color(0xFF3A86FF))
                    drawFlatCabin(Color(0xFFC85A32), upLeftBot, 0.92f, animPhase)
                    drawFlatRoundTree(theme, upRight, 1.02f)
                    drawFlatMarketStall(upRightMid, Color(0xFFFF9F1C))
                    drawFlatFlowerCluster(upRightBot)
                    drawFlatMarketStall(sideCenter, Color(0xFF2EC4B6))
                    midLeftSlot?.let { drawFlatMarketStall(it, Color(0xFFE94F37)) }
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFFC145))
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFE94F37))
                    if (lowerIsland != null) {
                        drawFlatMarketStall(lowL1!!, Color(0xFF2EC4B6))
                        drawFlatCabin(Color(0xFFC85A32), lowL2!!, 0.98f, animPhase)
                        drawFlatMarketStall(lowL3!!, Color(0xFF3A86FF))
                        drawFlatPineTree(theme, lowL4!!, 1.04f)
                        drawFlatMarketStall(lowR1!!, Color(0xFFE94F37))
                        drawFlatMarketStall(lowR2!!, Color(0xFFFF9F1C))
                        drawFlatRoundTree(theme, lowR3!!, 1.02f)
                        drawFlatCabin(Color(0xFFD97236), lowR4!!, 0.92f, animPhase + 0.3f)
                    }
                }
                9 -> { // Pulau Bukit Kincir Angin: Spinning windmills, golden hay bales, sheep, tulip beds!
                    drawFlatWindmill(upLeft, 1.16f, animPhase)
                    drawFlatWoodenFence(upLeftMid)
                    drawFlatHayBale(upLeftBot)
                    drawFlatFlowerCluster(upRight)
                    drawFlatSheep(upRightMid)
                    drawFlatRoundTree(theme, upRightBot, 0.96f)
                    drawFlatRoundTree(theme, sideCenter, 0.98f)
                    midLeftSlot?.let { drawFlatHayBale(it) }
                    midRightSlot?.let { drawFlatFlowerCluster(it) }
                    if (lowerIsland != null) {
                        drawFlatFlowerCluster(lowL1!!)
                        drawFlatCabin(Color(0xFFC86424), lowL2!!, 1.02f, animPhase)
                        drawFlatSheep(lowL3!!)
                        drawFlatWoodenFence(lowL4!!)
                        drawFlatWindmill(lowR1!!, 1.08f, animPhase + 0.3f)
                        drawFlatFlowerCluster(lowR2!!)
                        drawFlatHayBale(lowR3!!)
                        drawFlatPineTree(theme, lowR4!!, 1.06f)
                    }
                }
                10 -> { // Pulau Taman Bunga Sakura: Lush pink sakura trees, gazebos, flowerbeds, stone lanterns!
                    drawFlatSakuraTree(upLeft, 1.16f)
                    drawFlatFlowerCluster(upLeftMid)
                    drawFlatStoneLantern(upLeftBot)
                    drawFlatSakuraTree(upRight, 1.08f)
                    drawFlatFlowerCluster(upRightMid)
                    drawFlatSakuraTree(upRightBot, 0.92f)
                    drawFlatGazebo(sideCenter)
                    midLeftSlot?.let { drawFlatSakuraTree(it, 0.86f) }
                    midRightSlot?.let { drawFlatFlowerCluster(it) }
                    if (lowerIsland != null) {
                        drawFlatGazebo(lowL1!!)
                        drawFlatSakuraTree(lowL2!!, 1.12f)
                        drawFlatFlowerCluster(lowL3!!)
                        drawFlatStoneLantern(lowL4!!)
                        drawFlatSakuraTree(lowR1!!, 1.10f)
                        drawFlatLotusPond(lowR2!!, hasPinkLotus = true)
                        drawFlatFlowerCluster(lowR3!!)
                        drawFlatSakuraTree(lowR4!!, 1.02f)
                    }
                }
                11 -> { // Pulau Danau Teratai: Turquoise lotus ponds, waterwheel, bamboo, stone lanterns
                    drawFlatLotusPond(upLeft, hasPinkLotus = true)
                    drawFlatStoneLantern(upLeftMid)
                    drawFlatBambooGrove(upLeftBot, 1.0f)
                    drawFlatBambooGrove(upRight, 1.08f)
                    drawFlatPagoda(upRightMid, Color(0xFF248A80), Color(0xFFFFD166), 0.84f)
                    drawFlatFlowerCluster(upRightBot)
                    drawFlatStoneArch(sideCenter)
                    midLeftSlot?.let { drawFlatStoneLantern(it) }
                    midRightSlot?.let { drawFlatBambooGrove(it, 0.82f) }
                    if (lowerIsland != null) {
                        drawFlatRoundTree(theme, lowL1!!, 1.06f)
                        drawFlatLotusPond(lowL2!!, hasPinkLotus = true)
                        drawFlatWaterwheelMill(lowL3!!, animPhase)
                        drawFlatBambooGrove(lowL4!!, 1.04f)
                        drawFlatLotusPond(lowR1!!, hasPinkLotus = true)
                        drawFlatStoneLantern(lowR2!!)
                        drawFlatPagoda(lowR3!!, Color(0xFF248A80), Color(0xFFFFB8D6), 0.88f)
                        drawFlatBambooGrove(lowR4!!, 0.98f)
                    }
                }
                12 -> { // Pulau Pantai Mercusuar: Striped lighthouses, beach umbrellas, palms, sailboats
                    drawFlatLighthouse(upLeft, 1.16f)
                    drawFlatPalmTree(upLeftMid, 1.04f)
                    drawFlatBeachUmbrella(upLeftBot, Color(0xFFE0483E))
                    drawFlatPalmTree(upRight, 1.04f)
                    drawFlatHut(Color(0xFFD9843B), upRightMid, 0.90f)
                    drawFlatBeachUmbrella(upRightBot, Color(0xFFFFC145))
                    drawFlatPalmTree(sideCenter, 0.96f)
                    midLeftSlot?.let { drawFlatPalmTree(it, 0.84f) }
                    drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFFF6B57))
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFFFC145))
                    if (lowerIsland != null) {
                        drawFlatCabin(Color(0xFFC86424), lowL1!!, 1.02f, animPhase)
                        drawFlatPalmTree(lowL2!!, 1.08f)
                        drawFlatBeachUmbrella(lowL3!!, Color(0xFF3A86FF))
                        drawFlatPalmTree(lowL4!!, 1.0f)
                        drawFlatLighthouse(lowR1!!, 1.04f)
                        drawFlatPalmTree(lowR2!!, 1.0f)
                        drawFlatHut(Color(0xFFD9843B), lowR3!!, 0.94f)
                        drawFlatPalmTree(lowR4!!, 0.96f)
                    }
                }
                13 -> { // Pulau Dermaga Nelayan: Nordic blue cabins, wooden piers, sailboats, lighthouses
                    drawFlatCabin(Color(0xFF3A7CA5), upLeft, 1.08f, animPhase)
                    drawFlatPineTree(theme, upLeftMid, 1.06f)
                    drawFlatWoodenFence(upLeftBot)
                    drawFlatPineTree(theme, upRight, 1.08f)
                    drawFlatCabin(Color(0xFF2F6690), upRightMid, 0.92f, animPhase + 0.2f)
                    drawFlatHut(Color(0xFF3A7CA5), sideCenter, 0.92f)
                    midLeftSlot?.let { drawFlatPineTree(theme, it, 0.85f) }
                    drawFlatWoodenPier(waterRight)
                    drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFE94F37))
                    drawFlatSailboat(Offset(waterRight.x - 2.dp.toPx(), waterRight.y + 24.dp.toPx() + boatBob), Color(0xFFFF9F1C))
                    if (lowerIsland != null) {
                        drawFlatPineTree(theme, lowL1!!, 1.08f)
                        drawFlatCabin(Color(0xFF2F6690), lowL2!!, 1.04f, animPhase)
                        drawFlatWoodenFence(lowL3!!)
                        drawFlatPineTree(theme, lowL4!!, 1.02f)
                        drawFlatCabin(Color(0xFF3A7CA5), lowR1!!, 1.02f, animPhase + 0.4f)
                        drawFlatPineTree(theme, lowR2!!, 1.06f)
                        drawFlatLighthouse(lowR3!!, 0.92f)
                        drawFlatHut(Color(0xFF2F6690), lowR4!!, 0.92f)
                    }
                }
                14 -> { // Pulau Hutan Pinus Salju: Dense snow-capped pines, warm smoking log cabins, campfires!
                    drawFlatSnowyPineTree(upLeft, 1.20f)
                    drawFlatSnowyPineTree(upLeftMid, 1.04f)
                    drawFlatCampfire(upLeftBot)
                    drawFlatSnowyPineTree(upRight, 1.14f)
                    drawFlatCabin(Color(0xFF9C5221), upRightMid, 0.96f, animPhase)
                    drawFlatSnowyPineTree(upRightBot, 0.94f)
                    drawFlatCabin(Color(0xFF9C5221), sideCenter, 0.92f, animPhase + 0.3f)
                    midLeftSlot?.let { drawFlatSnowyPineTree(it, 0.88f) }
                    midRightSlot?.let { drawFlatSnowyPineTree(it, 0.82f) }
                    if (lowerIsland != null) {
                        drawFlatCabin(Color(0xFF9C5221), lowL1!!, 1.06f, animPhase)
                        drawFlatSnowyPineTree(lowL2!!, 1.14f)
                        drawFlatCampfire(lowL3!!)
                        drawFlatSnowyPineTree(lowL4!!, 1.06f)
                        drawFlatSnowyPineTree(lowR1!!, 1.18f)
                        drawFlatSnowyPineTree(lowR2!!, 1.02f)
                        drawFlatCabin(Color(0xFF8C461B), lowR3!!, 0.98f, animPhase + 0.4f)
                        drawFlatSnowyPineTree(lowR4!!, 0.96f)
                    }
                }
                15 -> { // Pulau Lembah Pelangi: Vivid rainbow arcs, waterfall, gazebos, dense flowerbeds!
                    drawFlatRainbowArc(Offset(upLeft.x + 8.dp.toPx(), upLeft.y + 4.dp.toPx()), 34.dp.toPx())
                    drawFlatWaterfallCliff(upLeft.x, upLeft.y + 8.dp.toPx(), 1.0f)
                    drawFlatFlowerCluster(upLeftMid)
                    drawFlatSakuraTree(upLeftBot, 0.96f)
                    drawFlatFlowerCluster(upRight)
                    drawFlatGazebo(upRightMid)
                    drawFlatRoundTree(theme, upRightBot, 0.96f)
                    drawFlatStoneArch(sideCenter)
                    midLeftSlot?.let { drawFlatFlowerCluster(it) }
                    midRightSlot?.let { drawFlatSakuraTree(it, 0.82f) }
                    if (lowerIsland != null) {
                        drawFlatRoundTree(theme, lowL1!!, 1.08f)
                        drawFlatFlowerCluster(lowL2!!)
                        drawFlatGazebo(lowL3!!)
                        drawFlatPineTree(theme, lowL4!!, 1.04f)
                        drawFlatRainbowArc(lowR1!!, 28.dp.toPx())
                        drawFlatFlowerCluster(lowR2!!)
                        drawFlatSakuraTree(lowR3!!, 1.04f)
                        drawFlatGazebo(lowR4!!)
                    }
                }
                else -> { // Bab 16 Pulau Gerbang Fajar: Imperial Paifang gates, pagoda, lanterns, pines
                    drawFlatPaifangGate(upLeft, 1.12f)
                    drawFlatStoneLantern(upLeftMid)
                    drawFlatFlowerCluster(upLeftBot)
                    drawFlatPineTree(theme, upRight, 1.08f)
                    drawFlatPagoda(upRightMid, Color(0xFFC83E31), Color(0xFFF2C14E), 0.90f)
                    drawFlatStoneLantern(sideCenter)
                    midLeftSlot?.let { drawFlatStoneLantern(it) }
                    midRightSlot?.let { drawFlatPineTree(theme, it, 0.84f) }
                    if (lowerIsland != null) {
                        drawFlatStoneLantern(lowL1!!)
                        drawFlatCabin(Color(0xFFC84B31), lowL2!!, 1.02f, animPhase)
                        drawFlatFlowerCluster(lowL3!!)
                        drawFlatPineTree(theme, lowL4!!, 1.08f)
                        drawFlatPaifangGate(lowR1!!, 1.04f)
                        drawFlatPagoda(lowR2!!, Color(0xFFC83E31), Color(0xFFF2C14E), 0.94f)
                        drawFlatFlowerCluster(lowR3!!)
                        drawFlatStoneLantern(lowR4!!)
                    }
                }
            }
        }

        IslandEra.ERA_2_ANCIENT_PREHISTORIC -> {
            when (theme.unitNumber % 4) {
                0 -> {
                    drawFlatCampfire(upLeft); drawFlatHut(theme.propPrimary, upLeftMid, 1.04f); drawFlatTotemPole(upLeftBot)
                    drawFlatPineTree(theme, upRight, 1.06f); drawFlatMegalithArch(upRightMid); drawFlatMegalithArch(sideCenter)
                }
                1 -> {
                    drawFlatVolcanoPeak(upLeft, 1.14f, animPhase); drawFlatCampfire(upLeftMid); drawFlatHut(theme.propPrimary, upLeftBot, 0.92f)
                    drawFlatPineTree(theme, upRight, 1.04f); drawFlatTotemPole(upRightMid); drawFlatHut(theme.propPrimary, sideCenter, 0.92f)
                }
                2 -> {
                    drawFlatMegalithArch(upLeft); drawFlatHut(theme.propPrimary, upLeftMid, 0.98f); drawFlatCampfire(upLeftBot)
                    drawFlatRoundTree(theme, upRight, 1.06f); drawFlatMegalithArch(upRightMid); drawFlatTotemPole(sideCenter)
                }
                else -> {
                    drawFlatTotemPole(upLeft); drawFlatCampfire(upLeftMid); drawFlatHut(theme.propPrimary, upLeftBot, 0.94f)
                    drawFlatPineTree(theme, upRight, 1.04f); drawFlatVolcanoPeak(upRightMid, 0.88f, animPhase); drawFlatMegalithArch(sideCenter)
                }
            }
            midLeftSlot?.let { drawFlatCampfire(it) }
            midRightSlot?.let { drawFlatTotemPole(it) }
            if (lowerIsland != null) {
                drawFlatHut(theme.propPrimary, lowL1!!, 1.02f)
                drawFlatCampfire(lowL2!!)
                drawFlatMegalithArch(lowL3!!)
                drawFlatTotemPole(lowL4!!)
                drawFlatMegalithArch(lowR1!!)
                drawFlatRoundTree(theme, lowR2!!, 1.04f)
                drawFlatVolcanoPeak(lowR3!!, 0.92f, animPhase + 0.3f)
                drawFlatHut(theme.propPrimary, lowR4!!, 0.94f)
            }
        }

        IslandEra.ERA_3_CLASSICAL_WONDERS -> {
            when (theme.unitNumber % 4) {
                3 -> { // Desert Pyramids + Sphinx + Caravan Tents + Oasis
                    drawFlatPyramid(upLeft, 36.dp.toPx())
                    drawFlatSphinx(upLeftMid)
                    drawFlatCaravanTent(upLeftBot)
                    drawFlatPalmTree(upRight, 1.08f)
                    drawFlatPyramid(upRightMid, 24.dp.toPx())
                    drawFlatOasisPool(sideCenter)
                }
                0 -> {
                    drawFlatPaifangGate(upLeft, 1.10f); drawFlatStoneLantern(upLeftMid); drawFlatPagoda(upLeftBot, Color(0xFFC83E31), Color(0xFFF2C14E), 0.88f)
                    drawFlatBambooGrove(upRight, 1.08f); drawFlatLotusPond(upRightMid, hasPinkLotus = true); drawFlatLotusPond(sideCenter, hasPinkLotus = true)
                }
                1 -> {
                    drawFlatPagoda(upLeft, Color(0xFFC84B31), Color(0xFFF2C14E), 1.10f); drawFlatLotusPond(upLeftMid, hasPinkLotus = true); drawFlatStoneLantern(upLeftBot)
                    drawFlatPineTree(theme, upRight, 1.06f); drawFlatPaifangGate(upRightMid, 0.92f); drawFlatStoneLantern(sideCenter)
                }
                else -> {
                    drawFlatGreatWallTower(upLeft); drawFlatStoneLantern(upLeftMid); drawFlatCaravanTent(upLeftBot)
                    drawFlatPalmTree(upRight, 1.04f); drawFlatGreatWallTower(upRightMid); drawFlatPaifangGate(sideCenter, 0.88f)
                }
            }
            midLeftSlot?.let { drawFlatStoneLantern(it) }
            midRightSlot?.let { drawFlatPalmTree(it, 0.86f) }
            if (lowerIsland != null) {
                drawFlatOasisPool(lowL1!!)
                drawFlatPyramid(lowL2!!, 28.dp.toPx())
                drawFlatCaravanTent(lowL3!!)
                drawFlatPalmTree(lowL4!!, 1.02f)
                drawFlatPagoda(lowR1!!, Color(0xFFC84B31), Color(0xFFF2C14E), 1.02f)
                drawFlatSphinx(lowR2!!)
                drawFlatStoneLantern(lowR3!!)
                drawFlatGreatWallTower(lowR4!!)
            }
        }

        IslandEra.ERA_4_STEAMPUNK_MARITIME -> {
            drawFlatSteampunkWorkshop(theme, upLeft, animPhase)
            drawFlatBrassGear(upLeftMid, 15.dp.toPx(), animPhase)
            drawFlatBrassGear(upLeftBot, 10.dp.toPx(), -animPhase)
            if (theme.unitNumber % 2 == 0) {
                drawFlatZeppelin(Offset(upRight.x - 6.dp.toPx(), upRight.y + boatBob))
            } else {
                drawFlatLighthouse(upRight, 1.06f)
            }
            drawFlatSteampunkWorkshop(theme, upRightMid, animPhase + 0.5f)
            drawFlatBrassGear(sideCenter, 16.dp.toPx(), -animPhase)
            midLeftSlot?.let { drawFlatBrassGear(it, 11.dp.toPx(), animPhase) }
            midRightSlot?.let { drawFlatPineTree(theme, it, 0.84f) }
            drawFlatSailboat(Offset(waterRight.x, waterRight.y + boatBob), Color(0xFFE0A938))
            drawFlatSailboat(Offset(waterLeft.x, waterLeft.y - boatBob), Color(0xFFC85A32))
            if (lowerIsland != null) {
                drawFlatBrassGear(lowL1!!, 17.dp.toPx(), animPhase)
                drawFlatZeppelin(Offset(lowL2!!.x + 4.dp.toPx(), lowL2.y - boatBob))
                drawFlatSteampunkWorkshop(theme, lowL3!!, animPhase + 0.2f)
                drawFlatPineTree(theme, lowL4!!, 1.04f)
                drawFlatSteampunkWorkshop(theme, lowR1!!, animPhase + 0.4f)
                drawFlatBrassGear(lowR2!!, 14.dp.toPx(), -animPhase)
                drawFlatLighthouse(lowR3!!, 0.98f)
                drawFlatBrassGear(lowR4!!, 12.dp.toPx(), animPhase)
            }
        }

        IslandEra.ERA_5_FUTURISTIC_NEON -> {
            // Rotate rich Era V futuristic landmarks per chapter so every HSK 5 island feels distinct!
            when (theme.unitNumber % 5) {
                0 -> {
                    // Hologram Metropolis & Light Arch
                    drawFlatHologramTower(theme, upLeft, animPhase)
                    drawFlatNeonTower(theme, upLeftMid)
                    drawFlatSolarArray(upLeftBot)
                    drawFlatLightBridgeArch(theme, upRight)
                    drawFlatVerticalSolarGarden(theme, upRightMid)
                    drawFlatRocketPad(sideCenter)
                    midLeftSlot?.let { drawFlatSolarArray(it) }
                    midRightSlot?.let { drawFlatHologramTower(theme, it, animPhase) }
                }
                1 -> {
                    // Underwater Biodome & Aquatic Research
                    drawFlatUnderwaterDome(theme, upLeft, 24.dp.toPx())
                    drawFlatVerticalSolarGarden(theme, upLeftMid)
                    drawFlatLightBridgeArch(theme, upLeftBot)
                    drawFlatRoundTree(theme, upRight, 1.04f)
                    drawFlatHologramTower(theme, upRightMid, animPhase)
                    drawFlatUnderwaterDome(theme, sideCenter, 19.dp.toPx())
                    midLeftSlot?.let { drawFlatSolarArray(it) }
                    midRightSlot?.let { drawFlatNeonTower(theme, it) }
                }
                2 -> {
                    // Quantum Lab & Crystal Core
                    drawFlatQuantumLab(theme, upLeft, animPhase)
                    drawFlatHologramTower(theme, upLeftMid, animPhase)
                    drawFlatSolarArray(upLeftBot)
                    drawFlatFutureDome(theme, upRight, 20.dp.toPx())
                    drawFlatLightBridgeArch(theme, upRightMid)
                    drawFlatQuantumLab(theme, sideCenter, animPhase)
                    midLeftSlot?.let { drawFlatNeonTower(theme, it) }
                    midRightSlot?.let { drawFlatVerticalSolarGarden(theme, it) }
                }
                3 -> {
                    // Eco-Vertical Solar Garden & Green Tech
                    drawFlatVerticalSolarGarden(theme, upLeft)
                    drawFlatFutureDome(theme, upLeftMid, 22.dp.toPx())
                    drawFlatSolarArray(upLeftBot)
                    drawFlatRoundTree(theme, upRight, 1.06f)
                    drawFlatLightBridgeArch(theme, upRightMid)
                    drawFlatHologramTower(theme, sideCenter, animPhase)
                    midLeftSlot?.let { drawFlatVerticalSolarGarden(theme, it) }
                    midRightSlot?.let { drawFlatSolarArray(it) }
                }
                else -> {
                    // Spaceport & Orbital Launch Hub
                    drawFlatRocketPad(upLeft)
                    drawFlatQuantumLab(theme, upLeftMid, animPhase)
                    drawFlatSolarArray(upLeftBot)
                    drawFlatHologramTower(theme, upRight, animPhase)
                    drawFlatUnderwaterDome(theme, upRightMid, 19.dp.toPx())
                    drawFlatLightBridgeArch(theme, sideCenter)
                    midLeftSlot?.let { drawFlatFutureDome(theme, it, 18.dp.toPx()) }
                    midRightSlot?.let { drawFlatRocketPad(it) }
                }
            }
            if (lowerIsland != null) {
                when (theme.unitNumber % 3) {
                    0 -> {
                        drawFlatUnderwaterDome(theme, lowL1!!, 21.dp.toPx())
                        drawFlatRocketPad(lowL2!!)
                        drawFlatSolarArray(lowL3!!)
                        drawFlatRoundTree(theme, lowL4!!, 1.02f)
                        drawFlatHologramTower(theme, lowR1!!, animPhase)
                        drawFlatVerticalSolarGarden(theme, lowR2!!)
                        drawFlatLightBridgeArch(theme, lowR3!!)
                        drawFlatQuantumLab(theme, lowR4!!, animPhase)
                    }
                    1 -> {
                        drawFlatQuantumLab(theme, lowL1!!, animPhase)
                        drawFlatVerticalSolarGarden(theme, lowL2!!)
                        drawFlatLightBridgeArch(theme, lowL3!!)
                        drawFlatSolarArray(lowL4!!)
                        drawFlatFutureDome(theme, lowR1!!, 20.dp.toPx())
                        drawFlatRocketPad(lowR2!!)
                        drawFlatRoundTree(theme, lowR3!!, 1.0f)
                        drawFlatHologramTower(theme, lowR4!!, animPhase)
                    }
                    else -> {
                        drawFlatVerticalSolarGarden(theme, lowL1!!)
                        drawFlatHologramTower(theme, lowL2!!, animPhase)
                        drawFlatSolarArray(lowL3!!)
                        drawFlatUnderwaterDome(theme, lowL4!!, 18.dp.toPx())
                        drawFlatLightBridgeArch(theme, lowR1!!)
                        drawFlatQuantumLab(theme, lowR2!!, animPhase)
                        drawFlatSolarArray(lowR3!!)
                        drawFlatNeonTower(theme, lowR4!!)
                    }
                }
            }
        }

        IslandEra.ERA_6_MYTHIC_COSMOS -> {
            drawFlatPagoda(upLeft, Color(0xFF3E9C82), Color(0xFFFFD166), 1.10f)
            drawFlatCrystalSpire(theme, upLeftMid)
            drawFlatStarSparkle(upLeftBot)
            drawFlatRainbowArc(upRight, 26.dp.toPx())
            drawFlatSakuraTree(upRightMid, 1.0f)
            drawFlatCrystalSpire(theme, sideCenter)
            midLeftSlot?.let { drawFlatStarSparkle(it) }
            midRightSlot?.let { drawFlatCrystalSpire(theme, it) }
            if (lowerIsland != null) {
                drawFlatPagoda(lowL1!!, Color(0xFF5B4B9E), Color(0xFFFFD166), 1.02f)
                drawFlatCrystalSpire(theme, lowL2!!)
                drawFlatStarSparkle(lowL3!!)
                drawFlatLotusPond(lowL4!!, hasPinkLotus = true)
                drawFlatCrystalSpire(theme, lowR1!!)
                drawFlatSakuraTree(lowR2!!, 1.06f)
                drawFlatStarSparkle(lowR3!!)
                drawFlatPagoda(lowR4!!, Color(0xFF3E9C82), Color(0xFFFFD166), 0.94f)
            }
        }
    }
}

// =========================================================================
// HIGH-DETAIL 2.5D ILLUSTRATED LANDMARK PRIMITIVES
// =========================================================================

private fun DrawScope.drawFlatSheep(center: Offset) {
    drawOval(color = Color(0x281E380C), topLeft = Offset(center.x - 8.dp.toPx(), center.y + 1.dp.toPx()), size = Size(16.dp.toPx(), 5.dp.toPx()))
    // Legs
    drawLine(color = Color(0xFF3D3633), start = Offset(center.x - 4.dp.toPx(), center.y - 1.dp.toPx()), end = Offset(center.x - 4.dp.toPx(), center.y + 3.dp.toPx()), strokeWidth = 1.6.dp.toPx())
    drawLine(color = Color(0xFF3D3633), start = Offset(center.x + 3.dp.toPx(), center.y - 1.dp.toPx()), end = Offset(center.x + 3.dp.toPx(), center.y + 3.dp.toPx()), strokeWidth = 1.6.dp.toPx())
    // Fluffy wool body
    drawCircle(color = Color(0xFFFFFBF2), radius = 5.5.dp.toPx(), center = Offset(center.x - 2.dp.toPx(), center.y - 3.dp.toPx()))
    drawCircle(color = Color(0xFFFFFBF2), radius = 5.dp.toPx(), center = Offset(center.x + 3.dp.toPx(), center.y - 3.dp.toPx()))
    drawCircle(color = Color.White, radius = 4.5.dp.toPx(), center = Offset(center.x, center.y - 5.dp.toPx()))
    // Cute dark face
    drawCircle(color = Color(0xFF4A423E), radius = 3.2.dp.toPx(), center = Offset(center.x - 6.5.dp.toPx(), center.y - 4.dp.toPx()))
}

private fun DrawScope.drawFlatHayBale(center: Offset) {
    drawOval(color = Color(0x281E380C), topLeft = Offset(center.x - 10.dp.toPx(), center.y + 1.dp.toPx()), size = Size(20.dp.toPx(), 6.dp.toPx()))
    drawRoundRect(color = Color(0xFFE5B84B), topLeft = Offset(center.x - 9.dp.toPx(), center.y - 8.dp.toPx()), size = Size(18.dp.toPx(), 11.dp.toPx()), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
    drawCircle(color = Color(0xFFC99832), radius = 5.5.dp.toPx(), center = Offset(center.x + 5.dp.toPx(), center.y - 2.5.dp.toPx()))
    drawCircle(color = Color(0xFFF5D478), radius = 3.2.dp.toPx(), center = Offset(center.x + 5.dp.toPx(), center.y - 2.5.dp.toPx()))
    drawLine(color = Color(0xFFB88424), start = Offset(center.x - 4.dp.toPx(), center.y - 8.dp.toPx()), end = Offset(center.x - 4.dp.toPx(), center.y + 3.dp.toPx()), strokeWidth = 1.4.dp.toPx())
}

private fun DrawScope.drawFlatBeachUmbrella(baseCenter: Offset, stripeColor: Color) {
    drawOval(color = Color(0x3059411C), topLeft = Offset(baseCenter.x - 12.dp.toPx(), baseCenter.y - 2.dp.toPx()), size = Size(24.dp.toPx(), 7.dp.toPx()))
    drawLine(color = Color(0xFF8C5824), start = baseCenter, end = Offset(baseCenter.x + 2.dp.toPx(), baseCenter.y - 16.dp.toPx()), strokeWidth = 2.2.dp.toPx(), cap = StrokeCap.Round)
    drawArc(color = Color.White, startAngle = 180f, sweepAngle = 180f, useCenter = true, topLeft = Offset(baseCenter.x - 11.dp.toPx(), baseCenter.y - 23.dp.toPx()), size = Size(26.dp.toPx(), 16.dp.toPx()))
    drawArc(color = stripeColor, startAngle = 180f, sweepAngle = 55f, useCenter = true, topLeft = Offset(baseCenter.x - 11.dp.toPx(), baseCenter.y - 23.dp.toPx()), size = Size(26.dp.toPx(), 16.dp.toPx()))
    drawArc(color = stripeColor, startAngle = 305f, sweepAngle = 55f, useCenter = true, topLeft = Offset(baseCenter.x - 11.dp.toPx(), baseCenter.y - 23.dp.toPx()), size = Size(26.dp.toPx(), 16.dp.toPx()))
    drawCircle(color = Color(0xFFFFD166), radius = 2.dp.toPx(), center = Offset(baseCenter.x + 2.dp.toPx(), baseCenter.y - 23.dp.toPx()))
}

private fun DrawScope.drawFlatWaterwheelMill(baseCenter: Offset, animPhase: Float) {
    drawFlatCabin(Color(0xFF9C5221), baseCenter, 0.94f, animPhase)
    val wheelCenter = Offset(baseCenter.x + 15.dp.toPx(), baseCenter.y - 5.dp.toPx())
    val r = 8.dp.toPx()
    drawOval(color = Color(0xFF56C9F5), topLeft = Offset(wheelCenter.x - 10.dp.toPx(), wheelCenter.y + 2.dp.toPx()), size = Size(20.dp.toPx(), 7.dp.toPx()))
    drawCircle(color = Color(0xFF7D4E24), radius = r, center = wheelCenter, style = Stroke(width = 2.5.dp.toPx()))
    val rot = animPhase * 360f
    for (i in 0 until 4) {
        val rad = (i * 45f + rot) * PI / 180.0
        drawLine(
            color = Color(0xFF7D4E24),
            start = Offset(wheelCenter.x - (r * cos(rad)).toFloat(), wheelCenter.y - (r * sin(rad)).toFloat()),
            end = Offset(wheelCenter.x + (r * cos(rad)).toFloat(), wheelCenter.y + (r * sin(rad)).toFloat()),
            strokeWidth = 1.8.dp.toPx()
        )
    }
    drawCircle(color = Color(0xFFD99A52), radius = 2.4.dp.toPx(), center = wheelCenter)
}

private fun DrawScope.drawFlatSphinx(baseCenter: Offset) {
    drawOval(color = Color(0x2C5E3E14), topLeft = Offset(baseCenter.x - 16.dp.toPx(), baseCenter.y - 2.dp.toPx()), size = Size(32.dp.toPx(), 7.dp.toPx()))
    // Resting body & paws
    drawRoundRect(color = Color(0xFFE5B85B), topLeft = Offset(baseCenter.x - 14.dp.toPx(), baseCenter.y - 10.dp.toPx()), size = Size(28.dp.toPx(), 10.dp.toPx()), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
    // Nemes headdress & head
    val hood = Path().apply {
        moveTo(baseCenter.x - 13.dp.toPx(), baseCenter.y - 8.dp.toPx())
        lineTo(baseCenter.x - 9.dp.toPx(), baseCenter.y - 20.dp.toPx())
        lineTo(baseCenter.x - 1.dp.toPx(), baseCenter.y - 20.dp.toPx())
        lineTo(baseCenter.x + 3.dp.toPx(), baseCenter.y - 8.dp.toPx())
        close()
    }
    drawPath(path = hood, color = Color(0xFFD19B3E))
    drawCircle(color = Color(0xFFF5D17A), radius = 4.2.dp.toPx(), center = Offset(baseCenter.x - 5.dp.toPx(), baseCenter.y - 15.dp.toPx()))
}

private fun DrawScope.drawFlatCaravanTent(baseCenter: Offset) {
    drawOval(color = Color(0x285E3E14), topLeft = Offset(baseCenter.x - 14.dp.toPx(), baseCenter.y - 2.dp.toPx()), size = Size(28.dp.toPx(), 6.dp.toPx()))
    val tent = Path().apply {
        moveTo(baseCenter.x - 14.dp.toPx(), baseCenter.y)
        lineTo(baseCenter.x, baseCenter.y - 19.dp.toPx())
        lineTo(baseCenter.x + 14.dp.toPx(), baseCenter.y)
        close()
    }
    drawPath(path = tent, color = Color(0xFFFFF2D6))
    val stripe = Path().apply {
        moveTo(baseCenter.x - 6.dp.toPx(), baseCenter.y)
        lineTo(baseCenter.x, baseCenter.y - 19.dp.toPx())
        lineTo(baseCenter.x + 6.dp.toPx(), baseCenter.y)
        close()
    }
    drawPath(path = stripe, color = Color(0xFFC84B31))
    drawRoundRect(color = Color(0xFF4D240B), topLeft = Offset(baseCenter.x - 3.dp.toPx(), baseCenter.y - 8.dp.toPx()), size = Size(6.dp.toPx(), 8.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
}

private fun DrawScope.drawFlatSolarArray(center: Offset) {
    drawOval(color = Color(0x28102A42), topLeft = Offset(center.x - 14.dp.toPx(), center.y - 1.dp.toPx()), size = Size(28.dp.toPx(), 7.dp.toPx()))
    val panel = Path().apply {
        moveTo(center.x - 13.dp.toPx(), center.y)
        lineTo(center.x - 8.dp.toPx(), center.y - 12.dp.toPx())
        lineTo(center.x + 13.dp.toPx(), center.y - 12.dp.toPx())
        lineTo(center.x + 8.dp.toPx(), center.y)
        close()
    }
    drawPath(path = panel, color = Color(0xFF1565C0))
    drawPath(path = panel, color = Color(0xFF80D8FF), style = Stroke(width = 1.4.dp.toPx()))
    drawLine(color = Color(0x8880D8FF), start = Offset(center.x, center.y - 12.dp.toPx()), end = Offset(center.x - 2.dp.toPx(), center.y), strokeWidth = 1.dp.toPx())
    drawLine(color = Color(0x8880D8FF), start = Offset(center.x - 10.dp.toPx(), center.y - 6.dp.toPx()), end = Offset(center.x + 10.dp.toPx(), center.y - 6.dp.toPx()), strokeWidth = 1.dp.toPx())
}

private fun DrawScope.drawFlatStarSparkle(center: Offset) {
    val r = 9.dp.toPx()
    val star = Path().apply {
        moveTo(center.x, center.y - r)
        quadraticTo(center.x, center.y, center.x + r, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + r)
        quadraticTo(center.x, center.y, center.x - r, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - r)
        close()
    }
    drawPath(path = star, color = Color(0xFFFFE57F))
    drawCircle(color = Color.White, radius = 2.4.dp.toPx(), center = center)
}

private fun DrawScope.drawFlatTomatoPatch(center: Offset) {
    drawRoundRect(color = Color(0xFF7D4827), topLeft = Offset(center.x - 16.dp.toPx(), center.y - 9.dp.toPx()), size = Size(32.dp.toPx(), 18.dp.toPx()), cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx()))
    drawRoundRect(color = Color(0xFF9C5D34), topLeft = Offset(center.x - 14.dp.toPx(), center.y - 7.dp.toPx()), size = Size(28.dp.toPx(), 14.dp.toPx()), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
    listOf(-3.5f, 3.5f).forEach { dy ->
        listOf(-9f, 0f, 9f).forEach { dx ->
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
    // Fallen pink sakura petals on the ground!
    drawCircle(color = Color(0xFFFFB3D1), radius = 1.8.dp.toPx() * scale, center = Offset(baseCenter.x - r * 0.75f, baseCenter.y + 1.5.dp.toPx()))
    drawCircle(color = Color(0xFFFFD6E8), radius = 1.6.dp.toPx() * scale, center = Offset(baseCenter.x + r * 0.68f, baseCenter.y + 1.dp.toPx()))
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
    // Woven thatch roof stripes
    drawLine(color = Color(0x45FFF1D6), start = Offset(baseCenter.x - w * 0.34f, baseCenter.y - h * 0.56f), end = Offset(baseCenter.x + w * 0.30f, baseCenter.y - h * 0.56f), strokeWidth = 1.6.dp.toPx() * scale, cap = StrokeCap.Round)
    drawLine(color = Color(0x35FFF1D6), start = Offset(baseCenter.x - w * 0.24f, baseCenter.y - h * 0.74f), end = Offset(baseCenter.x + w * 0.20f, baseCenter.y - h * 0.74f), strokeWidth = 1.4.dp.toPx() * scale, cap = StrokeCap.Round)
    drawRoundRect(color = Color(0xFF4D240B), topLeft = Offset(baseCenter.x - w * 0.16f, baseCenter.y - h * 0.44f), size = Size(w * 0.32f, h * 0.44f), cornerRadius = CornerRadius(w * 0.16f, w * 0.16f))
    drawCircle(color = Color(0x88FFD166), radius = w * 0.07f, center = Offset(baseCenter.x, baseCenter.y - h * 0.20f))
}

private fun DrawScope.drawFlatCabin(roofColor: Color, baseCenter: Offset, scale: Float, animPhase: Float) {
    val w = 31.dp.toPx() * scale
    val h = 20.dp.toPx() * scale
    drawOval(color = Color(0x32213B0E), topLeft = Offset(baseCenter.x - w * 0.62f, baseCenter.y - 3.dp.toPx()), size = Size(w * 1.24f, 8.dp.toPx() * scale))
    val chimneyX = baseCenter.x + w * 0.28f
    drawRect(color = Color(0xFF8C5824), topLeft = Offset(chimneyX - 3.dp.toPx() * scale, baseCenter.y - h * 1.62f), size = Size(6.dp.toPx() * scale, 10.dp.toPx() * scale))
    val rise = (animPhase * 8f).dp.toPx() * scale
    drawCircle(color = Color.White.copy(alpha = 0.75f * (1f - animPhase * 0.5f)), radius = 3.2.dp.toPx() * scale, center = Offset(chimneyX + 2.dp.toPx() * scale, baseCenter.y - h * 1.82f - rise * 0.5f))
    drawCircle(color = Color.White.copy(alpha = 0.50f * (1f - animPhase * 0.5f)), radius = 4.4.dp.toPx() * scale, center = Offset(chimneyX + 5.dp.toPx() * scale, baseCenter.y - h * 2.15f - rise))

    drawRoundRect(color = Color(0xFFF6E6CC), topLeft = Offset(baseCenter.x - w * 0.46f, baseCenter.y - h), size = Size(w * 0.92f, h), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRect(color = Color(0xFFE0CAA8), topLeft = Offset(baseCenter.x + w * 0.16f, baseCenter.y - h), size = Size(w * 0.30f, h))
    val roofLeft = Path().apply {
        moveTo(baseCenter.x - w * 0.62f, baseCenter.y - h + 2.dp.toPx())
        lineTo(baseCenter.x, baseCenter.y - h * 1.80f)
        lineTo(baseCenter.x, baseCenter.y - h + 2.dp.toPx())
        close()
    }
    val roofRight = Path().apply {
        moveTo(baseCenter.x, baseCenter.y - h * 1.80f)
        lineTo(baseCenter.x + w * 0.62f, baseCenter.y - h + 2.dp.toPx())
        lineTo(baseCenter.x, baseCenter.y - h + 2.dp.toPx())
        close()
    }
    drawPath(path = roofLeft, color = roofColor)
    drawPath(path = roofRight, color = Color(roofColor.red * 0.80f, roofColor.green * 0.80f, roofColor.blue * 0.80f, 1f))
    // Crisp roof shingle lines
    drawLine(color = Color(0x35FFFFFF), start = Offset(baseCenter.x - w * 0.40f, baseCenter.y - h * 1.15f), end = Offset(baseCenter.x + w * 0.40f, baseCenter.y - h * 1.15f), strokeWidth = 1.2.dp.toPx())
    // Door with wood trim + glowing window with cross muntins!
    drawRoundRect(color = Color(0xFF6B3C1B), topLeft = Offset(baseCenter.x - w * 0.28f, baseCenter.y - h * 0.58f), size = Size(w * 0.24f, h * 0.58f), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawCircle(color = Color(0xFFFFD166), radius = 1.dp.toPx() * scale, center = Offset(baseCenter.x - w * 0.10f, baseCenter.y - h * 0.28f))
    val winLeft = baseCenter.x + w * 0.08f
    val winTop = baseCenter.y - h * 0.68f
    val winW = w * 0.25f
    val winH = h * 0.36f
    drawRoundRect(color = Color(0xFFFFD166), topLeft = Offset(winLeft, winTop), size = Size(winW, winH), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawLine(color = Color(0xFF8C5824), start = Offset(winLeft + winW / 2f, winTop), end = Offset(winLeft + winW / 2f, winTop + winH), strokeWidth = 1.dp.toPx())
    drawLine(color = Color(0xFF8C5824), start = Offset(winLeft, winTop + winH / 2f), end = Offset(winLeft + winW, winTop + winH / 2f), strokeWidth = 1.dp.toPx())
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
    // Fallen fruit at base of tree
    drawCircle(color = fruitColor, radius = 2.dp.toPx() * scale, center = Offset(baseCenter.x + r * 0.60f, baseCenter.y + 1.dp.toPx()))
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

private fun DrawScope.drawFlatHologramTower(theme: IslandWorldTheme, baseCenter: Offset, animPhase: Float) {
    val pulse = 0.72f + 0.28f * sin(animPhase * 2f * PI.toFloat())
    drawOval(color = Color(0x280E2C47), topLeft = Offset(baseCenter.x - 13.dp.toPx(), baseCenter.y - 3.dp.toPx()), size = Size(26.dp.toPx(), 7.dp.toPx()))
    // Sleek 2-tone titanium base tower
    drawRoundRect(color = Color(0xFF243B5E), topLeft = Offset(baseCenter.x - 8.dp.toPx(), baseCenter.y - 24.dp.toPx()), size = Size(16.dp.toPx(), 24.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    drawRoundRect(color = Color(0xFF395B8A), topLeft = Offset(baseCenter.x - 8.dp.toPx(), baseCenter.y - 24.dp.toPx()), size = Size(8.dp.toPx(), 24.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
    // Glowing neon emitter ribs
    for (i in 0 until 3) {
        val y = baseCenter.y - (6 + i * 6).dp.toPx()
        drawLine(color = theme.propSecondary, start = Offset(baseCenter.x - 6.dp.toPx(), y), end = Offset(baseCenter.x + 6.dp.toPx(), y), strokeWidth = 1.8.dp.toPx(), cap = StrokeCap.Round)
    }
    // Translucent holographic projection cone & pulsing orb
    val holoY = baseCenter.y - 34.dp.toPx()
    val beam = Path().apply {
        moveTo(baseCenter.x - 4.dp.toPx(), baseCenter.y - 24.dp.toPx())
        lineTo(baseCenter.x - 10.dp.toPx(), holoY)
        lineTo(baseCenter.x + 10.dp.toPx(), holoY)
        lineTo(baseCenter.x + 4.dp.toPx(), baseCenter.y - 24.dp.toPx())
        close()
    }
    drawPath(path = beam, color = theme.propSecondary.copy(alpha = 0.24f * pulse))
    drawCircle(color = theme.propSecondary.copy(alpha = 0.35f * pulse), radius = 8.dp.toPx(), center = Offset(baseCenter.x, holoY))
    drawCircle(color = Color(0xFFB8F8FF), radius = 4.2.dp.toPx(), center = Offset(baseCenter.x, holoY))
    drawOval(
        color = Color.White.copy(alpha = 0.75f * pulse),
        topLeft = Offset(baseCenter.x - 10.dp.toPx(), holoY - 3.dp.toPx()),
        size = Size(20.dp.toPx(), 6.dp.toPx()),
        style = Stroke(width = 1.4.dp.toPx())
    )
}

private fun DrawScope.drawFlatUnderwaterDome(theme: IslandWorldTheme, baseCenter: Offset, radius: Float) {
    drawOval(color = Color(0x2E0A3347), topLeft = Offset(baseCenter.x - radius * 1.1f, baseCenter.y - 3.dp.toPx()), size = Size(radius * 2.2f, 8.dp.toPx()))
    // Deep aqua interior biodome
    drawArc(color = Color(0xFF1496B5), startAngle = 180f, sweepAngle = 180f, useCenter = true, topLeft = Offset(baseCenter.x - radius, baseCenter.y - radius), size = Size(radius * 2f, radius * 2f))
    // Glowing inner coral/reef silhouette inside glass dome
    drawCircle(color = Color(0xFF4CE8D6), radius = radius * 0.28f, center = Offset(baseCenter.x - radius * 0.25f, baseCenter.y - radius * 0.24f))
    drawCircle(color = Color(0xFFFF85A1), radius = radius * 0.20f, center = Offset(baseCenter.x + radius * 0.24f, baseCenter.y - radius * 0.18f))
    // Glass dome ribs & bright specular reflection
    drawArc(color = Color(0xFFE0FAFF).copy(alpha = 0.85f), startAngle = 180f, sweepAngle = 180f, useCenter = false, topLeft = Offset(baseCenter.x - radius, baseCenter.y - radius), size = Size(radius * 2f, radius * 2f), style = Stroke(width = 2.2.dp.toPx()))
    drawArc(color = Color.White.copy(alpha = 0.72f), startAngle = 198f, sweepAngle = 48f, useCenter = false, topLeft = Offset(baseCenter.x - radius * 0.76f, baseCenter.y - radius * 0.76f), size = Size(radius * 1.52f, radius * 1.52f), style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round))
    // Steel pressure collar base
    drawRoundRect(color = Color(0xFF335773), topLeft = Offset(baseCenter.x - radius * 1.02f, baseCenter.y - 3.dp.toPx()), size = Size(radius * 2.04f, 5.dp.toPx()), cornerRadius = CornerRadius(2.5.dp.toPx(), 2.5.dp.toPx()))
    drawLine(color = theme.propSecondary, start = Offset(baseCenter.x - radius * 0.85f, baseCenter.y - 0.5.dp.toPx()), end = Offset(baseCenter.x + radius * 0.85f, baseCenter.y - 0.5.dp.toPx()), strokeWidth = 1.6.dp.toPx(), cap = StrokeCap.Round)
}

private fun DrawScope.drawFlatVerticalSolarGarden(theme: IslandWorldTheme, baseCenter: Offset) {
    drawOval(color = Color(0x28103824), topLeft = Offset(baseCenter.x - 14.dp.toPx(), baseCenter.y - 3.dp.toPx()), size = Size(28.dp.toPx(), 7.dp.toPx()))
    // 3 stepped white eco-terraces with lush green vertical foliage
    for (tier in 0 until 3) {
        val w = (22 - tier * 3.5f).dp.toPx()
        val y = baseCenter.y - (8 + tier * 9).dp.toPx()
        drawRoundRect(color = Color(0xFFF0F8FA), topLeft = Offset(baseCenter.x - w / 2f, y), size = Size(w, 8.dp.toPx()), cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()))
        // Sunlit foliage band spilling over each terrace
        drawRoundRect(color = theme.treeLight, topLeft = Offset(baseCenter.x - w * 0.44f, y + 4.5.dp.toPx()), size = Size(w * 0.88f, 3.8.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    }
    // Rooftop angled solar panel wing
    val roofY = baseCenter.y - 31.dp.toPx()
    drawRoundRect(color = Color(0xFF1B4B82), topLeft = Offset(baseCenter.x - 9.dp.toPx(), roofY), size = Size(18.dp.toPx(), 5.5.dp.toPx()), cornerRadius = CornerRadius(1.5.dp.toPx(), 1.5.dp.toPx()))
    drawLine(color = Color(0xFF80F5FF), start = Offset(baseCenter.x - 7.dp.toPx(), roofY + 2.7.dp.toPx()), end = Offset(baseCenter.x + 7.dp.toPx(), roofY + 2.7.dp.toPx()), strokeWidth = 1.2.dp.toPx())
}

private fun DrawScope.drawFlatQuantumLab(theme: IslandWorldTheme, baseCenter: Offset, animPhase: Float) {
    val pulse = 0.65f + 0.35f * cos(animPhase * 2f * PI.toFloat())
    drawOval(color = Color(0x2A102542), topLeft = Offset(baseCenter.x - 15.dp.toPx(), baseCenter.y - 3.dp.toPx()), size = Size(30.dp.toPx(), 7.dp.toPx()))
    // Wide hexagonal sleek lab chassis
    drawRoundRect(color = Color(0xFFDCEBF5), topLeft = Offset(baseCenter.x - 13.dp.toPx(), baseCenter.y - 14.dp.toPx()), size = Size(26.dp.toPx(), 14.dp.toPx()), cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()))
    drawRoundRect(color = Color(0xFF284366), topLeft = Offset(baseCenter.x - 10.dp.toPx(), baseCenter.y - 11.dp.toPx()), size = Size(20.dp.toPx(), 5.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    // Floating glowing quantum diamond core above lab
    val coreY = baseCenter.y - 24.dp.toPx()
    drawCircle(color = theme.propSecondary.copy(alpha = 0.28f * pulse), radius = 9.dp.toPx(), center = Offset(baseCenter.x, coreY))
    val diamond = Path().apply {
        moveTo(baseCenter.x, coreY - 7.dp.toPx())
        lineTo(baseCenter.x + 5.dp.toPx(), coreY)
        lineTo(baseCenter.x, coreY + 7.dp.toPx())
        lineTo(baseCenter.x - 5.dp.toPx(), coreY)
        close()
    }
    drawPath(path = diamond, color = theme.propSecondary)
    drawCircle(color = Color.White, radius = 2.2.dp.toPx(), center = Offset(baseCenter.x, coreY - 1.dp.toPx()))
}

private fun DrawScope.drawFlatLightBridgeArch(theme: IslandWorldTheme, baseCenter: Offset) {
    val w = 24.dp.toPx()
    val h = 18.dp.toPx()
    // Left & right futuristic pylons
    drawRoundRect(color = Color(0xFF334E6E), topLeft = Offset(baseCenter.x - w / 2f - 2.dp.toPx(), baseCenter.y - 12.dp.toPx()), size = Size(4.5.dp.toPx(), 12.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    drawRoundRect(color = Color(0xFF334E6E), topLeft = Offset(baseCenter.x + w / 2f - 2.5.dp.toPx(), baseCenter.y - 12.dp.toPx()), size = Size(4.5.dp.toPx(), 12.dp.toPx()), cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()))
    // Glowing neon light-arch ribbon
    drawArc(
        color = theme.propSecondary.copy(alpha = 0.42f),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = Offset(baseCenter.x - w / 2f, baseCenter.y - h - 4.dp.toPx()),
        size = Size(w, h * 1.4f),
        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
    )
    drawArc(
        color = Color(0xFFE0FCFF),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = Offset(baseCenter.x - w / 2f, baseCenter.y - h - 4.dp.toPx()),
        size = Size(w, h * 1.4f),
        style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round)
    )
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
        if (isCurrentActive) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(bottom = 2.dp)
                    .graphicsLayer { alpha = if (!isPopupActive) 1f else 0f }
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

/**
 * Per-island biome signboard archetypes so EVERY chapter's signboard matches its own unique island
 * biome & color palette (instead of sharing a single uniform signboard style per HSK level).
 */
private enum class SignboardBiomeStyle {
    MEADOW_WOOD,
    BAMBOO_JADE,
    COASTAL_DRIFTWOOD,
    ORCHARD_GARDEN,
    SAKURA_BLOSSOM,
    SNOW_ALPINE,
    DESERT_SANDSTONE,
    PREHISTORIC_MEGALITH,
    IMPERIAL_PAGODA,
    STEAMPUNK_BRASS,
    CYBER_HOLO,
    UNDERWATER_BIODOME,
    COSMIC_CELESTIAL
}

private fun resolveSignboardStyle(theme: IslandWorldTheme): SignboardBiomeStyle {
    val n = theme.islandName.lowercase()
    return when {
        n.contains("salju") || n.contains("es") || n.contains("pinus") -> SignboardBiomeStyle.SNOW_ALPINE
        n.contains("sakura") || n.contains("bunga") || n.contains("kembang") || n.contains("cinta") || n.contains("musim") -> SignboardBiomeStyle.SAKURA_BLOSSOM
        n.contains("bambu") || n.contains("teratai") || n.contains("panda") || n.contains("bonsai") || n.contains("kaligrafi") -> SignboardBiomeStyle.BAMBOO_JADE
        n.contains("tomat") || n.contains("buah") || n.contains("kebun") || n.contains("sawah") || n.contains("rempah") || n.contains("kincir") || n.contains("gizi") -> SignboardBiomeStyle.ORCHARD_GARDEN
        n.contains("bawah laut") || n.contains("akuatik") || n.contains("koral") || n.contains("samudra") || n.contains("terumbu") -> SignboardBiomeStyle.UNDERWATER_BIODOME
        n.contains("gurun") || n.contains("sphinx") || n.contains("kafilah") || n.contains("savana") || n.contains("matahari") || n.contains("surya") && theme.era.hskLevel <= 3 -> SignboardBiomeStyle.DESERT_SANDSTONE
        n.contains("teluk") || n.contains("pantai") || n.contains("dermaga") || n.contains("perahu") || n.contains("sungai") || n.contains("nelayan") || n.contains("mercusuar") || n.contains("galleon") || n.contains("kanal") || n.contains("jung") || n.contains("marina") -> SignboardBiomeStyle.COASTAL_DRIFTWOOD
        n.contains("zeppelin") || n.contains("roda gigi") || n.contains("uap") || n.contains("tembaga") || n.contains("kuningan") || n.contains("kronometer") || n.contains("jam") || n.contains("lokomotif") || n.contains("observatorium") || n.contains("tesla") -> SignboardBiomeStyle.STEAMPUNK_BRASS
        n.contains("neon") || n.contains("hologram") || n.contains("kuantum") || n.contains("siber") || n.contains("digital") || n.contains("robot") || n.contains("roket") || n.contains("orbit") || n.contains("antariksa") || n.contains("matriks") || n.contains("plasma") || n.contains("fusi") || n.contains("surya") || n.contains("kaca") || n.contains("futuristik") || n.contains("maglev") || n.contains("drone") || n.contains("satelit") -> SignboardBiomeStyle.CYBER_HOLO
        n.contains("kosmik") || n.contains("nebula") || n.contains("galaksi") || n.contains("bintang") || n.contains("bioluminesensi") || n.contains("dimensi") || n.contains("surgawi") || n.contains("awan melayang") -> SignboardBiomeStyle.COSMIC_CELESTIAL
        n.contains("kuil") || n.contains("istana") || n.contains("paviliun") || n.contains("gerbang") || n.contains("benteng") || n.contains("dinasti") || n.contains("lonceng") || n.contains("opera") || n.contains("giok") || n.contains("porselen") || n.contains("naga") -> SignboardBiomeStyle.IMPERIAL_PAGODA
        n.contains("gua") || n.contains("megalit") || n.contains("purba") || n.contains("fosil") || n.contains("totem") || n.contains("api") || n.contains("rawa") || n.contains("kawah") || n.contains("perunggu") || n.contains("akar") -> SignboardBiomeStyle.PREHISTORIC_MEGALITH
        else -> when (theme.era) {
            IslandEra.ERA_1_NATURAL_DAWN -> SignboardBiomeStyle.MEADOW_WOOD
            IslandEra.ERA_2_ANCIENT_PREHISTORIC -> SignboardBiomeStyle.PREHISTORIC_MEGALITH
            IslandEra.ERA_3_CLASSICAL_WONDERS -> SignboardBiomeStyle.IMPERIAL_PAGODA
            IslandEra.ERA_4_STEAMPUNK_MARITIME -> SignboardBiomeStyle.STEAMPUNK_BRASS
            IslandEra.ERA_5_FUTURISTIC_NEON -> SignboardBiomeStyle.CYBER_HOLO
            IslandEra.ERA_6_MYTHIC_COSMOS -> SignboardBiomeStyle.COSMIC_CELESTIAL
        }
    }
}

/**
 * 2.5D Flat-Vector Thematic Island Signboard / Billboard standing at the entrance of each chapter island.
 * Dynamically adapts its frame, 3D rim, board face, support posts, roof/corner ornaments, and grounded
 * soil/turf mounds to EACH individual island's biome & [IslandWorldTheme] palette.
 */
@Composable
fun IslandChapterSignboard(
    unitNumber: Int,
    bannerTitle: String,
    subtitle: String,
    theme: IslandWorldTheme,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val style = remember(theme.unitNumber, theme.islandName) { resolveSignboardStyle(theme) }

    val isDarkFace = style == SignboardBiomeStyle.STEAMPUNK_BRASS ||
        style == SignboardBiomeStyle.CYBER_HOLO ||
        style == SignboardBiomeStyle.UNDERWATER_BIODOME ||
        style == SignboardBiomeStyle.COSMIC_CELESTIAL

    val frameColor = when (style) {
        SignboardBiomeStyle.MEADOW_WOOD -> Color(0xFF9C6231)
        SignboardBiomeStyle.BAMBOO_JADE -> Color(0xFF2E8547)
        SignboardBiomeStyle.COASTAL_DRIFTWOOD -> Color(0xFFB08354)
        SignboardBiomeStyle.ORCHARD_GARDEN -> Color(0xFFD14B32)
        SignboardBiomeStyle.SAKURA_BLOSSOM -> Color(0xFF8C3B56)
        SignboardBiomeStyle.SNOW_ALPINE -> Color(0xFF4C6E8F)
        SignboardBiomeStyle.DESERT_SANDSTONE -> Color(0xFFB57226)
        SignboardBiomeStyle.PREHISTORIC_MEGALITH -> Color(0xFF7A5E46)
        SignboardBiomeStyle.IMPERIAL_PAGODA -> Color(0xFFB52B27)
        SignboardBiomeStyle.STEAMPUNK_BRASS -> Color(0xFFB86E32)
        SignboardBiomeStyle.CYBER_HOLO -> theme.bannerAccent
        SignboardBiomeStyle.UNDERWATER_BIODOME -> Color(0xFF28B8C7)
        SignboardBiomeStyle.COSMIC_CELESTIAL -> Color(0xFFE8B948)
    }
    val rimColor = when (style) {
        SignboardBiomeStyle.MEADOW_WOOD -> Color(0xFF6B3E19)
        SignboardBiomeStyle.BAMBOO_JADE -> Color(0xFF1A572B)
        SignboardBiomeStyle.COASTAL_DRIFTWOOD -> Color(0xFF7A5632)
        SignboardBiomeStyle.ORCHARD_GARDEN -> Color(0xFF8F2817)
        SignboardBiomeStyle.SAKURA_BLOSSOM -> Color(0xFF591F33)
        SignboardBiomeStyle.SNOW_ALPINE -> Color(0xFF2E4761)
        SignboardBiomeStyle.DESERT_SANDSTONE -> Color(0xFF7A4810)
        SignboardBiomeStyle.PREHISTORIC_MEGALITH -> Color(0xFF4F3B2B)
        SignboardBiomeStyle.IMPERIAL_PAGODA -> Color(0xFF7A1714)
        SignboardBiomeStyle.STEAMPUNK_BRASS -> Color(0xFF754016)
        SignboardBiomeStyle.CYBER_HOLO -> theme.bannerMid
        SignboardBiomeStyle.UNDERWATER_BIODOME -> Color(0xFF0E5C6E)
        SignboardBiomeStyle.COSMIC_CELESTIAL -> Color(0xFF9E6E14)
    }
    val boardFaceColor = when (style) {
        SignboardBiomeStyle.MEADOW_WOOD -> Color(0xFFF6DFB0)         // Warm honey oak wood
        SignboardBiomeStyle.BAMBOO_JADE -> Color(0xFFD8F5E3)         // Fresh celadon mint
        SignboardBiomeStyle.COASTAL_DRIFTWOOD -> Color(0xFFD2F4FA)   // Bright turquoise aqua
        SignboardBiomeStyle.ORCHARD_GARDEN -> Color(0xFFFFE2D4)      // Warm terracotta peach
        SignboardBiomeStyle.SAKURA_BLOSSOM -> Color(0xFFFFE0EC)      // Soft sakura pink
        SignboardBiomeStyle.SNOW_ALPINE -> Color(0xFFD9EEFF)         // Crisp icy blue
        SignboardBiomeStyle.DESERT_SANDSTONE -> Color(0xFFF7D98C)    // Golden sandstone tablet
        SignboardBiomeStyle.PREHISTORIC_MEGALITH -> Color(0xFFEBD8C0) // Carved stone ochre
        SignboardBiomeStyle.IMPERIAL_PAGODA -> Color(0xFFFFF0C2)     // Warm imperial gold-ivory
        SignboardBiomeStyle.STEAMPUNK_BRASS -> Color(0xFF154740)     // Deep steampunk teal
        SignboardBiomeStyle.CYBER_HOLO -> Color(0xFF112645)          // Deep cyber-navy holo
        SignboardBiomeStyle.UNDERWATER_BIODOME -> Color(0xFF0E3D52)  // Deep marine aqua glass
        SignboardBiomeStyle.COSMIC_CELESTIAL -> Color(0xFF26174A)    // Deep cosmic midnight indigo
    }
    val postMainColor = when (style) {
        SignboardBiomeStyle.MEADOW_WOOD -> Color(0xFF7D4B22)
        SignboardBiomeStyle.BAMBOO_JADE -> Color(0xFF3E9E58)
        SignboardBiomeStyle.COASTAL_DRIFTWOOD -> Color(0xFF966D42)
        SignboardBiomeStyle.ORCHARD_GARDEN -> Color(0xFF9E3B26)
        SignboardBiomeStyle.SAKURA_BLOSSOM -> Color(0xFF6E2B42)
        SignboardBiomeStyle.SNOW_ALPINE -> Color(0xFF4F6B85)
        SignboardBiomeStyle.DESERT_SANDSTONE -> Color(0xFF9C601D)
        SignboardBiomeStyle.PREHISTORIC_MEGALITH -> Color(0xFF69503C)
        SignboardBiomeStyle.IMPERIAL_PAGODA -> Color(0xFF9E211E)
        SignboardBiomeStyle.STEAMPUNK_BRASS -> Color(0xFF9E5A27)
        SignboardBiomeStyle.CYBER_HOLO -> theme.bannerMid
        SignboardBiomeStyle.UNDERWATER_BIODOME -> Color(0xFF196E82)
        SignboardBiomeStyle.COSMIC_CELESTIAL -> Color(0xFF4C3385)
    }
    val titleColor = if (isDarkFace) Color.White else DeepNavy
    val badgeBg = if (isDarkFace) theme.bannerAccent.copy(alpha = 0.24f) else frameColor.copy(alpha = 0.16f)
    val badgeText = if (isDarkFace) theme.bannerAccent else rimColor
    val hasTallRoof = style == SignboardBiomeStyle.IMPERIAL_PAGODA || style == SignboardBiomeStyle.SNOW_ALPINE || style == SignboardBiomeStyle.DESERT_SANDSTONE

    Box(
        modifier = modifier
            .fillMaxWidth(0.76f)
            .padding(top = 2.dp)
            .bouncyClick(scaleDown = 0.96f, onClick = onClick)
    ) {
        // Architectural Signboard Background: cached via drawWithCache (zero per-frame Path allocations!)
        Spacer(
            modifier = Modifier
                .matchParentSize()
                .drawWithCache {
                    val w = size.width
                    val h = size.height
                    val postHeight = 32.dp.toPx()
                    val topRoofSpace = if (hasTallRoof) 12.dp.toPx() else 5.dp.toPx()
                    val boardTop = topRoofSpace
                    val boardBottom = h - postHeight
                    val boardH = (boardBottom - boardTop).coerceAtLeast(42.dp.toPx())
                    val corner = 15.dp.toPx()

                    // Pre-allocate biome roof / ornament Paths once per size!
                    val pagodaRoofPath = if (style == SignboardBiomeStyle.IMPERIAL_PAGODA) {
                        Path().apply {
                            moveTo(4.dp.toPx(), boardTop + 6.dp.toPx())
                            quadraticTo(w * 0.12f, 0f, w * 0.22f, 2.dp.toPx())
                            lineTo(w * 0.78f, 2.dp.toPx())
                            quadraticTo(w * 0.88f, 0f, w - 4.dp.toPx(), boardTop + 6.dp.toPx())
                            lineTo(w - 14.dp.toPx(), boardTop + 12.dp.toPx())
                            lineTo(14.dp.toPx(), boardTop + 12.dp.toPx())
                            close()
                        }
                    } else null

                    val snowDriftPath = if (style == SignboardBiomeStyle.SNOW_ALPINE) {
                        Path().apply {
                            moveTo(14.dp.toPx(), boardTop + 3.dp.toPx())
                            quadraticTo(w * 0.22f, boardTop - 8.dp.toPx(), w * 0.38f, boardTop + 1.dp.toPx())
                            quadraticTo(w * 0.56f, boardTop - 7.dp.toPx(), w * 0.74f, boardTop + 2.dp.toPx())
                            quadraticTo(w * 0.86f, boardTop - 5.dp.toPx(), w - 14.dp.toPx(), boardTop + 3.dp.toPx())
                            quadraticTo(w * 0.82f, boardTop + 8.dp.toPx(), w * 0.68f, boardTop + 4.dp.toPx())
                            quadraticTo(w * 0.45f, boardTop + 9.dp.toPx(), w * 0.26f, boardTop + 4.dp.toPx())
                            close()
                        }
                    } else null

                    val cornerOffsets = listOf(
                        Offset(9.dp.toPx(), boardTop + 9.dp.toPx()),
                        Offset(w - 9.dp.toPx(), boardTop + 9.dp.toPx()),
                        Offset(9.dp.toPx(), boardBottom - 9.dp.toPx()),
                        Offset(w - 9.dp.toPx(), boardBottom - 9.dp.toPx())
                    )

                    val megalithDiamonds = if (style == SignboardBiomeStyle.PREHISTORIC_MEGALITH) {
                        val d = 3.2.dp.toPx()
                        cornerOffsets.map { pt ->
                            Path().apply {
                                moveTo(pt.x, pt.y - d); lineTo(pt.x + d, pt.y)
                                lineTo(pt.x, pt.y + d); lineTo(pt.x - d, pt.y); close()
                            }
                        }
                    } else emptyList()

                    val pagodaBorderStroke = Stroke(width = 1.4.dp.toPx())

                    onDrawBehind {
                        // 1. Tall Visible Twin Support Posts (26-30dp clear shaft) firmly planted into island ground!
                        val postW = 11.dp.toPx()
                        val leftPostX = w * 0.18f
                        val rightPostX = w * 0.82f - postW
                        val postHighlight = when (style) {
                            SignboardBiomeStyle.CYBER_HOLO, SignboardBiomeStyle.UNDERWATER_BIODOME -> theme.bannerAccent
                            SignboardBiomeStyle.COSMIC_CELESTIAL -> Color(0xFFFFD875)
                            else -> Color.White.copy(alpha = 0.28f)
                        }
                        listOf(leftPostX, rightPostX).forEach { px ->
                            val footCenterX = px + postW / 2f
                            val footY = h - 4.dp.toPx()

                            drawOval(
                                color = Color(0x3C0E2918),
                                topLeft = Offset(footCenterX - 18.dp.toPx(), footY - 2.dp.toPx()),
                                size = Size(36.dp.toPx(), 7.dp.toPx())
                            )
                            drawRoundRect(
                                color = postMainColor,
                                topLeft = Offset(px, boardBottom - 4.dp.toPx()),
                                size = Size(postW, postHeight + 2.dp.toPx()),
                                cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
                            )
                            drawLine(
                                color = postHighlight,
                                start = Offset(px + 2.6.dp.toPx(), boardBottom - 1.dp.toPx()),
                                end = Offset(px + 2.6.dp.toPx(), h - 6.dp.toPx()),
                                strokeWidth = 1.8.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                            if (style == SignboardBiomeStyle.BAMBOO_JADE) {
                                for (ry in listOf(boardBottom + 8.dp.toPx(), boardBottom + 18.dp.toPx())) {
                                    drawLine(
                                        color = Color(0xFF1A572B),
                                        start = Offset(px - 1.5.dp.toPx(), ry),
                                        end = Offset(px + postW + 1.5.dp.toPx(), ry),
                                        strokeWidth = 2.dp.toPx(),
                                        cap = StrokeCap.Round
                                    )
                                }
                            }
                            drawOval(
                                color = theme.landDark,
                                topLeft = Offset(footCenterX - 15.dp.toPx(), footY - 5.dp.toPx()),
                                size = Size(30.dp.toPx(), 9.dp.toPx())
                            )
                            drawOval(
                                color = theme.landTop,
                                topLeft = Offset(footCenterX - 13.dp.toPx(), footY - 6.5.dp.toPx()),
                                size = Size(26.dp.toPx(), 7.5.dp.toPx())
                            )
                            drawCircle(
                                color = if (style == SignboardBiomeStyle.SNOW_ALPINE) Color.White else theme.treeLight,
                                radius = 4.2.dp.toPx(),
                                center = Offset(footCenterX - 9.dp.toPx(), footY - 4.5.dp.toPx())
                            )
                            drawCircle(
                                color = theme.cliffLight,
                                radius = 2.6.dp.toPx(),
                                center = Offset(footCenterX + 10.dp.toPx(), footY - 2.5.dp.toPx())
                            )
                        }

                        // 2. Top Roof Crowns for Pagoda / Desert biomes
                        if (pagodaRoofPath != null) {
                            drawPath(path = pagodaRoofPath, color = theme.bannerMid)
                            drawLine(
                                color = theme.bannerAccent,
                                start = Offset(w * 0.20f, 3.dp.toPx()),
                                end = Offset(w * 0.80f, 3.dp.toPx()),
                                strokeWidth = 2.4.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        } else if (style == SignboardBiomeStyle.DESERT_SANDSTONE) {
                            drawRoundRect(
                                color = theme.cliffLight,
                                topLeft = Offset(w * 0.34f, 3.dp.toPx()),
                                size = Size(w * 0.32f, 10.dp.toPx()),
                                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                            )
                            drawCircle(
                                color = theme.bannerAccent,
                                radius = 4.5.dp.toPx(),
                                center = Offset(w * 0.50f, 6.dp.toPx())
                            )
                        }

                        // 3. 3D Bottom Rim Shadow Slab + Outer Frame + Inner Board Face
                        drawRoundRect(
                            color = rimColor,
                            topLeft = Offset(0f, boardTop + 5.dp.toPx()),
                            size = Size(w, boardH),
                            cornerRadius = CornerRadius(corner, corner)
                        )
                        drawRoundRect(
                            color = frameColor,
                            topLeft = Offset(0f, boardTop),
                            size = Size(w, boardH),
                            cornerRadius = CornerRadius(corner, corner)
                        )
                        val inset = 3.5.dp.toPx()
                        drawRoundRect(
                            color = boardFaceColor,
                            topLeft = Offset(inset, boardTop + inset),
                            size = Size(w - inset * 2f, boardH - inset * 2f),
                            cornerRadius = CornerRadius(corner - 3.dp.toPx(), corner - 3.dp.toPx())
                        )

                        // 4. Per-Biome Corner & Roof Craft Ornaments
                        when (style) {
                            SignboardBiomeStyle.MEADOW_WOOD -> {
                                val grain = Color(0xFFD9B277).copy(alpha = 0.55f)
                                drawLine(grain, Offset(12.dp.toPx(), boardTop + boardH * 0.36f), Offset(w - 12.dp.toPx(), boardTop + boardH * 0.36f), strokeWidth = 1.2.dp.toPx())
                                drawLine(grain, Offset(12.dp.toPx(), boardTop + boardH * 0.70f), Offset(w - 12.dp.toPx(), boardTop + boardH * 0.70f), strokeWidth = 1.2.dp.toPx())
                                val nailColor = Color(0xFFE0A44B)
                                cornerOffsets.forEach { drawCircle(color = nailColor, radius = 2.3.dp.toPx(), center = it) }
                                drawOval(color = theme.treeDark, topLeft = Offset(14.dp.toPx(), boardTop - 4.dp.toPx()), size = Size(12.dp.toPx(), 6.dp.toPx()))
                                drawOval(color = theme.treeLight, topLeft = Offset(23.dp.toPx(), boardTop - 3.dp.toPx()), size = Size(10.dp.toPx(), 5.dp.toPx()))
                            }

                            SignboardBiomeStyle.BAMBOO_JADE -> {
                                for (fx in listOf(0.25f, 0.50f, 0.75f)) {
                                    drawLine(theme.treeLight, Offset(w * fx, boardTop), Offset(w * fx, boardTop + 4.dp.toPx()), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
                                    drawLine(theme.treeLight, Offset(w * fx, boardBottom - 4.dp.toPx()), Offset(w * fx, boardBottom), strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round)
                                }
                                drawOval(color = theme.treeLight, topLeft = Offset(w - 30.dp.toPx(), boardTop - 4.dp.toPx()), size = Size(13.dp.toPx(), 5.5.dp.toPx()))
                                drawOval(color = Color(0xFFFF8FAB), topLeft = Offset(18.dp.toPx(), boardTop - 3.5.dp.toPx()), size = Size(9.dp.toPx(), 6.dp.toPx()))
                            }

                            SignboardBiomeStyle.COASTAL_DRIFTWOOD -> {
                                val rope = Color(0xFFD9A05B)
                                cornerOffsets.forEach { drawCircle(color = rope, radius = 2.8.dp.toPx(), center = it) }
                                drawArc(
                                    color = theme.propPrimary,
                                    startAngle = 180f,
                                    sweepAngle = 180f,
                                    useCenter = true,
                                    topLeft = Offset(w - 34.dp.toPx(), boardTop - 5.dp.toPx()),
                                    size = Size(16.dp.toPx(), 12.dp.toPx())
                                )
                            }

                            SignboardBiomeStyle.ORCHARD_GARDEN -> {
                                drawCircle(color = theme.propPrimary, radius = 5.dp.toPx(), center = Offset(22.dp.toPx(), boardTop + 1.dp.toPx()))
                                drawCircle(color = theme.bannerAccent, radius = 4.dp.toPx(), center = Offset(31.dp.toPx(), boardTop + 2.dp.toPx()))
                                drawOval(color = theme.treeLight, topLeft = Offset(19.dp.toPx(), boardTop - 5.dp.toPx()), size = Size(11.dp.toPx(), 4.5.dp.toPx()))
                            }

                            SignboardBiomeStyle.SAKURA_BLOSSOM -> {
                                listOf(Offset(20.dp.toPx(), boardTop + 2.dp.toPx()), Offset(w - 20.dp.toPx(), boardBottom - 2.dp.toPx())).forEach { c ->
                                    for (i in 0 until 5) {
                                        val a = (i * 72.0) * PI / 180.0
                                        drawCircle(
                                            color = Color(0xFFFFA8C5),
                                            radius = 3.2.dp.toPx(),
                                            center = Offset(c.x + (cos(a) * 3.8.dp.toPx()).toFloat(), c.y + (sin(a) * 3.8.dp.toPx()).toFloat())
                                        )
                                    }
                                    drawCircle(color = Color(0xFFFFE066), radius = 2.dp.toPx(), center = c)
                                }
                            }

                            SignboardBiomeStyle.SNOW_ALPINE -> {
                                snowDriftPath?.let { drawPath(path = it, color = Color.White) }
                                drawCircle(color = Color(0xFFB3E5FC), radius = 2.5.dp.toPx(), center = Offset(w - 11.dp.toPx(), boardBottom - 10.dp.toPx()))
                            }

                            SignboardBiomeStyle.DESERT_SANDSTONE -> {
                                val gemColor = theme.bannerAccent
                                cornerOffsets.forEach { drawCircle(color = gemColor, radius = 2.6.dp.toPx(), center = it) }
                            }

                            SignboardBiomeStyle.PREHISTORIC_MEGALITH -> {
                                val totemColor = theme.propPrimary
                                megalithDiamonds.forEach { drawPath(path = it, color = totemColor) }
                            }

                            SignboardBiomeStyle.IMPERIAL_PAGODA -> {
                                val gInset = 6.5.dp.toPx()
                                drawRoundRect(
                                    color = theme.bannerAccent.copy(alpha = 0.72f),
                                    topLeft = Offset(gInset, boardTop + gInset),
                                    size = Size(w - gInset * 2f, boardH - gInset * 2f),
                                    cornerRadius = CornerRadius(corner - 5.dp.toPx(), corner - 5.dp.toPx()),
                                    style = pagodaBorderStroke
                                )
                            }

                            SignboardBiomeStyle.STEAMPUNK_BRASS -> {
                                val rivetColor = theme.bannerAccent
                                cornerOffsets.forEach { drawCircle(color = rivetColor, radius = 2.6.dp.toPx(), center = it) }
                                val gearC = Offset(w - 16.dp.toPx(), boardTop + 2.dp.toPx())
                                drawCircle(color = Color(0xFFD99A2B), radius = 7.dp.toPx(), center = gearC)
                                drawCircle(color = boardFaceColor, radius = 3.dp.toPx(), center = gearC)
                            }

                            SignboardBiomeStyle.CYBER_HOLO -> {
                                val circuit = theme.bannerAccent.copy(alpha = 0.80f)
                                drawLine(circuit, Offset(12.dp.toPx(), boardTop + 7.dp.toPx()), Offset(34.dp.toPx(), boardTop + 7.dp.toPx()), strokeWidth = 1.6.dp.toPx(), cap = StrokeCap.Round)
                                drawLine(circuit, Offset(w - 34.dp.toPx(), boardBottom - 7.dp.toPx()), Offset(w - 12.dp.toPx(), boardBottom - 7.dp.toPx()), strokeWidth = 1.6.dp.toPx(), cap = StrokeCap.Round)
                                drawCircle(color = Color.White, radius = 2.5.dp.toPx(), center = Offset(37.dp.toPx(), boardTop + 7.dp.toPx()))
                                drawCircle(color = Color.White, radius = 2.5.dp.toPx(), center = Offset(w - 37.dp.toPx(), boardBottom - 7.dp.toPx()))
                            }

                            SignboardBiomeStyle.UNDERWATER_BIODOME -> {
                                drawCircle(color = Color(0x887FFFD4), radius = 4.dp.toPx(), center = Offset(18.dp.toPx(), boardTop + 3.dp.toPx()))
                                drawCircle(color = Color(0xAA7FFFD4), radius = 2.5.dp.toPx(), center = Offset(26.dp.toPx(), boardTop - 2.dp.toPx()))
                                drawCircle(color = Color(0xFFFF85A1), radius = 3.2.dp.toPx(), center = Offset(w - 18.dp.toPx(), boardBottom - 4.dp.toPx()))
                            }

                            SignboardBiomeStyle.COSMIC_CELESTIAL -> {
                                val starColor = Color(0xFFFFE082)
                                val r = 4.dp.toPx()
                                cornerOffsets.forEach { pt ->
                                    drawLine(starColor, Offset(pt.x - r, pt.y), Offset(pt.x + r, pt.y), strokeWidth = 1.5.dp.toPx(), cap = StrokeCap.Round)
                                    drawLine(starColor, Offset(pt.x, pt.y - r), Offset(pt.x, pt.y + r), strokeWidth = 1.5.dp.toPx(), cap = StrokeCap.Round)
                                }
                            }
                        }
                    }
                }
        )

        // Foreground Signboard Content: Clean 2-line layout (ONLY Bab Number + Short Theme!)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 15.dp,
                    end = 12.dp,
                    top = if (hasTallRoof) 20.dp else 13.dp,
                    bottom = 42.dp // Leaves full 28dp clear space below board so twin posts shine clearly!
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = badgeBg
                ) {
                    Text(
                        text = "BAB $unitNumber",
                        fontFamily = NunitoFontFamily,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.8.sp,
                        color = badgeText,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = bannerTitle,
                    fontFamily = NunitoFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = titleColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Compact Guidebook Badge harmonized with this island's biome palette
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(badgeBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_book),
                    contentDescription = "Panduan Bab",
                    tint = badgeText,
                    modifier = Modifier.size(17.dp)
                )
            }
        }
    }
}
