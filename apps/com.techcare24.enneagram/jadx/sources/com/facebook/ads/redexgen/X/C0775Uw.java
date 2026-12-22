package com.facebook.ads.redexgen.X;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0775Uw implements InterfaceC0444Hx {
    public static String[] A03 = {"zA1HDLVhPd9PsL9PenCbpcrAKXxlN0d6", "FLS1DqH1RbizqOpj", "1z8O9NEtb5xyjYGA", "8w8GUSv0BTEQmaLhHrYTkFjQIFXWxu0p", "o1jGjvwpoOOHSDmJh0w1BZ4ZQReO8O7V", "", "IXAYHKYtOagUrLCRc2OBPi2ErH2JE5Q2", "ufrZt7t49gDVq6vRzV1VlqPqnp3Kfu3W"};
    public HandlerC0438Hr<? extends InterfaceC0439Hs> A00;
    public IOException A01;
    public final ExecutorService A02;

    public C0775Uw(String str) {
        this.A02 = C0472Iz.A0T(str);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Hq != com.facebook.ads.internal.exoplayer2.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.Hs> */
    public final <T extends InterfaceC0439Hs> long A04(T loadable, InterfaceC0437Hq<T> interfaceC0437Hq, int i) {
        Looper looperMyLooper = Looper.myLooper();
        IK.A04(looperMyLooper != null);
        this.A01 = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC0438Hr(this, looperMyLooper, loadable, interfaceC0437Hq, i, jElapsedRealtime).A06(0L);
        return jElapsedRealtime;
    }

    public final void A05() {
        this.A00.A07(false);
    }

    public final void A06(int i) throws IOException {
        IOException iOException = this.A01;
        if (iOException == null) {
            HandlerC0438Hr<? extends InterfaceC0439Hs> handlerC0438Hr = this.A00;
            if (handlerC0438Hr != null) {
                if (A03[0].charAt(1) != 'f') {
                    String[] strArr = A03;
                    strArr[2] = "ShO16ogjgPVIHMzl";
                    strArr[1] = "8gZONBnlwtDMou1V";
                    if (i == Integer.MIN_VALUE) {
                        i = handlerC0438Hr.A03;
                    }
                    handlerC0438Hr.A05(i);
                    return;
                }
                throw new RuntimeException();
            }
            return;
        }
        throw iOException;
    }

    public final void A07(@Nullable InterfaceC0440Ht interfaceC0440Ht) {
        HandlerC0438Hr<? extends InterfaceC0439Hs> handlerC0438Hr = this.A00;
        if (handlerC0438Hr != null) {
            handlerC0438Hr.A07(true);
        }
        if (interfaceC0440Ht != null) {
            this.A02.execute(new RunnableC0441Hu(interfaceC0440Ht));
        }
        this.A02.shutdown();
    }

    public final boolean A08() {
        return this.A00 != null;
    }
}
