package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0969b1 implements InterfaceC01906v {
    public final /* synthetic */ C0961at A00;

    public C0969b1(C0961at c0961at) {
        this.A00 = c0961at;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (this.A00.A00 != null) {
            C0961at c0961at = this.A00;
            return c0961at.A08(c0961at.A00.getGlEsVersion());
        }
        return this.A00.A07(AnonymousClass76.A07);
    }
}
