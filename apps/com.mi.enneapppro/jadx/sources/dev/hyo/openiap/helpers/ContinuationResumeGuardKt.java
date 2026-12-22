package dev.hyo.openiap.helpers;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: ContinuationResumeGuard.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0000¨\u0006\u0007"}, d2 = {"resumeGuard", "Ldev/hyo/openiap/helpers/ContinuationResumeGuard;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CancellableContinuation;", "onCancellation", "Lkotlin/Function0;", "", "openiap_playRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ContinuationResumeGuardKt {
    public static /* synthetic */ ContinuationResumeGuard resumeGuard$default(CancellableContinuation cancellableContinuation, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        return resumeGuard(cancellableContinuation, function0);
    }

    public static final <T> ContinuationResumeGuard<T> resumeGuard(CancellableContinuation<? super T> cancellableContinuation, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        return new ContinuationResumeGuard<>(cancellableContinuation, function0);
    }
}
