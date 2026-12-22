package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.RewardData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.18, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AnonymousClass18 implements Serializable {
    public static JSONObject A0P = null;
    public static byte[] A0Q = null;
    public static String[] A0R = {"1gqRR9im7tmNjhPy8NnQpjCX4rd8Ielc", "ZkOx7RNEMabKvQ7fgN15WIbWDw11JZFu", "ifeh8sROmLFDdOYqa0sy0eFfj5RHH1gU", "fnDzwAhU6GMUs0cCq2fTQuWEzv5lBJki", "OVtNfYqIZ80xqW4zrHdkYxbTKYgYXHc", "chIpxbYwiAOd1RIHlv8aEwW7ihQHRwI", "GnSiEcQE", "uApEYGhuY9oy1RN675k2bDQ9FUD4oA7y"};
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A01;
    public int A03;
    public long A04;
    public RewardData A05;
    public AnonymousClass19 A06;
    public C1R A07;
    public C1U A08;
    public C00441b A09;
    public String A0A;
    public String A0B;

    @Nullable
    public String A0C;

    @Nullable
    public String A0D;
    public String A0E;
    public String A0G;
    public String A0H;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public final int A0M;
    public final List<C1B> A0N;
    public boolean A0I = false;
    public String A0F = A00(0, 0, 70);
    public int A02 = 200;
    public final Map<String, String> A0O = new HashMap();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0Q, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        String[] strArr = A0R;
        if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
            throw new RuntimeException();
        }
        A0R[5] = "bfB1pGz3pHLReaUGKuLSmGsyYLYBAtW";
        A0Q = new byte[]{40, 45, 22, 42, 33, 38, 32, 42, 44, 58, 22, 37, 32, 39, 34, 22, 60, 59, 37, 118, 121, 72, 123, 120, 112, 120, 72, 99, 110, 103, 114, 83, 81, 83, 88, 85, 111, 81, 67, 67, 85, 68, 67, 91, 89, 74, 87, 77, 75, 93, 84, 39, 44, 37, 45, 42, 27, 37, 32, 55, 27, 34, 54, 33, 53, 49, 33, 42, 39, 61, 0, 12, 14, 77, 5, 2, 0, 6, 1, 12, 12, 8, 77, 2, 7, 16, 77, 10, 13, 23, 6, 17, 16, 23, 10, 23, 10, 2, 15, 77, 0, 15, 10, 0, 8, 6, 7, 34, 46, 44, 111, 39, 32, 34, 36, 35, 46, 46, 42, 111, 32, 37, 50, 111, 40, 47, 53, 36, 51, 50, 53, 40, 53, 40, 32, 45, 111, 39, 40, 47, 40, 50, 41, 30, 32, 34, 53, 40, 55, 40, 53, 56, 9, 30, 97, 118, 105, 90, 100, 117, 117, 90, 103, 106, 112, 107, 97, 90, 112, 119, 105, 118, 86, 65, 94, 109, 90, 91, 86, 87, 109, 92, 83, 68, 91, 85, 83, 70, 91, 93, 92, 109, 87, 92, 83, 80, 94, 87, 86, 35, 52, 43, 24, 47, 52, 24, 34, 41, 38, 37, 43, 34, 35, 80, 71, 88, 107, 92, 77, 86, 70, 93, 80, 107, 81, 90, 85, 86, 88, 81, 80, 7, 26, 13, 2, 14, 10, 0, 60, 16, 7, 8, 60, 15, 2, 26, 6, 17, 60, 11, 23, 14, 15, 60, 22, 17, 15, 33, 42, 39, 54, 61, 52, 48, 33, 32, 27, 39, 52, 41, 91, 81, 93, 92, 75, 76, 86, 71, 80, 81, 86, 75, 86, 75, 67, 78, 73, 68, 75, 65, 86, 70, 68, 85, 64, 112, 125, 101, 115, 105, 104, 46, 33, 52, 41, 54, 37, 56, 39, 58, 60, 58, 41, 33, 60, 118, 97, 117, 113, 97, 119, 112, 91, 109, 96, 30, 9, 27, 13, 30, 8, 9, 8, 51, 26, 5, 8, 9, 3, 18, 15, 18, 10, 3, 111, 104, 118, 33, 62, 50, 32, 54, 53, 62, 59, 62, 35, 46, 8, 52, 63, 50, 52, 60, 8, 62, 57, 62, 35, 62, 54, 59, 8, 51, 50, 59, 54, 46, 48, 47, 35, 49, 39, 36, 47, 42, 47, 50, 63, 25, 37, 46, 35, 37, 45, 25, 47, 40, 50, 35, 52, 48, 39, 42};
    }

    public abstract int A0J();

    public abstract int A0K();

    static {
        A03();
    }

    public AnonymousClass18(List<C1B> list) {
        this.A0N = list;
    }

    private HashMap<String, String> A01(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A00(154, 18, 57));
        HashMap<String, String> map = new HashMap<>();
        if (jSONObjectOptJSONObject == null) {
            return map;
        }
        Iterator<String> nameItr = jSONObjectOptJSONObject.keys();
        while (nameItr.hasNext()) {
            try {
                String name = nameItr.next();
                map.put(name, jSONObjectOptJSONObject.getString(name));
            } catch (JSONException unused) {
            }
        }
        return map;
    }

    public static List<C1B> A02(JSONObject jSONObject, C0852Xy c0852Xy, C1N c1n) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A00(43, 8, 4));
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            return C1J.A01(jSONArrayOptJSONArray, jSONObject, c0852Xy, c1n);
        }
        ArrayList arrayList = new ArrayList();
        C1B c1bA00 = C1B.A00(jSONObject);
        c1n.A3B(c1bA00, jSONObject);
        arrayList.add(c1bA00);
        return arrayList;
    }

    private void A04(int i) {
        this.A00 = i;
    }

    private void A05(int i) {
        this.A03 = i;
    }

    private final void A06(int i) {
        this.A01 = i;
    }

    private void A07(AnonymousClass19 anonymousClass19) {
        this.A06 = anonymousClass19;
    }

    private void A08(C1R c1r) {
        this.A07 = c1r;
    }

    private final void A09(C1U c1u) {
        this.A08 = c1u;
    }

    private void A0A(C00441b c00441b) {
        this.A09 = c00441b;
    }

    private void A0B(String str) {
        this.A0B = str;
    }

    private void A0C(String str) {
        this.A0G = str;
    }

    private final void A0D(String str) {
        this.A0A = str;
    }

    private void A0E(JSONObject jSONObject) {
        this.A0F = jSONObject.toString();
    }

    public final int A0F() {
        return this.A00;
    }

    public final int A0G() {
        return this.A01;
    }

    public final int A0H() {
        return this.A03;
    }

    public final int A0I() {
        return this.A0M;
    }

    public final long A0L() {
        return this.A04;
    }

    @Nullable
    public final RewardData A0M() {
        return this.A05;
    }

    public final AnonymousClass19 A0N() {
        return this.A06;
    }

    public final C1B A0O() {
        return this.A0N.get(0);
    }

    @Nullable
    public final C1B A0P(int i) {
        if (i < 0 || i >= this.A0N.size()) {
            return null;
        }
        return this.A0N.get(i);
    }

    public final C1R A0Q() {
        return this.A07;
    }

    public final C1U A0R() {
        return this.A08;
    }

    public final C00441b A0S() {
        return this.A09;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final String A0T() {
        byte b;
        String str = this.A0E;
        int iHashCode = str.hashCode();
        if (iHashCode == -1364000502) {
            boolean zEquals = str.equals(A00(325, 14, 80));
            String[] strArr = A0R;
            if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
                throw new RuntimeException();
            }
            A0R[6] = "Jd5WF9li";
            if (zEquals) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (iHashCode != -1052618729) {
            if (iHashCode == 604727084 && str.equals(A00(274, 12, 30))) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals(A00(301, 6, 124))) {
            b = 2;
        } else {
            b = -1;
        }
        if (b == 0) {
            return A00(70, 37, 95);
        }
        if (b == 1) {
            return Q9.A04.A02();
        }
        if (b != 2) {
            return A00(0, 0, 70);
        }
        return Q8.A03.A02();
    }

    public final String A0U() {
        return this.A0A;
    }

    public final String A0V() {
        return this.A0B;
    }

    @Nullable
    public final String A0W() {
        return this.A0C;
    }

    @Nullable
    public final String A0X() {
        return this.A0D;
    }

    public final String A0Y() {
        return this.A0E;
    }

    public final String A0Z() {
        return this.A0G;
    }

    public final String A0a() {
        return this.A0H;
    }

    @Nullable
    public final String A0b(String str) {
        return this.A0O.get(str);
    }

    public final List<C1B> A0c() {
        return Collections.unmodifiableList(this.A0N);
    }

    public final JSONObject A0d() {
        try {
            return new JSONObject(this.A0F);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public final void A0e(int i) {
        this.A02 = i;
    }

    public final void A0f(long j) {
        this.A04 = j;
    }

    public final void A0g(RewardData rewardData) {
        this.A05 = rewardData;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    public final void A0h(InterfaceC0562Mq interfaceC0562Mq) {
        byte b;
        String strA0Y = A0Y();
        int iHashCode = strA0Y.hashCode();
        if (iHashCode != -1364000502) {
            if (iHashCode != 604727084) {
                b = -1;
            } else {
                String[] strArr = A0R;
                if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0R;
                strArr2[3] = "ynfghRupyY8lJ5WDqUPqAC0JO3E4ojqs";
                strArr2[0] = "OEwRxUcpVPGJQFz3LRrAkRkf0LWdVsmf";
                if (strA0Y.equals(A00(274, 12, 30))) {
                    b = 0;
                } else {
                    b = -1;
                }
            }
        } else if (strA0Y.equals(A00(325, 14, 80))) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            interfaceC0562Mq.A3s(A00(107, 45, 125));
        } else if (b != 1) {
            return;
        }
        interfaceC0562Mq.A3s(Q9.A08.A02());
    }

    public final void A0i(@Nullable String str) {
        this.A0D = str;
    }

    public final void A0j(String str) {
        this.A0E = str;
    }

    public final void A0k(String str) {
        this.A0H = str;
    }

    public final void A0l(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        A0P = jSONObject.optJSONObject(A00(31, 12, 12));
        C1T c1tA06 = new C1T().A06(jSONObject.optString(A00(339, 5, 90)));
        String strA00 = A00(270, 4, 14);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(strA00);
        String strA01 = A00(0, 0, 70);
        if (jSONObjectOptJSONObject2 != null) {
            strOptString = jSONObject.optJSONObject(strA00).optString(A00(344, 3, 38));
        } else {
            strOptString = strA01;
        }
        A09(c1tA06.A05(strOptString).A04(jSONObject.optString(A00(0, 19, 117))).A07(C1V.A03(jSONObject)).A08());
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(A00(295, 6, 32));
        if (jSONObjectOptJSONObject3 != null) {
            String strA02 = A00(307, 8, 116);
            if (A0R[5].length() != 31) {
                throw new RuntimeException();
            }
            String[] strArr = A0R;
            strArr[2] = "L9OC0yGJthGch16tOTqUcqcE9MnsMaz6";
            strArr[1] = "n6CgIEssquLp46jPM2UWfBhL1rINMjIc";
            jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(strA02);
        } else {
            jSONObjectOptJSONObject = null;
        }
        A07(new AnonymousClass19(C1K.A01(jSONObjectOptJSONObject), C1K.A01(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject(A00(286, 9, 25)) : null)));
        A0A(C1V.A01(jSONObject));
        A08(C1V.A00(jSONObject));
        A0D(jSONObject.optString(A00(152, 2, 86)));
        A0C(jSONObject.optString(A00(315, 10, 56), strA01));
        A0B(jSONObject.optString(A00(231, 26, 95), strA01));
        this.A0K = jSONObject.optBoolean(A00(199, 14, 123));
        this.A0L = jSONObject.optBoolean(A00(213, 18, 8));
        this.A0J = jSONObject.optBoolean(A00(172, 27, 14), true);
        A04(jSONObject.optInt(A00(19, 12, 43), 0));
        A0E(jSONObject);
        A05(jSONObject.optInt(A00(347, 31, 107), 0));
        A06(jSONObject.optInt(A00(51, 19, 120), -1));
        A0e(jSONObject.optInt(A00(378, 26, 122), 1000));
        this.A0O.putAll(A01(jSONObject));
        this.A0C = jSONObject.optString(A00(257, 13, 120));
    }

    public final void A0m(boolean z) {
        this.A0I = z;
    }

    public final boolean A0n() {
        return this.A0K;
    }

    public final boolean A0o() {
        return this.A0L;
    }

    public final boolean A0p() {
        return this.A0J;
    }

    public final boolean A0q() {
        return this.A0I;
    }

    public final boolean A0r() {
        if (Build.VERSION.SDK_INT >= 21) {
            String strA0V = A0V();
            if (A0R[7].charAt(30) != '7') {
                throw new RuntimeException();
            }
            A0R[4] = "Ho9CziPGzu0GN5git9gLyxI3YsNmgO7";
            if (!TextUtils.isEmpty(strA0V)) {
                return true;
            }
        }
        return false;
    }
}
