import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.window.*
import androidx.compose.ui.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.loadImageBitmap
import androidx.compose.ui.unit.*
import java.io.File
import java.awt.Toolkit

data class DesktopIcon(val image: String, val label: String, val path: String)

@Composable
fun Wallpaper() {
    val image by remember{ mutableStateOf(loadImageBitmap(File("C:/Users/ethan/IdeaProjects/testEnviroment/src/main/resources/wallpaper.jpg").inputStream()))}
    Image(
    bitmap = image,
    contentDescription = "",
    modifier = Modifier.fillMaxSize(),
    contentScale = ContentScale.FillBounds
    )
}

@Composable
fun Icons(icons: List<DesktopIcon>) {
    Column{
        for (i in icons){
            val image by remember(i.image){mutableStateOf(loadImageBitmap(File(i.image).inputStream()))}
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { launchApp(i.path) }){
                Image(bitmap = image, contentDescription = i.label, modifier = Modifier.size(160.dp))
                Text(text=i.label, fontSize = 25.sp, color = Color(0xFFFFFFFF))
            }
        }

    }

}

@Composable
fun Taskbar(){
    Row(modifier = Modifier.background(Color(0xFFFFFFFF))){ Text("Hi")}
}

fun launchApp(path: String){
    val file = File(path)
    ProcessBuilder(file.absolutePath)
        .directory(file.parentFile)
        .start()

}

fun main() = application {
    val icons = listOf(DesktopIcon("C:\\Users\\ethan\\IdeaProjects\\testEnviroment\\src\\main\\resources\\chrome-logo.png", "Google Chrome", "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe"), DesktopIcon("C:\\Users\\ethan\\IdeaProjects\\testEnviroment\\src\\main\\resources\\msedge.ico", "Microsoft Edge", "C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe"))

    val screenSize = Toolkit.getDefaultToolkit().screenSize
    val width = screenSize.width.dp
    val height = (screenSize.height.dp) / 16


    val state = rememberWindowState(placement = WindowPlacement.Maximized)
    val iconState = rememberWindowState(placement = WindowPlacement.Maximized)
    val taskbarState = rememberWindowState(placement = WindowPlacement.Floating, height = height, width = width, position = WindowPosition(0.dp, screenSize.height.dp - height))


    Window(onCloseRequest = ::exitApplication, undecorated = true, alwaysOnTop = false, state = state, resizable = false, focusable = false) {
        Wallpaper()
    }
    Window(onCloseRequest = ::exitApplication, undecorated = true, alwaysOnTop = false, state = iconState, resizable = false, transparent = true, focusable = false) {
        Icons(icons)
    }

    Window(onCloseRequest = ::exitApplication, undecorated = true, alwaysOnTop = true, state = taskbarState, resizable = false, transparent = false, focusable = false) {
        Taskbar()
    }
}
