package com.margelo.nitro.iap;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HybridRnIap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a:\u0010\u0000\u001a\u00020\u00012\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0080@¢\u0006\u0002\u0010\t\u001a)\u0010\n\u001a\u00020\b\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\u0006\u0010\u000e\u001a\u0002H\u000bH\u0000¢\u0006\u0002\u0010\u000f\"\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"endRnConnectionWithCleanup", "", "endConnection", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "cleanup", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeSingletonBridgeListener", ExifInterface.GPS_DIRECTION_TRUE, "registeredListeners", "", "removalWrapper", "(Ljava/util/List;Ljava/lang/Object;)V", "MAX_PENDING_EVENTS", "", "react-native-iap_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class HybridRnIapKt {
    private static final int MAX_PENDING_EVENTS = 200;

    /* JADX INFO: renamed from: com.margelo.nitro.iap.HybridRnIapKt$endRnConnectionWithCleanup$1, reason: invalid class name */
    /* JADX INFO: compiled from: HybridRnIap.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIapKt", f = "HybridRnIap.kt", i = {0, 0}, l = {84}, m = "endRnConnectionWithCleanup", n = {"endConnection", "cleanup"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HybridRnIapKt.endRnConnectionWithCleanup(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object endRnConnectionWithCleanup(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function0<Unit> function0, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                anonymousClass1.L$1 = function0;
                anonymousClass1.label = 1;
                objInvoke = function1.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = (Function0) anonymousClass1.L$1;
                ResultKt.throwOnFailure(objInvoke);
            }
            boolean zBooleanValue = ((Boolean) objInvoke).booleanValue();
            function0.invoke();
            return Boxing.boxBoolean(zBooleanValue);
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }

    public static final <T> void removeSingletonBridgeListener(List<T> registeredListeners, T t) {
        Intrinsics.checkNotNullParameter(registeredListeners, "registeredListeners");
        synchronized (registeredListeners) {
            registeredListeners.clear();
            Unit unit = Unit.INSTANCE;
        }
    }
}
