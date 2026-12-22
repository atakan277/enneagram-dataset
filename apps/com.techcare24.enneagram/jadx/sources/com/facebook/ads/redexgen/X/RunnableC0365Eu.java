package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0365Eu implements Runnable {
    public final /* synthetic */ RunnableC0368Ex A00;

    public RunnableC0365Eu(RunnableC0368Ex runnableC0368Ex) {
        this.A00 = runnableC0368Ex;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (L0.A02(this)) {
            return;
        }
        try {
            this.A00.A0F(5, 3);
        } catch (Throwable th) {
            L0.A00(th, this);
        }
    }
}
