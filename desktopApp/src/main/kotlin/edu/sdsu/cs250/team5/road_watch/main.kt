package edu.sdsu.cs250.team5.road_watch

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import dev.datlag.kcef.KCEF
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import edu.sdsu.cs250.team5.road_watch.storage.SqliteHazardRepository
import edu.sdsu.cs250.team5.road_watch.storage.SqliteAccountRepository
import edu.sdsu.cs250.team5.road_watch.storage.initializeDatabase

fun main() {
    // Desktop uses the real SQLite store (JVM-only) — set it before the UI starts.
    initializeDatabase()
    HazardRepositoryProvider.current = SqliteHazardRepository()
    AccountRepositoryProvider.current = SqliteAccountRepository()

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "RoadWatch",
        ) {
            var initialized by remember {
                mutableStateOf(false)
            }

            LaunchedEffect(Unit) {
                withContext(Dispatchers.IO) {
                    KCEF.init(
                        builder = {
                            installDir(File("kcef-bundle"))
                            download {
                                github {
                                    release("jbr-release-17.0.12b1207.37")
                                }
                            }


                            progress {
                                onInitialized {
                                    initialized = true
                                }
                            }

                            settings {
                                noSandbox = true
                            }
                        },
                        onError = {
                            it?.printStackTrace()
                        },
                    )
                }
            }

            if (initialized) {
                App()
            } else {
                BasicText("Initializing Map Engine...")
            }
        }
    }
}
