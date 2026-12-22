package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0899Zt implements InterfaceC01906v {
    public final /* synthetic */ C0887Zh A00;

    public C0899Zt(C0887Zh c0887Zh) {
        this.A00 = c0887Zh;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        return this.A00.A04(Build.VERSION.SDK_INT);
    }
}
