package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0799Vx implements InterfaceC0339Dq {
    public final C0455Ii A00 = new C0455Ii(new byte[4]);
    public final /* synthetic */ C0797Vv A01;

    public C0799Vx(C0797Vv c0797Vv) {
        this.A01 = c0797Vv;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0339Dq
    public final void A48(C0456Ij c0456Ij) {
        if (c0456Ij.A0E() != 0) {
            return;
        }
        c0456Ij.A0Z(7);
        int iA04 = c0456Ij.A04() / 4;
        for (int i = 0; i < iA04; i++) {
            c0456Ij.A0a(this.A00, 4);
            int iA05 = this.A00.A04(16);
            this.A00.A08(3);
            if (iA05 == 0) {
                this.A00.A08(13);
            } else {
                int iA06 = this.A00.A04(13);
                this.A01.A06.put(iA06, new W0(new C0798Vw(this.A01, iA06)));
                C0797Vv.A01(this.A01);
            }
        }
        if (this.A01.A05 != 2) {
            this.A01.A06.remove(0);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0339Dq
    public final void A8K(C0468Iv c0468Iv, InterfaceC0314Ce interfaceC0314Ce, C0345Dw c0345Dw) {
    }
}
