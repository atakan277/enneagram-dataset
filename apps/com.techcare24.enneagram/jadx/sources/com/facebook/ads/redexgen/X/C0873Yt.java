package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0873Yt implements InterfaceC01906v {
    public final /* synthetic */ C0871Yr A00;

    public C0873Yt(C0871Yr c0871Yr) {
        this.A00 = c0871Yr;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.A00.A00 != null) {
                C0871Yr c0871Yr = this.A00;
                return c0871Yr.A0F(c0871Yr.A00.isDeviceIdleMode());
            }
            return this.A00.A07(AnonymousClass76.A07);
        }
        return this.A00.A07(AnonymousClass76.A05);
    }
}
