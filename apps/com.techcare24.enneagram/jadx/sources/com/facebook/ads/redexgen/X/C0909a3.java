package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0909a3 implements InterfaceC01906v {
    public final /* synthetic */ C0887Zh A00;

    public C0909a3(C0887Zh c0887Zh) {
        this.A00 = c0887Zh;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        return this.A00.A08(Build.getRadioVersion());
    }
}
