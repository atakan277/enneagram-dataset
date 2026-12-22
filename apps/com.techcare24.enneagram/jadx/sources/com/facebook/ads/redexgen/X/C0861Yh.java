package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0861Yh implements InterfaceC01906v {
    public final /* synthetic */ C0859Yf A00;
    public final /* synthetic */ List A01;

    public C0861Yh(C0859Yf c0859Yf, List list) {
        this.A00 = c0859Yf;
        this.A01 = list;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        HashMap map = new HashMap();
        for (C01896u c01896u : this.A01) {
            if (c01896u.A02()) {
                String str = (String) c01896u.A01();
                C0860Yg systemProperty = new C0860Yg(str);
                map.put(str, systemProperty);
            }
        }
        return this.A00.A02(map);
    }
}
