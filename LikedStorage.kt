import android.content.Context

class LikedStorage(context: Context) {
    private val prefs = context.getSharedPreferences("liked_wallpapers", Context.MODE_PRIVATE)

    fun getLikedIds(): Set<String> {
        return prefs.getStringSet("liked_ids", emptySet()) ?: emptySet()
    }

    fun isLiked(wallpaperId: String): Boolean {
        return getLikedIds().contains(wallpaperId)
    }

    fun toggleLike(wallpaperId: String): Boolean {
        val currentSet = getLikedIds().toMutableSet()
        val isNowLiked = if (currentSet.contains(wallpaperId)) {
            currentSet.remove(wallpaperId)
            false
        } else {
            currentSet.add(wallpaperId)
            true
        }
        prefs.edit().putStringSet("liked_ids", currentSet).apply()
        return isNowLiked
    }
}
