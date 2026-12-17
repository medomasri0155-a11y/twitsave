package com.mo.twitsave

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun DeveloperCard() {
    val ctx = LocalContext.current
    fun open(url: String) = ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))

    Card(Modifier.fillMaxWidth().padding(16.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(BuildConfig.DEV_NAME, style = MaterialTheme.typography.titleLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { open("https://wa.me/${BuildConfig.DEV_WHATSAPP}") }) { Text("WhatsApp") }
                Button(onClick = { open(BuildConfig.DEV_FACEBOOK) }) { Text("Facebook") }
                Button(onClick = { open(BuildConfig.DEV_INSTAGRAM) }) { Text("Instagram") }
            }
        }
    }
}
