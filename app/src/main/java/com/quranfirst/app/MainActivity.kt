package com.quranfirst.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private val Forest = Color(0xFF173D32)
private val Leaf = Color(0xFF477A5E)
private val Paper = Color(0xFFF6F4EC)
private val Ink = Color(0xFF1D2924)
private val Muted = Color(0xFF66736B)
private val Gold = Color(0xFFC8A96A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val preferencesRepository = UserPreferencesRepository(applicationContext)

        setContent {
            val preferences by preferencesRepository.preferences.collectAsState(initial = null)
            val scope = rememberCoroutineScope()
            var step by remember { mutableIntStateOf(0) }
            var deferFocus by remember { androidx.compose.runtime.mutableStateOf(true) }

            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Forest,
                    secondary = Leaf,
                    tertiary = Gold,
                    background = Paper,
                    surface = Color.White,
                    onPrimary = Color.White,
                    onBackground = Ink,
                    onSurface = Ink
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize(), color = Paper) {
                    when {
                        preferences == null -> LoadingScreen()
                        preferences!!.onboardingCompleted -> HomeScreen(
                            focusSetupDeferred = preferences!!.focusSetupDeferred
                        )
                        step == 0 -> WelcomeScreen(onContinue = { step = 1 })
                        step == 1 -> FocusIntroScreen(
                            onContinue = { step = 2 },
                            onBack = { step = 0 }
                        )
                        else -> FocusChoiceScreen(
                            onChooseLater = {
                                scope.launch {
                                    preferencesRepository.completeOnboarding(focusSetupDeferred = true)
                                }
                            },
                            onChooseExplore = {
                                scope.launch {
                                    preferencesRepository.completeOnboarding(focusSetupDeferred = false)
                                }
                            },
                            onBack = { step = 1 }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LoadingScreen() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Menyiapkan Quran First…", color = Muted)
    }
}

@Composable
private fun WelcomeScreen(onContinue: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 28.dp, vertical = 36.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text("QURAN FIRST", color = Leaf, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
            Spacer(Modifier.height(56.dp))
            Text("Mulai dari Al-Qur’an.", color = Forest, fontSize = 38.sp, lineHeight = 44.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
            Text(
                "Bangun kebiasaan tilawah dan hafalan. Beri ruang untuk hal yang paling berarti sebelum kembali ke aktivitas digital.",
                color = Muted, fontSize = 17.sp, lineHeight = 26.sp
            )
            Spacer(Modifier.height(36.dp))
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Forest)
            ) {
                Column(Modifier.padding(24.dp)) {
                    Text("Baca. Resapi. Bertumbuh.", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(8.dp))
                    Text("Satu langkah kecil, dilakukan dengan konsisten.", color = Color(0xFFDCE9DF), fontSize = 14.sp)
                }
            }
        }
        Column {
            Button(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Mulai", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
            Spacer(Modifier.height(12.dp))
            Text(
                "Quran First memproses aktivitas bacaan secara lokal di perangkat.",
                color = Muted, fontSize = 12.sp, textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun FocusIntroScreen(onContinue: () -> Unit, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(28.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text("LANGKAH 1 DARI 2", color = Leaf, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(32.dp))
            Text("Jaga fokus, tanpa memaksa.", color = Forest, fontSize = 32.sp, lineHeight = 38.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
            Text(
                "Focus Control dirancang untuk membantu membatasi gangguan dari aplikasi yang kamu pilih setelah aktivitas Al-Qur’an memenuhi ketentuan.",
                color = Muted, fontSize = 16.sp, lineHeight = 25.sp
            )
            Spacer(Modifier.height(20.dp))
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(20.dp)) {
                    Text("Kamu tetap memegang kendali", color = Ink, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Di Android, pembatasan bekerja sebagai lapisan layar dan bergantung pada izin serta perilaku sistem. Ini bukan penguncian aplikasi yang mutlak.",
                        color = Muted, fontSize = 14.sp, lineHeight = 21.sp
                    )
                }
            }
        }
        Column {
            Button(onClick = onContinue, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(16.dp)) {
                Text("Lanjutkan")
            }
            TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Kembali") }
        }
    }
}

@Composable
private fun FocusChoiceScreen(
    onChooseLater: () -> Unit,
    onChooseExplore: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(28.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text("LANGKAH 2 DARI 2", color = Leaf, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(Modifier.height(32.dp))
            Text("Atur sesuai kebutuhanmu.", color = Forest, fontSize = 32.sp, lineHeight = 38.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(14.dp))
            Text(
                "Pengaturan Focus Control akan tersedia bertahap. Untuk sekarang, kamu bisa langsung menggunakan pengalaman Al-Qur’an tanpa mengaktifkan pembatasan aplikasi.",
                color = Muted, fontSize = 16.sp, lineHeight = 25.sp
            )
        }
        Column {
            Button(
                onClick = onChooseLater,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(16.dp)
            ) { Text("Nanti saja") }
            Spacer(Modifier.height(10.dp))
            TextButton(onClick = onChooseExplore, modifier = Modifier.fillMaxWidth()) {
                Text("Saya ingin mencoba Focus Control saat tersedia")
            }
            TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Kembali") }
        }
    }
}

@Composable
private fun HomeScreen(focusSetupDeferred: Boolean) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 28.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) {
                Text("ASSALAMUALAIKUM", color = Leaf, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text("Selamat datang", color = Forest, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier.background(Forest, RoundedCornerShape(14.dp)).padding(horizontal = 13.dp, vertical = 10.dp)
            ) {
                Text("QF", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(24.dp))
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Forest)
        ) {
            Column(Modifier.fillMaxWidth().padding(22.dp)) {
                Text("MULAI DARI YANG UTAMA", color = Color(0xFFC8DCCB), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(10.dp))
                Text("Satu ayat hari ini lebih baik daripada menunggu waktu yang sempurna.", color = Color.White, fontSize = 21.sp, lineHeight = 29.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        Spacer(Modifier.height(22.dp))
        Text("AKTIVITAS AL-QUR’AN", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
        Spacer(Modifier.height(10.dp))
        FeatureCard("Baca Al-Qur’an", "Lanjutkan perjalanan tilawahmu", "Segera hadir")
        Spacer(Modifier.height(10.dp))
        FeatureCard("Tilawah", "Baca dan evaluasi bacaan secara lokal", "Segera hadir")
        Spacer(Modifier.height(10.dp))
        FeatureCard("Hafalan", "Simpan perjalanan murojaah dan setoran", "Segera hadir")
        Spacer(Modifier.height(18.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("FOCUS CONTROL", color = Leaf, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(6.dp))
                Text(
                    if (focusSetupDeferred) "Belum diatur — fitur ini tidak aktif." else "Minat tersimpan — fitur belum aktif.",
                    color = Ink, fontWeight = FontWeight.SemiBold
                )
                Text("Kamu tetap bisa menggunakan fitur Al-Qur’an tanpa Focus Control.", color = Muted, fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Data pengaturan disimpan di perangkat ini.", color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun FeatureCard(title: String, description: String, status: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(title, color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Spacer(Modifier.height(3.dp))
                Text(description, color = Muted, fontSize = 12.sp)
            }
            Text(status, color = Leaf, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}
