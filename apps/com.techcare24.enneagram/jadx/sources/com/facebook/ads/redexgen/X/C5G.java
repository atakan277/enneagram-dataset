package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5G {
    public static C0R A00(Context context, C8W c8w) {
        C0851Xx sdkContext = A07(context);
        C0U c0uA6i = c8w.A6i(sdkContext);
        if (c0uA6i != null) {
            return c0uA6i.A9T();
        }
        return new C1137dq();
    }

    public static C0852Xy A01(Activity activity) {
        return new C0852Xy(activity, A08(), A00(activity, A08()));
    }

    public static C0852Xy A02(Context context) {
        return new C0852Xy(context, A08(), new C1137dq());
    }

    public static C0852Xy A03(Context context) {
        return new C0852Xy(context, A08(), A00(context, A08()));
    }

    public static C0852Xy A04(Context context) {
        if (JR.A0o(context)) {
            return new C0852Xy(context, A08(), A00(context, A08()));
        }
        return A02(context);
    }

    public static C0852Xy A05(Context context) {
        return new C0852Xy(context, A08(), A00(context, A08()));
    }

    public static C0356El A06(Context context) {
        return new C0356El(context, A08(), A08().A6i(A07(context)));
    }

    public static C0851Xx A07(Context context) {
        return new C0851Xx(context, A08());
    }

    public static synchronized C8W A08() {
        return XW.A02();
    }
}
