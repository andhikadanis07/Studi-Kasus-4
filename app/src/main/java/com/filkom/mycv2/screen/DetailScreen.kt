package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DetailScreen(
    nim: String = "Belum ada NIM",
    nama: String = "Belum ada Nama",
    email: String = "Belum ada Email",
    alamat: String = "Belum ada Alamat",
    onDaftar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "DETAIL",
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 20.sp
        )

        Text(
            text = "NIM: $nim",
            fontSize = 14.sp,
            modifier = Modifier.padding(vertical = 6.dp)
        )
        Text(
            text = "Nama: $nama",
            fontSize = 14.sp,
            modifier = Modifier.padding(vertical = 6.dp)
        )
        Text(
            text = "Email: $email",
            fontSize = 14.sp,
            modifier = Modifier.padding(vertical = 6.dp)
        )
        Text(
            text = "Alamat: $alamat",
            fontSize = 14.sp,
            modifier = Modifier.padding(vertical = 6.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            onClick = { onDaftar() }
        ) {
            Text("DAFTAR")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailPreview() {
    DetailScreen(onDaftar = {})
}
