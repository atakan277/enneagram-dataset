package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0844Xq extends L8 {
    public final /* synthetic */ C0851Xx A00;

    public C0844Xq(C0851Xx c0851Xx) {
        this.A00 = c0851Xx;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void A06() throws Throwable {
        for (C02298u event : C02288t.A02()) {
            C02288t.A0A(this.A00, event.A02(), event.A00(), event.A01(), false);
        }
        C02288t.A02().clear();
    }
}
