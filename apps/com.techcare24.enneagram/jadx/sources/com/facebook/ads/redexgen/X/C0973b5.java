package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0973b5 extends AbstractC01776i {
    public final List<C01876s> A00;

    public C0973b5(Context context, C6C c6c) {
        super(context, c6c);
        this.A00 = new ArrayList();
    }

    public final void A02(C01876s c01876s) {
        if (!c01876s.A03().contains(EnumC01946z.A0B)) {
            this.A00.add(c01876s);
        }
    }

    public final void A03(EnumC01916w enumC01916w) {
        A01(enumC01916w, this.A00);
    }
}
