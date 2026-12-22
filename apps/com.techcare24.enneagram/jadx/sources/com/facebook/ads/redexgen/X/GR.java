package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class GR implements InterfaceC0685Rj {
    public final EnumC0677Rb A00;
    public final C4L A01;

    public GR(C4L c4l, EnumC0677Rb enumC0677Rb) {
        this.A01 = c4l;
        this.A00 = enumC0677Rb;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0685Rj
    public void A3O(Map<RR, EnumC0690Ro> map, Map<GV, EnumC0677Rb> map2) {
        map2.put(this.A01, this.A00);
    }
}
