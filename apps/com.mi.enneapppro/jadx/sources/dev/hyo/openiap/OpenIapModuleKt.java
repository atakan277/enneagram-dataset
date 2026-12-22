package dev.hyo.openiap;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001aZ\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\b\b\u0000\u0010\u0006*\u00020\u00072\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\t2\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH\u0080@¢\u0006\u0002\u0010\f\u001aS\u0010\r\u001a\u0004\u0018\u0001H\u0006\"\b\b\u0000\u0010\u0006*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00060\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u00020\u00120\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0000¢\u0006\u0002\u0010\u0015\u001a4\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d2\u0006\u0010\u001e\u001a\u00020\u0017H\u0000¨\u0006\u001f"}, d2 = {"recordRecoverableProductQueryFailure", "", "firstError", "error", "collectAllProductQueryResults", "Ldev/hyo/openiap/AllProductQueryResults;", ExifInterface.GPS_DIRECTION_TRUE, "", "queryInApp", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "querySubscriptions", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "claimPendingPurchaseIfOwned", "lock", "current", "Lkotlin/Function0;", "owns", "", "clear", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "commitPlayConnectionConfiguration", "Ldev/hyo/openiap/AlternativeBillingMode;", "connected", "pendingPrograms", "", "Ldev/hyo/openiap/BillingProgramAndroid;", "attemptedPendingPrograms", "", "requestedMode", "openiap_playRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OpenIapModuleKt {

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModuleKt$collectAllProductQueryResults$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModuleKt", f = "OpenIapModule.kt", i = {0, 0}, l = {151}, m = "collectAllProductQueryResults", n = {"queryInApp", "querySubscriptions"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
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
            return OpenIapModuleKt.collectAllProductQueryResults(null, null, this);
        }
    }

    public static final Throwable recordRecoverableProductQueryFailure(Throwable th, Throwable error) throws Throwable {
        Intrinsics.checkNotNullParameter(error, "error");
        if ((error instanceof CancellationException) || (error instanceof Error) || (error instanceof OpenIapError.ServiceDisconnected)) {
            throw error;
        }
        return th == null ? error : th;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object collectAllProductQueryResults(Function1<? super Continuation<? super T>, ? extends Object> function1, Function1<? super Continuation<? super T>, ? extends Object> function2, Continuation<? super AllProductQueryResults<T>> continuation) throws Throwable {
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
        Object objCoroutineScope = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCoroutineScope);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(function1, function2, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(function1);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
            anonymousClass1.label = 1;
            objCoroutineScope = CoroutineScopeKt.coroutineScope(anonymousClass2, anonymousClass1);
            if (objCoroutineScope == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCoroutineScope);
        }
        List list = (List) objCoroutineScope;
        Object value = ((Result) list.get(0)).getValue();
        Object value2 = ((Result) list.get(1)).getValue();
        Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(value);
        if (thM4252exceptionOrNullimpl == null) {
            thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(value2);
        }
        if (Result.m4255isFailureimpl(value) && Result.m4255isFailureimpl(value2)) {
            if (thM4252exceptionOrNullimpl == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            throw thM4252exceptionOrNullimpl;
        }
        if (Result.m4255isFailureimpl(value)) {
            value = null;
        }
        return new AllProductQueryResults(value, Result.m4255isFailureimpl(value2) ? null : value2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object collectAllProductQueryResults$capture(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super Result<? extends T>> continuation) {
        OpenIapModuleKt$collectAllProductQueryResults$capture$1 openIapModuleKt$collectAllProductQueryResults$capture$1;
        if (continuation instanceof OpenIapModuleKt$collectAllProductQueryResults$capture$1) {
            openIapModuleKt$collectAllProductQueryResults$capture$1 = (OpenIapModuleKt$collectAllProductQueryResults$capture$1) continuation;
            if ((openIapModuleKt$collectAllProductQueryResults$capture$1.label & Integer.MIN_VALUE) != 0) {
                openIapModuleKt$collectAllProductQueryResults$capture$1.label -= Integer.MIN_VALUE;
            } else {
                openIapModuleKt$collectAllProductQueryResults$capture$1 = new OpenIapModuleKt$collectAllProductQueryResults$capture$1(continuation);
            }
        } else {
            openIapModuleKt$collectAllProductQueryResults$capture$1 = new OpenIapModuleKt$collectAllProductQueryResults$capture$1(continuation);
        }
        Object objInvoke = openIapModuleKt$collectAllProductQueryResults$capture$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = openIapModuleKt$collectAllProductQueryResults$capture$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Result.Companion companion = Result.INSTANCE;
                openIapModuleKt$collectAllProductQueryResults$capture$1.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                openIapModuleKt$collectAllProductQueryResults$capture$1.label = 1;
                objInvoke = function1.invoke(openIapModuleKt$collectAllProductQueryResults$capture$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            return Result.m4249constructorimpl(objInvoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m4249constructorimpl(ResultKt.createFailure(recordRecoverableProductQueryFailure(null, th)));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModuleKt$collectAllProductQueryResults$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Result;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModuleKt$collectAllProductQueryResults$2", f = "OpenIapModule.kt", i = {0}, l = {152}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Result<? extends T>>>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $queryInApp;
        final /* synthetic */ Function1<Continuation<? super T>, Object> $querySubscriptions;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super T>, ? extends Object> function1, Function1<? super Continuation<? super T>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$queryInApp = function1;
            this.$querySubscriptions = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$queryInApp, this.$querySubscriptions, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Result<? extends T>>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred[] deferredArr = {BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass1(this.$queryInApp, null), 3, null), BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new C00592(this.$querySubscriptions, null), 3, null)};
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                obj = AwaitKt.awaitAll(deferredArr, this);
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

        /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModuleKt$collectAllProductQueryResults$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: OpenIapModule.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "dev.hyo.openiap.OpenIapModuleKt$collectAllProductQueryResults$2$1", f = "OpenIapModule.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object> {
            final /* synthetic */ Function1<Continuation<? super T>, Object> $queryInApp;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$queryInApp = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$queryInApp, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends T>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objCollectAllProductQueryResults$capture;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objCollectAllProductQueryResults$capture = OpenIapModuleKt.collectAllProductQueryResults$capture(this.$queryInApp, this);
                    if (objCollectAllProductQueryResults$capture == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objCollectAllProductQueryResults$capture = ((Result) obj).getValue();
                }
                return Result.m4248boximpl(objCollectAllProductQueryResults$capture);
            }
        }

        /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModuleKt$collectAllProductQueryResults$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: OpenIapModule.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "dev.hyo.openiap.OpenIapModuleKt$collectAllProductQueryResults$2$2", f = "OpenIapModule.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
        static final class C00592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object> {
            final /* synthetic */ Function1<Continuation<? super T>, Object> $querySubscriptions;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00592(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super C00592> continuation) {
                super(2, continuation);
                this.$querySubscriptions = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00592(this.$querySubscriptions, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends T>> continuation) {
                return ((C00592) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objCollectAllProductQueryResults$capture;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objCollectAllProductQueryResults$capture = OpenIapModuleKt.collectAllProductQueryResults$capture(this.$querySubscriptions, this);
                    if (objCollectAllProductQueryResults$capture == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objCollectAllProductQueryResults$capture = ((Result) obj).getValue();
                }
                return Result.m4248boximpl(objCollectAllProductQueryResults$capture);
            }
        }
    }

    public static final <T> T claimPendingPurchaseIfOwned(Object lock, Function0<? extends T> current, Function1<? super T, Boolean> owns, Function0<Unit> clear) {
        T t;
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(owns, "owns");
        Intrinsics.checkNotNullParameter(clear, "clear");
        synchronized (lock) {
            T tInvoke = current.invoke();
            t = null;
            if (tInvoke != null) {
                if (!owns.invoke(tInvoke).booleanValue()) {
                    tInvoke = (T) null;
                }
                if (tInvoke != null) {
                    clear.invoke();
                    t = (T) tInvoke;
                }
            }
        }
        return t;
    }

    public static final AlternativeBillingMode commitPlayConnectionConfiguration(boolean z, Set<BillingProgramAndroid> pendingPrograms, Set<? extends BillingProgramAndroid> attemptedPendingPrograms, AlternativeBillingMode requestedMode) {
        Intrinsics.checkNotNullParameter(pendingPrograms, "pendingPrograms");
        Intrinsics.checkNotNullParameter(attemptedPendingPrograms, "attemptedPendingPrograms");
        Intrinsics.checkNotNullParameter(requestedMode, "requestedMode");
        if (!z) {
            return AlternativeBillingMode.NONE;
        }
        pendingPrograms.removeAll(attemptedPendingPrograms);
        return requestedMode;
    }
}
