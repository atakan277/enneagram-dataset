package com.facebook.ads.redexgen.X;

import android.content.ActivityNotFoundException;
import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ON {
    public static byte[] A09;
    public static String[] A0A = {"Dlx9HUQ", "3SJpPR4POSYtfyo20zogCoACzZ0TFz6K", "kjKhSI2oz7rhTngoHOUaCo24OHJZbpIQ", "a4Zk7jMDxn", "WU0c1Yk7xIFA3rTFxMg", "", "SjppttcIPjZ3F", "aZkh9z8pdJw1o0Uivju"};

    @Nullable
    public OM A00;
    public boolean A01;
    public boolean A02;
    public final C0852Xy A03;
    public final InterfaceC0480Jh A04;
    public final MK A05;
    public final InterfaceC0562Mq A06;

    @Nullable
    public final C0672Qw A07;
    public final String A08;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A09 = new byte[]{31, 8, 29, 30, 41, 40, 40, 51, 50, 31, 48, 53, 63, 55, 16, 53, 47, 40, 57, 50, 57, 46, 114, 69, 69, 88, 69, 23, 82, 79, 82, 84, 66, 67, 94, 89, 80, 23, 86, 84, 67, 94, 88, 89, 73, 126, 126, 99, 126, 44, 123, 100, 101, 96, 105, 44, 99, 124, 105, 98, 101, 98, 107, 44};
    }

    static {
        A02();
    }

    public ON(C0852Xy c0852Xy, String str, @Nullable C0672Qw c0672Qw, MK mk, InterfaceC0480Jh interfaceC0480Jh) {
        this.A01 = true;
        this.A03 = c0852Xy;
        this.A08 = str;
        this.A07 = c0672Qw;
        this.A05 = mk;
        this.A04 = interfaceC0480Jh;
        this.A06 = new T2(this);
    }

    public ON(C0852Xy c0852Xy, String str, @Nullable C0672Qw c0672Qw, MK mk, InterfaceC0480Jh interfaceC0480Jh, InterfaceC0562Mq interfaceC0562Mq) {
        this.A01 = true;
        this.A03 = c0852Xy;
        this.A08 = str;
        this.A07 = c0672Qw;
        this.A05 = mk;
        this.A04 = interfaceC0480Jh;
        this.A06 = interfaceC0562Mq;
    }

    public static void A03(C0852Xy c0852Xy, @Nullable C0672Qw c0672Qw, MK mk, InterfaceC0480Jh interfaceC0480Jh, C1L c1l, String str) {
        AbstractC00230f abstractC00230fA01 = C00240g.A01(c0852Xy, interfaceC0480Jh, str, C0522La.A00(c1l.A05()), new OG().A03(c0672Qw).A02(mk).A05(), false, false);
        if (abstractC00230fA01 != null) {
            abstractC00230fA01.A0A();
        }
    }

    private void A05(String str, String str2, Map<String, String> map) {
        this.A04.A9O(str, map);
        Lq.A00(new OK(this, map, str, str2), new OL(this, str, map), ActivityUtils.A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(String str, String str2, Map<String, String> map) {
        String strA01 = A01(0, 22, 52);
        try {
            AbstractC00230f abstractC00230fA01 = C00240g.A01(this.A03, this.A04, str, C0522La.A00(str2), new OG(map).A03(this.A07).A02(this.A05).A05(), this.A01, this.A02);
            if (abstractC00230fA01 != null) {
                abstractC00230fA01.A0C();
            }
            if (this.A00 != null) {
                this.A00.AAR();
            }
            this.A06.A3s(this.A08);
        } catch (ActivityNotFoundException e) {
            Log.e(strA01, A01(44, 20, 100) + str2, e);
        } catch (Exception e2) {
            String[] strArr = A0A;
            if (strArr[0].length() != strArr[6].length()) {
                A0A[5] = "";
                Log.e(strA01, A01(22, 22, 95), e2);
                return;
            }
            throw new RuntimeException();
        }
    }

    public final void A07(OM om) {
        this.A00 = om;
    }

    public final void A08(String str, String str2, Map<String, String> map) {
        new C0488Jp(str, this.A04).A02(EnumC0487Jo.A0J, null);
        if (this.A05.A09(this.A03)) {
            this.A04.A8u(str, map);
        } else if (JR.A14(this.A03)) {
            A05(str, str2, map);
        } else {
            A06(str, str2, map);
        }
    }

    public final void A09(boolean z) {
        this.A02 = z;
    }

    public final void A0A(boolean z) {
        this.A01 = z;
    }
}
