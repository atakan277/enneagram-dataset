package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8T {
    public static final AtomicReference<C0851Xx> A00 = new AtomicReference<>();

    @Nullable
    public static C0851Xx A00() {
        return A00.get();
    }

    public static void A01(C0851Xx c0851Xx) {
        if (c0851Xx == null) {
            return;
        }
        A00.compareAndSet(null, c0851Xx);
    }
}
