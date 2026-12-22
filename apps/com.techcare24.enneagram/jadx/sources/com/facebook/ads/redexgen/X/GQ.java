package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class GQ implements InterfaceC0685Rj {
    public final C0421Gy A00;
    public final EnumC0690Ro A01;

    public GQ(C0421Gy c0421Gy, EnumC0690Ro enumC0690Ro) {
        this.A00 = c0421Gy;
        this.A01 = enumC0690Ro;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0685Rj
    public void A3O(Map<RR, EnumC0690Ro> map, Map<GV, EnumC0677Rb> map2) {
        map.put(this.A00, this.A01);
    }
}
