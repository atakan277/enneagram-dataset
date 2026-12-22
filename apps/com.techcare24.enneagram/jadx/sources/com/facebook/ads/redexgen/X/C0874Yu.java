package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0874Yu implements InterfaceC01906v {
    public final /* synthetic */ C0871Yr A00;

    public C0874Yu(C0871Yr c0871Yr) {
        this.A00 = c0871Yr;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (this.A00.A00 != null && Build.VERSION.SDK_INT >= 7) {
            C0871Yr c0871Yr = this.A00;
            return c0871Yr.A0F(c0871Yr.A04());
        }
        return this.A00.A07(AnonymousClass76.A07);
    }
}
