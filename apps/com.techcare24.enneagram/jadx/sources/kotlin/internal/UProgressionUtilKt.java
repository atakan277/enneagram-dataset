package kotlin.internal;

import com.onesignal.NotificationBundleProcessor;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UnsignedKt;

/* JADX INFO: compiled from: UProgressionUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a*\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0006\u001a*\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"differenceModulo", "Lkotlin/UInt;", NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY, "b", "c", "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", "start", "end", "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, k = 2, mv = {1, 4, 1})
public final class UProgressionUtilKt {
    /* JADX INFO: renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    private static final int m1284differenceModuloWZ9TVnA(int i, int i2, int i3) {
        int iM436uintRemainderJ1ME1BU = UnsignedKt.m436uintRemainderJ1ME1BU(i, i3);
        int iM436uintRemainderJ1ME1BU2 = UnsignedKt.m436uintRemainderJ1ME1BU(i2, i3);
        int iUintCompare = UnsignedKt.uintCompare(iM436uintRemainderJ1ME1BU, iM436uintRemainderJ1ME1BU2);
        int iM206constructorimpl = UInt.m206constructorimpl(iM436uintRemainderJ1ME1BU - iM436uintRemainderJ1ME1BU2);
        return iUintCompare >= 0 ? iM206constructorimpl : UInt.m206constructorimpl(iM206constructorimpl + i3);
    }

    /* JADX INFO: renamed from: differenceModulo-sambcqE, reason: not valid java name */
    private static final long m1285differenceModulosambcqE(long j, long j2, long j3) {
        long jM438ulongRemaindereb3DHEI = UnsignedKt.m438ulongRemaindereb3DHEI(j, j3);
        long jM438ulongRemaindereb3DHEI2 = UnsignedKt.m438ulongRemaindereb3DHEI(j2, j3);
        int iUlongCompare = UnsignedKt.ulongCompare(jM438ulongRemaindereb3DHEI, jM438ulongRemaindereb3DHEI2);
        long jM276constructorimpl = ULong.m276constructorimpl(jM438ulongRemaindereb3DHEI - jM438ulongRemaindereb3DHEI2);
        return iUlongCompare >= 0 ? jM276constructorimpl : ULong.m276constructorimpl(jM276constructorimpl + j3);
    }

    /* JADX INFO: renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m1287getProgressionLastElementNkh28Cs(int i, int i2, int i3) {
        if (i3 > 0) {
            return UnsignedKt.uintCompare(i, i2) >= 0 ? i2 : UInt.m206constructorimpl(i2 - m1284differenceModuloWZ9TVnA(i2, i, UInt.m206constructorimpl(i3)));
        }
        if (i3 < 0) {
            return UnsignedKt.uintCompare(i, i2) <= 0 ? i2 : UInt.m206constructorimpl(i2 + m1284differenceModuloWZ9TVnA(i, i2, UInt.m206constructorimpl(-i3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* JADX INFO: renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m1286getProgressionLastElement7ftBX0g(long j, long j2, long j3) {
        if (j3 > 0) {
            return UnsignedKt.ulongCompare(j, j2) >= 0 ? j2 : ULong.m276constructorimpl(j2 - m1285differenceModulosambcqE(j2, j, ULong.m276constructorimpl(j3)));
        }
        if (j3 < 0) {
            return UnsignedKt.ulongCompare(j, j2) <= 0 ? j2 : ULong.m276constructorimpl(j2 + m1285differenceModulosambcqE(j, j2, ULong.m276constructorimpl(-j3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
