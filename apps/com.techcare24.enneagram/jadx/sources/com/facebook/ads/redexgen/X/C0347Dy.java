package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0347Dy {
    public final int A00;
    public final long A01;

    public C0347Dy(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public static C0347Dy A00(InterfaceC0313Cd interfaceC0313Cd, C0456Ij c0456Ij) throws InterruptedException, IOException {
        interfaceC0313Cd.AD7(c0456Ij.A00, 0, 8);
        c0456Ij.A0Y(0);
        int id = c0456Ij.A08();
        return new C0347Dy(id, c0456Ij.A0K());
    }
}
