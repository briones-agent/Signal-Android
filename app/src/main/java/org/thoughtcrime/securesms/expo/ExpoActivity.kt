/*
 * Copyright 2026 Signal Messenger, LLC
 * SPDX-License-Identifier: AGPL-3.0-only
 */
package org.thoughtcrime.securesms.expo

import android.os.Bundle
import dev.expo.brownfield.BrownfieldActivity

/**
 * Hosts the Expo React Native screen shipped inside the shared fused AAR.
 */
class ExpoActivity : BrownfieldActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    showReactNativeFragment()
  }
}
