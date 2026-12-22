package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0380Fj implements Runnable {
    public final /* synthetic */ C0382Fl A00;
    public final /* synthetic */ C0384Fn A01;
    public final /* synthetic */ InterfaceC0385Fo A02;

    public RunnableC0380Fj(C0382Fl c0382Fl, InterfaceC0385Fo interfaceC0385Fo, C0384Fn c0384Fn) {
        this.A00 = c0382Fl;
        this.A02 = interfaceC0385Fo;
        this.A01 = c0384Fn;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (L0.A02(this)) {
            return;
        }
        try {
            this.A02.AAZ(this.A00.A00, this.A00.A01, this.A01);
        } catch (Throwable th) {
            L0.A00(th, this);
        }
    }
}
