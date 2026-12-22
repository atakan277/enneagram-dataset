package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CE implements VW, InterfaceC0314Ce, InterfaceC0437Hq<C0779Va>, InterfaceC0440Ht, InterfaceC0391Fu {
    public static byte[] A0c;
    public static String[] A0d = {"iI0ZOGUFhjVKOFZqbUjTJbzZriBk", "wCM5SpVnQk8vEGvx3xuFkFQnwN8gnHkn", "CC", "sZUrtXRAji2vfBWVwphN9cenOJ8FQWpp", "F506DqgxlNyYyNAR0eHuGAxqIBb0RwxX", "mj8nEZtHpBznvwUNQKJPsV2u1H4", "sYtV3FATfn8NsU7nH3", "hZDPske6mXbyt4vhVom9Ng"};
    public int A00;
    public int A01;
    public int A02;
    public long A04;
    public InterfaceC0319Cl A07;

    @Nullable
    public VX A08;
    public TrackGroupArray A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean[] A0L;
    public boolean[] A0M;
    public boolean[] A0N;
    public final int A0O;
    public final long A0P;
    public final Uri A0Q;
    public final FU A0S;
    public final FV A0T;
    public final C0382Fl A0U;
    public final HW A0V;
    public final InterfaceC0427He A0W;

    @Nullable
    public final String A0b;
    public final C0775Uw A0X = new C0775Uw(A07(0, 27, 82));
    public final IQ A0Y = new IQ();
    public final Runnable A0Z = new FS(this);
    public final Runnable A0a = new FT(this);
    public final Handler A0R = new Handler();
    public int[] A0J = new int[0];
    public VV[] A0K = new VV[0];
    public long A06 = -9223372036854775807L;
    public long A05 = -1;
    public long A03 = -9223372036854775807L;

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0c, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0d[7].length() != 22) {
                throw new RuntimeException();
            }
            A0d[2] = "Up";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 120);
            i4++;
        }
    }

    public static void A0B() {
        A0c = new byte[]{102, 69, 75, 78, 79, 88, 16, 111, 82, 94, 88, 75, 73, 94, 69, 88, 103, 79, 78, 67, 75, 122, 79, 88, 67, 69, 78};
    }

    static {
        A0B();
    }

    public CE(Uri uri, InterfaceC0427He interfaceC0427He, InterfaceC0312Cc[] interfaceC0312CcArr, int i, C0382Fl c0382Fl, FV fv, HW hw, @Nullable String str, int i2) {
        this.A0Q = uri;
        this.A0W = interfaceC0427He;
        this.A0O = i;
        this.A0U = c0382Fl;
        this.A0T = fv;
        this.A0V = hw;
        this.A0b = str;
        this.A0P = i2;
        this.A0S = new FU(interfaceC0312CcArr, this);
        this.A00 = i == -1 ? 3 : i;
        c0382Fl.A03();
    }

    private int A00() {
        int iA0C = 0;
        for (VV vv : this.A0K) {
            String[] strArr = A0d;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0d;
            strArr2[3] = "qSOUgbz3JlJaX9UdXA1gn9agrJ83m9Y6";
            strArr2[1] = "wkCF1xtIBevCyUX610AjJpYT598Om9ct";
            iA0C += vv.A0C();
        }
        return iA0C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0437Hq
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final int ABI(C0779Va c0779Va, long j, long j2, IOException iOException) {
        boolean isErrorFatal = A0N(iOException);
        this.A0U.A0H(c0779Va.A03, 1, -1, null, 0, null, c0779Va.A02, this.A03, j, j2, c0779Va.A00, iOException, isErrorFatal);
        A0E(c0779Va);
        if (isErrorFatal) {
            return 3;
        }
        int iA00 = A00();
        boolean z = iA00 > this.A02;
        if (A0L(c0779Va, iA00)) {
            return z ? 1 : 0;
        }
        return 2;
    }

    private long A02() {
        long jMax = Long.MIN_VALUE;
        for (VV vv : this.A0K) {
            if (A0d[6].length() != 18) {
                throw new RuntimeException();
            }
            A0d[6] = "ZyGj31aUIwj7oXhThZ";
            jMax = Math.max(jMax, vv.A0F());
        }
        return jMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        if (this.A0G || this.A0F || this.A07 == null || !this.A0H) {
            return;
        }
        for (VV sampleQueue : this.A0K) {
            if (sampleQueue.A0G() == null) {
                return;
            }
        }
        this.A0Y.A01();
        int length = this.A0K.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        this.A0N = new boolean[length];
        this.A0L = new boolean[length];
        this.A0M = new boolean[length];
        this.A03 = this.A07.A6S();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                Format formatA0G = this.A0K[i].A0G();
                trackGroupArr[i] = new TrackGroup(formatA0G);
                String str = formatA0G.A0O;
                if (!C0449Ic.A0B(str)) {
                    boolean zA09 = C0449Ic.A09(str);
                    if (A0d[7].length() != 22) {
                        throw new RuntimeException();
                    }
                    A0d[4] = "sORkCePcQUNrHwPTmIu9z8sBJIN6eDJt";
                    if (!zA09) {
                        z = false;
                    }
                }
                this.A0N[i] = z;
                boolean isAudioVideo = this.A0A;
                this.A0A = isAudioVideo | z;
                i++;
            } else {
                this.A09 = new TrackGroupArray(trackGroupArr);
                if (this.A0O == -1 && this.A05 == -1 && this.A07.A6S() == -9223372036854775807L) {
                    this.A00 = 6;
                }
                this.A0F = true;
                this.A0T.ACL(this.A03, this.A07.A8g());
                this.A08.ABw(this);
                return;
            }
        }
    }

    private void A0A() {
        C0779Va c0779Va = new C0779Va(this, this.A0Q, this.A0W, this.A0S, this.A0Y);
        if (this.A0F) {
            IK.A04(A0I());
            long j = this.A03;
            if (j != -9223372036854775807L && this.A06 >= j) {
                this.A0B = true;
                this.A06 = -9223372036854775807L;
                return;
            } else {
                c0779Va.A04(this.A07.A7O(this.A06).A00.A00, this.A06);
                this.A06 = -9223372036854775807L;
            }
        }
        this.A02 = A00();
        this.A0U.A0E(c0779Va.A03, 1, -1, null, 0, null, c0779Va.A02, this.A03, this.A0X.A04(c0779Va, this, this.A00));
    }

    private void A0C(int i) {
        if (!this.A0M[i]) {
            Format formatA01 = this.A09.A01(i).A01(0);
            this.A0U.A06(C0449Ic.A01(formatA01.A0O), formatA01, 0, null, this.A04);
            this.A0M[i] = true;
        }
    }

    private void A0D(int i) {
        if (!this.A0E || !this.A0N[i] || this.A0K[i].A0M()) {
            return;
        }
        this.A06 = 0L;
        this.A0E = false;
        this.A0D = true;
        this.A04 = 0L;
        this.A02 = 0;
        for (VV sampleQueue : this.A0K) {
            sampleQueue.A0I();
        }
        this.A08.AAP(this);
    }

    private void A0E(C0779Va c0779Va) {
        if (this.A05 != -1) {
            return;
        }
        this.A05 = c0779Va.A01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0437Hq
    /* JADX INFO: renamed from: A0F, reason: merged with bridge method [inline-methods] */
    public final void ABH(C0779Va c0779Va, long j, long j2) {
        long largestQueuedTimestampUs;
        if (this.A03 == -9223372036854775807L) {
            long jA02 = A02();
            if (jA02 == Long.MIN_VALUE) {
                largestQueuedTimestampUs = 0;
            } else {
                largestQueuedTimestampUs = WorkRequest.MIN_BACKOFF_MILLIS + jA02;
            }
            this.A03 = largestQueuedTimestampUs;
            this.A0T.ACL(this.A03, this.A07.A8g());
        }
        this.A0U.A0G(c0779Va.A03, 1, -1, null, 0, null, c0779Va.A02, this.A03, j, j2, c0779Va.A00);
        A0E(c0779Va);
        this.A0B = true;
        this.A08.AAP(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0437Hq
    /* JADX INFO: renamed from: A0G, reason: merged with bridge method [inline-methods] */
    public final void ABF(C0779Va c0779Va, long j, long j2, boolean z) {
        this.A0U.A0F(c0779Va.A03, 1, -1, null, 0, null, c0779Va.A02, this.A03, j, j2, c0779Va.A00);
        if (!z) {
            A0E(c0779Va);
            for (VV vv : this.A0K) {
                vv.A0I();
            }
            if (this.A01 > 0) {
                this.A08.AAP(this);
            }
        }
    }

    private boolean A0I() {
        return this.A06 != -9223372036854775807L;
    }

    private boolean A0J() {
        if (!this.A0D) {
            boolean zA0I = A0I();
            if (A0d[4].charAt(6) == 'Y') {
                throw new RuntimeException();
            }
            A0d[7] = "wEe5Kid34hKwvsAXbAWEFW";
            if (!zA0I) {
                return false;
            }
        }
        return true;
    }

    private boolean A0K(long j) {
        int length = this.A0K.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                return true;
            }
            VV sampleQueue = this.A0K[i];
            sampleQueue.A0J();
            if (!(sampleQueue.A0D(j, true, false) != -1) && (this.A0N[i] || !this.A0A)) {
                return false;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        if (r7 != (-9223372036854775807L)) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A0L(com.facebook.ads.redexgen.X.C0779Va r10, int r11) {
        /*
            r9 = this;
            long r1 = r9.A05
            r6 = 1
            r3 = -1
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L33
            com.facebook.ads.redexgen.X.Cl r0 = r9.A07
            if (r0 == 0) goto L3c
            long r7 = r0.A6S()
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.CE.A0d
            r0 = 5
            r1 = r2[r0]
            r0 = 0
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L36
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.CE.A0d
            java.lang.String r1 = "Q0rpoNhjqPePbxzXOOIqRvZr1JNrttpQ"
            r0 = 4
            r2[r0] = r1
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 == 0) goto L3c
        L33:
            r9.A02 = r11
            return r6
        L36:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L3c:
            boolean r0 = r9.A0F
            r5 = 0
            if (r0 == 0) goto L65
            boolean r0 = r9.A0J()
            if (r0 != 0) goto L65
            r9.A0E = r6
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.CE.A0d
            r0 = 4
            r1 = r1[r0]
            r0 = 6
            char r1 = r1.charAt(r0)
            r0 = 89
            if (r1 == r0) goto L5f
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.CE.A0d
            java.lang.String r1 = "yM"
            r0 = 2
            r2[r0] = r1
            return r5
        L5f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L65:
            boolean r0 = r9.A0F
            r9.A0D = r0
            r2 = 0
            r9.A04 = r2
            r9.A02 = r5
            com.facebook.ads.redexgen.X.VV[] r4 = r9.A0K
            int r1 = r4.length
        L72:
            if (r5 >= r1) goto L7c
            r0 = r4[r5]
            r0.A0I()
            int r5 = r5 + 1
            goto L72
        L7c:
            r10.A04(r2, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.CE.A0L(com.facebook.ads.redexgen.X.Va, int):boolean");
    }

    public static boolean A0N(IOException iOException) {
        return iOException instanceof VT;
    }

    public final int A0O(int skipCount, long j) {
        int iA0D;
        if (A0J()) {
            return 0;
        }
        VV vv = this.A0K[skipCount];
        if (this.A0B && j > vv.A0F()) {
            iA0D = vv.A0A();
        } else {
            iA0D = vv.A0D(j, true, true);
            if (iA0D == -1) {
                iA0D = 0;
            }
        }
        if (iA0D > 0) {
            A0C(skipCount);
        } else {
            A0D(skipCount);
        }
        return iA0D;
    }

    public final int A0P(int i, AZ az, X2 x2, boolean z) {
        if (A0J()) {
            return -3;
        }
        VV vv = this.A0K[i];
        boolean z2 = this.A0B;
        long j = this.A04;
        if (A0d[6].length() != 18) {
            throw new RuntimeException();
        }
        A0d[4] = "BZZhA5HnQ267vlJC28K7sY9wv6QGzHwf";
        int iA0E = vv.A0E(az, x2, z, z2, j);
        if (iA0E == -4) {
            A0C(i);
        } else if (iA0E == -3) {
            A0D(i);
        }
        return iA0E;
    }

    public final void A0Q() throws IOException {
        this.A0X.A06(this.A00);
    }

    public final void A0R() {
        if (this.A0F) {
            for (VV vv : this.A0K) {
                vv.A0H();
            }
        }
        this.A0X.A07(this);
        this.A0R.removeCallbacksAndMessages(null);
        this.A08 = null;
        this.A0G = true;
        this.A0U.A04();
    }

    public final boolean A0S(int i) {
        return !A0J() && (this.A0B || this.A0K[i].A0M());
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final boolean A4A(long j) {
        if (this.A0B || this.A0E) {
            return false;
        }
        if (this.A0F) {
            int i = this.A01;
            if (A0d[4].charAt(6) == 'Y') {
                throw new RuntimeException();
            }
            A0d[4] = "7rVHsGRdVZCry1KpVG9eopTEFKGRMHdR";
            if (i == 0) {
                return false;
            }
        }
        boolean zA02 = this.A0Y.A02();
        if (!this.A0X.A08()) {
            A0A();
            String[] strArr = A0d;
            if (strArr[5].length() != strArr[0].length()) {
                A0d[4] = "GZZ8Yg3MT0LKLUTCQO9quz1OXrB3914Q";
                return true;
            }
            A0d[4] = "KAHjzw5ailzTQNPlHwAo2zZrrjfyTj4F";
            return false;
        }
        return zA02;
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final void A4p(long j, boolean z) {
        int length = this.A0K.length;
        for (int i = 0; i < length; i++) {
            this.A0K[i].A0K(j, z, this.A0L[i]);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0314Ce
    public final void A5D() {
        this.A0H = true;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final long A5e(long j, C0283Ax c0283Ax) {
        if (!this.A07.A8g()) {
            return 0L;
        }
        C0318Ck c0318CkA7O = this.A07.A7O(j);
        return C0472Iz.A0I(j, c0283Ax, c0318CkA7O.A00.A01, c0318CkA7O.A01.A01);
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final long A5t() {
        long jA02;
        if (this.A0B) {
            return Long.MIN_VALUE;
        }
        if (A0I()) {
            long j = this.A06;
            if (A0d[6].length() == 18) {
                A0d[4] = "v1DtQTmxA3FTsqocwnKPSJWZapJDPMlv";
                return j;
            }
        } else {
            if (this.A0A) {
                jA02 = Long.MAX_VALUE;
                if (A0d[6].length() == 18) {
                    A0d[7] = "vaKypmx8P8ApWe5d9yUSyn";
                    int length = this.A0K.length;
                    for (int i = 0; i < length; i++) {
                        if (this.A0N[i]) {
                            VV vv = this.A0K[i];
                            String[] strArr = A0d;
                            if (strArr[5].length() == strArr[0].length()) {
                                throw new RuntimeException();
                            }
                            A0d[7] = "ClOx81htkGLxdwhy5PY2qE";
                            jA02 = Math.min(jA02, vv.A0F());
                        }
                    }
                }
            } else {
                jA02 = A02();
            }
            if (jA02 == Long.MIN_VALUE) {
                return this.A04;
            }
            return jA02;
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final long A71() {
        if (this.A01 == 0) {
            return Long.MIN_VALUE;
        }
        return A5t();
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final TrackGroupArray A7h() {
        return this.A09;
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final void A9Y() throws IOException {
        A0Q();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0440Ht
    public final void ABM() {
        for (VV vv : this.A0K) {
            vv.A0I();
        }
        this.A0S.A03();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0391Fu
    public final void ACe(Format format) {
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final void ADG(VX vx, long j) {
        this.A08 = vx;
        this.A0Y.A02();
        A0A();
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final long ADb() {
        if (!this.A0C) {
            this.A0U.A05();
            this.A0C = true;
        }
        if (this.A0D) {
            if (this.A0B || A00() > this.A02) {
                this.A0D = false;
                return this.A04;
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final void ADi(long j) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0314Ce
    public final void AEM(InterfaceC0319Cl interfaceC0319Cl) {
        this.A07 = interfaceC0319Cl;
        this.A0R.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.X.VW
    public final long AEP(long j) {
        if (!this.A07.A8g()) {
            j = 0;
        }
        this.A04 = j;
        this.A0D = false;
        if (!A0I() && A0K(j)) {
            return j;
        }
        this.A0E = false;
        this.A06 = j;
        this.A0B = false;
        if (this.A0X.A08()) {
            this.A0X.A05();
        } else {
            for (VV sampleQueue : this.A0K) {
                sampleQueue.A0I();
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:59:0x010f A[LOOP:2: B:58:0x010d->B:59:0x010f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0125  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a A[LOOP:3: B:64:0x0128->B:65:0x012a, LOOP_END] */
    @Override // com.facebook.ads.redexgen.X.VW
    public final long AEQ(HQ[] hqArr, boolean[] zArr, InterfaceC0392Fv[] interfaceC0392FvArr, boolean[] zArr2, long j) {
        VV[] vvArr;
        int length;
        VV[] vvArr2;
        int length2;
        long jAEP = j;
        IK.A04(this.A0F);
        int i = this.A01;
        int i2 = 0;
        while (true) {
            int length3 = hqArr.length;
            int i3 = 0;
            if (A0d[4].charAt(6) == 'Y') {
                throw new RuntimeException();
            }
            String[] strArr = A0d;
            strArr[3] = "SYrZ4V4BuS5f1iQivHtPvbJPBq8KYGcV";
            strArr[1] = "Qj6kIai7maHlsMhbAYZIdrm5vw8KbeiE";
            if (i2 < length3) {
                if (interfaceC0392FvArr[i2] != null && (hqArr[i2] == null || !zArr[i2])) {
                    int i4 = ((VZ) interfaceC0392FvArr[i2]).A00;
                    IK.A04(this.A0L[i4]);
                    this.A01--;
                    this.A0L[i4] = false;
                    interfaceC0392FvArr[i2] = null;
                }
                i2++;
            } else {
                boolean z = !this.A0I ? jAEP == 0 : i != 0;
                for (int i5 = 0; i5 < hqArr.length; i5++) {
                    if (interfaceC0392FvArr[i5] == null && hqArr[i5] != null) {
                        HQ hq = hqArr[i5];
                        IK.A04(hq.length() == 1);
                        IK.A04(hq.A6n(0) == 0);
                        int iA00 = this.A09.A00(hq.A7g());
                        IK.A04(!this.A0L[iA00]);
                        this.A01++;
                        this.A0L[iA00] = true;
                        interfaceC0392FvArr[i5] = new VZ(this, iA00);
                        zArr2[i5] = true;
                        if (z) {
                            continue;
                        } else {
                            VV vv = this.A0K[iA00];
                            vv.A0J();
                            int iA0D = vv.A0D(jAEP, true, true);
                            if (A0d[7].length() != 22) {
                                throw new RuntimeException();
                            }
                            A0d[6] = "lOsySJaFgyeJ3Ig8A3";
                            z = iA0D == -1 && vv.A0B() != 0;
                        }
                    }
                }
                if (this.A01 == 0) {
                    this.A0E = false;
                    this.A0D = false;
                    C0775Uw c0775Uw = this.A0X;
                    String[] strArr2 = A0d;
                    if (strArr2[3].charAt(26) == strArr2[1].charAt(26)) {
                        A0d[2] = "gg";
                        if (c0775Uw.A08()) {
                            vvArr2 = this.A0K;
                            length2 = vvArr2.length;
                            while (i3 < length2) {
                                vvArr2[i3].A0H();
                                i3++;
                            }
                            this.A0X.A05();
                        } else {
                            vvArr = this.A0K;
                            length = vvArr.length;
                            while (i3 < length) {
                                vvArr[i3].A0I();
                                i3++;
                            }
                        }
                    } else if (c0775Uw.A08()) {
                        vvArr2 = this.A0K;
                        length2 = vvArr2.length;
                        while (i3 < length2) {
                            vvArr2[i3].A0H();
                            i3++;
                        }
                        this.A0X.A05();
                    } else {
                        vvArr = this.A0K;
                        length = vvArr.length;
                        while (i3 < length) {
                            vvArr[i3].A0I();
                            i3++;
                        }
                    }
                } else if (z) {
                    jAEP = AEP(jAEP);
                    int i6 = 0;
                    while (true) {
                        int length4 = interfaceC0392FvArr.length;
                        if (A0d[2].length() != 2) {
                            throw new RuntimeException();
                        }
                        A0d[6] = "D8RgEMde5uPIB6l0iM";
                        if (i6 < length4) {
                            if (interfaceC0392FvArr[i6] != null) {
                                zArr2[i6] = true;
                            }
                            i6++;
                        }
                    }
                }
                this.A0I = true;
                return jAEP;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0314Ce
    public final InterfaceC0322Co AFD(int i, int i2) {
        int length = this.A0K.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.A0J[i3] == i) {
                return this.A0K[i3];
            }
        }
        VV vv = new VV(this.A0V);
        vv.A0L(this);
        this.A0J = Arrays.copyOf(this.A0J, length + 1);
        this.A0J[length] = i;
        this.A0K = (VV[]) Arrays.copyOf(this.A0K, length + 1);
        this.A0K[length] = vv;
        return vv;
    }
}
