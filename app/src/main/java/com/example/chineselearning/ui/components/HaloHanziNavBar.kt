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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.ui.theme.*

// HaloHanzi Warm Brand Floating Pill Navigation (100% Reference Parity)
private val ActiveSoftYellowBg = HaloSoftYellow      // #FFEFB5
private val ActiveIconOrange = HaloOrange            // #FF7A1A
private val ActiveLabelEspresso = HaloEspresso       // #2E140B
private val InactiveSlateGray = HaloMutedInk         // #7A6E67 warm outline gray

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
            .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 14.dp),
        contentAlignment = Alignment.Center
    ) {
        // Floating white pill surface (RoundedCornerShape(50), height 68.dp) with soft warm shadow
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .shadow(
                    elevation = 12.dp,
                    shape = RoundedCornerShape(50),
                    spotColor = Color(0x142E140B),
                    ambientColor = Color(0x0D2E140B)
                ),
            shape = RoundedCornerShape(50),
            color = Color.White,
            border = BorderStroke(1.dp, HaloBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 6.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                tabs.forEachIndexed { index, tab ->
                    val isSelected = selectedTab == index
                    val interactionSource = remember { MutableInteractionSource() }

                    val bgColor by animateColorAsState(
                        targetValue = if (isSelected) ActiveSoftYellowBg else Color.Transparent,
                        animationSpec = tween(durationMillis = 200),
                        label = "navActiveYellowBg"
                    )

                    val iconTint by animateColorAsState(
                        targetValue = if (isSelected) ActiveIconOrange else InactiveSlateGray,
                        animationSpec = tween(durationMillis = 200),
                        label = "navIconTint"
                    )

                    val labelColor by animateColorAsState(
                        targetValue = if (isSelected) ActiveLabelEspresso else InactiveSlateGray,
                        animationSpec = tween(durationMillis = 200),
                        label = "navLabelColor"
                    )

                    val iconScale by animateFloatAsState(
                        targetValue = if (isSelected) 1.08f else 1.0f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow
                        ),
                        label = "navIconScale"
                    )

                    // Active tab: soft yellow circle/pill (#FFEFB5) wrapping orange icon + bold espresso label
                    // Inactive tabs: warm gray outline icon (#7A6E67) + label
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(50))
                            .background(bgColor)
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null,
                                onClick = { onTabSelected(index) }
                            )
                            .padding(horizontal = 4.dp, vertical = 4.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                painter = painterResource(
                                    if (isSelected) tab.selectedIconRes else tab.unselectedIconRes
                                ),
                                contentDescription = tab.title,
                                tint = iconTint,
                                modifier = Modifier
                                    .size(22.dp)
                                    .scale(iconScale)
                            )

                            if (tab.hasNotificationDot) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .align(Alignment.TopEnd)
                                        .offset(x = 2.dp, y = (-2).dp)
                                        .clip(CircleShape)
                                        .background(HaloCoralRed)
                                        .border(1.5.dp, Color.White, CircleShape)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = tab.title,
                            fontFamily = NunitoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                            color = labelColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}
