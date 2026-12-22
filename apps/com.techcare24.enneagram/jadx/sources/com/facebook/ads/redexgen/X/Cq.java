package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class Cq {
    public final InterfaceC0322Co A00;

    public abstract void A0B(C0456Ij c0456Ij, long j) throws C0265Af;

    public abstract boolean A0C(C0456Ij c0456Ij) throws C0265Af;

    public Cq(InterfaceC0322Co interfaceC0322Co) {
        this.A00 = interfaceC0322Co;
    }

    public final void A00(C0456Ij c0456Ij, long j) throws C0265Af {
        if (A0C(c0456Ij)) {
            A0B(c0456Ij, j);
        }
    }
}
