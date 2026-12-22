package com.techcare24.enneagram.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.DataBindingUtil;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.databinding.ActivityPreTestBinding;

/* JADX INFO: loaded from: classes2.dex */
public class PreTestActivity extends GeneralActivity {
    private ActivityPreTestBinding binding;

    @Override // com.techcare24.enneagram.activities.GeneralActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPreTestBinding activityPreTestBinding = (ActivityPreTestBinding) DataBindingUtil.setContentView(this, R.layout.activity_pre_test);
        this.binding = activityPreTestBinding;
        activityPreTestBinding.setCallback(this);
        setCustomTitle(getString(R.string.personality_test));
        initRectangle4Ads(this.binding.fbAdViewLayout);
    }

    public void startTestClicked() {
        startActivity(new Intent(this, (Class<?>) TestActivity.class));
        finish();
    }
}
