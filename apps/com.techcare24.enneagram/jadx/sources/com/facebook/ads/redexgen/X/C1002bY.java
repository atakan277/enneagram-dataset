package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1002bY extends AbstractRunnableC0517Kv {
    public final /* synthetic */ C1001bX A00;

    public C1002bY(C1001bX c1001bX) {
        this.A00 = c1001bX;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0517Kv
    public final void A01() {
        if (this.A00.A01.A00.A00() != null) {
            this.A00.A01.A00.A00().onAdsLoaded();
        }
    }
}
