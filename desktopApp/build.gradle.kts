plugins { kotlin("jvm"); id("org.jetbrains.compose"); id("org.jetbrains.kotlin.plugin.compose") }
kotlin.jvmToolchain(17)
dependencies { implementation(project(":shared")); implementation(compose.desktop.currentOs); implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.10.2") }
compose.desktop { application { mainClass = "kr.ac.kumoh.s20230010.s26w10kmp.MainKt" } }
