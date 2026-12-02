package vn.edu.vwa.lesson02ex.ui.studentcard

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import vn.edu.vwa.lesson02ex.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentCard(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Person, null, Modifier.size(64.dp))
            Spacer(Modifier.width(16.dp))
//            Column {
//                Text("Chung Trịnh", style = MaterialTheme.typography.titleMedium)
//                Text("MSV: 240006789")
//                Text("Ngành: Công nghệ thông tin – Khóa 12")
//            }
            Column {
                Text("Chung Trịnh", style = MaterialTheme.typography.titleMedium)
                InfoRow(stringResource(R.string.label_student_id), "240006789")
                InfoRow(stringResource(R.string.label_class), "CNTT K12")
                InfoRow(stringResource(R.string.label_major), "Công nghệ thông tin")
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentCardScreen() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Thẻ sinh viên") }) }
    ) { innerPadding ->
        StudentCard(Modifier.padding(innerPadding))
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(label, modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelLarge)
        Text(value, modifier = Modifier.weight(2f))
    }
}