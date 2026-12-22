package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0759Ug implements InterfaceC1175eX<JX, C0475Jc> {
    public C0756Ud A00;

    public C0759Ug(C0756Ud c0756Ud) {
        this.A00 = c0756Ud;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.eU != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1175eX
    public final void A5I(C1172eU<JX, C0475Jc> c1172eU, InterfaceC1161eJ interfaceC1161eJ) {
        int i = JV.A00[interfaceC1161eJ.A7o(c1172eU).ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        this.A00.A02(c1172eU, interfaceC1161eJ);
    }
}
