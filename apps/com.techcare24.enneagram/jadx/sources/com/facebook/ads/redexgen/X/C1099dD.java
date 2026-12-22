package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1099dD implements InterfaceC01495f {
    public final /* synthetic */ C00461d A00;
    public final /* synthetic */ C0852Xy A01;
    public final /* synthetic */ boolean A02;

    public C1099dD(C00461d c00461d, C0852Xy c0852Xy, boolean z) {
        this.A00 = c00461d;
        this.A01 = c0852Xy;
        this.A02 = z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01495f
    public final void AA1() {
        if (!JR.A1A(this.A01) || !this.A02) {
            this.A00.A04.A9v();
        } else {
            C00461d c00461d = this.A00;
            c00461d.A02 = PB.A01(this.A01, c00461d.A03, 1, new C1100dE(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01495f
    public final void AA2() {
        this.A00.A04.A9u(AdError.CACHE_ERROR);
    }
}
