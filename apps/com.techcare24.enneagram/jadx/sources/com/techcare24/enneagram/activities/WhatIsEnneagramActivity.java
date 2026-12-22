package com.techcare24.enneagram.activities;

import android.os.Bundle;
import androidx.databinding.DataBindingUtil;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.databinding.ActivityWhatIsEnneagramBinding;

/* JADX INFO: loaded from: classes2.dex */
public class WhatIsEnneagramActivity extends GeneralActivity {
    private ActivityWhatIsEnneagramBinding binding;

    @Override // com.techcare24.enneagram.activities.GeneralActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = (ActivityWhatIsEnneagramBinding) DataBindingUtil.setContentView(this, R.layout.activity_what_is_enneagram);
        setCustomTitle(getString(R.string.what_is_enneagram));
        initAds2(this.binding.fbAdViewLayout);
        initAds4(this.binding.fbAdViewLayout1);
    }
}
