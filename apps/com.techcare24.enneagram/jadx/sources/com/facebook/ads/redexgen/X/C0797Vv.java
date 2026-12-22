package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0797Vv implements InterfaceC0312Cc {
    public static byte[] A0C;
    public static String[] A0D = {"1wQJeguTcmzEzlcqQISF6uciTtBYCHEI", "1z5HoD8RnfRsH4NGqOJrgtDb3AvWKmRf", "OZb5z3fyn7DmUcX5PD2FSiUNDYO3SJGv", "xysXnf11fptxvGLEVlqKxNXP96VBbPb9", "B9gj7Y4phCIGiISa5KNqUW4wq7x20Uai", "0XWjmjuElj7dnGBGcTqheWJCaJtkSIxV", "xem2h", "3rpnxRNe64JCaC2IexlmS1y9p5GeiPOv"};
    public static final InterfaceC0315Cf A0E;
    public static final long A0F;
    public static final long A0G;
    public static final long A0H;
    public int A00;
    public int A01;
    public InterfaceC0314Ce A02;
    public InterfaceC0346Dx A03;
    public boolean A04;
    public final int A05;
    public final SparseArray<InterfaceC0346Dx> A06;
    public final SparseBooleanArray A07;
    public final SparseIntArray A08;
    public final InterfaceC0344Dv A09;
    public final C0456Ij A0A;
    public final List<C0468Iv> A0B;

    public static String A0D(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0G() {
        A0C = new byte[]{-90, -88, -110, -104, -12, 18, 31, 31, 32, 37, -47, 23, 26, 31, 21, -47, 36, 42, 31, 20, -47, 19, 42, 37, 22, -33, -47, -2, 32, 36, 37, -47, 29, 26, 28, 22, 29, 42, -47, 31, 32, 37, -47, 18, -47, 5, 35, 18, 31, 36, 33, 32, 35, 37, -47, 4, 37, 35, 22, 18, 30, -33, -98, -102, -100, -116, -61, -64, -47, -66};
    }

    static {
        A0G();
        A0E = new C0800Vy();
        A0F = C0472Iz.A08(A0D(0, 4, 26));
        A0G = C0472Iz.A08(A0D(62, 4, 14));
        A0H = C0472Iz.A08(A0D(66, 4, 48));
    }

    public C0797Vv() {
        this(0);
    }

    public C0797Vv(int i) {
        this(1, i);
    }

    public C0797Vv(int i, int i2) {
        this(i, new C0468Iv(0L), new WC(i2));
    }

    public C0797Vv(int i, C0468Iv c0468Iv, InterfaceC0344Dv interfaceC0344Dv) {
        this.A09 = (InterfaceC0344Dv) IK.A01(interfaceC0344Dv);
        this.A05 = i;
        if (i == 1 || i == 2) {
            this.A0B = Collections.singletonList(c0468Iv);
        } else {
            this.A0B = new ArrayList();
            this.A0B.add(c0468Iv);
        }
        this.A0A = new C0456Ij(new byte[9400], 0);
        this.A07 = new SparseBooleanArray();
        this.A06 = new SparseArray<>();
        this.A08 = new SparseIntArray();
        A0F();
    }

    public static /* synthetic */ int A01(C0797Vv c0797Vv) {
        int i = c0797Vv.A01;
        c0797Vv.A01 = i + 1;
        return i;
    }

    private void A0F() {
        this.A07.clear();
        this.A06.clear();
        SparseArray<InterfaceC0346Dx> sparseArrayA4K = this.A09.A4K();
        int size = sparseArrayA4K.size();
        for (int i = 0; i < size; i++) {
            this.A06.put(sparseArrayA4K.keyAt(i), sparseArrayA4K.valueAt(i));
        }
        this.A06.put(0, new W0(new C0799Vx(this)));
        this.A03 = null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final void A8I(InterfaceC0314Ce interfaceC0314Ce) {
        this.A02 = interfaceC0314Ce;
        interfaceC0314Ce.AEM(new C0818Wq(-9223372036854775807L));
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x010d, code lost:
    
        if (r8 == r9) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010f, code lost:
    
        r13.A0A.A0Y(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0115, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x011b, code lost:
    
        if (r8 == r9) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011e, code lost:
    
        r0 = r8 + 1;
        r8 = r0 & 15;
        r1 = com.facebook.ads.redexgen.X.C0797Vv.A0D[1].charAt(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012e, code lost:
    
        if (r1 == 72) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0135, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0136, code lost:
    
        com.facebook.ads.redexgen.X.C0797Vv.A0D[3] = "dSZ0cSzoMmmORQANAKDw4NsHeD3mI6Jb";
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013d, code lost:
    
        if (r9 == r8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013f, code lost:
    
        r3.AEK();
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int ADX(com.facebook.ads.redexgen.X.InterfaceC0313Cd r14, com.facebook.ads.redexgen.X.C0317Cj r15) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0797Vv.ADX(com.facebook.ads.redexgen.X.Cd, com.facebook.ads.redexgen.X.Cj):int");
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final void AEL(long j, long j2) {
        int size = this.A0B.size();
        for (int i = 0; i < size; i++) {
            this.A0B.get(i).A08();
        }
        this.A0A.A0V();
        this.A08.clear();
        A0F();
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final boolean AEv(InterfaceC0313Cd interfaceC0313Cd) throws InterruptedException, IOException {
        byte[] bArr = this.A0A.A00;
        interfaceC0313Cd.AD7(bArr, 0, 940);
        int i = 0;
        while (A0D[1].charAt(3) == 'H') {
            A0D[1] = "vUfHgSsJvwNFwwToyev4j8iiTP0xmLzC";
            if (i >= 188) {
                return false;
            }
            int i2 = 0;
            while (true) {
                if (i2 == 5) {
                    interfaceC0313Cd.AEt(i);
                    return true;
                }
                int j = i2 * 188;
                if (bArr[j + i] != 71) {
                    break;
                }
                i2++;
            }
            i++;
        }
        throw new RuntimeException();
    }
}
