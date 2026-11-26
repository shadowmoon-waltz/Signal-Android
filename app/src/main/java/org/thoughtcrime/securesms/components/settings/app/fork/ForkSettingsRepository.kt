/*
 * Copyright 2026 Signal Messenger, LLC
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.thoughtcrime.securesms.components.settings.app.fork

import org.signal.appsettings.fork.ForkSettingsState
import org.thoughtcrime.securesms.keyvalue.SignalStore

/**
 * All of the storage access behind [ForkSettingsViewModel].
 */
object ForkSettingsRepository {

  fun isShowReactionTimestamps(): Boolean = SignalStore.settings.isShowReactionTimestamps

  fun setShowReactionTimestamps(showReactionTimestamps: Boolean) {
    SignalStore.settings.isShowReactionTimestamps = showReactionTimestamps
  }

  fun isForceWebsocketMode(): Boolean = SignalStore.settings.isForceWebsocketModeSW

  fun setForceWebsocketMode(forceWebsocketMode: Boolean) {
    SignalStore.settings.isForceWebsocketModeSW = forceWebsocketMode
  }

  fun isFastCustomReactionChange(): Boolean = SignalStore.settings.isFastCustomReactionChange

  fun setFastCustomReactionChange(fastCustomReactionChange: Boolean) {
    SignalStore.settings.isFastCustomReactionChange = fastCustomReactionChange
  }

  fun isCopyTextOpensPopup(): Boolean = SignalStore.settings.isCopyTextOpensPopup

  fun setCopyTextOpensPopup(copyTextOpensPopup: Boolean) {
    SignalStore.settings.isCopyTextOpensPopup = copyTextOpensPopup
  }

  fun isConversationDeleteInMenu(): Boolean = SignalStore.settings.isConversationDeleteInMenu

  fun setConversationDeleteInMenu(conversationDeleteInMenu: Boolean) {
    SignalStore.settings.isConversationDeleteInMenu = conversationDeleteInMenu
  }

  fun getSwipeToRightAction(): String = SignalStore.settings.swipeToRightAction

  fun setSwipeToRightAction(swipeToRightAction: String) {
    SignalStore.settings.swipeToRightAction = swipeToRightAction
  }

  fun isRangeMultiSelect(): Boolean = SignalStore.settings.isRangeMultiSelect

  fun setRangeMultiSelect(rangeMultiSelect: Boolean) {
    SignalStore.settings.isRangeMultiSelect = rangeMultiSelect
  }

  fun isLongPressMultiSelect(): Boolean = SignalStore.settings.isLongPressMultiSelect

  fun setLongPressMultiSelect(longPressMultiSelect: Boolean) {
    SignalStore.settings.isLongPressMultiSelect = longPressMultiSelect
  }

  fun isAlsoShowProfileName(): Boolean = SignalStore.settings.isAlsoShowProfileName

  fun setAlsoShowProfileName(alsoShowProfileName: Boolean) {
    SignalStore.settings.isAlsoShowProfileName = alsoShowProfileName
  }

  fun isManageGroupTweaks(): Boolean = SignalStore.settings.isManageGroupTweaks

  fun setManageGroupTweaks(manageGroupTweaks: Boolean) {
    SignalStore.settings.isAlsoShowProfileName = manageGroupTweaks
  }

  fun getSwipeToLeftAction(): String = SignalStore.settings.swipeToLeftAction

  fun setSwipeToLeftAction(swipeToLeftAction: String) {
    SignalStore.settings.swipeToLeftAction = swipeToLeftAction
  }

  fun isTrashNoPromptForMe(): Boolean = SignalStore.settings.isTrashNoPromptForMe

  fun setTrashNoPromptForMe(trashNoPromptForMe: Boolean) {
    SignalStore.settings.isTrashNoPromptForMe = trashNoPromptForMe
  }

  fun isAltCollapseMediaKeyboard(): Boolean = SignalStore.settings.isAltCollapseMediaKeyboard

  fun setAltCollapseMediaKeyboard(altCollapseMediaKeyboard: Boolean) {
    SignalStore.settings.isAltCollapseMediaKeyboard = altCollapseMediaKeyboard
  }

  fun isAltCloseMediaSelection(): Boolean = SignalStore.settings.isAltCloseMediaSelection

  fun setAltCloseMediaSelection(altCloseMediaSelection: Boolean) {
    SignalStore.settings.isAltCloseMediaSelection = altCloseMediaSelection
  }

  fun isStickerMruLongPressToPack(): Boolean = SignalStore.settings.isStickerMruLongPressToPack

  fun setStickerMruLongPressToPack(stickerMruLongPressToPack: Boolean) {
    SignalStore.settings.isStickerMruLongPressToPack = stickerMruLongPressToPack
  }

  fun isStickerKeyboardPackMru(): Boolean = SignalStore.settings.isStickerKeyboardPackMru

  fun setStickerKeyboardPackMru(stickerKeyboardPackMru: Boolean) {
    SignalStore.settings.isStickerKeyboardPackMru = stickerKeyboardPackMru
  }

  fun getDoubleTapAction(): String = SignalStore.settings.doubleTapAction

  fun setDoubleTapAction(doubleTapAction: String) {
    SignalStore.settings.doubleTapAction = doubleTapAction
  }
}
