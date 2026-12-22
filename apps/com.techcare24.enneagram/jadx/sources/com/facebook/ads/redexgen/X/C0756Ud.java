package com.facebook.ads.redexgen.X;

import android.graphics.Rect;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0756Ud implements JW {
    public static String[] A02 = {"AMQNzlG2eGPOJo74lPpddO6twtMEce", "8uZuLGh3CZSzV4eSaK74M9a8aAW81o1g", "CYs8BZmCr6kO5jRRUq4laItl384RlovT", "PO4hUmmCpilEicL1R3sLdD9hI0Kiey5Z", "WmgRsP13YsLJamj9MMjVCco3tjnpIVCq", "0ErvOAeoLZJf3MJzf6jF5Cw5BrHPqp", "S0kgbIpbc64QMPj8XCJtTK8zDrzNpUnW", "MO6xPizLQkqntlkNHRrNVg7dZ2stU5UP"};
    public final Rect A00 = new Rect();
    public final Rect A01 = new Rect();

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.eU != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public static boolean A00(C1172eU<JX, C0475Jc> c1172eU) {
        if (c1172eU.A01.A05()) {
            return c1172eU.A02.A07();
        }
        if (!c1172eU.A01.A06()) {
            return true;
        }
        C0475Jc c0475Jc = c1172eU.A02;
        String[] strArr = A02;
        if (strArr[3].charAt(7) != strArr[2].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[3] = "8O0EOVeCMdEJdeSbYPFIeNjJXhTUSITs";
        strArr2[2] = "Km62DwbCV8Ma1ecjtuIU72b1y8KakI9d";
        return c0475Jc.A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.eU != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    private boolean A01(C1172eU<JX, C0475Jc> c1172eU, InterfaceC1161eJ interfaceC1161eJ) {
        float fA7r = -1.0f;
        try {
            fA7r = interfaceC1161eJ.A7r(c1172eU);
        } catch (IllegalStateException unused) {
        }
        if (fA7r > 0.0f && A00(c1172eU)) {
            return true;
        }
        if (c1172eU.A01.A00().getGlobalVisibleRect(this.A01) && this.A01.bottom - this.A01.top > 0 && A00(c1172eU)) {
            return true;
        }
        interfaceC1161eJ.A7q(this.A00);
        interfaceC1161eJ.A6j(c1172eU, this.A01);
        return (this.A00.bottom - this.A00.top > 0 && this.A01.bottom - this.A00.top > 0) && A00(c1172eU);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.eU != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public final void A02(C1172eU<JX, C0475Jc> c1172eU, InterfaceC1161eJ interfaceC1161eJ) {
        if (c1172eU.A02.A04() && A01(c1172eU, interfaceC1161eJ)) {
            c1172eU.A02.A01();
            c1172eU.A01.A02().A9G(c1172eU.A01.A03(), c1172eU.A01.A04());
        }
        if (c1172eU.A02.A05() && JR.A16(c1172eU.A01.A01())) {
            c1172eU.A02.A02();
            c1172eU.A01.A02().A95(c1172eU.A01.A03(), c1172eU.A01.A04());
        }
    }
}
