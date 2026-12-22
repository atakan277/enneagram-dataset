package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0779Va implements InterfaceC0439Hs {
    public static String[] A0C = {"nBGgOhUJr5w54zk2FcSY", "YYZuUd", "gwBohD1o6c6DfEcFdJm47xfjaEoVukk3", "3TNnSL", "hJWvKqQqk09hkKqv49F3L8Ilz7Jhye22", "G8FOHrMAxxSNQBngbaVWxtAhYQnldn5N", "v6FRbmkBAKb4FwdIpHjrHHJWg4k1tULi", "7hirQzfzNIRD79h7knAyc8"};
    public long A00;
    public long A02;
    public C0431Hi A03;
    public final Uri A05;
    public final FU A07;
    public final InterfaceC0427He A08;
    public final IQ A09;
    public volatile boolean A0A;
    public final /* synthetic */ CE A0B;
    public final C0317Cj A06 = new C0317Cj();
    public boolean A04 = true;
    public long A01 = -1;

    public C0779Va(CE ce, Uri uri, InterfaceC0427He interfaceC0427He, FU fu, IQ iq) {
        this.A0B = ce;
        this.A05 = (Uri) IK.A01(uri);
        this.A08 = (InterfaceC0427He) IK.A01(interfaceC0427He);
        this.A07 = (FU) IK.A01(fu);
        this.A09 = iq;
    }

    public final void A04(long j, long j2) {
        this.A06.A00 = j;
        this.A02 = j2;
        this.A04 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0439Hs
    public final void A3y() {
        this.A0A = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0439Hs
    public final void A8m() throws InterruptedException, IOException {
        int iADX = 0;
        while (iADX == 0) {
            boolean z = this.A0A;
            if (A0C[0].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[3] = "6lKOSY";
            strArr[1] = "aO7eUD";
            if (!z) {
                InterfaceC0313Cd interfaceC0313Cd = null;
                try {
                    long jA7F = this.A06.A00;
                    this.A03 = new C0431Hi(this.A05, jA7F, -1L, this.A0B.A0b);
                    this.A01 = this.A08.ACw(this.A03);
                    if (this.A01 != -1) {
                        this.A01 += jA7F;
                    }
                    C0822Wu c0822Wu = new C0822Wu(this.A08, jA7F, this.A01);
                    InterfaceC0312Cc interfaceC0312CcA02 = this.A07.A02(c0822Wu, this.A08.A7k());
                    if (this.A04) {
                        interfaceC0312CcA02.AEL(jA7F, this.A02);
                        this.A04 = false;
                    }
                    while (iADX == 0 && !this.A0A) {
                        this.A09.A00();
                        iADX = interfaceC0312CcA02.ADX(c0822Wu, this.A06);
                        if (c0822Wu.A7F() > this.A0B.A0P + jA7F) {
                            jA7F = c0822Wu.A7F();
                            this.A09.A01();
                            this.A0B.A0R.post(this.A0B.A0a);
                        }
                    }
                    if (iADX == 1) {
                        iADX = 0;
                    } else {
                        this.A06.A00 = c0822Wu.A7F();
                        this.A00 = this.A06.A00 - this.A03.A01;
                    }
                } finally {
                    if (iADX != 1 && 0 != 0) {
                        this.A06.A00 = interfaceC0313Cd.A7F();
                        this.A00 = this.A06.A00 - this.A03.A01;
                    }
                    C0472Iz.A0W(this.A08);
                }
            } else {
                return;
            }
        }
    }
}
