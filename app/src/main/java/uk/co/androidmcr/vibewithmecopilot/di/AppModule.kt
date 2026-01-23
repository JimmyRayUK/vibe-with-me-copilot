package uk.co.androidmcr.vibewithmecopilot.di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import uk.co.androidmcr.vibewithmecopilot.data.WakrRepository
import uk.co.androidmcr.vibewithmecopilot.data.WakrRepositoryImpl
import uk.co.androidmcr.vibewithmecopilot.presentation.WakrViewModel

val appModule = module {
    single<WakrRepository> { WakrRepositoryImpl() }
    viewModel { WakrViewModel(get()) }
}
