package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C01876s {
    public final int A00;
    public final InterfaceC01906v A01;
    public final EnumSet<EnumC01946z> A02;

    public C01876s(int i, EnumSet<EnumC01946z> enumSet, InterfaceC01906v interfaceC01906v) {
        this.A00 = i;
        this.A02 = enumSet;
        this.A01 = interfaceC01906v;
    }

    public final int A00() {
        return this.A00;
    }

    @Nullable
    public final InterfaceC01906v A01() {
        if (this.A02.contains(EnumC01946z.A07)) {
            return this.A01;
        }
        return null;
    }

    @Nullable
    public final InterfaceC01906v A02(EnumC01916w enumC01916w) {
        if (A04(enumC01916w)) {
            return this.A01;
        }
        return null;
    }

    public final EnumSet<EnumC01946z> A03() {
        return this.A02;
    }

    public final boolean A04(EnumC01916w enumC01916w) {
        return C7J.A0E(enumC01916w) && this.A02.contains(EnumC01946z.A00(enumC01916w.A03()));
    }
}
