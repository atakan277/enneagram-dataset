package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Z2 implements InterfaceC01906v {
    public final /* synthetic */ C0875Yv A00;

    public Z2(C0875Yv c0875Yv) {
        this.A00 = c0875Yv;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (this.A00.A01 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                C0875Yv c0875Yv = this.A00;
                return c0875Yv.A06(c0875Yv.A01.getLongVersionCode());
            }
            C0875Yv c0875Yv2 = this.A00;
            return c0875Yv2.A04(c0875Yv2.A01.versionCode);
        }
        return this.A00.A07(AnonymousClass76.A07);
    }
}
