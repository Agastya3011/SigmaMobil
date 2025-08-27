// BottomNavigationBar.kt
package com.sigmasocial.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun BottomNavigationBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.Black)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Home button (circular)
        NavigationButton(
            icon = Icons.Default.Home,
            isSelected = selectedTab == 0,
            onClick = { onTabSelected(0) },
            isCircular = true
        )
        
        // Messages button (circular)
        NavigationButton(
            icon = Icons.Default.Message,
            isSelected = selectedTab == 1,
            onClick = { onTabSelected(1) },
            isCircular = true
        )
        
        // Post button (rectangular with plus icon)
        Box(
            modifier = Modifier
                .width(60.dp)
                .height(40.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(if (selectedTab == 2) Color.White else Color.Gray),
            contentAlignment = Alignment.Center
        ) {
            IconButton(onClick = { onTabSelected(2) }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Post",
                    tint = if (selectedTab == 2) Color.Black else Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        
        // Profile button (circular)
        NavigationButton(
            icon = Icons.Default.Person,
            isSelected = selectedTab == 3,
            onClick = { onTabSelected(3) },
            isCircular = true
        )
    }
}

@Composable
private fun NavigationButton(
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    isCircular: Boolean = false
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(if (isSelected) Color.White else Color.Transparent),
        contentAlignment = Alignment.Center
    ) {
        IconButton(onClick = onClick) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isSelected) Color.Black else Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
