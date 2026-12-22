package com.facebook.ads.redexgen.X;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0864Yk implements InterfaceC01906v {
    public final /* synthetic */ C0862Yi A00;

    public C0864Yk(C0862Yi c0862Yi) {
        this.A00 = c0862Yi;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        return this.A00.A03(SystemClock.elapsedRealtime() / 1000.0f);
    }
}
