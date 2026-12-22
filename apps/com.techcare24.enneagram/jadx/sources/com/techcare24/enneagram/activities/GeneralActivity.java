package com.techcare24.enneagram.activities;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.techcare24.enneagram.BuildConfig;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.adapters.AdsAdapter;
import com.techcare24.enneagram.interfaces.AlertClickedCompletion;
import com.techcare24.enneagram.managers.AdsManager;
import com.techcare24.enneagram.managers.SharedPreferencesManager;
import com.techcare24.enneagram.models.classes.Ads;
import com.techcare24.enneagram.utils.Keys;
import com.techcare24.enneagram.utils.OnSingleClickListener;
import com.techcare24.enneagram.utils.PopupManager;
import com.techcare24.enneagram.utils.ScrollingLinearLayoutManager;
import com.techcare24.enneagram.utils.SwipeTask;
import com.techcare24.enneagram.viewModels.GeneralActivityViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

/* JADX INFO: loaded from: classes2.dex */
public class GeneralActivity extends AppCompatActivity {
    protected AdView adView;
    protected AdView adView1;
    protected AdView adView10;
    protected AdView adView11;
    protected AdView adView12;
    protected AdView adView13;
    protected AdView adView14;
    protected AdView adView2;
    protected AdView adView3;
    protected AdView adView4;
    protected AdView adView5;
    protected AdView adView6;
    protected AdView adView7;
    protected AdView adView8;
    protected AdView adView9;
    AdsAdapter adsAdapter;
    RecyclerView adsList;
    private ProgressDialog progressDialog;
    ScrollingLinearLayoutManager scrollManager;
    SwipeTask swipeTask;
    Timer swipeTimer;
    GeneralActivityViewModel viewModel;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setLayoutDirection(1);
        this.viewModel = (GeneralActivityViewModel) ViewModelProviders.of(this).get(GeneralActivityViewModel.class);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayOptions(16);
            getSupportActionBar().setCustomView(R.layout.custom_nav_bar);
            getSupportActionBar().getCustomView().findViewById(R.id.back_button).setOnClickListener(new View.OnClickListener() { // from class: com.techcare24.enneagram.activities.GeneralActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GeneralActivity.this.onBackPressed();
                }
            });
        }
        initProgressDialog();
        showInterstitialAd();
    }

    public void setCustomTitle(String title) {
        if (getSupportActionBar() != null) {
            ((TextView) getSupportActionBar().getCustomView().findViewById(R.id.title_text_view)).setText(title);
        }
    }

    public void showDownloadButton(boolean enable) {
        if (getSupportActionBar() != null) {
            if (enable) {
                getSupportActionBar().getCustomView().findViewById(R.id.download_button).setVisibility(0);
                getSupportActionBar().getCustomView().findViewById(R.id.download_button).setOnClickListener(new OnSingleClickListener() { // from class: com.techcare24.enneagram.activities.GeneralActivity.2
                    @Override // com.techcare24.enneagram.utils.OnSingleClickListener
                    public void onSingleClick(View v) {
                        PopupManager.downloadAppClicked(GeneralActivity.this, new AlertClickedCompletion() { // from class: com.techcare24.enneagram.activities.GeneralActivity.2.1
                            @Override // com.techcare24.enneagram.interfaces.AlertClickedCompletion
                            public void onCLicked(boolean event) {
                                if (event) {
                                    String strLoadPersonalityTestAppPackageId = SharedPreferencesManager.getInstance().loadPersonalityTestAppPackageId();
                                    try {
                                        GeneralActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + strLoadPersonalityTestAppPackageId)));
                                    } catch (ActivityNotFoundException unused) {
                                        GeneralActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + strLoadPersonalityTestAppPackageId)));
                                    }
                                }
                            }
                        });
                    }
                });
            } else {
                getSupportActionBar().getCustomView().findViewById(R.id.download_button).setVisibility(8);
            }
        }
    }

    private void initProgressDialog() {
        this.progressDialog = new ProgressDialog(this);
    }

    public void showProgressBar() {
        if (this.progressDialog.isShowing()) {
            return;
        }
        ProgressDialog progressDialogShow = ProgressDialog.show(this, null, null, false, false);
        this.progressDialog = progressDialogShow;
        progressDialogShow.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.progressDialog.setContentView(R.layout.progress_bar);
    }

    public void dismissProgressBar() {
        if (this.progressDialog.isShowing()) {
            this.progressDialog.dismiss();
        }
    }

    public void initAds(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_BANNER_ADS_ID, AdSize.BANNER_HEIGHT_50);
        this.adView = adView;
        view.addView(adView);
        this.adView.loadAd();
    }

    public void initAds2(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_BANNER2_ADS_ID, AdSize.BANNER_HEIGHT_90);
        this.adView2 = adView;
        view.addView(adView);
        this.adView2.loadAd();
    }

    public void initAds3(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_BANNER3_ADS_ID, AdSize.BANNER_HEIGHT_50);
        this.adView4 = adView;
        view.addView(adView);
        this.adView4.loadAd();
    }

    public void initAds4(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_BANNER4_ADS_ID, AdSize.BANNER_HEIGHT_50);
        this.adView5 = adView;
        view.addView(adView);
        this.adView5.loadAd();
    }

    public void initRectangleAds(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView1 = adView;
        view.addView(adView);
        this.adView1.loadAd();
    }

    public void initRectangle2Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE2_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView3 = adView;
        view.addView(adView);
        this.adView3.loadAd();
    }

    public void initRectangle3Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE3_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView6 = adView;
        view.addView(adView);
        this.adView6.loadAd();
    }

    public void initRectangle4Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE4_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView7 = adView;
        view.addView(adView);
        this.adView7.loadAd();
    }

    public void initRectangle5Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE5_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView8 = adView;
        view.addView(adView);
        this.adView8.loadAd();
    }

    public void initRectangle6Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE6_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView9 = adView;
        view.addView(adView);
        this.adView9.loadAd();
    }

    public void initRectangle7Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE7_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView10 = adView;
        view.addView(adView);
        this.adView10.loadAd();
    }

    public void initRectangle8Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE8_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView11 = adView;
        view.addView(adView);
        this.adView11.loadAd();
    }

    public void initRectangle9Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE9_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView12 = adView;
        view.addView(adView);
        this.adView12.loadAd();
    }

    public void initRectangle10Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE10_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView13 = adView;
        view.addView(adView);
        this.adView13.loadAd();
    }

    public void initRectangle11Ads(LinearLayout view) {
        AdView adView = new AdView(this, BuildConfig.FB_MEDIUM_RECTANGLE11_ADS_ID, AdSize.RECTANGLE_HEIGHT_250);
        this.adView14 = adView;
        view.addView(adView);
        this.adView14.loadAd();
    }

    public void showInterstitialAd() {
        if (Keys.interstitial_ad_count > 0 && Keys.interstitial_ad_count % 4 == 0) {
            new Handler().postDelayed(new Runnable() { // from class: com.techcare24.enneagram.activities.GeneralActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    AdsManager.getInstance().loadInterstitialAds();
                    Keys.interstitial_ad_count = 0;
                }
            }, 1000L);
        }
        Keys.interstitial_ad_count++;
    }

    private void stopScrollTimer() {
        Timer timer = this.swipeTimer;
        if (timer != null) {
            timer.cancel();
        }
        SwipeTask swipeTask = this.swipeTask;
        if (swipeTask != null) {
            swipeTask.cancel();
        }
    }

    private void resetScrollTimer() {
        stopScrollTimer();
        this.swipeTask = new SwipeTask(this.adsList, this.adsAdapter, this.scrollManager);
        this.swipeTimer = new Timer();
    }

    private void playCarousel() {
        resetScrollTimer();
        this.swipeTimer.schedule(this.swipeTask, 5000L, 5000L);
    }

    protected void refreshAdsHeader(final RecyclerView adsList) {
        this.adsList = adsList;
        adsList.setHasFixedSize(true);
        ScrollingLinearLayoutManager scrollingLinearLayoutManager = new ScrollingLinearLayoutManager(this, 0, false, 50);
        this.scrollManager = scrollingLinearLayoutManager;
        adsList.setLayoutManager(scrollingLinearLayoutManager);
        AdsAdapter adsAdapter = new AdsAdapter(this);
        this.adsAdapter = adsAdapter;
        adsList.setAdapter(adsAdapter);
        this.viewModel.getAds().observe(this, new Observer() { // from class: com.techcare24.enneagram.activities.GeneralActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m103x8473336b(adsList, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$refreshAdsHeader$0$com-techcare24-enneagram-activities-GeneralActivity, reason: not valid java name */
    public /* synthetic */ void m103x8473336b(RecyclerView recyclerView, List list) {
        ArrayList<Ads> arrayList = (ArrayList) list;
        if (arrayList.size() > 0) {
            recyclerView.setVisibility(0);
            this.adsAdapter.setData(arrayList);
            playCarousel();
        }
    }
}
