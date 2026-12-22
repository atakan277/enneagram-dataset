package com.margelo.nitro.iap;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ConnectionLifecycleQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.margelo.nitro.iap.ConnectionLifecycleQueue$enqueueInit$1$1$1", f = "ConnectionLifecycleQueue.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ConnectionLifecycleQueue$enqueueInit$1$1$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ ConnectionLifecycleQueue.InitFlight $flight;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConnectionLifecycleQueue$enqueueInit$1$1$1(ConnectionLifecycleQueue.InitFlight initFlight, Continuation<? super ConnectionLifecycleQueue$enqueueInit$1$1$1> continuation) {
        super(1, continuation);
        this.$flight = initFlight;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ConnectionLifecycleQueue$enqueueInit$1$1$1(this.$flight, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((ConnectionLifecycleQueue$enqueueInit$1$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$flight.getResult().await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
