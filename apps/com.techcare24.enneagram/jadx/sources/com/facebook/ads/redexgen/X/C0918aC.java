package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0918aC implements InterfaceC01906v {
    public final /* synthetic */ C0914a8 A00;

    public C0918aC(C0914a8 c0914a8) {
        this.A00 = c0914a8;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (this.A00.A00 != null) {
            C0914a8 c0914a8 = this.A00;
            return c0914a8.A08(c0914a8.A00.getAddress());
        }
        return this.A00.A07(AnonymousClass76.A06);
    }
}
