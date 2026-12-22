package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.SystemClock;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0940aY extends C01816m {
    public final Context A00;
    public final ApplicationInfo A01;
    public final C6C A02;
    public final C7F A03;

    public C0940aY(Context context, C6C c6c) {
        super(context, c6c);
        this.A01 = context.getApplicationInfo();
        this.A00 = context;
        this.A02 = c6c;
        this.A03 = C7F.A00(this.A00, this.A02.A0a(), this.A02.A0g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Nullable Dereference"})
    public C7A A05(HashMap<Integer, C0941aZ> map) {
        return new Y7(SystemClock.elapsedRealtime(), A02(), map, AnonymousClass79.A06);
    }

    public final InterfaceC01906v A0G() {
        return new C0951aj(this);
    }

    public final InterfaceC01906v A0H() {
        return new C0953al(this);
    }

    public final InterfaceC01906v A0I() {
        return new C0954am(this);
    }

    public final InterfaceC01906v A0J() {
        return new C0958aq(this);
    }

    public final InterfaceC01906v A0K() {
        return new C0946ae(this);
    }

    public final InterfaceC01906v A0L() {
        return new C0943ab(this);
    }

    public final InterfaceC01906v A0M() {
        return new C0950ai(this);
    }

    public final InterfaceC01906v A0N() {
        return new C0949ah(this);
    }

    public final InterfaceC01906v A0O() {
        return new C0945ad(this);
    }

    public final InterfaceC01906v A0P() {
        return new C0942aa(this);
    }

    public final InterfaceC01906v A0Q() {
        return new C0944ac(this);
    }

    public final InterfaceC01906v A0R() {
        return new C0947af(this);
    }

    public final InterfaceC01906v A0S() {
        return new C0948ag(this);
    }

    public final InterfaceC01906v A0T() {
        return new C0960as(this);
    }

    public final InterfaceC01906v A0U() {
        return new C0959ar(this);
    }

    public final InterfaceC01906v A0V() {
        return new C0957ap(this);
    }

    public final InterfaceC01906v A0W() {
        return new C0956ao(this);
    }

    public final InterfaceC01906v A0X() {
        return new C0955an(this);
    }

    public final InterfaceC01906v A0Y() {
        return new C0952ak(this);
    }
}
