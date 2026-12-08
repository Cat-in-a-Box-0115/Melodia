package com.lin0721.linmusic.desktop.app

import com.lin0721.linmusic.core.i18n.AppI18n
import com.lin0721.linmusic.core.i18n.ResolvedLanguage

// 仅 macOS 移植版使用的少量文案，上游文案表里没有对应条目，按当前界面语言二选一
internal fun macText(zh: String, en: String): String =
    if (AppI18n.currentLanguage == ResolvedLanguage.EN) en else zh
