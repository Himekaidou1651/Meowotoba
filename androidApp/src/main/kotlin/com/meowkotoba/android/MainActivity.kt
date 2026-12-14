/**
 * 文件职责：Android Compose 应用入口。
 *
 * 具体页面状态会通过 core-data Repository 和 core-sync SyncManager 接入。
 */
package com.meowkotoba.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Text("Meowkotoba")
            }
        }
    }
}
