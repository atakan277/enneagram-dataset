package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0435Ho extends IOException {
    public final int A00;
    public final C0431Hi A01;

    public C0435Ho(IOException iOException, C0431Hi c0431Hi, int i) {
        super(iOException);
        this.A01 = c0431Hi;
        this.A00 = i;
    }

    public C0435Ho(String str, C0431Hi c0431Hi, int i) {
        super(str);
        this.A01 = c0431Hi;
        this.A00 = i;
    }

    public C0435Ho(String str, IOException iOException, C0431Hi c0431Hi, int i) {
        super(str, iOException);
        this.A01 = c0431Hi;
        this.A00 = i;
    }
}
