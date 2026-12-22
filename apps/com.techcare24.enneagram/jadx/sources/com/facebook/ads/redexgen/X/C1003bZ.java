package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1003bZ extends AbstractRunnableC0517Kv {
    public final /* synthetic */ C1000bW A00;
    public final /* synthetic */ KH A01;

    public C1003bZ(C1000bW c1000bW, KH kh) {
        this.A00 = c1000bW;
        this.A01 = kh;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0517Kv
    public final void A01() {
        if (this.A00.A00.A00() != null) {
            this.A00.A00.A00().onAdError(C0525Ld.A00(this.A01));
        }
    }
}
