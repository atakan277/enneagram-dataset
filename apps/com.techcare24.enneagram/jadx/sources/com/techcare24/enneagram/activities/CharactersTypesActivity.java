package com.techcare24.enneagram.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.DataBindingUtil;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.databinding.ActivityCharactersTypesBinding;

/* JADX INFO: loaded from: classes2.dex */
public class CharactersTypesActivity extends GeneralActivity {
    @Override // com.techcare24.enneagram.activities.GeneralActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCharactersTypesBinding activityCharactersTypesBinding = (ActivityCharactersTypesBinding) DataBindingUtil.setContentView(this, R.layout.activity_characters_types);
        activityCharactersTypesBinding.setCallback(this);
        setCustomTitle(getString(R.string.characters_types));
        initAds4(activityCharactersTypesBinding.fbAdViewLayout);
    }

    public void characterLayoutClicked() {
        startActivity(new Intent(this, (Class<?>) CharactersActivity.class));
    }

    public void mbtiCharacterLayoutClicked() {
        startActivity(new Intent(this, (Class<?>) MBTICharactersListActivity.class));
    }
}
