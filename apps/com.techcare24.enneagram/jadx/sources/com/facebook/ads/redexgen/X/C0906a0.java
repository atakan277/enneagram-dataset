package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0906a0 implements InterfaceC01906v {
    public final /* synthetic */ C0887Zh A00;

    public C0906a0(C0887Zh c0887Zh) {
        this.A00 = c0887Zh;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        return this.A00.A08(Build.TAGS);
    }
}
