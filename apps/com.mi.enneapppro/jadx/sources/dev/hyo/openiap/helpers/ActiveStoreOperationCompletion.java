package dev.hyo.openiap.helpers;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActiveStoreOperationRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BW\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0004\u0012\u00020\b0\u0007\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\r\u001a\u00020\u0005J#\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00028\u00002\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0004R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Ldev/hyo/openiap/helpers/ActiveStoreOperationCompletion;", ExifInterface.GPS_DIRECTION_TRUE, "", "onIsActive", "Lkotlin/Function0;", "", "onSuccess", "Lkotlin/Function2;", "", "onFailure", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "isActive", "succeed", "value", "beforeResume", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "fail", "error", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActiveStoreOperationCompletion<T> {
    public static final int $stable = 0;
    private final Function2<Throwable, Function0<Unit>, Unit> onFailure;
    private final Function0<Boolean> onIsActive;
    private final Function2<T, Function0<Unit>, Unit> onSuccess;

    /* JADX WARN: Multi-variable type inference failed */
    public ActiveStoreOperationCompletion(Function0<Boolean> onIsActive, Function2<? super T, ? super Function0<Unit>, Unit> onSuccess, Function2<? super Throwable, ? super Function0<Unit>, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(onIsActive, "onIsActive");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        this.onIsActive = onIsActive;
        this.onSuccess = onSuccess;
        this.onFailure = onFailure;
    }

    public final boolean isActive() {
        return this.onIsActive.invoke().booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void succeed$default(ActiveStoreOperationCompletion activeStoreOperationCompletion, Object obj, Function0 function0, int i, Object obj2) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: dev.hyo.openiap.helpers.ActiveStoreOperationCompletion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        activeStoreOperationCompletion.succeed(obj, function0);
    }

    public final void succeed(T value, Function0<Unit> beforeResume) {
        Intrinsics.checkNotNullParameter(beforeResume, "beforeResume");
        this.onSuccess.invoke(value, beforeResume);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fail$default(ActiveStoreOperationCompletion activeStoreOperationCompletion, Throwable th, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: dev.hyo.openiap.helpers.ActiveStoreOperationCompletion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        activeStoreOperationCompletion.fail(th, function0);
    }

    public final void fail(Throwable error, Function0<Unit> beforeResume) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(beforeResume, "beforeResume");
        this.onFailure.invoke(error, beforeResume);
    }
}
