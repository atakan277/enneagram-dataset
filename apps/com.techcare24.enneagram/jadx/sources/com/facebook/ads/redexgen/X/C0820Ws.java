package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.Format;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ws, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0820Ws implements InterfaceC0322Co {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0322Co
    public final void A5V(Format format) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0322Co
    public final int AEF(InterfaceC0313Cd interfaceC0313Cd, int i, boolean z) throws InterruptedException, IOException {
        int iAEq = interfaceC0313Cd.AEq(i);
        if (iAEq == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return iAEq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0322Co
    public final void AEG(C0456Ij c0456Ij, int i) {
        c0456Ij.A0Z(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0322Co
    public final void AEH(long j, int i, int i2, int i3, C0321Cn c0321Cn) {
    }
}
