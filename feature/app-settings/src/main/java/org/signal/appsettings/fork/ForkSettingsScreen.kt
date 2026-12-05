/*
 * Copyright 2026 Signal Messenger, LLC
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.signal.appsettings.fork

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import org.signal.appsettings.AppSettingsLazyColumn
import org.signal.appsettings.R
import org.signal.core.ui.compose.Rows
import org.signal.core.ui.compose.Scaffolds
import org.signal.core.ui.compose.SignalIcons

// SW: no test tags

@Composable
fun ForkSettingsScreen(
  state: ForkSettingsState,
  onEvent: (ForkSettingsEvent) -> Unit,
  modifier: Modifier = Modifier
) {
  Scaffolds.Settings(
    title = stringResource(R.string.preferences__fork_specific),
    onNavigationClick = { onEvent(ForkSettingsEvent.NavigateBackClicked) },
    navigationIcon = SignalIcons.ArrowStart.imageVector,
    navigationContentDescription = stringResource(R.string.ForkSettingsScreen__go_back),
    expandableTitle = true
  ) { paddingValues ->
    AppSettingsLazyColumn(
      scaffoldPadding = paddingValues,
    ) {
      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__show_reaction_timestamps),
          checked = state.showReactionTimestamps,
          onCheckChanged = { onEvent(ForkSettingsEvent.ShowReactionTimestampsChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__force_websocket_mode),
          label = stringResource(R.string.ForkSettingsFragment__force_websocket_mode_summary),
          checked = state.forceWebsocketMode,
          onCheckChanged = { onEvent(ForkSettingsEvent.ForceWebsocketModeChanged(it)) }
        )
      }

      item {
        Rows.TextRow(
          text = stringResource(R.string.ForkSettingsFragment__view_set_identity_keys),
          onClick = { onEvent(ForkSettingsEvent.SetIdentityKeysClicked) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__fast_custom_reaction_change),
          label = stringResource(R.string.ForkSettingsFragment__fast_custom_reaction_change_summary),
          checked = state.fastCustomReactionChange,
          onCheckChanged = { onEvent(ForkSettingsEvent.FastCustomReactionChangeChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__copy_text_opens_popup),
          label = stringResource(R.string.ForkSettingsFragment__copy_text_opens_popup_summary),
          checked = state.copyTextOpensPopup,
          onCheckChanged = { onEvent(ForkSettingsEvent.CopyTextOpensPopupChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__conversation_delete_in_menu),
          label = stringResource(R.string.ForkSettingsFragment__conversation_delete_in_menu_summary),
          checked = state.conversationDeleteInMenu,
          onCheckChanged = { onEvent(ForkSettingsEvent.ConversationDeleteInMenuChanged(it)) }
        )
      }

      item {
        Rows.RadioListRow(
          text = stringResource(R.string.ForkSettingsFragment__swipe_to_right_action),
          labels = stringArrayResource(R.array.ForkSettingsFragment__swipe_to_right_action__entries),
          values = stringArrayResource(R.array.ForkSettingsFragment__swipe_to_right_action__values),
          selectedValue = state.swipeToRightAction,
          onSelected = { onEvent(ForkSettingsEvent.SwipeToRightActionChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__range_multi_select),
          label = stringResource(R.string.ForkSettingsFragment__range_multi_select_summary),
          checked = state.rangeMultiSelect,
          onCheckChanged = { onEvent(ForkSettingsEvent.RangeMultiSelectChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__long_press_multi_select),
          label = stringResource(R.string.ForkSettingsFragment__long_press_multi_select_summary),
          checked = state.longPressMultiSelect,
          onCheckChanged = { onEvent(ForkSettingsEvent.LongPressMultiSelectChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__also_show_profile_name),
          label = stringResource(R.string.ForkSettingsFragment__also_show_profile_name_summary),
          checked = state.alsoShowProfileName,
          onCheckChanged = { onEvent(ForkSettingsEvent.AlsoShowProfileNameChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__manage_group_tweaks),
          label = stringResource(R.string.ForkSettingsFragment__manage_group_tweaks_summary),
          checked = state.manageGroupTweaks,
          onCheckChanged = { onEvent(ForkSettingsEvent.ManageGroupTweaksChanged(it)) }
        )
      }

      item {
        Rows.RadioListRow(
          text = stringResource(R.string.ForkSettingsFragment__swipe_to_left_action),
          labels = stringArrayResource(R.array.ForkSettingsFragment__swipe_to_left_action__entries),
          values = stringArrayResource(R.array.ForkSettingsFragment__swipe_to_left_action__values),
          selectedValue = state.swipeToLeftAction,
          onSelected = { onEvent(ForkSettingsEvent.SwipeToLeftActionChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__trash_no_prompt_for_me),
          label = stringResource(R.string.ForkSettingsFragment__trash_no_prompt_for_me_summary),
          checked = state.trashNoPromptForMe,
          onCheckChanged = { onEvent(ForkSettingsEvent.TrashNoPromptForMeChanged(it)) }
        )
      }

      item {
        Rows.TextRow(
          text = stringResource(R.string.ForkSettingsFragment__prompt_mp4_as_gif),
          label = stringResource(R.string.ForkSettingsFragment__prompt_mp4_as_gif_summary),
          onClick = { }
        )
      }

      item {
        Rows.TextRow(
          text = stringResource(R.string.fork__backup_interval),
          label = stringResource(R.string.ForkSettingsFragment__backup_interval_in_days_summary),
          onClick = { onEvent(ForkSettingsEvent.BackupIntervalClicked) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__alt_collapse_media_keyboard),
          label = stringResource(R.string.ForkSettingsFragment__alt_collapse_media_keyboard_summary),
          checked = state.altCollapseMediaKeyboard,
          onCheckChanged = { onEvent(ForkSettingsEvent.AltCollapseMediaKeyboardChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__alt_close_media_selection),
          label = stringResource(R.string.ForkSettingsFragment__alt_close_media_selection_summary),
          checked = state.altCloseMediaSelection,
          onCheckChanged = { onEvent(ForkSettingsEvent.AltCloseMediaSelectionChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__sticker_mru_long_press_to_pack),
          checked = state.stickerMruLongPressToPack,
          onCheckChanged = { onEvent(ForkSettingsEvent.StickerMruLongPressToPackChanged(it)) }
        )
      }

      item {
        Rows.ToggleRow(
          text = stringResource(R.string.ForkSettingsFragment__sticker_keyboard_pack_mru),
          checked = state.stickerKeyboardPackMru,
          onCheckChanged = { onEvent(ForkSettingsEvent.StickerKeyboardPackMruChanged(it)) }
        )
      }

      item {
        Rows.RadioListRow(
          text = stringResource(R.string.ForkSettingsFragment__double_tap_action),
          labels = stringArrayResource(R.array.ForkSettingsFragment__double_tap_action__entries),
          values = stringArrayResource(R.array.ForkSettingsFragment__double_tap_action__values),
          selectedValue = state.doubleTapAction,
          onSelected = { onEvent(ForkSettingsEvent.DoubleTapActionChanged(it)) }
        )
      }
    }
  }
}

// SW: no preview/preview state
