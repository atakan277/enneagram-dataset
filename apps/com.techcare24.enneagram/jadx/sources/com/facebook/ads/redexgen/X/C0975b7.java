package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0975b7 extends AbstractC01776i implements InterfaceC01726d {
    public C6S A00;
    public final C6C A01;
    public final Map<Integer, C01876s> A02;

    @SuppressLint({"UseSparseArrays"})
    public C0975b7(Context context, C6C c6c) {
        super(context, c6c);
        this.A02 = new HashMap();
        this.A01 = c6c;
    }

    public final void A02(C01876s c01876s) {
        this.A02.put(Integer.valueOf(c01876s.A00()), c01876s);
    }

    public final void A03(EnumC01916w enumC01916w, Context context) {
        this.A00 = C6S.A00(context, this.A01);
        this.A00.A04(this.A02, enumC01916w);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01726d
    public final void AD6() {
        C6S c6s = this.A00;
        if (c6s != null) {
            c6s.A03();
        }
    }
}
