package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1120dY implements InterfaceC01495f {
    public final /* synthetic */ C0379Fi A00;
    public final /* synthetic */ boolean A01;

    public C1120dY(C0379Fi c0379Fi, boolean z) {
        this.A00 = c0379Fi;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01495f
    public final void AA1() {
        if (!JR.A1D(this.A00.A04) || !this.A01) {
            this.A00.A0C.set(true);
            this.A00.A01.ACC(this.A00);
        } else {
            C0379Fi c0379Fi = this.A00;
            c0379Fi.A07 = PB.A01(c0379Fi.A04, (C1101dF) this.A00.A03, 0, new C1121dZ(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01495f
    public final void AA2() {
        this.A00.A01.ACF(this.A00, AdError.CACHE_ERROR);
    }
}
