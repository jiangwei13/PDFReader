package com.Khairan.reader

import android.content.Intent
import android.os.Bundle
import com.huawei.recharge.featurexzy21.df
import com.p.b.base.APPContext
import com.p.b.base.BaseApplication

/**
 * 白包 Application：继承 oversea_base_module 的 BaseApplication。
 * MMKV / Firebase / FCM / Adjust / Activity 监听 / 广告 SDK 全链由 BaseApplication.onCreate 内部编排，
 * 子类只负责设置单例与 APPContext，并实现 3 个抽象方法。
 */
class PDFApplication : BaseApplication() {

    companion object {
        @JvmStatic
        var insApp: PDFApplication? = null
    }

    override fun onCreate() {
        super.onCreate()
        insApp = this
        // 保证白包有 context
        APPContext.setApplication(this)
    }

    override fun configureAdjustTokens() {
        AdjustTokens.initAdJustToken(this)
    }

    override fun openLaunchByOther(bundle: Bundle?, intent: Intent) {
        // 拉起 AdTransitActivity（能力 aar pop525.aar 提供 df.page）
        df.page(appBaseContext, intent)
    }

    override fun initPower() {
        // 初始化能力（能力 aar pop525.aar 提供 df.vir）
        df.vir(insApp)
    }
}
