package com.windrr.couplewidgetapp.anniversary

import androidx.lifecycle.ViewModel
import com.windrr.couplewidgetapp.R
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AnniversaryViewModel(
    private val dao: AnniversaryDao
) : ViewModel() {

    private val _state = MutableStateFlow(AnniversaryState())
    val state: StateFlow<AnniversaryState> = _state.asStateFlow()

    private val _effect = Channel<AnniversarySideEffect>()
    val effect = _effect.receiveAsFlow()

    init {
        handleIntent(AnniversaryIntent.LoadAnniversaries)
    }

    fun handleIntent(intent: AnniversaryIntent) {
        when (intent) {
            is AnniversaryIntent.LoadAnniversaries -> loadAnniversaries()
            is AnniversaryIntent.AddAnniversary -> addAnniversary(intent)
            is AnniversaryIntent.UpdateAnniversary -> updateAnniversary(intent)
            is AnniversaryIntent.DeleteAnniversary -> deleteAnniversary(intent.id)
            is AnniversaryIntent.RestoreAnniversary -> restoreAnniversary(intent.item)
        }
    }

    private fun loadAnniversaries() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val items = dao.getAll()
                _state.update { it.copy(anniversaries = items, isLoading = false) }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false) }
                _effect.send(AnniversarySideEffect.ShowToast(R.string.msg_load_failed))
            }
        }
    }

    private fun addAnniversary(intent: AnniversaryIntent.AddAnniversary) {
        viewModelScope.launch {
            val newItem = AnniversaryItem(
                title = intent.title,
                dateMillis = intent.dateMillis,
                dateCount = intent.dateCount
            )
            dao.insert(newItem)

            loadAnniversaries()
            _effect.send(AnniversarySideEffect.ShowToast(R.string.msg_anniversary_added))
        }
    }

    private fun updateAnniversary(intent: AnniversaryIntent.UpdateAnniversary) {
        viewModelScope.launch {
            try {
                dao.updateById(
                    id = intent.id,
                    title = intent.title,
                    dateMillis = intent.dateMillis,
                    dateCount = intent.dateCount
                )
                loadAnniversaries()
                _effect.send(AnniversarySideEffect.ShowToast(R.string.msg_anniversary_updated))
            } catch (e: Exception) {
                _effect.send(AnniversarySideEffect.ShowToast(R.string.msg_update_failed))
            }
        }
    }

    private fun deleteAnniversary(id: Int) {
        viewModelScope.launch {
            val deleted = _state.value.anniversaries.firstOrNull { it.id == id }
            dao.deleteById(id)
            loadAnniversaries()
            if (deleted != null) {
                _effect.send(AnniversarySideEffect.Deleted(deleted))
            } else {
                _effect.send(AnniversarySideEffect.ShowToast(R.string.msg_anniversary_deleted))
            }
        }
    }

    // 삭제 직후 되돌리기: 같은 id로 다시 넣는다
    private fun restoreAnniversary(item: AnniversaryItem) {
        viewModelScope.launch {
            dao.insert(item)
            loadAnniversaries()
        }
    }

}