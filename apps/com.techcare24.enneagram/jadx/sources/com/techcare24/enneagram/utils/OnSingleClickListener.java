package com.techcare24.enneagram.utils;

import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OnSingleClickListener implements View.OnClickListener {
    private static final long MIN_CLICK_INTERVAL = 600;
    private long mLastClickTime;

    public abstract void onSingleClick(View v);

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.mLastClickTime;
        this.mLastClickTime = jUptimeMillis;
        if (j <= MIN_CLICK_INTERVAL) {
            return;
        }
        onSingleClick(v);
    }
}
