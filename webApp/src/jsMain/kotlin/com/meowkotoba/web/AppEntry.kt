/**
 * 文件职责：注册 Kobweb 应用入口和最小可运行首页。
 *
 * 入口：
 * - AppEntry() → Kobweb 运行时
 * - HomePage() → 根路由
 */
package com.meowkotoba.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.core.App
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.silk.SilkApp
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text

@App
@Composable
fun AppEntry(content: @Composable () -> Unit) {
    SilkApp {
        content()
    }
}

@Page
@Composable
fun HomePage() {
    Div {
        H1 {
            Text("Meowkotoba")
        }

        P {
            Text("Language learning workspace")
        }
    }
}
