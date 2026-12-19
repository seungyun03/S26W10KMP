package kr.ac.kumoh.s20230010.s26w10kmp
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class Song (
    val id: Long,
    val title: String)
class SongViewModel : ViewModel() {
    private val _songs = MutableStateFlow<List<Song>>(emptyList())
    val songs = _songs.asStateFlow()
    init {
        _songs.value = listOf(
            Song(1L, "Supernova Heart"),
            Song(2L, "네온 댄스 (Neon Dance)"),
            Song(3L, "Blue Velvet"),
            Song(4L, "신기루 (Mirage)"),
            Song(5L, "Drama Queen"),
            Song(6L, "Midnight Cruise"),
            Song(7L, "달콤한 독 (Sweet Poison)"),
            Song(8L, "Gravity"),
            Song(9L, "우주를 건너 (Spacewalk)"),
            Song(10L, "Cherry Bomb Love"),
            Song(11L, "환상통 (Phantom Pain)"),
            Song(12L, "After Glow"),
            Song(13L, "시티팝 나이트 (City Pop Night)"),
            Song(14L, "Glitch Mode"),
            Song(15L, "비밀의 화원 (Secret Garden)"),
            Song(16L, "Deja Vu"),
            Song(17L, "크리스탈 눈물 (Crystal Tears)"),
            Song(18L, "Savage Love"),
            Song(19L, "새벽 두 시 (2 AM)"),
            Song(20L, "Alien Core")
        )
    }
}
