package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class C1154eC {
    public final C1165eN A00;
    public final C1163eL A01;

    public C1154eC(AbstractC1170eS abstractC1170eS, C1163eL c1163eL, C1165eN c1165eN) {
        this.A00 = c1165eN;
        this.A01 = c1163eL;
        abstractC1170eS.A02(new GK(c1163eL));
    }

    public static C1154eC A00(AbstractC1170eS abstractC1170eS, InterfaceC1174eW interfaceC1174eW, GL gl) {
        C1165eN c1165eN = new C1165eN();
        return new C1154eC(abstractC1170eS, new C1163eL(interfaceC1174eW, new GP(), gl, c1165eN, new Handler()), c1165eN);
    }

    public final void A01(View view) {
        this.A00.A01(view);
    }

    public final void A02(View view, C1172eU c1172eU) {
        this.A00.A02(view, c1172eU);
    }

    public final void A03(@Nullable InterfaceC1169eR interfaceC1169eR) {
        this.A01.A0B(interfaceC1169eR);
    }

    public final void A04(@Nullable InterfaceC1167eP interfaceC1167eP) {
        this.A01.A0C(interfaceC1167eP);
    }
}
