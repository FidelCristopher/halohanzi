package com.example.chineselearning.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.ui.theme.*

// Island Archipelago Azure Floating Pill Navigation Palette (Harmonized with HomeScreen)
private val ActiveNavColor = OceanDeepNav
private val InactiveNavColor = Color(0xFF64748B)
private val FloatingBorderColor = OceanNavBorder

data class NavTabItem(
    val title: String,
    val selectedIconRes: Int,
    val unselectedIconRes: Int,
    val hasNotificationDot: Boolean = false
)

@Composable
fun HaloHanziNavBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    val tabs = listOf(
        NavTabItem(
            title = "Belajar",
            selectedIconRes = R.drawable.ic_nav_belajar_active,
            unselectedIconRes = R.drawable.ic_nav_belajar
        ),
        NavTabItem(
            title = "Latihan",
            selectedIconRes = R.drawable.ic_nav_latihan_active,
            unselectedIconRes = R.drawable.ic_nav_latihan
        ),
        NavTabItem(
            title = "Cerita",
            selectedIconRes = R.drawable.ic_nav_cerita_active,
            unselectedIconRes = R.drawable.ic_nav_cerita
        ),
        NavTabItem(
            title = "Imersi",
            selectedIconRes = R.drawable.ic_nav_imersi_active,
            unselectedIconRes = R.drawable.ic_nav_imersi,
            hasNotificationDot = false
        ),
        NavTabItem(
            title = "Saya",
            selectedIconRes = R.drawable.ic_nav_saya_active,
            unselectedIconRes = R.drawable.ic_nav_saya
        )
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        // Floating white pill surface with subtle ocean-tinted ambient shadow
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(28.dp),
                    spotColor = Color(0x220C4A6E),
                    ambientColor = Color(0x100C4A6E)
                ),
            shape = RoundedCornerShape(28.dp),
            color = BotanicalSurface,
            border = BorderStroke(1.dp, FloatingBorderColor)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 6.dp)
                    .height(60.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                tabs.forEachIndexed { index, tab ->
                    val isSelected = selectedTab == index
                    val interactionSource = remember { MutableInteractionSource() }

                    val iconScale by animateFloatAsState(
                        targetValue = if (isSelected) 1.12f else 1.0f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow
                        ),
                        label = "iconScale"
                    )

                    val pillAlpha by animateFloatAsState(
                        targetValue = if (isSelected) 1f else 0f,
                        animationSpec = tween(durationMillis = 200),
                        label = "pillAlpha"
                    )

                    val activeColor by animateColorAsState(
                        targetValue = if (isSelected) ActiveNavColor else InactiveNavColor,
                        animationSpec = tween(durationMillis = 200),
                        label = "activeColor"
                    )

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(22.dp))
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null,
                                onClick = { onTabSelected(index) }
                            )
                            .padding(vertical = 2.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .height(30.dp)
                                .width(50.dp)
                        ) {
                            if (pillAlpha > 0.01f) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(RoundedCornerShape(15.dp))
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(
                                                    OceanSkyTop.copy(alpha = 0.72f * pillAlpha),
                                                    OceanSoftBg.copy(alpha = 0.92f * pillAlpha)
                                                )
                                            )
                                        )
                                        .border(
                                            width = 1.dp,
                                            color = OceanSoftBorder.copy(alpha = 0.8f * pillAlpha),
                                            shape = RoundedCornerShape(15.dp)
                                        )
                                )
                            }

                            Icon(
                                painter = painterResource(if (isSelected) tab.selectedIconRes else tab.unselectedIconRes),
                                contentDescription = tab.title,
                                tint = activeColor,
                                modifier = Modifier
                                    .size(23.dp)
                                    .scale(iconScale)
                            )

                            if (tab.hasNotificationDot) {
                                Box(
                                    modifier = Modifier
                                        .size(9.dp)
                                        .align(Alignment.TopEnd)
                                        .offset(x = (-7).dp, y = 1.dp)
                                        .clip(CircleShape)
                                        .background(RubyCoral)
                                        .border(1.5.dp, Color.White, CircleShape)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(3.dp))

                        Text(
                            text = tab.title,
                            fontFamily = NunitoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = activeColor,
                            letterSpacing = 0.2.sp
                        )
                    }
                }
            }
        }
    }
}
