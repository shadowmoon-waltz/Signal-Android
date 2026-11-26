/*
 * Copyright 2026 Signal Messenger, LLC
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.signal.appsettings.fork

/**
 * Everything that can happen on the fork settings screen: the user's interactions.
 */
sealed interface ForkSettingsEvent {

  /**
   * User tapped the navigation (back) icon.
   */
  data object NavigateBackClicked : ForkSettingsEvent

  data class ShowReactionTimestampsChanged(val enabled: Boolean) : ForkSettingsEvent

  data class ForceWebsocketModeChanged(val enabled: Boolean) : ForkSettingsEvent

  data object SetIdentityKeysClicked : ForkSettingsEvent

  data class FastCustomReactionChangeChanged(val enabled: Boolean) : ForkSettingsEvent

  data class CopyTextOpensPopupChanged(val enabled: Boolean) : ForkSettingsEvent

  data class ConversationDeleteInMenuChanged(val enabled: Boolean) : ForkSettingsEvent

  data class SwipeToRightActionChanged(val action: String) : ForkSettingsEvent

  data class RangeMultiSelectChanged(val enabled: Boolean) : ForkSettingsEvent

  data class LongPressMultiSelectChanged(val enabled: Boolean) : ForkSettingsEvent

  data class AlsoShowProfileNameChanged(val enabled: Boolean) : ForkSettingsEvent

  data class ManageGroupTweaksChanged(val enabled: Boolean) : ForkSettingsEvent

  data class SwipeToLeftActionChanged(val action: String) : ForkSettingsEvent

  data class TrashNoPromptForMeChanged(val enabled: Boolean) : ForkSettingsEvent

  data object BackupIntervalClicked : ForkSettingsEvent

  data class AltCollapseMediaKeyboardChanged(val enabled: Boolean) : ForkSettingsEvent

  data class AltCloseMediaSelectionChanged(val enabled: Boolean) : ForkSettingsEvent

  data class StickerMruLongPressToPackChanged(val enabled: Boolean) : ForkSettingsEvent

  data class StickerKeyboardPackMruChanged(val enabled: Boolean) : ForkSettingsEvent

  data class DoubleTapActionChanged(val action: String) : ForkSettingsEvent
}
