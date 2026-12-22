package com.facebook.ads.redexgen.X;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.core.view.InputDeviceCompat;
import java.io.IOException;
import kotlin.UByte;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W1 implements InterfaceC0312Cc {
    public static String[] A08 = {"", "mExdGVP0maPlz", "mtU4GW9lJGPRgwi7WTtJ47xTDMOD9Jvz", "mnVK2jaR5CYO63Y95SEKprVffrLm5k0s", "WHnhbYArFQVibafDHBFVvoYN0aOa9WUH", "bzekXst0bt0AdcZvIiwJXkkJcIHRgIjU", "gyTL2jV1VgKAzlNybmW", "q"};
    public static final InterfaceC0315Cf A09 = new W2();
    public long A00;
    public InterfaceC0314Ce A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final SparseArray<C0338Dp> A05;
    public final C0456Ij A06;
    public final C0468Iv A07;

    public W1() {
        this(new C0468Iv(0L));
    }

    public W1(C0468Iv c0468Iv) {
        this.A07 = c0468Iv;
        this.A06 = new C0456Ij(4096);
        this.A05 = new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final void A8I(InterfaceC0314Ce interfaceC0314Ce) {
        this.A01 = interfaceC0314Ce;
        interfaceC0314Ce.AEM(new C0818Wq(-9223372036854775807L));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x013c  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d  */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final int ADX(InterfaceC0313Cd interfaceC0313Cd, C0317Cj c0317Cj) throws InterruptedException, IOException {
        long j;
        if (!interfaceC0313Cd.AD8(this.A06.A00, 0, 4, true)) {
            return -1;
        }
        this.A06.A0Y(0);
        int iA08 = this.A06.A08();
        if (iA08 == 441) {
            return -1;
        }
        if (iA08 == 442) {
            interfaceC0313Cd.AD7(this.A06.A00, 0, 10);
            this.A06.A0Y(9);
            interfaceC0313Cd.AEt((this.A06.A0E() & 7) + 14);
            return 0;
        }
        if (iA08 == 443) {
            interfaceC0313Cd.AD7(this.A06.A00, 0, 2);
            this.A06.A0Y(0);
            interfaceC0313Cd.AEt(this.A06.A0I() + 6);
            return 0;
        }
        if (((iA08 & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            interfaceC0313Cd.AEt(1);
            return 0;
        }
        int i = iA08 & 255;
        C0338Dp c0338Dp = this.A05.get(i);
        if (!this.A02) {
            if (c0338Dp == null) {
                InterfaceC0331Di w9 = null;
                if (i == 189) {
                    w9 = new WG();
                    this.A03 = true;
                    this.A00 = interfaceC0313Cd.A7F();
                } else if ((i & 224) == 192) {
                    w9 = new W4();
                    this.A03 = true;
                    this.A00 = interfaceC0313Cd.A7F();
                } else if ((i & 240) == 224) {
                    w9 = new W9();
                    this.A04 = true;
                    this.A00 = interfaceC0313Cd.A7F();
                }
                if (w9 != null) {
                    w9.A4V(this.A01, new C0345Dw(i, 256));
                    c0338Dp = new C0338Dp(w9, this.A07);
                    this.A05.put(i, c0338Dp);
                }
            }
            if (this.A03) {
                boolean z = this.A04;
                if (A08[4].charAt(23) != 'N') {
                    throw new RuntimeException();
                }
                String[] strArr = A08;
                strArr[5] = "GuNYv8iGB9fWJbOt3uu3Za7wMxPGJegg";
                strArr[3] = "GUiTHbar7DdTUGk0lHWf4lwKJeXDLMXK";
                if (z) {
                    j = this.A00 + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                } else {
                    j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                }
            } else {
                j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            if (interfaceC0313Cd.A7F() > j) {
                this.A02 = true;
                this.A01.A5D();
            }
        }
        interfaceC0313Cd.AD7(this.A06.A00, 0, 2);
        this.A06.A0Y(0);
        int iA0I = this.A06.A0I() + 6;
        if (A08[2].charAt(13) != 'B') {
            A08[2] = "LU8WC4TuN3WXFvWf57u6WvD8Lscdw8Rq";
            if (c0338Dp == null) {
                interfaceC0313Cd.AEt(iA0I);
            } else {
                this.A06.A0W(iA0I);
                interfaceC0313Cd.readFully(this.A06.A00, 0, iA0I);
                this.A06.A0Y(6);
                c0338Dp.A03(this.A06);
                C0456Ij c0456Ij = this.A06;
                c0456Ij.A0X(c0456Ij.A05());
            }
        } else if (c0338Dp == null) {
            interfaceC0313Cd.AEt(iA0I);
        } else {
            this.A06.A0W(iA0I);
            interfaceC0313Cd.readFully(this.A06.A00, 0, iA0I);
            this.A06.A0Y(6);
            c0338Dp.A03(this.A06);
            C0456Ij c0456Ij2 = this.A06;
            c0456Ij2.A0X(c0456Ij2.A05());
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final void AEL(long j, long j2) {
        this.A07.A08();
        for (int i = 0; i < this.A05.size(); i++) {
            this.A05.valueAt(i).A02();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0312Cc
    public final boolean AEv(InterfaceC0313Cd interfaceC0313Cd) throws InterruptedException, IOException {
        byte[] bArr = new byte[14];
        interfaceC0313Cd.AD7(bArr, 0, 14);
        if (442 != (((bArr[0] & UByte.MAX_VALUE) << 24) | ((bArr[1] & UByte.MAX_VALUE) << 16) | ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[3] & UByte.MAX_VALUE)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        if (A08[7].length() == 3) {
            throw new RuntimeException();
        }
        A08[4] = "dWjhqjXulz1hd3AtKzuGBSPNQhOMyT1H";
        interfaceC0313Cd.A3K(bArr[13] & 7);
        interfaceC0313Cd.AD7(bArr, 0, 3);
        return 1 == ((bArr[2] & UByte.MAX_VALUE) | (((bArr[0] & UByte.MAX_VALUE) << 16) | ((bArr[1] & UByte.MAX_VALUE) << 8)));
    }
}
