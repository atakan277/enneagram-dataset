package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C01605q {
    public final long A00;
    public final EnumC01595p A01;
    public final String A02;
    public final boolean A03;

    public C01605q(String str, boolean z, EnumC01595p enumC01595p) {
        this(str, z, enumC01595p, System.currentTimeMillis());
    }

    public C01605q(String str, boolean z, EnumC01595p enumC01595p, long j) {
        this.A02 = str;
        this.A03 = z;
        this.A01 = enumC01595p;
        this.A00 = j;
    }

    public static C01605q A00() {
        return new C01605q("", true, EnumC01595p.A06, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC01595p A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
