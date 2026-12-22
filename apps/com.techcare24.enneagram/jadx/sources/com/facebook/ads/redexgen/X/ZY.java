package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZY extends C01816m {
    public ContentResolver A00;
    public DisplayMetrics A01;

    public ZY(Context context, C6C c6c) {
        super(context, c6c);
        this.A01 = context.getResources().getDisplayMetrics();
        this.A00 = context.getContentResolver();
    }

    public final InterfaceC01906v A0G() {
        return new ZZ(this);
    }

    public final InterfaceC01906v A0H() {
        return new C0882Zc(this);
    }

    public final InterfaceC01906v A0I() {
        return new C0881Zb(this);
    }

    public final InterfaceC01906v A0J() {
        return new C0883Zd(this);
    }

    public final InterfaceC01906v A0K() {
        return new C0880Za(this);
    }
}
