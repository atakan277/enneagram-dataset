package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0373Fc implements Runnable {
    public final /* synthetic */ C0382Fl A00;
    public final /* synthetic */ InterfaceC0385Fo A01;

    public RunnableC0373Fc(C0382Fl c0382Fl, InterfaceC0385Fo interfaceC0385Fo) {
        this.A00 = c0382Fl;
        this.A01 = interfaceC0385Fo;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (L0.A02(this)) {
            return;
        }
        try {
            this.A01.ABV(this.A00.A00, this.A00.A01);
        } catch (Throwable th) {
            L0.A00(th, this);
        }
    }
}
