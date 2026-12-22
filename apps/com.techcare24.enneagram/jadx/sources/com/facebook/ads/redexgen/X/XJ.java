package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XJ implements InterfaceC0447Ia {
    public static byte[] A04;

    @Nullable
    public XG A00;

    @Nullable
    public InterfaceC0447Ia A01;
    public final AJ A02;
    public final C0763Uk A03;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{95, 103, 126, 102, 123, 98, 126, 119, 50, 96, 119, 124, 118, 119, 96, 119, 96, 50, ByteCompanionObject.MAX_VALUE, 119, 118, 123, 115, 50, 113, 126, 125, 113, 121, 97, 50, 119, 124, 115, 112, 126, 119, 118, 60};
    }

    public XJ(AJ aj, IN in) {
        this.A02 = aj;
        this.A03 = new C0763Uk(in);
    }

    private void A01() {
        this.A03.A02(this.A01.A7H());
        C0267Ah playbackParameters = this.A01.A7E();
        if (!playbackParameters.equals(this.A03.A7E())) {
            this.A03.AEf(playbackParameters);
            this.A02.ABo(playbackParameters);
        }
    }

    private boolean A03() {
        XG xg = this.A00;
        return (xg == null || xg.A8R() || (!this.A00.A8c() && this.A00.A84())) ? false : true;
    }

    public final long A04() {
        if (A03()) {
            A01();
            return this.A01.A7H();
        }
        return this.A03.A7H();
    }

    public final void A05() {
        this.A03.A00();
    }

    public final void A06() {
        this.A03.A01();
    }

    public final void A07(long j) {
        this.A03.A02(j);
    }

    public final void A08(XG xg) {
        if (xg == this.A00) {
            this.A01 = null;
            this.A00 = null;
        }
    }

    public final void A09(XG xg) throws AM {
        InterfaceC0447Ia interfaceC0447Ia;
        InterfaceC0447Ia interfaceC0447IaA6w = xg.A6w();
        if (interfaceC0447IaA6w != null && interfaceC0447IaA6w != (interfaceC0447Ia = this.A01)) {
            if (interfaceC0447Ia == null) {
                this.A01 = interfaceC0447IaA6w;
                this.A00 = xg;
                this.A01.AEf(this.A03.A7E());
                A01();
                return;
            }
            throw AM.A02(new IllegalStateException(A00(0, 39, 41)));
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0447Ia
    public final C0267Ah A7E() {
        InterfaceC0447Ia interfaceC0447Ia = this.A01;
        if (interfaceC0447Ia != null) {
            return interfaceC0447Ia.A7E();
        }
        return this.A03.A7E();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0447Ia
    public final long A7H() {
        if (A03()) {
            return this.A01.A7H();
        }
        return this.A03.A7H();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0447Ia
    public final C0267Ah AEf(C0267Ah c0267Ah) {
        InterfaceC0447Ia interfaceC0447Ia = this.A01;
        if (interfaceC0447Ia != null) {
            c0267Ah = interfaceC0447Ia.AEf(c0267Ah);
        }
        this.A03.AEf(c0267Ah);
        this.A02.ABo(c0267Ah);
        return c0267Ah;
    }
}
