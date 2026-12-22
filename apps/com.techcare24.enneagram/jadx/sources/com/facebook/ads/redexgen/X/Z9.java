package com.facebook.ads.redexgen.X;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Z9 implements InterfaceC01906v {
    public static byte[] A01;
    public final /* synthetic */ C0875Yv A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{123, -71, -72, -86, -111, -100};
    }

    public Z9(C0875Yv c0875Yv) {
        this.A00 = c0875Yv;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (this.A00.A06 != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < i; i++) {
                sb.append(this.A00.A06[i]);
                int i2 = this.A00.A06.length;
                if (i != i2 - 1) {
                    sb.append(A00(0, 1, 29));
                }
            }
            C7A signalValueTypeDef = this.A00.A08(C7J.A08(sb.toString().getBytes(A00(1, 5, 16)), C7I.A06));
            return signalValueTypeDef;
        }
        return this.A00.A07(AnonymousClass76.A07);
    }
}
