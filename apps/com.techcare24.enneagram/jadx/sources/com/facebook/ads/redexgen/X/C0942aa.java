package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0942aa implements InterfaceC01906v {
    public final /* synthetic */ C0940aY A00;

    public C0942aa(C0940aY c0940aY) {
        this.A00 = c0940aY;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (this.A00.A01 != null) {
            C0940aY c0940aY = this.A00;
            return c0940aY.A08(c0940aY.A01.processName);
        }
        return this.A00.A07(AnonymousClass76.A07);
    }
}
