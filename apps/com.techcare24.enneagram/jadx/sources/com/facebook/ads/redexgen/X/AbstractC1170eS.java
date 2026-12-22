package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public abstract class AbstractC1170eS {

    @Nullable
    public InterfaceC1171eT A00;

    public final void A00() {
        InterfaceC1171eT interfaceC1171eT = this.A00;
        if (interfaceC1171eT != null) {
            interfaceC1171eT.onStart();
        }
    }

    public final void A01() {
        InterfaceC1171eT interfaceC1171eT = this.A00;
        if (interfaceC1171eT != null) {
            interfaceC1171eT.onStop();
        }
    }

    public final void A02(InterfaceC1171eT interfaceC1171eT) {
        this.A00 = interfaceC1171eT;
    }
}
