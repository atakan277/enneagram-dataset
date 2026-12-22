package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Z4 implements InterfaceC01906v {
    public final /* synthetic */ C0875Yv A00;

    public Z4(C0875Yv c0875Yv) {
        this.A00 = c0875Yv;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (this.A00.A01 != null) {
            C0875Yv c0875Yv = this.A00;
            return c0875Yv.A06(c0875Yv.A01.firstInstallTime);
        }
        return this.A00.A07(AnonymousClass76.A07);
    }
}
