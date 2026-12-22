package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0968b0 implements InterfaceC01906v {
    public final /* synthetic */ C0961at A00;

    public C0968b0(C0961at c0961at) {
        this.A00 = c0961at;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (this.A00.A00 != null) {
            C0961at c0961at = this.A00;
            return c0961at.A04(c0961at.A00.reqInputFeatures);
        }
        return this.A00.A07(AnonymousClass76.A07);
    }
}
