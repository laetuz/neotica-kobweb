---
layout: .components.layouts.ForumPostLayout
routeOverride: why-we-targeted-android-1-5-for-holomarket
title: "Why We Targeted Android 1.5 (minSdkVersion 3) Instead of Modern Jetpack"
summary: "Modern Android templates assume API 24+, 40 MB APKs, and TLS 1.3. Here is why HoloMarket deliberately stayed at minSdkVersion 3 and 649 KB."
topic: HoloMarket
tags: Legacy Android, Engineering
prefix: Opinion
author: Martin
role: Neotica Maintainer
date: "2026-12-29"
sticky: false
---

If you open Android Studio today and create a blank app, the template starts you around Android 7.0 or Android 8.0, pulls in dozens of AndroidX artifacts, and ships a multi-megabyte APK before you have rendered a single list item.

For a modern flagship app, that tradeoff makes sense. For a third-party app store meant to rescue vintage Android hardware, it completely defeats the purpose.

## Raising minSdk Is Almost Always a Choice, Not a Necessity

Most third-party app stores did not drop Android 2.3 Gingerbread or Android 4.4 KitKat because those phones suddenly became incapable of downloading a JSON feed and launching `PackageInstaller`. They dropped them because modern dependency graphs—OkHttp 4+, Kotlin coroutines, Jetpack Compose, Material 3—quietly raised the floor until old Dalvik devices could no longer even parse the APK.

With [HoloMarket](/holomarket), we flipped that priority around:

- **Target `minSdkVersion 3` (Android 1.5 Cupcake) first.** Every feature has to justify its cost in memory, binary size, and API compatibility.
- **Keep the APK tiny.** HoloMarket v1.6.1 weighs **649 KB**—small enough to transfer over Bluetooth, fit on a 128 MB `/data` partition, or download over slow Wi-Fi without blinking.
- **Zero Google Play Services.** Relying on proprietary Play APIs guarantees an expiration date controlled by someone else.
- **Legacy-compatible HTTP/JSON transport.** On an unpatched Android 2.3 or 4.0 handset, modern TLS 1.2/1.3 handshakes and expired root CAs break standard HTTPS clients before the first screen loads.

## Constraints Produce Cleaner Software

Building inside Android 1.5–4.4 constraints forced discipline. There are no 200 MB WebView wrappers, no background telemetry daemons, and no animated splash screens chewing through 256 MB of RAM. You open HoloMarket, browse categories, inspect a version's Min SDK, and tap Download.

If you want the neutral technical comparison against F-Droid, Aurora Store, and Appteka, see our official guide on [the best app stores for old Android phones](/guides/best-app-stores-for-old-android).
