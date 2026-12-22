package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnAttachStateChangeListenerC0489Jq implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC0487Jo A00;
    public final /* synthetic */ C0488Jp A01;

    public ViewOnAttachStateChangeListenerC0489Jq(C0488Jp c0488Jp, EnumC0487Jo enumC0487Jo) {
        this.A01 = c0488Jp;
        this.A00 = enumC0487Jo;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.A01.A02(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
