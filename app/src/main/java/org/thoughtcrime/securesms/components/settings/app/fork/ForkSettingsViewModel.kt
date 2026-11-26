package org.thoughtcrime.securesms.components.settings.app.fork

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.signal.appsettings.fork.ForkSettingsEvent
import org.signal.appsettings.fork.ForkSettingsState
import org.signal.appsettings.routes.AppSettingsNavigationEvent
import org.signal.appsettings.routes.AppSettingsRoute
import org.signal.appsettings.routes.navigateBack
import org.signal.appsettings.routes.navigateTo
import org.signal.core.ui.compose.EventDrivenViewModel
import org.signal.core.util.logging.Log
import org.thoughtcrime.securesms.keyvalue.SignalStore

/**
 * Drives [org.signal.appsettings.fork.ForkSettingsScreen]. Navigation goes straight to [parentEventEmitter].
 */
class ForkSettingsViewModel(
  private val parentEventEmitter: (AppSettingsNavigationEvent) -> Unit
) : EventDrivenViewModel<ForkSettingsEvent>(TAG) {

  companion object {
    private val TAG = Log.tag(ForkSettingsViewModel::class)
  }

  private val _state = MutableStateFlow(
    ForkSettingsState(
      showReactionTimestamps = ForkSettingsRepository.isShowReactionTimestamps(),
      forceWebsocketMode = ForkSettingsRepository.isForceWebsocketMode(),
      fastCustomReactionChange = ForkSettingsRepository.isFastCustomReactionChange(),
      copyTextOpensPopup = ForkSettingsRepository.isCopyTextOpensPopup(),
      conversationDeleteInMenu = ForkSettingsRepository.isConversationDeleteInMenu(),
      swipeToRightAction = ForkSettingsRepository.getSwipeToRightAction(),
      rangeMultiSelect = ForkSettingsRepository.isRangeMultiSelect(),
      longPressMultiSelect = ForkSettingsRepository.isLongPressMultiSelect(),
      alsoShowProfileName = ForkSettingsRepository.isAlsoShowProfileName(),
      manageGroupTweaks = ForkSettingsRepository.isManageGroupTweaks(),
      swipeToLeftAction = ForkSettingsRepository.getSwipeToLeftAction(),
      trashNoPromptForMe = ForkSettingsRepository.isTrashNoPromptForMe(),
      altCollapseMediaKeyboard = ForkSettingsRepository.isAltCollapseMediaKeyboard(),
      altCloseMediaSelection = ForkSettingsRepository.isAltCloseMediaSelection(),
      stickerMruLongPressToPack = ForkSettingsRepository.isStickerMruLongPressToPack(),
      stickerKeyboardPackMru = ForkSettingsRepository.isStickerKeyboardPackMru(),
      doubleTapAction = ForkSettingsRepository.getDoubleTapAction(),
    )
  )

  val state: StateFlow<ForkSettingsState> = _state.asStateFlow()

  override suspend fun processEvent(event: ForkSettingsEvent) {
    when (event) {
      ForkSettingsEvent.NavigateBackClicked -> parentEventEmitter.navigateBack()
      is ForkSettingsEvent.ShowReactionTimestampsChanged -> setShowReactionTimestamps(event.enabled)
      is ForkSettingsEvent.ForceWebsocketModeChanged -> setForceWebsocketMode(event.enabled)
      ForkSettingsEvent.SetIdentityKeysClicked -> parentEventEmitter.navigateTo(AppSettingsRoute.SetIdentityKeysRoute)
      is ForkSettingsEvent.FastCustomReactionChangeChanged -> setFastCustomReactionChange(event.enabled)
      is ForkSettingsEvent.CopyTextOpensPopupChanged -> setCopyTextOpensPopup(event.enabled)
      is ForkSettingsEvent.ConversationDeleteInMenuChanged -> setConversationDeleteInMenu(event.enabled)
      is ForkSettingsEvent.SwipeToRightActionChanged -> setSwipeToRightAction(event.action)
      is ForkSettingsEvent.RangeMultiSelectChanged -> setRangeMultiSelect(event.enabled)
      is ForkSettingsEvent.LongPressMultiSelectChanged -> setLongPressMultiSelect(event.enabled)
      is ForkSettingsEvent.AlsoShowProfileNameChanged -> setAlsoShowProfileName(event.enabled)
      is ForkSettingsEvent.ManageGroupTweaksChanged -> setManageGroupTweaks(event.enabled)
      is ForkSettingsEvent.SwipeToLeftActionChanged -> setSwipeToLeftAction(event.action)
      is ForkSettingsEvent.TrashNoPromptForMeChanged -> setTrashNoPromptForMe(event.enabled)
      ForkSettingsEvent.BackupIntervalClicked -> parentEventEmitter.navigateTo(AppSettingsRoute.BackupsRoute.Local())
      is ForkSettingsEvent.AltCollapseMediaKeyboardChanged -> setAltCollapseMediaKeyboard(event.enabled)
      is ForkSettingsEvent.AltCloseMediaSelectionChanged -> setAltCloseMediaSelection(event.enabled)
      is ForkSettingsEvent.StickerMruLongPressToPackChanged -> setStickerMruLongPressToPack(event.enabled)
      is ForkSettingsEvent.StickerKeyboardPackMruChanged -> setStickerKeyboardPackMru(event.enabled)
      is ForkSettingsEvent.DoubleTapActionChanged -> setDoubleTapAction(event.action)
    }
  }

  fun setShowReactionTimestamps(showReactionTimestamps: Boolean) {
    _state.update { it.copy(showReactionTimestamps = showReactionTimestamps) }
    SignalStore.settings.isShowReactionTimestamps = showReactionTimestamps
  }

  fun setForceWebsocketMode(forceWebsocketMode: Boolean) {
    _state.update { it.copy(forceWebsocketMode = forceWebsocketMode) }
    SignalStore.settings.isForceWebsocketModeSW = forceWebsocketMode
  }

  fun setFastCustomReactionChange(fastCustomReactionChange: Boolean) {
    _state.update { it.copy(fastCustomReactionChange = fastCustomReactionChange) }
    SignalStore.settings.isFastCustomReactionChange = fastCustomReactionChange
  }

  fun setCopyTextOpensPopup(copyTextOpensPopup: Boolean) {
    _state.update { it.copy(copyTextOpensPopup = copyTextOpensPopup) }
    SignalStore.settings.isCopyTextOpensPopup = copyTextOpensPopup
  }

  fun setConversationDeleteInMenu(conversationDeleteInMenu: Boolean) {
    _state.update { it.copy(conversationDeleteInMenu = conversationDeleteInMenu) }
    SignalStore.settings.isConversationDeleteInMenu = conversationDeleteInMenu
  }

  fun setSwipeToRightAction(swipeToRightAction: String) {
    _state.update { it.copy(swipeToRightAction = swipeToRightAction) }
    SignalStore.settings.swipeToRightAction = swipeToRightAction
  }

  fun setRangeMultiSelect(rangeMultiSelect: Boolean) {
    _state.update { it.copy(rangeMultiSelect = rangeMultiSelect) }
    SignalStore.settings.isRangeMultiSelect = rangeMultiSelect
  }

  fun setLongPressMultiSelect(longPressMultiSelect: Boolean) {
    _state.update { it.copy(longPressMultiSelect = longPressMultiSelect) }
    SignalStore.settings.isLongPressMultiSelect = longPressMultiSelect
  }

  fun setAlsoShowProfileName(alsoShowProfileName: Boolean) {
    _state.update { it.copy(alsoShowProfileName = alsoShowProfileName) }
    SignalStore.settings.isAlsoShowProfileName = alsoShowProfileName
  }

  fun setManageGroupTweaks(manageGroupTweaks: Boolean) {
    _state.update { it.copy(manageGroupTweaks = manageGroupTweaks) }
    SignalStore.settings.isAlsoShowProfileName = manageGroupTweaks
  }

  fun setSwipeToLeftAction(swipeToLeftAction: String) {
    _state.update { it.copy(swipeToLeftAction = swipeToLeftAction) }
    SignalStore.settings.swipeToLeftAction = swipeToLeftAction
  }

  fun setTrashNoPromptForMe(trashNoPromptForMe: Boolean) {
    _state.update { it.copy(trashNoPromptForMe = trashNoPromptForMe) }
    SignalStore.settings.isTrashNoPromptForMe = trashNoPromptForMe
  }

  fun setAltCollapseMediaKeyboard(altCollapseMediaKeyboard: Boolean) {
    _state.update { it.copy(altCollapseMediaKeyboard = altCollapseMediaKeyboard) }
    SignalStore.settings.isAltCollapseMediaKeyboard = altCollapseMediaKeyboard
  }

  fun setAltCloseMediaSelection(altCloseMediaSelection: Boolean) {
    _state.update { it.copy(altCloseMediaSelection = altCloseMediaSelection) }
    SignalStore.settings.isAltCloseMediaSelection = altCloseMediaSelection
  }

  fun setStickerMruLongPressToPack(stickerMruLongPressToPack: Boolean) {
    _state.update { it.copy(stickerMruLongPressToPack = stickerMruLongPressToPack) }
    SignalStore.settings.isStickerMruLongPressToPack = stickerMruLongPressToPack
  }

  fun setStickerKeyboardPackMru(stickerKeyboardPackMru: Boolean) {
    _state.update { it.copy(stickerKeyboardPackMru = stickerKeyboardPackMru) }
    SignalStore.settings.isStickerKeyboardPackMru = stickerKeyboardPackMru
  }

  fun setDoubleTapAction(doubleTapAction: String) {
    _state.update { it.copy(doubleTapAction = doubleTapAction) }
    SignalStore.settings.doubleTapAction = doubleTapAction
  }
}
