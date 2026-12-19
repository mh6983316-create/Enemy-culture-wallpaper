import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@Composable
fun MainWallpaperScreen(
    wallpapers: List<WallpaperItem>,
    onClick: (WallpaperItem) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(wallpapers) { wallpaper ->
            WallpaperCard(
                wallpaper = wallpaper,
                onClick = { onClick(wallpaper) }
            )
        }
    }
}
