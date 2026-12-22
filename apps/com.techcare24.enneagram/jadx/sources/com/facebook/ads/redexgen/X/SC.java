package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SC implements InterfaceC0618Ou {
    public final /* synthetic */ SB A00;

    public SC(SB sb) {
        this.A00 = sb;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0618Ou
    public final void ACm(View view) {
        if (this.A00.A09) {
            this.A00.A07 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0618Ou
    public final void ACo(View view) {
        AbstractC0713Sl abstractC0713Sl = (AbstractC0713Sl) view;
        abstractC0713Sl.A0g();
        if (this.A00.A09) {
            this.A00.A07 = true;
        }
        if (this.A00.A04.A0Z() && ((Integer) abstractC0713Sl.getTag(-1593835536)).intValue() == 0) {
            this.A00.A04.A0U();
        }
    }
}
