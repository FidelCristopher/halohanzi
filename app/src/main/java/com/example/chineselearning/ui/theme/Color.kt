package com.example.chineselearning.ui.theme

import androidx.compose.ui.graphics.Color

// HaloHanzi Fresh Botanical Lime-Forest Green Theme Palette
val BotanicalLimeTop = Color(0xFFD9F3A8)       // Soft lime-mint top ambient sky glow
val BotanicalMintMid = Color(0xFFEBF8CE)       // Soft transitional mint-lime mist
val BotanicalCanvas = Color(0xFFF8FBF5)        // Clean luminous botanical off-white body
val BotanicalSurface = Color(0xFFFFFFFF)       // Crisp frosted white card surface
val BotanicalBorder = Color(0xFFDCECD2)        // Delicate botanical sage hairline border
val BotanicalCloudTint = Color(0xFFFFFFFF)     // Soft ambient cloud silhouette tint

// Island Archipelago Azure Ocean Theme Palette (Harmonized Nav & Secondary Screen Headers)
val OceanSkyTop = Color(0xFFBAE6FD)            // Sunlit azure ocean top glow matching Home ocean (#29ACE6/#56C9F5)
val OceanMistMid = Color(0xFFE0F2FE)           // Soft transitional azure sky mist
val OceanDeepNav = Color(0xFF0C4A6E)           // Deep ocean navy anchor for active nav icons & labels
val OceanAccent = Color(0xFF0284C7)            // Vibrant ocean azure accent
val OceanSoftBg = Color(0xFFE0F2FE)            // Soft azure pill background
val OceanSoftBorder = Color(0xFF7DD3FC)        // Crisp sky-azure pill outline
val OceanNavBorder = Color(0xFFCCE7F5)         // Delicate azure hairline border for floating bars

// Deep Forest Green (Chapter Banners, Hero Cards, Active Navigation)
val ForestDeep = Color(0xFF1A3B12)             // Deep forest anchor
val ForestBanner = Color(0xFF1B3E13)           // Chapter banner primary surface
val ForestRich = Color(0xFF244F19)             // Chapter banner sunlit gradient end
val ForestRim = Color(0xFF11280B)              // Subtle 3D bottom rim for dark forest cards
val ForestSageSubtitle = Color(0xFFB7D5A8)     // Soft sage green subtitle on forest banner
val ForestDividerDash = Color(0xFF537D47)      // Dashed vertical divider inside forest banner

// Vibrant Leaf Green (Primary Actions, Progress Bar, Active Stage Nodes)
val LeafGreen = Color(0xFF4CAF17)              // Primary vibrant leaf green
val LeafGreenBright = Color(0xFF52B71C)        // Bright sunlit leaf green highlight
val LeafGreenNode = Color(0xFF43A018)          // Active 3D learning path node face
val LeafGreenRim = Color(0xFF2F7A0D)           // 3D bevel rim for leaf green buttons
val LeafGreenNodeRim = Color(0xFF2A6E0C)       // 3D bevel rim for active stage nodes
val LeafSoftBg = Color(0xFFEAF7DF)             // Soft leaf green pill / feedback background
val LeafSoftBorder = Color(0xFFBFE4A4)         // Soft leaf green outline
val LeafConnectorPath = Color(0xFFCDE6BA)      // Winding learning path road tone

// Locked & Reward Accents
val LockedNodeGray = Color(0xFFB8C0B8)         // Soft botanical stone gray for upcoming nodes
val LockedNodeRim = Color(0xFF939C93)          // 3D bottom rim for upcoming nodes
val GoldChest = Color(0xFFFFB81C)              // Golden reward chest node face
val GoldChestRim = Color(0xFFD68900)           // Golden reward chest 3D rim

// Supporting Warm & Pastel Accents (Preserved for Curriculum & Secondary Screens)
val PastelYellow = Color(0xFFFFFBEB)
val PastelYellowLight = Color(0xFFFEFDF7)
val PastelYellowBorder = Color(0xFFFDE68A)
val PastelYellowText = Color(0xFF92400E)

val PastelPink = Color(0xFFFFE4E6)
val PastelPinkLight = Color(0xFFFFF1F2)
val PastelPinkBorder = Color(0xFFFECDD3)
val PastelPinkText = Color(0xFFBE123C)

val PastelBlue = Color(0xFFE0F2FE)
val PastelBlueLight = Color(0xFFF0F9FF)
val PastelBlueBorder = Color(0xFFBAE6FD)
val PastelBlueText = Color(0xFF0369A1)
val PastelBlueBrand = LeafGreen

val PastelCream = PastelYellow
val PastelCreamBorder = PastelYellowBorder
val PastelCreamText = PastelYellowText

val PastelRose = PastelPink
val PastelRoseBorder = PastelPinkBorder
val PastelRoseText = PastelPinkText

val PastelSky = PastelBlue
val PastelSkyBorder = PastelBlueBorder
val PastelSkyText = PastelBlueText

val PastelLavender = Color(0xFFF3E8FF)
val PastelLavenderBorder = Color(0xFFDDD6FE)
val PastelLavenderText = Color(0xFF7E22CE)

val PastelPeach = Color(0xFFFFEDD5)
val PastelPeachBorder = Color(0xFFFED7AA)
val PastelPeachText = Color(0xFFC2410C)

// Botanical Semantic Aliases
val PastelMint = LeafSoftBg
val PastelMintLight = BotanicalCanvas
val PastelMintBorder = LeafSoftBorder
val PastelMintText = ForestBanner

val HanziGreen = LeafGreen
val HanziGreenDark = ForestBanner
val HanziMint = LeafSoftBg
val HanziMintLight = BotanicalCanvas
val ActiveSentenceGreen = LeafGreen
val JadeGreen = LeafGreen
val DarkJade = ForestBanner
val SoftMint = LeafSoftBg

// Unit Path Node Colors
val NodeGreen = LeafGreenNode
val NodePink = Color(0xFFFF7A9E)
val NodeOrange = Color(0xFFFFA940)
val NodePurple = Color(0xFFA78BFA)
val NodeCyan = Color(0xFF22D3EE)
val NodeRose = Color(0xFFFB7185)

// Warm & Slate Accents
val WarmAmber = Color(0xFFF59E0B)
val SoftAmber = Color(0xFFFEF3C7)
val RubyCoral = Color(0xFFF43F5E)
val SoftRuby = Color(0xFFFFE4E6)

val DeepNavy = Color(0xFF142812)               // Deep botanical charcoal-forest for crisp readability
val SlateGray = Color(0xFF5D6E5B)              // Harmonized botanical slate gray
val LightSlate = Color(0xFFF1F6EE)             // Soft botanical neutral fill
val BorderGray = Color(0xFFDFE8DA)             // Soft botanical neutral divider

val CardBg = BotanicalSurface
val AppBg = BotanicalCanvas

val HanziColor = DeepNavy
val PinyinColor = SlateGray
val HighlightReading = Color(0xFFF2FAE9)
