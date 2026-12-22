package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Up, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0768Up implements InterfaceC0426Hd {
    public final int A00;

    @Nullable
    public final InterfaceC0424Hb A01;
    public final InterfaceC0426Hd A02;
    public final InterfaceC0426Hd A03;
    public final I4 A04;

    @Nullable
    public final I6 A05;

    public C0768Up(I4 i4, InterfaceC0426Hd interfaceC0426Hd, InterfaceC0426Hd interfaceC0426Hd2, InterfaceC0424Hb interfaceC0424Hb, int i, I6 i6) {
        this.A04 = i4;
        this.A03 = interfaceC0426Hd;
        this.A02 = interfaceC0426Hd2;
        this.A01 = interfaceC0424Hb;
        this.A00 = i;
        this.A05 = i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0426Hd
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C0769Uq A4E() {
        I4 i4 = this.A04;
        InterfaceC0427He interfaceC0427HeA4E = this.A03.A4E();
        InterfaceC0427He interfaceC0427HeA4E2 = this.A02.A4E();
        InterfaceC0424Hb interfaceC0424Hb = this.A01;
        return new C0769Uq(i4, interfaceC0427HeA4E, interfaceC0427HeA4E2, interfaceC0424Hb != null ? interfaceC0424Hb.createDataSink() : null, this.A00, this.A05);
    }
}
