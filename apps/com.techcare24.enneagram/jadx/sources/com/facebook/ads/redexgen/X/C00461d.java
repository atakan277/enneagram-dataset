package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.proguard.annotations.DoNotStrip;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00461d {
    public static byte[] A05;
    public static String[] A06 = {"jJreqFAWfQsm2UlBXjWleQZy51A8w9r3", "B5vxrqY9e1pfFDILbPSJEQZe5Zep9JAF", "7hwRhDIA2xM98ucsNVPICP0872", "8yYdfjKxcW1uK5E8nS4F9bT", "cwoTvwLLOWGZrFwonmn2qn9xu", "wuc4L", "VoE60CbUCih", "1JGxuEjawtyxaKItdz1AQ1lnM"};

    @Nullable
    public C7U A00;
    public OH A01 = OH.A06;

    @Nullable
    @DoNotStrip
    public PA A02;
    public final C1105dJ A03;
    public final InterfaceC00451c A04;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A05 = new byte[]{-97, -39, -27, -34, -35, -81, -44, -38, -53, -40, -44, -57, -46, -122, -85, -40, -40, -43, -40, -122, -104, -106, -106, -100, -122, -35, -49, -38, -50, -43, -37, -38, -122, -57, -122, -36, -57, -46, -49, -54, -122, -89, -54, -81, -44, -52, -43, -108, 31, 34, 29, 34, 31, 50, 31, 29, 32, 51, 44, 34, 42, 35, -45, -30, -37, -53, -48, -42, -57, -44, -43, -42, -53, -42, -53, -61, -50};
    }

    static {
        A07();
    }

    public C00461d(C0852Xy c0852Xy, C00591q c00591q, InterfaceC00451c interfaceC00451c, @Nullable String str) {
        this.A03 = A02(c0852Xy, c00591q, str, c00591q.A03());
        this.A04 = interfaceC00451c;
    }

    @Nullable
    private AdError A00(C0852Xy c0852Xy) {
        if (this.A03.A0c().isEmpty()) {
            c0852Xy.A06().A8y(A06(62, 3, 18), C02348z.A0Z, new AnonymousClass90(A06(5, 43, 6)));
            return AdError.internalError(AdError.INTERNAL_ERROR_2006);
        }
        return null;
    }

    public static C1105dJ A02(C0852Xy c0852Xy, C00591q c00591q, @Nullable String str, JSONObject jSONObject) {
        C1105dJ adDataBundle = C1105dJ.A01(jSONObject, c0852Xy);
        adDataBundle.A0i(str);
        C9I c9iA01 = c00591q.A01();
        if (c9iA01 != null) {
            adDataBundle.A0e(c9iA01.A06());
        }
        return adDataBundle;
    }

    private C7U A04(C0852Xy c0852Xy) {
        C7U c7u = this.A00;
        return c7u != null ? c7u : new C7U(c0852Xy);
    }

    private void A08(C0852Xy c0852Xy) {
        C1W c1wA06 = this.A03.A0O().A0D().A06();
        A0A(c1wA06 != null ? c1wA06.A0A() : OH.A06);
        C1096dA c1096dA = new C1096dA(this);
        C7U c7u = new C7U(c0852Xy);
        boolean z = JR.A1U(c0852Xy) && C01505g.A0A(this.A03.A0d());
        String[] strArr = A06;
        if (strArr[7].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[6] = "rsw451NGt86";
        strArr2[2] = "Yd4DtCWl7E1Fg10XBidxjBNo2K";
        if (z) {
            C01505g c01505g = new C01505g(c7u, this.A03.A0d(), this.A03.A0Y(), this.A03.A0Z(), z, new C1095d9(this));
            C0488Jp funnelLoggingHandler = new C0488Jp(this.A03.A0U(), c0852Xy.A08());
            c7u.A0d(funnelLoggingHandler);
            c01505g.A0B();
            return;
        }
        C1105dJ c1105dJ = this.A03;
        String[] strArr3 = A06;
        if (strArr3[1].charAt(24) != strArr3[0].charAt(24)) {
            C00561n.A02(c0852Xy, c1105dJ, true, c1096dA);
            return;
        }
        String[] strArr4 = A06;
        strArr4[6] = "NvwaqOE8NtZ";
        strArr4[2] = "Mi75BUZiVIPk9FHJPOQQgiG4jh";
        C00561n.A02(c0852Xy, c1105dJ, true, c1096dA);
    }

    private void A09(C0852Xy c0852Xy, EnumSet<CacheFlag> enumSet) {
        boolean cacheVideos = this.A03.A0r();
        C7U c7uA04 = A04(c0852Xy);
        C0488Jp funnelLoggingHandler = new C0488Jp(this.A03.A0U(), c0852Xy.A08());
        c7uA04.A0d(funnelLoggingHandler);
        boolean z = JR.A1U(c0852Xy) && C01505g.A0A(this.A03.A0d());
        if (z) {
            new C01505g(c7uA04, this.A03.A0d(), this.A03.A0Y(), this.A03.A0Z(), z, new C1099dD(this, c0852Xy, cacheVideos)).A0B();
            return;
        }
        String strA06 = A06(65, 12, 2);
        if (cacheVideos) {
            C7Q c7q = new C7Q(this.A03.A0V(), this.A03.A0Z(), strA06);
            c7q.A04 = true;
            c7q.A03 = A06(0, 5, 17);
            c7uA04.A0X(c7q);
        }
        c7uA04.A0c(new C7S(this.A03.A0R().A01(), PZ.A04, PZ.A04, this.A03.A0Z(), A06(65, 12, 2)));
        boolean zContains = enumSet.contains(CacheFlag.VIDEO);
        int i = 0;
        boolean zA27 = JR.A27(c0852Xy, C0656Qg.A03());
        Iterator<C1B> it = this.A03.A0c().iterator();
        while (useExoPlayerCacheForDSL) {
            C1B adInfo = it.next();
            C7S c7s = new C7S(adInfo.A0D().A07(), C00521j.A00(adInfo.A0D()), C00521j.A01(adInfo.A0D()), this.A03.A0Z(), A06(65, 12, 2));
            if (i == 0) {
                c7uA04.A0b(c7s);
            } else {
                c7uA04.A0c(c7s);
            }
            Iterator<String> it2 = adInfo.A0G().A00().iterator();
            while (isDSL) {
                c7uA04.A0c(new C7S(it2.next(), -1, -1, this.A03.A0Z(), A06(65, 12, 2)));
            }
            if (zContains) {
                boolean isDSL = TextUtils.isEmpty(adInfo.A0D().A08());
                if (!isDSL) {
                    C7Q c7q2 = new C7Q(adInfo.A0D().A08(), this.A03.A0Z(), A06(65, 12, 2), adInfo.A0D().A05());
                    c7q2.A04 = false;
                    if (i == 0) {
                        if (cacheVideos && !zA27) {
                            c7uA04.A0X(c7q2);
                        } else {
                            c7uA04.A0a(c7q2);
                        }
                    } else if (cacheVideos && !zA27) {
                        c7uA04.A0Y(c7q2);
                    } else {
                        c7uA04.A0Z(c7q2);
                    }
                }
            }
            i++;
        }
        c7uA04.A0W(new C1097dB(this, c0852Xy, cacheVideos), new C7N(this.A03.A0Z(), strA06));
    }

    private void A0A(OH oh) {
        this.A01 = oh;
    }

    public final AnonymousClass18 A0B() {
        return this.A03;
    }

    public final EnumC0513Kq A0C() {
        if (this.A03.A0r()) {
            return EnumC0513Kq.A03;
        }
        int size = this.A03.A0c().size();
        String[] strArr = A06;
        if (strArr[6].length() != strArr[2].length()) {
            A06[3] = "f4kXngrP8CD5dz";
            if (size > 1) {
                return EnumC0513Kq.A07;
            }
            if (this.A03.A0O().A0D().A06() != null) {
                EnumC0513Kq enumC0513Kq = EnumC0513Kq.A09;
                String[] strArr2 = A06;
                if (strArr2[7].length() == strArr2[4].length()) {
                    A06[3] = "ny";
                    return enumC0513Kq;
                }
            } else {
                if (A0I()) {
                    EnumC0513Kq enumC0513Kq2 = EnumC0513Kq.A0A;
                    String[] strArr3 = A06;
                    if (strArr3[6].length() == strArr3[2].length()) {
                        throw new RuntimeException();
                    }
                    A06[3] = "JH";
                    return enumC0513Kq2;
                }
                EnumC0513Kq enumC0513Kq3 = EnumC0513Kq.A08;
                if (A06[3].length() == 32) {
                    A06[3] = "ySAy4b6nQ";
                    return enumC0513Kq3;
                }
                String[] strArr4 = A06;
                strArr4[1] = "93R6MUXHMTxUt8WfLt1oZ3ea5zubl3sl";
                strArr4[0] = "9xXPI1nVQC4CSUB4soKlPH985bh9DAt9";
                return enumC0513Kq3;
            }
        }
        throw new RuntimeException();
    }

    public final OH A0D() {
        return this.A01;
    }

    public final String A0E() {
        return this.A03.A0U();
    }

    public final void A0F() {
        this.A04.AFH();
    }

    public final void A0G(Intent intent, RewardData rewardData, String str) {
        this.A03.A0g(rewardData);
        this.A03.A0k(str);
        intent.putExtra(A06(48, 14, 94), this.A03);
    }

    public final void A0H(C0852Xy c0852Xy, EnumSet<CacheFlag> enumSet) {
        AdError adErrorA00 = A00(c0852Xy);
        if (adErrorA00 != null) {
            this.A04.A9u(adErrorA00);
            return;
        }
        this.A04.ADj();
        if (A0C() == EnumC0513Kq.A09) {
            A08(c0852Xy);
        } else {
            A09(c0852Xy, enumSet);
        }
    }

    public final boolean A0I() {
        return !TextUtils.isEmpty(this.A03.A0O().A0D().A08());
    }

    public final boolean A0J() {
        return this.A03.A0o();
    }
}
