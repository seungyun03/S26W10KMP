# 스마트 앱 프로그래밍 2026 · 10주차 Kotlin Multiplatform

PDF 4쪽 프로젝트명 S26W10KMP. 조직 식별자는 s20230010으로 변경했습니다.
PDF에는 지정 커밋 메시지가 없어 단계 설명을 커밋 메시지로 사용합니다.

1. 프로젝트 생성 및 Android/Desktop 공유 화면 (1~13쪽)
2. SongViewModel, StateFlow, 노래 20개 (14~15쪽)
3. ViewModel factory, collectAsStateWithLifecycle, LazyColumn (16~18쪽)

`gradlew.bat :desktopApp:run` 또는 Android Studio에서 androidApp을 실행합니다.
JDK 21, Android SDK 35가 필요합니다. iOS 공유 프레임워크는 Mac에서 빌드해야 합니다.
`shared/src/iosMain`에 ComposeUIViewController 진입점이 있습니다.

PDF의 최신 Preview import는 여기서 사용한 Compose 1.8.2에 맞는 org.jetbrains.compose.ui.tooling.preview.Preview로 조정했습니다.
실제 기기 설치나 iOS 서명·배포는 수행하지 않았습니다.
