package com.windrr.couplewidgetapp.anniversary

import androidx.annotation.StringRes

sealed interface AnniversarySideEffect {
    data class ShowToast(@StringRes val messageRes: Int) : AnniversarySideEffect
    data class Deleted(val item: AnniversaryItem) : AnniversarySideEffect
}
