package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1018bo extends AbstractRunnableC0517Kv {
    public final /* synthetic */ C1016bm A00;

    public C1018bo(C1016bm c1016bm) {
        this.A00 = c1016bm;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0517Kv
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onAdClicked(this.A00.A01.A07());
        }
    }
}
