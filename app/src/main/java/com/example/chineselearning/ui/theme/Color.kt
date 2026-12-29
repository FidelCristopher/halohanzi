package com.example.chineselearning.ui.theme

import androidx.compose.ui.graphics.Color

// HaloHanzi Warm Brand Tone Palette (Logo Rebrand: Orange, Coral, Sunny Yellow, Teal, Espresso, Warm Cream)
val HaloOrange = Color(0xFFFF7A1A)             // Primary Halo Orange
val HaloOrangeDark = Color(0xFFE06008)         // Deeper Halo Orange for gradients/rims
val HaloCoralRed = Color(0xFFF25444)           // Vibrant Coral Red accent
val HaloSunnyYellow = Color(0xFFFFC933)        // Sunny Yellow (stars, XP, streaks)
val HaloSoftYellow = Color(0xFFFFEFB5)         // Active Nav Soft Yellow circle/oval pill
val HaloTeal = Color(0xFF25B5BD)               // Fresh Teal Turquoise accent
val HaloEspresso = Color(0xFF2E140B)           // Warm Espresso Dark Ink for headlines & Hanzi
val HaloWarmCream = Color(0xFFFFFFFF)          // Pure White Canvas (#FFFFFF)
val HaloCreamCanvas = HaloWarmCream            // Pure White Canvas alias
val HaloSoftPeach = Color(0xFFFFEBD6)          // Soft Peach Path & container surface
val HaloPeachPath = HaloSoftPeach              // Exact Designer token alias
val HaloSoftPeachLight = Color(0xFFFFF5EA)     // Lighter warm peach tint
val HaloWarmBorder = Color(0xFFF0E4D7)         // Warm subtle card hairline border
val HaloBorder = HaloWarmBorder                // Exact Designer token alias
val HaloMutedInk = Color(0xFF7A6E67)           // Warm muted slate for subtitles & pinyin

// Harmonized Semantic Aliases (automatically rebrands all screens to HaloHanzi Warm Brand Tone)
val CobaltPrimary = HaloOrange                 // #FF7A1A
val CobaltPrimaryDark = HaloOrangeDark         // #E5630A
val CobaltDark = HaloOrangeDark
val CobaltPill = Color(0xFFFF984A)             // Soft warm orange pill on primary header
val CobaltCanvas = HaloWarmCream               // #FFFDF6
val CanvasOffWhite = HaloWarmCream
val CobaltLavenderPath = HaloSoftPeach         // #FFEBD6
val LavenderPath = HaloSoftPeach
val SceneCardBg = HaloSoftPeach                // #FFEBD6
val CobaltLavenderSoft = HaloSoftPeachLight    // #FFF5EA
val CobaltBorder = HaloWarmBorder              // #F2E5D5
val BorderSubtle = HaloWarmBorder
val CobaltAccentGold = HaloSunnyYellow         // #FFC933
val AccentGold = HaloSunnyYellow
val CobaltAccentPink = HaloCoralRed            // #F25444
val SoftPink = HaloCoralRed
val CobaltDarkInk = HaloEspresso               // #2E140B
val DarkInk = HaloEspresso
val CobaltMuted = HaloMutedInk                 // #7A6E67
val MutedSlate = HaloMutedInk                  // Shared muted slate token

// HaloHanzi Shared Surface & Canvas Aliases
val BotanicalLimeTop = HaloSoftPeach           // Soft peach top ambient glow
val BotanicalMintMid = HaloSoftPeachLight      // Soft transitional warm cream mist
val BotanicalCanvas = HaloWarmCream            // #FFFDF6 body canvas
val BotanicalSurface = Color(0xFFFFFFFF)       // Crisp white card surface
val BotanicalBorder = HaloWarmBorder           // Delicate warm hairline border
val BotanicalCloudTint = Color(0xFFFFFFFF)     // Soft ambient tint

// Primary Semantic Tokens (Harmonized Nav & Secondary Screen Headers)
val OceanSkyTop = HaloSoftPeach                // #FFEBD6 top glow
val OceanMistMid = HaloSoftPeachLight          // #FFF5EA soft mist
val OceanDeepNav = HaloOrange                  // #FF7A1A primary Halo Orange anchor
val OceanAccent = HaloTeal                     // #25B5BD Teal Turquoise accent
val OceanSoftBg = HaloSoftYellow               // #FFEFB5 soft yellow pill background
val OceanSoftBorder = Color(0xFFFFD88A)        // Warm golden pill outline
val OceanNavBorder = HaloWarmBorder            // Delicate warm hairline border for floating bars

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

val DeepNavy = CobaltDarkInk                   // #181A2A deep dark ink for crisp readability
val SlateGray = CobaltMuted                    // #7B819A harmonized muted slate
val LightSlate = CobaltLavenderSoft            // #EEF0FD soft neutral fill
val BorderGray = CobaltBorder                  // #E2E6F3 soft neutral divider

val CardBg = BotanicalSurface
val AppBg = BotanicalCanvas

val HanziColor = DeepNavy
val PinyinColor = SlateGray
val HighlightReading = Color(0xFFF2FAE9)
