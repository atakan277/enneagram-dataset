package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0552Mg {

    @Nullable
    public static C0552Mg A02;
    public final C0734Th A00;
    public final C0554Mi A01;

    public C0552Mg(C0852Xy c0852Xy, Executor executor, C9H c9h) {
        this.A01 = new C0554Mi(c0852Xy);
        this.A00 = new C0734Th(executor, c9h, c0852Xy);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C0852Xy c0852Xy, Executor executor, C9H c9h) {
        if (!JR.A10(c0852Xy)) {
            return;
        }
        C0552Mg c0552Mg = A02;
        if (c0552Mg == null) {
            A02 = new C0552Mg(c0852Xy, executor, c9h);
            A02.A00();
        } else {
            c0552Mg.A02(c9h);
        }
    }

    private void A02(C9H c9h) {
        this.A00.A07(c9h);
    }
}
