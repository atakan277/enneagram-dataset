package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1020bq extends AbstractRunnableC0517Kv {
    public final /* synthetic */ C1016bm A00;
    public final /* synthetic */ KH A01;

    public C1020bq(C1016bm c1016bm, KH kh) {
        this.A00 = c1016bm;
        this.A01 = kh;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0517Kv
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onError(this.A00.A01.A07(), C0525Ld.A00(this.A01));
        }
    }
}
