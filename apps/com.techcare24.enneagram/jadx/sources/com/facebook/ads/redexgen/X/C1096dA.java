package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1096dA implements InterfaceC00541l {
    public final /* synthetic */ C00461d A00;

    public C1096dA(C00461d c00461d) {
        this.A00 = c00461d;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00541l
    public final void ABm(AdError adError) {
        this.A00.A04.A9u(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00541l
    public final void ABn() {
        this.A00.A04.A9v();
    }
}
