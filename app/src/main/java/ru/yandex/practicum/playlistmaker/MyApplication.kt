package ru.yandex.practicum.playlistmaker

import android.app.Application
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.context.GlobalContext.startKoin
import org.koin.dsl.module
import ru.yandex.practicum.playlistmaker.data.di.repositoryModule
import ru.yandex.practicum.playlistmaker.ui.view_model.SearchViewModel

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            val viewModelModule = module {
                viewModel {
                    SearchViewModel(get())
                }
            }
            modules(repositoryModule, viewModelModule)
        }
    }
}