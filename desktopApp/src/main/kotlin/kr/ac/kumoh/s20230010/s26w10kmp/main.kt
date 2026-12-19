package kr.ac.kumoh.s20230010.s26w10kmp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
fun main() = application { Window(onCloseRequest = ::exitApplication, title = "S26W10KMP") { App() } }
