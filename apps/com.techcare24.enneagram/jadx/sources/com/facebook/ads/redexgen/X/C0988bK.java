package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0988bK implements InterfaceC01545k {
    public static byte[] A03;
    public static String[] A04 = {"Yyt8Jrp", "FvQHlihhdkZe9tXm7YLHdG4gIBqm", "h7ITXytSbKbsxwMfZDKdUPEvMsTrizAq", "0TuNzKSIMRKA8K3EzRQL94hbriXTa7QT", "ySuQOOQJHVodSpCznPaDLfXVVxuxvbGA", "XYB8XYCfCTfWBGtKG07Wi1HuHmIQx2qC", "71D0xe3tljOi7f3b0iOVOXaXnoSWhNo4", "dwdYeokke3ChTNA3vTF4hdqHGwVronGN"};
    public final RR A01;
    public Set<InterfaceC01575n> A00 = new HashSet();
    public final List<InterfaceC01565m> A02 = new ArrayList();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{-72, -72, -67, 11, -46, -72, -67, 11, 41, 59, 59, 45, 60, 59};
    }

    static {
        A02();
    }

    public C0988bK(GU gu) {
        this.A01 = gu.A4O(RS.A0B);
        this.A01.A3F(new C0989bL(this));
        A03();
    }

    @Nullable
    public static Set<InterfaceC01575n> A01(JSONObject jSONObject) {
        C0987bJ c0987bJA00;
        HashSet hashSet = new HashSet();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A00(8, 6, 93));
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject assetJson = jSONArrayOptJSONArray.optJSONObject(i);
            if (assetJson == null || (c0987bJA00 = C0987bJ.A00(assetJson)) == null) {
                return null;
            }
            hashSet.add(c0987bJA00);
            int i2 = A04[1].length();
            if (i2 == 21) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[6] = "2zeGpFgTpOohtr7xv9EhLTO87hKhrQIZ";
            strArr[3] = "Z45Lb0RXWpRaUi2IX7mXCACeVe5qt7dU";
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A03() {
        if (!this.A01.A8c()) {
            BuildConfigApi.isDebug();
            return;
        }
        Set<InterfaceC01575n> setA01 = A01(this.A01.A6J());
        if (!this.A00.equals(setA01) && setA01 != null) {
            this.A00 = setA01;
            for (InterfaceC01565m listener : this.A02) {
                listener.A3S();
            }
        }
        if (BuildConfigApi.isDebug()) {
            for (InterfaceC01575n interfaceC01575n : this.A00) {
                String.format(Locale.US, A00(0, 8, 45), interfaceC01575n.A7j(), interfaceC01575n.getUrl());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01545k
    public final void A3D(InterfaceC01565m interfaceC01565m) {
        this.A02.add(interfaceC01565m);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01545k
    public final synchronized Set<InterfaceC01575n> A5j() {
        return new HashSet(this.A00);
    }
}
