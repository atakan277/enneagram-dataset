package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0867Yn implements InterfaceC01906v {
    public final /* synthetic */ EnumC01866r A00;
    public final /* synthetic */ C0865Yl A01;
    public final /* synthetic */ List A02;

    public C0867Yn(C0865Yl c0865Yl, List list, EnumC01866r enumC01866r) {
        this.A01 = c0865Yl;
        this.A02 = list;
        this.A00 = enumC01866r;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01906v
    public final C7A A5J() {
        HashMap map = new HashMap();
        for (C01896u c01896u : this.A02) {
            if (c01896u.A02()) {
                String str = (String) c01896u.A01();
                C0866Ym systemSettings = new C0866Ym(this.A01.A00, str, this.A00);
                map.put(str, systemSettings);
            }
        }
        return this.A01.A03((HashMap<String, C0866Ym>) map);
    }
}
