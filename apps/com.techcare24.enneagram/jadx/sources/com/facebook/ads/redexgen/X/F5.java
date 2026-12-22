package com.facebook.ads.redexgen.X;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationManagerCompat;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F5 {
    public final InterfaceC0424Hb A00;
    public final InterfaceC0426Hd A01;
    public final InterfaceC0426Hd A02;
    public final I4 A03;
    public final C0460In A04;

    public F5(I4 i4, InterfaceC0426Hd interfaceC0426Hd) {
        this(i4, interfaceC0426Hd, null, null, null);
    }

    public F5(I4 i4, InterfaceC0426Hd interfaceC0426Hd, @Nullable InterfaceC0426Hd interfaceC0426Hd2, @Nullable InterfaceC0424Hb interfaceC0424Hb, @Nullable C0460In c0460In) {
        IK.A01(interfaceC0426Hd);
        this.A03 = i4;
        this.A02 = interfaceC0426Hd;
        this.A01 = interfaceC0426Hd2;
        this.A00 = interfaceC0424Hb;
        this.A04 = c0460In;
    }

    public final I4 A00() {
        return this.A03;
    }

    public final C0769Uq A01(boolean z) {
        InterfaceC0427He cacheReadDataSource;
        InterfaceC0425Hc c0770Ur;
        InterfaceC0426Hd interfaceC0426Hd = this.A01;
        if (interfaceC0426Hd != null) {
            cacheReadDataSource = interfaceC0426Hd.A4E();
        } else {
            cacheReadDataSource = new V3();
        }
        if (z) {
            return new C0769Uq(this.A03, V4.A02, cacheReadDataSource, null, 1, null);
        }
        InterfaceC0424Hb interfaceC0424Hb = this.A00;
        if (interfaceC0424Hb != null) {
            c0770Ur = interfaceC0424Hb.createDataSink();
        } else {
            c0770Ur = new C0770Ur(this.A03, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
        }
        InterfaceC0427He interfaceC0427HeA4E = this.A02.A4E();
        C0460In c0460In = this.A04;
        if (c0460In != null) {
            interfaceC0427HeA4E = new C0774Uv(interfaceC0427HeA4E, c0460In, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
        }
        return new C0769Uq(this.A03, interfaceC0427HeA4E, cacheReadDataSource, c0770Ur, 1, null);
    }

    public final C0460In A02() {
        C0460In c0460In = this.A04;
        return c0460In != null ? c0460In : new C0460In();
    }
}
