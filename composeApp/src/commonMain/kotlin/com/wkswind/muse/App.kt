package com.wkswind.muse

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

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
    val title: String,
    val selectedIcon: @Composable () -> Unit,
    val unselectedIcon: @Composable () -> Unit
) : Tab {
    Excerpts(
        title = Strings.tabbar_excerpts,
        selectedIcon = { Icon(Icons.Filled.EditNote, contentDescription = Strings.tabbar_excerpts) },
        unselectedIcon = { Icon(Icons.Outlined.EditNote, contentDescription = Strings.tabbar_excerpts) }
    ),
    Discover(
        title = Strings.tabbar_discover,
        selectedIcon = { Icon(Icons.Filled.Explore, contentDescription = Strings.tabbar_discover) },
        unselectedIcon = { Icon(Icons.Outlined.Explore, contentDescription = Strings.tabbar_discover) }
    ),
    Library(
        title = Strings.tabbar_library,
        selectedIcon = { Icon(Icons.Filled.Book, contentDescription = Strings.tabbar_library) },
        unselectedIcon = { Icon(Icons.Outlined.Book, contentDescription = Strings.tabbar_library) }
    );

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App(isDarkTheme: Boolean = false, onThemeChange: () -> Unit = {}, onClose: () -> Unit = {}) {
    AppTheme(useDarkTheme = isDarkTheme) {
        // 使用Voyager的TabNavigator
        TabNavigator(tab = MuseTabScreen.Excerpts) { tabNavigator ->
            Scaffold(
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            titleContentColor = MaterialTheme.colorScheme.onPrimary,
                            actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        title = {
                            Text("muse")
                        },
                        actions = {
                            // 主题切换按钮
                            IconButton(onClick = onThemeChange) {
                                Icon(
                                    imageVector = if (isDarkTheme) {
                                        Icons.Filled.LightMode
                                    } else {
                                        Icons.Filled.DarkMode
                                    },
                                    contentDescription = if (isDarkTheme) {
                                        "切换到浅色主题"
                                    } else {
                                        "切换到深色主题"
                                    }
                                )
                            }
                            
                            IconButton(onClick = onClose) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "关闭应用"
                                )
                            }
                        }
                    )
                },
                bottomBar = {
                    NavigationBar(
                        modifier = Modifier.navigationBarsPadding()
                    ) {
                        MuseTabScreen.values().forEach { tab ->
                            NavigationBarItem(
                                selected = tabNavigator.current == tab,
                                onClick = { tabNavigator.current = tab },
                                icon = {
                                    if (tabNavigator.current == tab) {
                                        tab.selectedIcon()
                                    } else {
                                        tab.unselectedIcon()
                                    }
                                },
                                label = { Text(tab.title) },
                                alwaysShowLabel = true
                            )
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