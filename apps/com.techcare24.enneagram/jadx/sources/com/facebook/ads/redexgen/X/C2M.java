package com.facebook.ads.redexgen.X;

import android.os.Build;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2M extends F9 {
    public C2M(C0852Xy c0852Xy) {
        super(c0852Xy);
        setCarouselLayoutManager(c0852Xy);
    }

    @Nullable
    public S9 getFullscreenCarouselRecyclerViewAdapter() {
        if (getAdapter() instanceof S9) {
            return (S9) getAdapter();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.F9
    public C1040cB getLayoutManager() {
        return (C1040cB) super.getLayoutManager();
    }

    private void setCarouselLayoutManager(C0852Xy c0852Xy) {
        C1040cB c1040cB = new C1040cB(c0852Xy, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            c1040cB.A1V(true);
        }
        super.setLayoutManager(c1040cB);
    }

    @Override // com.facebook.ads.redexgen.X.F9
    public void setLayoutManager(C4T c4t) {
    }
}
