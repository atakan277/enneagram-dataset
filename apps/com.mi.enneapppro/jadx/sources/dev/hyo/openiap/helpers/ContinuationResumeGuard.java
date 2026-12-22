package dev.hyo.openiap.helpers;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.internal.NativeProtocol;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: ContinuationResumeGuard.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u001c\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Ldev/hyo/openiap/helpers/ContinuationResumeGuard;", ExifInterface.GPS_DIRECTION_TRUE, "", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "onCancellation", "Lkotlin/Function0;", "", "<init>", "(Lkotlinx/coroutines/CancellableContinuation;Lkotlin/jvm/functions/Function0;)V", NativeProtocol.RESULT_ARGS_DIALOG_COMPLETE_KEY, "Ljava/util/concurrent/atomic/AtomicBoolean;", "resume", "value", "(Ljava/lang/Object;)V", "resumeWithException", "error", "", "", "beforeComplete", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ContinuationResumeGuard<T> {
    public static final int $stable = 8;
    private final CancellableContinuation<T> continuation;
    private final AtomicBoolean didComplete;

    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationResumeGuard(CancellableContinuation<? super T> continuation, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        this.continuation = continuation;
        this.didComplete = new AtomicBoolean(false);
        continuation.invokeOnCancellation(new Function1() { // from class: dev.hyo.openiap.helpers.ContinuationResumeGuard$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContinuationResumeGuard._init_$lambda$0(this.f$0, function0, (Throwable) obj);
            }
        });
    }

    public /* synthetic */ ContinuationResumeGuard(CancellableContinuation cancellableContinuation, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cancellableContinuation, (i & 2) != 0 ? null : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ContinuationResumeGuard continuationResumeGuard, Function0 function0, Throwable th) {
        if (continuationResumeGuard.didComplete.compareAndSet(false, true) && function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public final void resume(T value) {
        Object objTryResume = this.continuation.tryResume(value, null);
        if (objTryResume == null) {
            return;
        }
        this.didComplete.set(true);
        this.continuation.completeResume(objTryResume);
    }

    public final void resumeWithException(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        resumeWithException(error, new Function0() { // from class: dev.hyo.openiap.helpers.ContinuationResumeGuard$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    public final boolean resumeWithException(Throwable error, Function0<Unit> beforeComplete) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(beforeComplete, "beforeComplete");
        Object objTryResumeWithException = this.continuation.tryResumeWithException(error);
        if (objTryResumeWithException == null) {
            return false;
        }
        this.didComplete.set(true);
        try {
            beforeComplete.invoke();
            return true;
        } finally {
            this.continuation.completeResume(objTryResumeWithException);
        }
    }
}
