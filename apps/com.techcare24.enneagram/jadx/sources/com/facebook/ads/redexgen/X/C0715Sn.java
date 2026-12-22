package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0715Sn extends L8 {
    public final /* synthetic */ C0714Sm A00;
    public final /* synthetic */ boolean A01;

    public C0715Sn(C0714Sm c0714Sm, boolean z) {
        this.A00 = c0714Sm;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void A06() {
        AbstractC0561Mp abstractC0561MpA08 = this.A00.A0E.A08();
        if (abstractC0561MpA08 == null) {
            return;
        }
        abstractC0561MpA08.setPageDetailsVisible((this.A01 || abstractC0561MpA08.A05()) ? false : true);
        abstractC0561MpA08.setToolbarActionMode(this.A00.getCloseButtonStyle());
    }
}
