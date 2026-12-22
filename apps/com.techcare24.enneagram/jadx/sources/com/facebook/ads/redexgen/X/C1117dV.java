package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1117dV implements InterfaceC00541l {
    public final /* synthetic */ C0379Fi A00;

    public C1117dV(C0379Fi c0379Fi) {
        this.A00 = c0379Fi;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00541l
    public final void ABm(AdError adError) {
        this.A00.A01.ACF(this.A00, adError);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00541l
    public final void ABn() {
        this.A00.A0C.set(true);
        this.A00.A01.ACC(this.A00);
    }
}
