package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0396Fz extends AbstractC1136dp {
    public static byte[] A02;
    public static final String A03;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{122, 93, 85, 80, 89, 88, 28, 72, 83, 28, 83, 76, 89, 82, 28, 80, 85, 82, 87, 28, 73, 78, 80, 6, 28, 43, 46, 41, 44};
    }

    static {
        A01();
        A03 = C0396Fz.class.getSimpleName();
    }

    public C0396Fz(C0852Xy c0852Xy, InterfaceC0480Jh interfaceC0480Jh, String str, Uri uri, Map<String, String> map, @Nullable C00290m c00290m, boolean z) {
        super(c0852Xy, interfaceC0480Jh, str, c00290m, z);
        this.A00 = uri;
        this.A01 = map;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00230f
    @Nullable
    public final EnumC00220e A0A() {
        try {
            LZ.A09(new LZ(), ((AbstractC00230f) this).A00, C0522La.A00(this.A00.getQueryParameter(A00(25, 4, 8))), ((AbstractC00230f) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, 115) + this.A00.toString();
            return EnumC00220e.A02;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1136dp
    public final void A0D() {
        EnumC00220e enumC00220eA0A = null;
        if (((AbstractC1136dp) this).A02) {
            enumC00220eA0A = A0A();
        }
        A0E(this.A01, enumC00220eA0A);
    }
}
