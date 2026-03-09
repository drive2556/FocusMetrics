package com.focusmetrics.ads

import android.app.Activity
import android.content.Context
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AdManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    // Replace with real Ad Unit ID before release
    private val interstitialAdUnitId = "ca-app-pub-3940256099942544/1033173712" // Test ID

    private var interstitialAd: InterstitialAd? = null
    private var isLoading = false
    private var lastShownMs = 0L

    private val minIntervalMs = 5 * 60 * 1000L // 5 minutes between ads

    init {
        preloadInterstitial()
    }

    fun preloadInterstitial() {
        if (isLoading || interstitialAd != null) return
        isLoading = true
        InterstitialAd.load(
            context,
            interstitialAdUnitId,
            AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                    isLoading = false
                }
                override fun onAdFailedToLoad(error: LoadAdError) {
                    interstitialAd = null
                    isLoading = false
                }
            }
        )
    }

    fun showInterstitialIfReady(activity: Activity) {
        val now = System.currentTimeMillis()
        if (now - lastShownMs < minIntervalMs) return
        val ad = interstitialAd ?: run { preloadInterstitial(); return }

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                interstitialAd = null
                preloadInterstitial()
            }
            override fun onAdFailedToShowFullScreenContent(error: AdError) {
                interstitialAd = null
                preloadInterstitial()
            }
        }

        ad.show(activity)
        lastShownMs = now
        interstitialAd = null
    }

    val isAdReady: Boolean
        get() = interstitialAd != null
}
