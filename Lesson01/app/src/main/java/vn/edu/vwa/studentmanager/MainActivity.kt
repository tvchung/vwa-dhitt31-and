package vn.edu.vwa.studentmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import vn.edu.vwa.studentmanager.ui.theme.StudentManagerTheme
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d("MainActivity","onCreate được gọi")
        Log.d("MainActivity", "Xin chào, Chung Trịnh")
        setContent {
            StudentManagerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Greeting(name = "Chung Trịnh")
                        IntroCard()
                    }
                }
            }
        }

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Xin chào $name! \nĐây là ứng dụng Android đầu tiên",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    StudentManagerTheme {
        Greeting("Android")
    }
}
@Composable
fun  IntroCard(modifier: Modifier = Modifier){
    Column(modifier=modifier.padding(16.dp)) {
        Text("Họ tên: Trịnh Văn Chung")
        Text("Lớp: DHIT31")
        Text("Mã sinh viên:20220012")
    }
}