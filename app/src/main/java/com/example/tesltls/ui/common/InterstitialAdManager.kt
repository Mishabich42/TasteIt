package com.example.tesltls.ui.common

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

object InterstitialAdManager {
    private var interstitialAd: InterstitialAd? = null
    private var isLoading = false
    private var actionCounter = 0

    // Показувати рекламу на кожну 3-тю дію (можете змінити на 1 для тестування)
    private const val SHOW_EVERY_N_ACTIONS = 3

    // Офіційний тестовий Ad Unit ID для міжсторінкової реклами
    private const val AD_UNIT_ID = "ca-app-pub-3940256099942544/1033173712"

    fun loadAd(context: Context) {
        if (interstitialAd != null || isLoading) return

        isLoading = true
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            context,
            AD_UNIT_ID,
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                    isLoading = false
                    Log.d("AdMobInterstitial", "Міжсторінкова реклама завантажена")
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    interstitialAd = null
                    isLoading = false
                    Log.e("AdMobInterstitial", "Помилка завантаження: ${error.message}")
                }
            }
        )
    }

    fun showAdWithFrequency(activity: Activity?, onContinue: () -> Unit) {
        actionCounter++

        // Якщо ще не настав час показу або Activity недоступна — просто йдемо далі
        if (activity == null || actionCounter % SHOW_EVERY_N_ACTIONS != 0) {
            onContinue()
            return
        }

        val ad = interstitialAd
        if (ad != null) {
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    interstitialAd = null
                    loadAd(activity) // Підвантажуємо наступну рекламу
                    onContinue()
                }

                override fun onAdFailedToShowFullScreenContent(error: AdError) {
                    interstitialAd = null
                    loadAd(activity)
                    onContinue()
                }
            }
            ad.show(activity)
        } else {
            // Якщо реклама ще не встигла завантажитись — не затримуємо користувача
            loadAd(activity)
            onContinue()
        }
    }
}
