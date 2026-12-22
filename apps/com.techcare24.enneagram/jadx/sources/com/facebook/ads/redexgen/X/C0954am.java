package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.am, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0954am implements InterfaceC01906v {
    public final /* synthetic */ C0940aY A00;

    public C0954am(C0940aY c0940aY) {
        this.A00 = c0940aY;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() throws Throwable {
        if (this.A00.A02.A0a() != EnumC01946z.A0I) {
            String strA06 = this.A00.A03.A06(10010);
            if (strA06 != null) {
                return this.A00.A08(strA06);
            }
            return this.A00.A07(AnonymousClass76.A07);
        }
        return this.A00.A07(AnonymousClass76.A04);
    }
}
