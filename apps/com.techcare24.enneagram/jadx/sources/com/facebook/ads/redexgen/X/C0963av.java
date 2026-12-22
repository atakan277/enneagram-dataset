package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0963av implements InterfaceC01906v {
    public final /* synthetic */ C0961at A00;

    public C0963av(C0961at c0961at) {
        this.A00 = c0961at;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (this.A00.A01 != null) {
            C0961at c0961at = this.A00;
            return c0961at.A08(c0961at.A01.processName);
        }
        return this.A00.A07(AnonymousClass76.A07);
    }
}
