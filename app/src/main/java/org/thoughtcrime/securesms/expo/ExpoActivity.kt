/*
 * Copyright 2026 Signal Messenger, LLC
 * SPDX-License-Identifier: AGPL-3.0-only
 */
package org.thoughtcrime.securesms.expo

import android.os.Bundle

/**
 * Hosts the Expo React Native screen shipped inside the signalexpo fused AAR
 * (built from ./expo-app via `npx expo-brownfield build:android --fused`).
 *
 * [BrownfieldActivity] comes from the AAR and lives in this same package; it
 * handles back-press forwarding between React Native and the host.
 */
class ExpoActivity : BrownfieldActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    showReactNativeFragment()
  }
}
