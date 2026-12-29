package com.example.chineselearning.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.ui.theme.*

// Clean Cobalt Indigo Floating Pill Navigation Palette (100% Reference Parity)
private val ActivePillColor = CobaltPrimary          // #4E62EA
private val InactiveIconColor = Color(0xFF334155)    // Minimalist dark slate outline
private val FloatingBorderColor = Color(0xFFE8ECF7)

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
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        // Floating white pill surface (RoundedCornerShape(32.dp)) with soft ambient shadow
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(32.dp),
                    spotColor = Color(0x1F181A2A),
                    ambientColor = Color(0x10181A2A)
                ),
            shape = RoundedCornerShape(32.dp),
            color = Color.White,
            border = BorderStroke(1.dp, FloatingBorderColor)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp)
                    .height(52.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                tabs.forEachIndexed { index, tab ->
                    val isSelected = selectedTab == index
                    val interactionSource = remember { MutableInteractionSource() }

                    val bgColor by animateColorAsState(
                        targetValue = if (isSelected) ActivePillColor else Color.Transparent,
                        animationSpec = tween(durationMillis = 220),
                        label = "navPillBg"
                    )

                    val contentTint by animateColorAsState(
                        targetValue = if (isSelected) Color.White else InactiveIconColor,
                        animationSpec = tween(durationMillis = 220),
                        label = "navIconTint"
                    )

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(bgColor)
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null,
                                onClick = { onTabSelected(index) }
                            )
                            .animateContentSize(
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioNoBouncy,
                                    stiffness = Spring.StiffnessMedium
                                )
                            )
                            .padding(
                                horizontal = if (isSelected) 16.dp else 12.dp,
                                vertical = 10.dp
                            )
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    painter = painterResource(
                                        if (isSelected) tab.selectedIconRes else tab.unselectedIconRes
                                    ),
                                    contentDescription = tab.title,
                                    tint = contentTint,
                                    modifier = Modifier.size(if (isSelected) 20.dp else 22.dp)
                                )

                                if (tab.hasNotificationDot) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .align(Alignment.TopEnd)
                                            .offset(x = 2.dp, y = (-2).dp)
                                            .clip(CircleShape)
                                            .background(RubyCoral)
                                            .border(1.5.dp, Color.White, CircleShape)
                                    )
                                }
                            }

                            AnimatedVisibility(
                                visible = isSelected,
                                enter = fadeIn(tween(180)) + expandHorizontally(tween(220)),
                                exit = fadeOut(tween(120)) + shrinkHorizontally(tween(180))
                            ) {
                                Row {
                                    Spacer(modifier = Modifier.width(7.dp))
                                    Text(
                                        text = tab.title,
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
