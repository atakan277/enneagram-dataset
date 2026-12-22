package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.Format;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0382Fl {
    public static String[] A04 = {"HGHzNcawqnVFgJx8ceQNwcxcn1SDkpDb", "AD2ta0a", "biSUTEi4nYJndXTTLsT", "38FOXeSW4cnwnxdXp60to", "WtyRCcfaPM", "iLolo35", "fvJAwdggv90DLF", "FbA7S8K"};
    public final int A00;

    @Nullable
    public final FY A01;
    public final long A02;
    public final CopyOnWriteArrayList<C0381Fk> A03;

    public C0382Fl() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public C0382Fl(CopyOnWriteArrayList<C0381Fk> copyOnWriteArrayList, int i, @Nullable FY fy, long j) {
        this.A03 = copyOnWriteArrayList;
        this.A00 = i;
        this.A01 = fy;
        this.A02 = j;
    }

    private long A00(long j) {
        long jA01 = AG.A01(j);
        if (jA01 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = this.A02;
        if (A04[2].length() != 19) {
            throw new RuntimeException();
        }
        A04[7] = "vQJR5ZN";
        return j2 + jA01;
    }

    private void A01(Handler handler, Runnable runnable) {
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    @CheckResult
    public final C0382Fl A02(int i, @Nullable FY fy, long j) {
        return new C0382Fl(this.A03, i, fy, j);
    }

    public final void A03() {
        IK.A04(this.A01 != null);
        for (C0381Fk listenerAndHandler : this.A03) {
            A01(listenerAndHandler.A00, new RunnableC0372Fb(this, listenerAndHandler.A01));
        }
    }

    public final void A04() {
        IK.A04(this.A01 != null);
        for (C0381Fk listenerAndHandler : this.A03) {
            A01(listenerAndHandler.A00, new RunnableC0373Fc(this, listenerAndHandler.A01));
        }
    }

    public final void A05() {
        IK.A04(this.A01 != null);
        Iterator<C0381Fk> it = this.A03.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A04[7].length() != 7) {
                throw new RuntimeException();
            }
            A04[2] = "JAadAeVCHcunsRCfoQL";
            if (zHasNext) {
                C0381Fk listenerAndHandler = it.next();
                A01(listenerAndHandler.A00, new RunnableC0378Fh(this, listenerAndHandler.A01));
            } else {
                return;
            }
        }
    }

    public final void A06(int i, @Nullable Format format, int i2, @Nullable Object obj, long j) {
        A0C(new C0384Fn(1, i, format, i2, obj, A00(j), -9223372036854775807L));
    }

    public final void A07(Handler handler, InterfaceC0385Fo interfaceC0385Fo) {
        IK.A03((handler == null || interfaceC0385Fo == null) ? false : true);
        this.A03.add(new C0381Fk(handler, interfaceC0385Fo));
    }

    public final void A08(C0383Fm c0383Fm, C0384Fn c0384Fn) {
        for (C0381Fk c0381Fk : this.A03) {
            A01(c0381Fk.A00, new RunnableC0376Ff(this, c0381Fk.A01, c0383Fm, c0384Fn));
        }
    }

    public final void A09(C0383Fm c0383Fm, C0384Fn c0384Fn) {
        for (C0381Fk c0381Fk : this.A03) {
            A01(c0381Fk.A00, new RunnableC0375Fe(this, c0381Fk.A01, c0383Fm, c0384Fn));
        }
    }

    public final void A0A(C0383Fm c0383Fm, C0384Fn c0384Fn) {
        for (C0381Fk c0381Fk : this.A03) {
            A01(c0381Fk.A00, new RunnableC0374Fd(this, c0381Fk.A01, c0383Fm, c0384Fn));
        }
    }

    public final void A0B(C0383Fm c0383Fm, C0384Fn c0384Fn, IOException iOException, boolean z) {
        for (C0381Fk listenerAndHandler : this.A03) {
            A01(listenerAndHandler.A00, new RunnableC0377Fg(this, listenerAndHandler.A01, c0383Fm, c0384Fn, iOException, z));
        }
    }

    public final void A0C(C0384Fn c0384Fn) {
        for (C0381Fk c0381Fk : this.A03) {
            A01(c0381Fk.A00, new RunnableC0380Fj(this, c0381Fk.A01, c0384Fn));
        }
    }

    public final void A0D(InterfaceC0385Fo interfaceC0385Fo) {
        for (C0381Fk c0381Fk : this.A03) {
            if (c0381Fk.A01 == interfaceC0385Fo) {
                this.A03.remove(c0381Fk);
            }
        }
    }

    public final void A0E(C0431Hi c0431Hi, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3) {
        A0A(new C0383Fm(c0431Hi, j3, 0L, 0L), new C0384Fn(i, i2, format, i3, obj, A00(j), A00(j2)));
    }

    public final void A0F(C0431Hi c0431Hi, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
        A08(new C0383Fm(c0431Hi, j3, j4, j5), new C0384Fn(i, i2, format, i3, obj, A00(j), A00(j2)));
    }

    public final void A0G(C0431Hi c0431Hi, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
        A09(new C0383Fm(c0431Hi, j3, j4, j5), new C0384Fn(i, i2, format, i3, obj, A00(j), A00(j2)));
    }

    public final void A0H(C0431Hi c0431Hi, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
        A0B(new C0383Fm(c0431Hi, j3, j4, j5), new C0384Fn(i, i2, format, i3, obj, A00(j), A00(j2)), iOException, z);
    }
}
