package com.wkswind.muse

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabNavigator
import cafe.adriel.voyager.navigator.tab.TabOptions
import com.wkswind.muse.resources.Strings
import com.wkswind.muse.screens.DiscoverScreen
import com.wkswind.muse.screens.ExcerptsScreen
import com.wkswind.muse.screens.LibraryScreen
import com.wkswind.muse.ui.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

// 定义TabBar的标签页
enum class MuseTabScreen(
    val title: String
) : Tab {
    Excerpts(Strings.tabbar_excerpts),
    Discover(Strings.tabbar_discover),
    Library(Strings.tabbar_library);

    @Composable
    override fun Content() {
        when (this) {
            Excerpts -> ExcerptsScreen()
            Discover -> DiscoverScreen()
            Library -> LibraryScreen()
        }
    }

    override val options: TabOptions
        @Composable
        get() {
            return TabOptions(
                index = ordinal.toUShort(),
                title = title
            )
        }
}

@Composable
@Preview
fun App() {
    AppTheme {
        // 使用Voyager的TabNavigator
        TabNavigator(tab = MuseTabScreen.Excerpts) { tabNavigator ->
            Scaffold(
                bottomBar = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        MuseTabScreen.values().forEach { tab ->
                            Button(
                                modifier = Modifier
                                    .padding(4.dp),
                                onClick = {
                                    // 切换到选中的标签
                                    tabNavigator.current = tab
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (tabNavigator.current == tab) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant
                                    },
                                    contentColor = if (tabNavigator.current == tab) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                ),
                                shape = MaterialTheme.shapes.extraSmall
                            ) {
                                Text(
                                    text = tab.title,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(it)
                ) {
                    // 当前标签的内容
                    tabNavigator.current.Content()
                }
            }
        }
    }
}