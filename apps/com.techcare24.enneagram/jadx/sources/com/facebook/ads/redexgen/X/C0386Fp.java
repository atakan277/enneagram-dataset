package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0386Fp extends AbstractC1092d6 {
    public final /* synthetic */ C0379Fi A00;
    public final /* synthetic */ AbstractC1112dQ A01;
    public final /* synthetic */ C1101dF A02;
    public final /* synthetic */ boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0386Fp(C0379Fi c0379Fi, boolean z, boolean z2, C1101dF c1101dF, AbstractC1112dQ abstractC1112dQ) {
        super(z);
        this.A00 = c0379Fi;
        this.A03 = z2;
        this.A02 = c1101dF;
        this.A01 = abstractC1112dQ;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1092d6
    public final void A00() {
        this.A00.A01.ACF(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1092d6
    public final void A01(boolean z) {
        if (!JR.A1D(this.A00.A04) || !this.A03) {
            this.A00.A0C.set(true);
            this.A00.A01.ACC(this.A01);
        } else {
            C0379Fi c0379Fi = this.A00;
            c0379Fi.A07 = PB.A01(c0379Fi.A04, this.A02, 0, new C1119dX(this));
        }
    }
}
