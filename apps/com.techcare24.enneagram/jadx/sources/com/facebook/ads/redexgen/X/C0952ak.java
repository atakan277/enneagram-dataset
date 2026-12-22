package com.facebook.ads.redexgen.X;

import java.io.File;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0952ak implements InterfaceC01906v {
    public final /* synthetic */ C0940aY A00;

    public C0952ak(C0940aY c0940aY) {
        this.A00 = c0940aY;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        return this.A00.A06(new File(this.A00.A00.getApplicationInfo().publicSourceDir).length());
    }
}
