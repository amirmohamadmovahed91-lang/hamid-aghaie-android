
package ir.hamidaghaei.memorial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MemorialApp()
        }
    }
}

data class MemorialPost(
    val title: String,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemorialApp() {
    val posts = listOf(
        MemorialPost(
            "زندگی‌نامه",
            "شهید حمید آقایی، متولد ۲۴ آذر ۱۳۶۷، از خرم‌آباد."
        ),
        MemorialPost(
            "یادبود",
            "یاد و خاطره شهید حمید آقایی گرامی باد."
        )
    )

    var menuOpen by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF245B45),
            background = Color(0xFFF5F6F2),
            surface = Color.White
        )
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "یادمان شهید حمید آقایی",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { menuOpen = true }) {
                            Icon(Icons.Default.Menu, "منو")
                        }
                    }
                )
            },
            containerColor = Color(0xFFF5F6F2)
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        "به یاد شهید حمید آقایی",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF245B45)
                    )
                    Spacer(Modifier.height(6.dp))
                    Text("یاد و نامش همیشه زنده است.")
                }

                items(posts) { post ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(Modifier.padding(18.dp)) {
                            Text(
                                post.title,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(post.description)
                        }
                    }
                }

                item {
                    Text(
                        "متولد: ۲۴ آذر ۱۳۶۷",
                        fontWeight = FontWeight.Medium
                    )
                    Text("زادگاه: خرم‌آباد")
                    Text("تاریخ شهادت: ۳۱ خرداد ۱۴۰۴")
                    Spacer(Modifier.height(12.dp))
                    Text("ارتباط با مدیر: amir20122026amir@")
                }
            }
        }

        if (menuOpen) {
            AlertDialog(
                onDismissRequest = { menuOpen = false },
                title = { Text("منوی برنامه") },
                text = {
                    Column {
                        TextButton(onClick = { menuOpen = false }) {
                            Text("صفحه اصلی")
                        }
                        TextButton(onClick = { menuOpen = false }) {
                            Text("ورود مدیر (در نسخه بعدی)")
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { menuOpen = false }) {
                        Text("بستن")
                    }
                }
            )
        }
    }
}
