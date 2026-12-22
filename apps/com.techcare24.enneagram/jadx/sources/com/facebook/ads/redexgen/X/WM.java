package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WM implements InterfaceC0312Cc {
    public static byte[] A03;
    public static final InterfaceC0315Cf A04;
    public InterfaceC0314Ce A00;
    public DY A01;
    public boolean A02;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{95, 120, 112, 117, 124, 125, 57, 109, 118, 57, 125, 124, 109, 124, 107, 116, 112, 119, 124, 57, 123, 112, 109, 106, 109, 107, 124, 120, 116, 57, 109, 96, 105, 124};
    }

    static {
        A02();
        A04 = new WN();
    }

    public static C0456Ij A00(C0456Ij c0456Ij) {
        c0456Ij.A0Y(0);
        return c0456Ij;
    }

    private boolean A03(InterfaceC0313Cd interfaceC0313Cd) throws InterruptedException, IOException {
        DU du = new DU();
        if (!du.A03(interfaceC0313Cd, true) || (du.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(du.A00, 8);
        C0456Ij c0456Ij = new C0456Ij(length);
        interfaceC0313Cd.AD7(c0456Ij.A00, 0, length);
        C0456Ij scratch = A00(c0456Ij);
        if (WO.A04(scratch)) {
            this.A01 = new WO();
        } else {
            C0456Ij scratch2 = A00(c0456Ij);
            if (WJ.A06(scratch2)) {
                this.A01 = new WJ();
            } else {
                C0456Ij scratch3 = A00(c0456Ij);
                if (!WL.A04(scratch3)) {
                    return false;
                }
                this.A01 = new WL();
            }
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final void A8I(InterfaceC0314Ce interfaceC0314Ce) {
        this.A00 = interfaceC0314Ce;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final int ADX(InterfaceC0313Cd interfaceC0313Cd, C0317Cj c0317Cj) throws InterruptedException, IOException {
        if (this.A01 == null) {
            if (A03(interfaceC0313Cd)) {
                interfaceC0313Cd.AEB();
            } else {
                throw new C0265Af(A01(0, 34, 107));
            }
        }
        if (!this.A02) {
            InterfaceC0322Co interfaceC0322CoAFD = this.A00.AFD(0, 1);
            this.A00.A5D();
            this.A01.A06(this.A00, interfaceC0322CoAFD);
            this.A02 = true;
        }
        return this.A01.A02(interfaceC0313Cd, c0317Cj);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final void AEL(long j, long j2) {
        DY dy = this.A01;
        if (dy != null) {
            dy.A05(j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final boolean AEv(InterfaceC0313Cd interfaceC0313Cd) throws InterruptedException, IOException {
        try {
            return A03(interfaceC0313Cd);
        } catch (C0265Af unused) {
            return false;
        }
    }
}
