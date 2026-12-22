package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0376Ff implements Runnable {
    public final /* synthetic */ C0382Fl A00;
    public final /* synthetic */ C0383Fm A01;
    public final /* synthetic */ C0384Fn A02;
    public final /* synthetic */ InterfaceC0385Fo A03;

    public RunnableC0376Ff(C0382Fl c0382Fl, InterfaceC0385Fo interfaceC0385Fo, C0383Fm c0383Fm, C0384Fn c0384Fn) {
        this.A00 = c0382Fl;
        this.A03 = interfaceC0385Fo;
        this.A01 = c0383Fm;
        this.A02 = c0384Fn;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (L0.A02(this)) {
            return;
        }
        try {
            this.A03.ABE(this.A00.A00, this.A00.A01, this.A01, this.A02);
        } catch (Throwable th) {
            L0.A00(th, this);
        }
    }
}
