package com.techcare24.enneagram.utils;

import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.adapters.AdsAdapter;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeTask extends TimerTask {
    private AdsAdapter adsAdapter;
    private RecyclerView adsList;
    private ScrollingLinearLayoutManager scrollManager;

    public SwipeTask(RecyclerView adsList, AdsAdapter adsAdapter, ScrollingLinearLayoutManager scrollManager) {
        this.adsList = adsList;
        this.adsAdapter = adsAdapter;
        this.scrollManager = scrollManager;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.adsList.post(new Runnable() { // from class: com.techcare24.enneagram.utils.SwipeTask$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m112lambda$run$0$comtechcare24enneagramutilsSwipeTask();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$run$0$com-techcare24-enneagram-utils-SwipeTask, reason: not valid java name */
    public /* synthetic */ void m112lambda$run$0$comtechcare24enneagramutilsSwipeTask() {
        this.adsList.smoothScrollToPosition((this.scrollManager.findFirstVisibleItemPosition() + 1) % this.adsAdapter.getItemCount());
    }
}
