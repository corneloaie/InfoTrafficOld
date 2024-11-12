package core.share.di

import core.share.ShareService
import core.share.ShareServiceImpl
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val shareModule: Module = module {
    factory<ShareService> { ShareServiceImpl(inject()) }
}
