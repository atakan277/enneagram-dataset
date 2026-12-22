package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0971b3 implements InterfaceC01906v {
    public final /* synthetic */ C0961at A00;

    public C0971b3(C0961at c0961at) {
        this.A00 = c0961at;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.A00.A02 != null) {
                C0961at c0961at = this.A00;
                return c0961at.A04(c0961at.A02.getLockTaskModeState());
            }
            return this.A00.A07(AnonymousClass76.A07);
        }
        return this.A00.A07(AnonymousClass76.A05);
    }
}
