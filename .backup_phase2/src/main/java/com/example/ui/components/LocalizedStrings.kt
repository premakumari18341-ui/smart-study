package com.example.ui.components

import com.example.data.model.AppLanguage

fun localized(lang: AppLanguage, hi: String, en: String): String = when (lang) {
    AppLanguage.HINDI -> hi
    AppLanguage.ENGLISH -> en
    AppLanguage.BILINGUAL -> "$hi • $en"
}

fun localizedLine(lang: AppLanguage, hi: String, en: String): String = when (lang) {
    AppLanguage.HINDI -> hi
    AppLanguage.ENGLISH -> en
    AppLanguage.BILINGUAL -> "$en ($hi)"
}
