package org.signal.appsettings.fork

/**
 * Everything [ForkSettingsScreen] needs to render.
 */
data class ForkSettingsState(
  val showReactionTimestamps: Boolean,
  val forceWebsocketMode: Boolean,
  val fastCustomReactionChange: Boolean,
  val copyTextOpensPopup: Boolean,
  val conversationDeleteInMenu: Boolean,
  val swipeToRightAction: String,
  val rangeMultiSelect: Boolean,
  val longPressMultiSelect: Boolean,
  val alsoShowProfileName: Boolean,
  val manageGroupTweaks: Boolean,
  val swipeToLeftAction: String,
  val trashNoPromptForMe: Boolean,
  val altCollapseMediaKeyboard: Boolean,
  val altCloseMediaSelection: Boolean,
  val stickerMruLongPressToPack: Boolean,
  val stickerKeyboardPackMru: Boolean,
  val doubleTapAction: String,
)
