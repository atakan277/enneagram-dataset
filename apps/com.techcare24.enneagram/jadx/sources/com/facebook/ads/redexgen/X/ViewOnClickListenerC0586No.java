package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.No, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0586No implements View.OnClickListener {
    public final /* synthetic */ C0590Ns A00;

    public ViewOnClickListenerC0586No(C0590Ns c0590Ns) {
        this.A00 = c0590Ns;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (L0.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A08.canGoBack()) {
                return;
            }
            this.A00.A08.goBack();
        } catch (Throwable th) {
            L0.A00(th, this);
        }
    }
}
