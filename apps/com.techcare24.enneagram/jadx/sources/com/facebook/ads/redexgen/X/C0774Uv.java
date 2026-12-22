package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0774Uv implements InterfaceC0427He {
    public final int A00;
    public final InterfaceC0427He A01;
    public final C0460In A02;

    public C0774Uv(InterfaceC0427He interfaceC0427He, C0460In c0460In, int i) {
        this.A01 = (InterfaceC0427He) IK.A01(interfaceC0427He);
        this.A02 = (C0460In) IK.A01(c0460In);
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0427He
    @Nullable
    public final Uri A7k() {
        return this.A01.A7k();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0427He
    public final long ACw(C0431Hi c0431Hi) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.ACw(c0431Hi);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0427He
    public final void close() throws IOException {
        this.A01.close();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0427He
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.read(bArr, i, i2);
    }
}
