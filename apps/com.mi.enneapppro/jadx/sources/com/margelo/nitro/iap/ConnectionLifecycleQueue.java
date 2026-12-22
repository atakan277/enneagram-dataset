package com.margelo.nitro.iap;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;

/* JADX INFO: compiled from: ConnectionLifecycleQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\u0002\u0010\u0013J7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0015\u001a\u00020\u00122\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/margelo/nitro/iap/ConnectionLifecycleQueue;", "", "<init>", "()V", "lock", "tail", "Lkotlinx/coroutines/CompletableDeferred;", "", "joinableInit", "Lcom/margelo/nitro/iap/ConnectionLifecycleQueue$InitFlight;", "enqueueInit", "Lcom/margelo/nitro/iap/ConnectionLifecycleQueue$Invocation;", "", "operation", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "onCommitted", "onFailed", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/margelo/nitro/iap/ConnectionLifecycleQueue$Invocation;", "enqueueEnd", "pendingInitError", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)Lcom/margelo/nitro/iap/ConnectionLifecycleQueue$Invocation;", "Invocation", "InitFlight", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConnectionLifecycleQueue {
    private InitFlight joinableInit;
    private final Object lock = new Object();
    private CompletableDeferred<Unit> tail = CompletableDeferredKt.CompletableDeferred(Unit.INSTANCE);

    /* JADX INFO: compiled from: ConnectionLifecycleQueue.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\b\u0000\u0012\u001c\u0010\u0003\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\t\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010\nR&\u0010\u0003\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/margelo/nitro/iap/ConnectionLifecycleQueue$Invocation;", ExifInterface.GPS_DIRECTION_TRUE, "", "awaitResult", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Invocation<T> {
        private final Function1<Continuation<? super T>, Object> awaitResult;

        /* JADX WARN: Multi-variable type inference failed */
        public Invocation(Function1<? super Continuation<? super T>, ? extends Object> awaitResult) {
            Intrinsics.checkNotNullParameter(awaitResult, "awaitResult");
            this.awaitResult = awaitResult;
        }

        public final Object await(Continuation<? super T> continuation) {
            return this.awaitResult.invoke(continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ConnectionLifecycleQueue.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/margelo/nitro/iap/ConnectionLifecycleQueue$InitFlight;", "", "predecessor", "Lkotlinx/coroutines/CompletableDeferred;", "", "completion", "result", "", "invalidation", "", "<init>", "(Lkotlinx/coroutines/CompletableDeferred;Lkotlinx/coroutines/CompletableDeferred;Lkotlinx/coroutines/CompletableDeferred;Ljava/lang/Throwable;)V", "getPredecessor", "()Lkotlinx/coroutines/CompletableDeferred;", "getCompletion", "getResult", "getInvalidation", "()Ljava/lang/Throwable;", "setInvalidation", "(Ljava/lang/Throwable;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class InitFlight {
        private final CompletableDeferred<Unit> completion;
        private Throwable invalidation;
        private final CompletableDeferred<Unit> predecessor;
        private final CompletableDeferred<Boolean> result;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InitFlight copy$default(InitFlight initFlight, CompletableDeferred completableDeferred, CompletableDeferred completableDeferred2, CompletableDeferred completableDeferred3, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                completableDeferred = initFlight.predecessor;
            }
            if ((i & 2) != 0) {
                completableDeferred2 = initFlight.completion;
            }
            if ((i & 4) != 0) {
                completableDeferred3 = initFlight.result;
            }
            if ((i & 8) != 0) {
                th = initFlight.invalidation;
            }
            return initFlight.copy(completableDeferred, completableDeferred2, completableDeferred3, th);
        }

        public final CompletableDeferred<Unit> component1() {
            return this.predecessor;
        }

        public final CompletableDeferred<Unit> component2() {
            return this.completion;
        }

        public final CompletableDeferred<Boolean> component3() {
            return this.result;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Throwable getInvalidation() {
            return this.invalidation;
        }

        public final InitFlight copy(CompletableDeferred<Unit> predecessor, CompletableDeferred<Unit> completion, CompletableDeferred<Boolean> result, Throwable invalidation) {
            Intrinsics.checkNotNullParameter(predecessor, "predecessor");
            Intrinsics.checkNotNullParameter(completion, "completion");
            Intrinsics.checkNotNullParameter(result, "result");
            return new InitFlight(predecessor, completion, result, invalidation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitFlight)) {
                return false;
            }
            InitFlight initFlight = (InitFlight) other;
            return Intrinsics.areEqual(this.predecessor, initFlight.predecessor) && Intrinsics.areEqual(this.completion, initFlight.completion) && Intrinsics.areEqual(this.result, initFlight.result) && Intrinsics.areEqual(this.invalidation, initFlight.invalidation);
        }

        public int hashCode() {
            int iHashCode = ((((this.predecessor.hashCode() * 31) + this.completion.hashCode()) * 31) + this.result.hashCode()) * 31;
            Throwable th = this.invalidation;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        public String toString() {
            return "InitFlight(predecessor=" + this.predecessor + ", completion=" + this.completion + ", result=" + this.result + ", invalidation=" + this.invalidation + ")";
        }

        public InitFlight(CompletableDeferred<Unit> predecessor, CompletableDeferred<Unit> completion, CompletableDeferred<Boolean> result, Throwable th) {
            Intrinsics.checkNotNullParameter(predecessor, "predecessor");
            Intrinsics.checkNotNullParameter(completion, "completion");
            Intrinsics.checkNotNullParameter(result, "result");
            this.predecessor = predecessor;
            this.completion = completion;
            this.result = result;
            this.invalidation = th;
        }

        public /* synthetic */ InitFlight(CompletableDeferred completableDeferred, CompletableDeferred completableDeferred2, CompletableDeferred completableDeferred3, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(completableDeferred, completableDeferred2, completableDeferred3, (i & 8) != 0 ? null : th);
        }

        public final CompletableDeferred<Unit> getPredecessor() {
            return this.predecessor;
        }

        public final CompletableDeferred<Unit> getCompletion() {
            return this.completion;
        }

        public final CompletableDeferred<Boolean> getResult() {
            return this.result;
        }

        public final Throwable getInvalidation() {
            return this.invalidation;
        }

        public final void setInvalidation(Throwable th) {
            this.invalidation = th;
        }
    }

    public final Invocation<Boolean> enqueueInit(Function1<? super Continuation<? super Boolean>, ? extends Object> operation, Function1<? super Boolean, Unit> onCommitted, Function1<? super Throwable, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(onCommitted, "onCommitted");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        synchronized (this.lock) {
            InitFlight initFlight = this.joinableInit;
            if (initFlight != null) {
                return new Invocation<>(new ConnectionLifecycleQueue$enqueueInit$1$1$1(initFlight, null));
            }
            CompletableDeferred<Unit> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            InitFlight initFlight2 = new InitFlight(this.tail, completableDeferredCompletableDeferred$default, CompletableDeferredKt.CompletableDeferred$default(null, 1, null), null, 8, null);
            this.tail = completableDeferredCompletableDeferred$default;
            this.joinableInit = initFlight2;
            return new Invocation<>(new ConnectionLifecycleQueue$enqueueInit$1$2(initFlight2, this, operation, onCommitted, onFailed, null));
        }
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [T, kotlinx.coroutines.CompletableDeferred<kotlin.Unit>] */
    public final Invocation<Boolean> enqueueEnd(Throwable pendingInitError, Function1<? super Continuation<? super Boolean>, ? extends Object> operation) {
        Intrinsics.checkNotNullParameter(pendingInitError, "pendingInitError");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CompletableDeferred<Unit> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        synchronized (this.lock) {
            InitFlight initFlight = this.joinableInit;
            if (initFlight != null) {
                initFlight.setInvalidation(pendingInitError);
                initFlight.getResult().completeExceptionally(pendingInitError);
            }
            this.joinableInit = null;
            objectRef.element = this.tail;
            this.tail = completableDeferredCompletableDeferred$default;
            Unit unit = Unit.INSTANCE;
        }
        return new Invocation<>(new AnonymousClass2(objectRef, operation, completableDeferredCompletableDeferred$default, null));
    }

    /* JADX INFO: renamed from: com.margelo.nitro.iap.ConnectionLifecycleQueue$enqueueEnd$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionLifecycleQueue.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.margelo.nitro.iap.ConnectionLifecycleQueue$enqueueEnd$2", f = "ConnectionLifecycleQueue.kt", i = {}, l = {106, 107}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ CompletableDeferred<Unit> $completion;
        final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $operation;
        final /* synthetic */ Ref.ObjectRef<CompletableDeferred<Unit>> $predecessor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Ref.ObjectRef<CompletableDeferred<Unit>> objectRef, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, CompletableDeferred<Unit> completableDeferred, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$predecessor = objectRef;
            this.$operation = function1;
            this.$completion = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$predecessor, this.$operation, this.$completion, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.$predecessor.element.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    this.$completion.complete(Unit.INSTANCE);
                    return Boxing.boxBoolean(zBooleanValue);
                }
                Function1<Continuation<? super Boolean>, Object> function1 = this.$operation;
                this.label = 2;
                obj = function1.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                this.$completion.complete(Unit.INSTANCE);
                return Boxing.boxBoolean(zBooleanValue2);
            } catch (Throwable th) {
                this.$completion.complete(Unit.INSTANCE);
                throw th;
            }
        }
    }
}
