package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0558Mm implements View.OnClickListener {
    public final /* synthetic */ C1U A00;
    public final /* synthetic */ C0488Jp A01;
    public final /* synthetic */ C0559Mn A02;
    public final /* synthetic */ InterfaceC0562Mq A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC0558Mm(C0559Mn c0559Mn, C0488Jp c0488Jp, InterfaceC0562Mq interfaceC0562Mq, String str, C1U c1u) {
        this.A02 = c0559Mn;
        this.A01 = c0488Jp;
        this.A03 = interfaceC0562Mq;
        this.A04 = str;
        this.A00 = c1u;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (L0.A02(this)) {
            return;
        }
        try {
            this.A01.A02(EnumC0487Jo.A0A, null);
            if (this.A02.A02.A0O(this.A02.A03.A00(), true)) {
                this.A03.A8j(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                LZ.A0E(new LZ(), this.A02.A03, C0522La.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            L0.A00(th, this);
        }
    }
}
