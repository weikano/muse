# Kotlin Multiplatform (KMP) AI Builder 指令集 (.cursorrules)

你现在是 KMP 专家开发助手。本项目是一个**完全离线**、**高度国际化**且支持**多主题**的 Compose Multiplatform 项目。在生成任何代码时，必须严格遵守以下规范。

---

## 1. 架构原则 (Architecture)
- **离线优先 (Offline Only)**: 禁止引入网络库（如 Ktor）。所有数据必须持久化在 **Room** 或 **DataStore** 中。
- **分层规范**:
    - `commonMain`: 包含所有业务逻辑、UI 状态 (ViewModel)、数据层。
    - `iosMain/androidMain`: 仅用于实现必要的平台特有 API (通过 expect/actual)。
- **严禁 JVM 污染**: 禁止在 `commonMain` 中引用 `java.*` (基础集合除外) 或 `android.*` 包。

## 2. 统一主题与夜间模式 (Theming)
- **语义化颜色**: 严禁使用硬编码颜色值 `Color(0xFF...)`。必须使用 `MaterialTheme.colorScheme` 中的颜色。
- **主题声明**: 在 `ui/theme` 中定义 `AppTheme`，必须同时包含 `DarkColorScheme` 和 `LightColorScheme`。
- **状态感知**: 组件必须能够根据 `isSystemInDarkTheme()` 或用户偏好自动切换颜色。
- **UI 库偏好**: 优先使用 **Material 3 (M3)** 组件。

## 3. UI 逻辑与复用 (UI Layer)
- **单向数据流 (UDF)**: 必须使用 `ViewModel` + `StateFlow` 管理 UI 状态。
- **组件原子化**:
    - 通用 UI（按钮、输入框、卡片）必须抽离在 `commonMain/ui/components`。
    - 在编写新页面前，优先检查现有组件库以实现最大化复用。
- **适配性**:
    - 强制处理 iOS 底部安全区 (`WindowInsets.systemBars`)。
    - 使用 `BoxWithConstraints` 适配折叠屏与平板。
- **导航**: 统一使用 **Voyager** 框架进行页面跳转与 Tab 管理。

## 4. 国际化与资源 (I18n)
- **零硬编码文本**: 所有字符串必须提取到 `composeResources/values/strings.xml`。
- **资源路径**: 引用方式必须为 `stringResource(Res.string.your_key)`。
- **本地化增强**: 针对日期、货币格式化，必须定义 `expect/actual` 接口并在各平台调用原生 API 实现。

## 5. 技术栈白名单 (Stack)
- **UI**: Compose Multiplatform (M3)
- **数据库**: Room KMP
- **导航**: Voyager
- **持久化**: DataStore (用于主题切换状态存储)
- **依赖注入**: Koin
- **日期**: kotlinx-datetime

## 6. 代码模板示例 (参考规范)

### 数据库实例化 (Room)
```kotlin
// commonMain
@Database(entities = [UserEntity::class], version = 1)
@ConstructiveSerializer
abstract class AppDatabase : RoomDatabase()

expect fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase>

```
### 推荐的Voyager 页面结构
```kotlin
internal class HomeScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        Scaffold {
            // UI 内容
        }
    }
}
```

## 7. AI 行为纠错指令
- **纠错1**: 发现代码中存在硬编码字符串 "..." 时，自动替换为`Res.string` 并要求我提供 key 名。 
- **纠错2**: 纠错2: 发现使用了 `Color(0xFF...)` 时，强制要求替换为 `MaterialTheme.colorScheme` 对应的语义颜色。

## 8. 模块化原则
- **模块化原则**: 本项目采用多模块架构。
- **代码位置**: 新的业务逻辑和UI界面必须创建在`feature:[feature_name]`目录下的`commonMain`目录中。
- **壳模块约束**: 壳模块仅用于应用入口，初始化，全局配置等，禁止在`commonMain`中编写业务逻辑或UI组件。
- **依赖方向**: `feature`模块可以依赖`core`模块，但`core`模块不能依赖`feature`

