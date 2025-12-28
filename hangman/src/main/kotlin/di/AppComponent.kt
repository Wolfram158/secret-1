package di

import ru.academy.common.di.CommonModule
import ru.academy.feature_interactive.di.InteractiveModule
import ru.academy.feature_noninteractive.di.NonInteractiveModule

object AppComponent {
    internal val interactiveModule = InteractiveModule
    internal val noninteractiveModule = NonInteractiveModule
    internal val commonModule = CommonModule
}
