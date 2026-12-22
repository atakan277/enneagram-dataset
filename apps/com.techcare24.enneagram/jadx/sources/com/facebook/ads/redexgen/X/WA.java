package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WA implements InterfaceC0331Di {
    public static byte[] A06;
    public static String[] A07 = {"Jiy", "2wEJIBTa4RvP8yrIwKSodHRjo9", "akcZBAKpF", "EuZb8kUx1OZ", "XeLxT4hCbfpB8vk3L3qpbFThh9kK", "oaj", "R8TqjunyKtvNfOkCV", "nGIequV"};
    public int A00;
    public int A01;
    public long A02;
    public boolean A03;
    public final List<C0342Dt> A04;
    public final InterfaceC0322Co[] A05;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{117, 100, 100, 120, 125, 119, 117, 96, 125, 123, 122, 59, 112, 98, 118, 103, 97, 118, 103};
    }

    static {
        A01();
    }

    public WA(List<C0342Dt> list) {
        this.A04 = list;
        this.A05 = new InterfaceC0322Co[list.size()];
    }

    private boolean A02(C0456Ij c0456Ij, int i) {
        if (c0456Ij.A04() == 0) {
            return false;
        }
        if (c0456Ij.A0E() != i) {
            this.A03 = false;
        }
        this.A00--;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0331Di
    public final void A48(C0456Ij c0456Ij) {
        if (this.A03) {
            if (this.A00 == 2 && !A02(c0456Ij, 32)) {
                return;
            }
            if (this.A00 == 1 && !A02(c0456Ij, 0)) {
                return;
            }
            int iA06 = c0456Ij.A06();
            int iA04 = c0456Ij.A04();
            for (InterfaceC0322Co output : this.A05) {
                c0456Ij.A0Y(iA06);
                output.AEG(c0456Ij, iA04);
            }
            this.A01 += iA04;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0331Di
    public final void A4V(InterfaceC0314Ce interfaceC0314Ce, C0345Dw c0345Dw) {
        int i = 0;
        while (true) {
            InterfaceC0322Co[] interfaceC0322CoArr = this.A05;
            String[] strArr = A07;
            if (strArr[7].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[6] = "6Yign7KSgGvnaQ3UG";
            strArr2[0] = "Q7U";
            if (i < interfaceC0322CoArr.length) {
                C0342Dt c0342Dt = this.A04.get(i);
                c0345Dw.A05();
                InterfaceC0322Co interfaceC0322CoAFD = interfaceC0314Ce.AFD(c0345Dw.A03(), 3);
                interfaceC0322CoAFD.A5V(Format.A0A(c0345Dw.A04(), A00(0, 19, 88), null, -1, 0, Collections.singletonList(c0342Dt.A02), c0342Dt.A01, null));
                this.A05[i] = interfaceC0322CoAFD;
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0331Di
    public final void AD3() {
        if (this.A03) {
            for (InterfaceC0322Co interfaceC0322Co : this.A05) {
                interfaceC0322Co.AEH(this.A02, 1, this.A01, 0, null);
            }
            this.A03 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0331Di
    public final void AD4(long j, boolean z) {
        if (!z) {
            return;
        }
        this.A03 = true;
        this.A02 = j;
        this.A01 = 0;
        this.A00 = 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0331Di
    public final void AEK() {
        this.A03 = false;
    }
}
