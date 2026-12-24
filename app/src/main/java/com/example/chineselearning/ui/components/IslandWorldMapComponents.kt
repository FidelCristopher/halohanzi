package com.example.chineselearning.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Six progressive evolutionary eras across the HaloHanzi Island Archipelago (HSK 1 - HSK 6).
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
 * Complete visual theme & metadata for a single unique chapter island.
 * Supports automatic upgrade to an illustrated island backdrop (`island_bab_X.webp`)
 * while providing a rich era-specific procedural biome fallback when the asset is not yet bundled.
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
    val skyTop: Color,
    val oceanMid: Color,
    val oceanDeep: Color,
    val shallowWater: Color,
    val landPrimary: Color,
    val landSecondary: Color,
    val cliffColor: Color,
    val trailColor: Color,
    val nodePrimary: Color,
    val nodeRim: Color,
    val activeCalloutBorder: Color,
    val particleColor: Color,
    @DrawableRes val islandBackdropRes: Int? = null
)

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
        fallbackTitle: String = "Pulau Bab $unitNumber",
        @DrawableRes backdropRes: Int? = null
    ): IslandWorldTheme {
        val era = eraForUnit(unitNumber)
        val name = curatedIslandNames[unitNumber] ?: "Pulau $fallbackTitle"
        // Subtle per-chapter hue variation index so neighboring islands feel distinct
        val variant = unitNumber % 3

        return when (era) {
            IslandEra.ERA_1_NATURAL_DAWN -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
                bannerStart = Color(0xFF1F4A14),
                bannerMid = Color(0xFF285C1B),
                bannerEnd = Color(0xFF347323),
                bannerAccent = Color(0xFFA8F060),
                bannerSubtitleColor = Color(0xFFD5E9CE),
                skyTop = if (variant == 0) Color(0xFFE7F7DE) else if (variant == 1) Color(0xFFE1F5EE) else Color(0xFFEAF7D8),
                oceanMid = if (variant == 0) Color(0xFFC5ECD6) else if (variant == 1) Color(0xFFBBE7EE) else Color(0xFFCDEEC8),
                oceanDeep = Color(0xFF9AD9C8),
                shallowWater = Color(0x887EE8F2),
                landPrimary = if (variant == 0) Color(0xFF83D44E) else if (variant == 1) Color(0xFF74CC58) else Color(0xFF8FD952),
                landSecondary = Color(0xFF5FB539),
                cliffColor = Color(0xFFC78A52),
                trailColor = Color(0xFFF6EAD0),
                nodePrimary = Color(0xFF4B9F1B),
                nodeRim = Color(0xFF2C6B0D),
                activeCalloutBorder = Color(0xFF6BBF3B),
                particleColor = Color(0xFFFFF59D),
                islandBackdropRes = backdropRes
            )

            IslandEra.ERA_2_ANCIENT_PREHISTORIC -> IslandWorldTheme(
                unitNumber = unitNumber,
                islandName = name,
                era = era,
                bannerStart = Color(0xFF5A3114),
                bannerMid = Color(0xFF73401B),
                bannerEnd = Color(0xFF8A4F22),
                bannerAccent = Color(0xFFFFCF6E),
                bannerSubtitleColor = Color(0xFFF2DEC8),
                skyTop = if (variant == 0) Color(0xFFFAF0DC) else Color(0xFFF5EBD2),
                oceanMid = if (variant == 0) Color(0xFFDCEBC9) else Color(0xFFD4E6C8),
                oceanDeep = Color(0xFFB5D4B2),
                shallowWater = Color(0x8899DFC4),
                landPrimary = if (variant == 0) Color(0xFF91C24C) else Color(0xFFA4BE4C),
                landSecondary = Color(0xFF739E38),
                cliffColor = Color(0xFFB86B3B),
                trailColor = Color(0xFFF3E0BE),
                nodePrimary = Color(0xFFD97724),
                nodeRim = Color(0xFF9A4D10),
                activeCalloutBorder = Color(0xFFE69138),
                particleColor = Color(0xFFFFD54F),
                islandBackdropRes = backdropRes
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
                skyTop = if (variant == 0) Color(0xFFFFF5DF) else Color(0xFFFDF0D5),
                oceanMid = if (variant == 0) Color(0xFFBCE6F2) else Color(0xFFC5E3EE),
                oceanDeep = Color(0xFF8ECAE0),
                shallowWater = Color(0x8881E6F2),
                landPrimary = if (variant == 0) Color(0xFFEAC878) else Color(0xFFE3BC6B),
                landSecondary = Color(0xFFD4A34F),
                cliffColor = Color(0xFFB8783A),
                trailColor = Color(0xFFFFF3D6),
                nodePrimary = Color(0xFFD48817),
                nodeRim = Color(0xFF945A07),
                activeCalloutBorder = Color(0xFFF2A92C),
                particleColor = Color(0xFFFFE57F),
                islandBackdropRes = backdropRes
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
                skyTop = if (variant == 0) Color(0xFFD6F0F8) else Color(0xFFCEEAF5),
                oceanMid = if (variant == 0) Color(0xFF8AD2EC) else Color(0xFF7CC8E6),
                oceanDeep = Color(0xFF56AED4),
                shallowWater = Color(0x998AF2FA),
                landPrimary = if (variant == 0) Color(0xFF7BC950) else Color(0xFF6EBD56),
                landSecondary = Color(0xFF4F9B3B),
                cliffColor = Color(0xFFC97E46),
                trailColor = Color(0xFFF5E6C6),
                nodePrimary = Color(0xFF28A860),
                nodeRim = Color(0xFF16703E),
                activeCalloutBorder = Color(0xFF42C478),
                particleColor = Color(0xFFFFE29A),
                islandBackdropRes = backdropRes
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
                skyTop = if (variant == 0) Color(0xFFD9EEF8) else Color(0xFFD6E9FA),
                oceanMid = if (variant == 0) Color(0xFFA7D4F0) else Color(0xFF9ACAF0),
                oceanDeep = Color(0xFF72B0DF),
                shallowWater = Color(0x886CF0F7),
                landPrimary = Color(0xFF4CC9B0),
                landSecondary = Color(0xFF2E9E8E),
                cliffColor = Color(0xFF4C6B8A),
                trailColor = Color(0xFFE0F7FA),
                nodePrimary = Color(0xFF0E9AA7),
                nodeRim = Color(0xFF086570),
                activeCalloutBorder = Color(0xFF3AD2DF),
                particleColor = Color(0xFF80F5FF),
                islandBackdropRes = backdropRes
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
                skyTop = if (variant == 0) Color(0xFFECE4FA) else Color(0xFFE6DDF8),
                oceanMid = if (variant == 0) Color(0xFFC9BDF2) else Color(0xFFBDB0ED),
                oceanDeep = Color(0xFFA192DF),
                shallowWater = Color(0x88B8F2E6),
                landPrimary = Color(0xFF66C9A6),
                landSecondary = Color(0xFF469E82),
                cliffColor = Color(0xFF7B64A6),
                trailColor = Color(0xFFF6EEFF),
                nodePrimary = Color(0xFF6E44B8),
                nodeRim = Color(0xFF482685),
                activeCalloutBorder = Color(0xFF9B72E0),
                particleColor = Color(0xFFFFE599),
                islandBackdropRes = backdropRes
            )
        }
    }
}

/**
 * Resolves `R.drawable.island_bab_<unitNumber>` dynamically if bundled in `res/drawable/`,
 * returning null cleanly when the chapter is still using its procedural Era Biome fallback.
 */
@Composable
fun rememberIslandBackdropRes(unitNumber: Int): Int? {
    val context = LocalContext.current
    return remember(unitNumber) {
        val id = context.resources.getIdentifier(
            "island_bab_$unitNumber",
            "drawable",
            context.packageName
        )
        if (id != 0) id else null
    }
}

/**
 * Full-screen subtle ambient backdrop behind the LazyColumn matching the currently selected HSK Era.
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

    Box(
        modifier = modifier.background(
            Brush.verticalGradient(
                0.0f to theme.skyTop,
                0.42f to theme.oceanMid,
                1.0f to theme.oceanDeep
            )
        )
    )
}

/**
 * Hybrid Island Chapter Container:
 * - Layer 1: High-detail illustrated island backdrop (`island_bab_X.webp`) with smooth edge-fade blending
 *   OR dynamic procedural Era Biome Island Silhouette fallback (when illustration is not yet bundled).
 * - Layer 2: Lightweight 60fps native `IslandLivingOverlay` (drifting clouds, ocean sparkles, era motes).
 * - Layer 3: Foreground native Jetpack Compose Chapter Banner & 3D Stage Coin Nodes.
 */
@Composable
fun IslandChapterCanvas(
    theme: IslandWorldTheme,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier.fillMaxWidth()
    ) {
        // Layer 1: Illustrated Island Backdrop OR Procedural Biome Silhouette Fallback
        if (theme.islandBackdropRes != null) {
            Image(
                painter = painterResource(id = theme.islandBackdropRes),
                contentDescription = theme.islandName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            // Seamless top & bottom gradient blends between adjacent chapter islands
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            listOf(theme.oceanMid.copy(alpha = 0.85f), Color.Transparent)
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, theme.oceanMid.copy(alpha = 0.85f))
                        )
                    )
            )
        } else {
            ProceduralBiomeIslandBackdrop(
                theme = theme,
                modifier = Modifier.matchParentSize()
            )
        }

        // Layer 2: 60fps Native Living Ambient Overlay (non-blocking)
        IslandLivingOverlay(
            theme = theme,
            modifier = Modifier.matchParentSize()
        )

        // Layer 3: Native Compose UI (Chapter Banner + 3D Stage Nodes)
        content()
    }
}

/**
 * Procedural Biome Fallback Canvas:
 * Renders a soft, sculpted top-down organic island silhouette with shallow lagoon glow,
 * cliff edge depth, sunlit biome terrain, and winding trail hint tailored to each chapter's Era.
 */
@Composable
private fun ProceduralBiomeIslandBackdrop(
    theme: IslandWorldTheme,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas

        // Soft vertical ocean wash for smooth chapter-to-chapter continuity
        drawRect(
            brush = Brush.verticalGradient(
                0.0f to theme.oceanMid.copy(alpha = 0.35f),
                0.5f to theme.oceanDeep.copy(alpha = 0.28f),
                1.0f to theme.oceanMid.copy(alpha = 0.35f)
            )
        )

        // Organic sculpted island landmass centered behind the stage path
        val cx = w * 0.5f
        val cy = h * 0.54f
        val rx = w * 0.43f
        val ry = (h * 0.42f).coerceAtLeast(180.dp.toPx())
        val phase = (theme.unitNumber * 1.17f)

        fun buildOrganicIslandPath(scaleX: Float, scaleY: Float, offsetY: Float = 0f): Path {
            val steps = 28
            val pts = List(steps) { idx ->
                val a = (idx.toFloat() / steps) * (2f * PI.toFloat())
                val wobble = 1f + 0.08f * sin(a * 3f + phase) + 0.05f * cos(a * 5f - phase * 0.7f)
                Offset(
                    cx + cos(a) * rx * scaleX * wobble,
                    cy + offsetY + sin(a) * ry * scaleY * wobble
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

        // 1. Turquoise / aurora shallow lagoon ring
        drawPath(
            path = buildOrganicIslandPath(1.13f, 1.07f, offsetY = 10.dp.toPx()),
            color = theme.shallowWater.copy(alpha = 0.34f)
        )

        // 2. Crisp white coastal wave foam halo
        drawPath(
            path = buildOrganicIslandPath(1.06f, 1.03f, offsetY = 8.dp.toPx()),
            color = Color.White.copy(alpha = 0.46f)
        )

        // 3. Sculpted cliff edge thickness below island
        drawPath(
            path = buildOrganicIslandPath(1.00f, 0.99f, offsetY = 16.dp.toPx()),
            color = theme.cliffColor.copy(alpha = 0.52f)
        )

        // 4. Primary sunlit island terrain
        drawPath(
            path = buildOrganicIslandPath(1.00f, 0.99f, offsetY = 0f),
            brush = Brush.verticalGradient(
                0.0f to theme.landPrimary.copy(alpha = 0.42f),
                0.65f to theme.landSecondary.copy(alpha = 0.36f),
                1.0f to theme.landSecondary.copy(alpha = 0.44f),
                startY = cy - ry,
                endY = cy + ry
            )
        )

        // 5. Inner sunlit meadow / plateau highlight
        drawPath(
            path = buildOrganicIslandPath(0.84f, 0.84f, offsetY = (-6).dp.toPx()),
            color = theme.landPrimary.copy(alpha = 0.24f)
        )

        // 6. Subtle decorative ocean ripple curves on left & right margins
        val rippleColor = Color.White.copy(alpha = 0.32f)
        val rippleStroke = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round)
        val rippleCoords = listOf(
            Offset(w * 0.08f, h * 0.24f),
            Offset(w * 0.82f, h * 0.36f),
            Offset(w * 0.06f, h * 0.72f),
            Offset(w * 0.80f, h * 0.82f)
        )
        rippleCoords.forEach { origin ->
            val rp = Path().apply {
                moveTo(origin.x, origin.y)
                quadraticTo(
                    origin.x + 16.dp.toPx(), origin.y - 5.dp.toPx(),
                    origin.x + 32.dp.toPx(), origin.y
                )
            }
            drawPath(path = rp, color = rippleColor, style = rippleStroke)
        }
    }
}

/**
 * Lightweight 60fps native Compose living ambient overlay:
 * - Soft drifting stylized clouds in upper margin
 * - Gentle breathing ocean sparkles & era-specific ambient motes
 */
@Composable
fun IslandLivingOverlay(
    theme: IslandWorldTheme,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "islandLiving_${theme.unitNumber}")
    val cloudDrift = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "cloudDrift"
    )
    val shimmerPhase = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmerPhase"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas

        // Soft drifting stylized clouds (upper band, translucent so UI stays 100% crisp)
        val c1X = ((cloudDrift.value * (w + 160.dp.toPx())) - 80.dp.toPx())
        val c1Y = h * 0.14f
        drawSoftCloud(Offset(c1X, c1Y), scale = 0.85f, alpha = 0.42f)

        val c2Progress = (cloudDrift.value + 0.52f) % 1f
        val c2X = (c2Progress * (w + 180.dp.toPx())) - 90.dp.toPx()
        val c2Y = h * 0.68f
        drawSoftCloud(Offset(c2X, c2Y), scale = 0.65f, alpha = 0.28f)

        // Subtle floating ambient era motes (fireflies, sand glints, steam puffs, neon/stardust)
        val seed = theme.unitNumber * 31
        for (i in 0 until 6) {
            val baseX = ((seed + i * 73) % 86 + 7) / 100f * w
            val baseY = ((seed + i * 59) % 78 + 12) / 100f * h
            val bobY = sin(shimmerPhase.value + i * 1.15f) * 6.dp.toPx()
            val alpha = 0.22f + 0.28f * ((sin(shimmerPhase.value + i * 0.9f) + 1f) * 0.5f)
            val radius = (2.6f + (i % 3) * 1.2f).dp.toPx()
            drawCircle(
                color = theme.particleColor.copy(alpha = alpha),
                radius = radius,
                center = Offset(baseX, baseY + bobY)
            )
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawSoftCloud(
    center: Offset,
    scale: Float,
    alpha: Float
) {
    val cloudColor = Color.White.copy(alpha = alpha)
    val baseW = 54.dp.toPx() * scale
    val baseH = 18.dp.toPx() * scale
    drawRoundRect(
        color = cloudColor,
        topLeft = Offset(center.x - baseW / 2f, center.y),
        size = Size(baseW, baseH),
        cornerRadius = CornerRadius(baseH / 2f, baseH / 2f)
    )
    drawCircle(
        color = cloudColor,
        radius = 14.dp.toPx() * scale,
        center = Offset(center.x - 10.dp.toPx() * scale, center.y)
    )
    drawCircle(
        color = cloudColor,
        radius = 18.dp.toPx() * scale,
        center = Offset(center.x + 6.dp.toPx() * scale, center.y - 3.dp.toPx() * scale)
    )
}
