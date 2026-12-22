package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class T7 extends L8 {
    public final WeakReference<C0672Qw> A00;

    public T7(C0672Qw c0672Qw) {
        this.A00 = new WeakReference<>(c0672Qw);
    }

    public T7(WeakReference<C0672Qw> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void A06() {
        C0672Qw c0672Qw = this.A00.get();
        if (c0672Qw != null) {
            c0672Qw.A0U();
        }
    }
}
