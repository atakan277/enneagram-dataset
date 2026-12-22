package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Is, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0465Is implements Comparator<C0466It> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C0466It c0466It, C0466It c0466It2) {
        if (c0466It.A00 < c0466It2.A00) {
            return -1;
        }
        return c0466It2.A00 < c0466It.A00 ? 1 : 0;
    }
}
