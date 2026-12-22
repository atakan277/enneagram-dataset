package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0601Od {
    public static final int A00 = MS.A00();

    public static void A00(C0852Xy c0852Xy, ViewGroup viewGroup, String str) {
        new T3(viewGroup, c0852Xy).A07(str);
        View view = new View(c0852Xy);
        view.setId(A00);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        MS.A0R(view, c0852Xy);
        viewGroup.addView(view, 0);
    }
}
