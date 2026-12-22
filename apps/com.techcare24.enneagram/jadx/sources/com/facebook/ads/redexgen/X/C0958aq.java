package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0958aq implements InterfaceC01906v {
    public final /* synthetic */ C0940aY A00;

    public C0958aq(C0940aY c0940aY) {
        this.A00 = c0940aY;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (Build.VERSION.SDK_INT >= 26) {
            if (this.A00.A01 != null) {
                C0940aY c0940aY = this.A00;
                return c0940aY.A04(c0940aY.A01.category);
            }
            return this.A00.A07(AnonymousClass76.A07);
        }
        return this.A00.A07(AnonymousClass76.A05);
    }
}
