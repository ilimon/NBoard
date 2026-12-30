package com.codepotro.borno.feature.ime.ui.kaomoji

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codepotro.borno.theme.KiebordTheme
import androidx.compose.ui.res.stringResource
import com.codepotro.borno.feature.ime.R

/** Offline kaomoji picker panel. Tapping a kaomoji inserts it as text. */
@Composable
fun KaomojiPanelView(
    onKaomojiSelected: (String) -> Unit,
    onClose: () -> Unit,
    height: Dp,
    modifier: Modifier = Modifier
) {
    val colorScheme = KiebordTheme.colorScheme
    var selectedCategory by remember { mutableIntStateOf(0) }
    val entries = KaomojiCatalog.categories[selectedCategory].entries

    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(colorScheme.containerBackground)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.kaomoji_title),
                color = colorScheme.keyForeground,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = KiebordTheme.fontFamily,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onClose) {
                Icon(
                    imageVector = Icons.Outlined.Close,
                    contentDescription = stringResource(R.string.common_close),
                    tint = colorScheme.keyForeground
                )
            }
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(KaomojiCatalog.categories) { category ->
                val selected = category.name == KaomojiCatalog.categories[selectedCategory].name
                Text(
                    text = category.name,
                    color = if (selected) colorScheme.accentColor else colorScheme.keyForeground.copy(alpha = 0.7f),
                    fontSize = 13.sp,
                    fontFamily = KiebordTheme.fontFamily,
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            if (selected) colorScheme.accentColor.copy(alpha = 0.25f)
                            else colorScheme.actionKeyBackground
                        )
                        .clickable { selectedCategory = KaomojiCatalog.categories.indexOf(category) }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(entries) { kaomoji ->
                Text(
                    text = kaomoji,
                    color = colorScheme.keyForeground,
                    fontSize = 15.sp,
                    fontFamily = KiebordTheme.fontFamily,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(colorScheme.actionKeyBackground)
                        .clickable { onKaomojiSelected(kaomoji) }
                        .padding(horizontal = 8.dp, vertical = 12.dp)
                )
            }
        }
    }
}
