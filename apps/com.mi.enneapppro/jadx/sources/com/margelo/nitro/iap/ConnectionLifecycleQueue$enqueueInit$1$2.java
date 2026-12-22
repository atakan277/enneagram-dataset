package com.margelo.nitro.iap;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ConnectionLifecycleQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.margelo.nitro.iap.ConnectionLifecycleQueue$enqueueInit$1$2", f = "ConnectionLifecycleQueue.kt", i = {}, l = {50, 53, 83}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ConnectionLifecycleQueue$enqueueInit$1$2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ ConnectionLifecycleQueue.InitFlight $flight;
    final /* synthetic */ Function1<Boolean, Unit> $onCommitted;
    final /* synthetic */ Function1<Throwable, Unit> $onFailed;
    final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $operation;
    int label;
    final /* synthetic */ ConnectionLifecycleQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ConnectionLifecycleQueue$enqueueInit$1$2(ConnectionLifecycleQueue.InitFlight initFlight, ConnectionLifecycleQueue connectionLifecycleQueue, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function1<? super Boolean, Unit> function2, Function1<? super Throwable, Unit> function3, Continuation<? super ConnectionLifecycleQueue$enqueueInit$1$2> continuation) {
        super(1, continuation);
        this.$flight = initFlight;
        this.this$0 = connectionLifecycleQueue;
        this.$operation = function1;
        this.$onCommitted = function2;
        this.$onFailed = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ConnectionLifecycleQueue$enqueueInit$1$2(this.$flight, this.this$0, this.$operation, this.$onCommitted, this.$onFailed, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((ConnectionLifecycleQueue$enqueueInit$1$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #9 {, blocks: (B:29:0x006b, B:31:0x0072), top: B:124:0x006b, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089 A[Catch: all -> 0x0027, TryCatch #5 {all -> 0x0027, blocks: (B:10:0x001f, B:27:0x005a, B:28:0x006a, B:34:0x0086, B:36:0x0089, B:37:0x0091, B:42:0x00a4, B:43:0x00a5, B:45:0x00a7, B:46:0x00a8, B:59:0x00d0, B:60:0x00d1, B:11:0x0023, B:19:0x003f, B:20:0x0047, B:22:0x004c, B:24:0x004f, B:61:0x00d2, B:63:0x00d4, B:64:0x00d5, B:16:0x002d, B:21:0x0048, B:38:0x0092, B:40:0x0098, B:41:0x00a3, B:29:0x006b, B:31:0x0072), top: B:118:0x000a, inners: #1, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0098 A[Catch: all -> 0x00a6, TryCatch #4 {, blocks: (B:38:0x0092, B:40:0x0098, B:41:0x00a3), top: B:116:0x0092, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4 A[Catch: all -> 0x0027, DONT_GENERATE, TRY_ENTER, TryCatch #5 {all -> 0x0027, blocks: (B:10:0x001f, B:27:0x005a, B:28:0x006a, B:34:0x0086, B:36:0x0089, B:37:0x0091, B:42:0x00a4, B:43:0x00a5, B:45:0x00a7, B:46:0x00a8, B:59:0x00d0, B:60:0x00d1, B:11:0x0023, B:19:0x003f, B:20:0x0047, B:22:0x004c, B:24:0x004f, B:61:0x00d2, B:63:0x00d4, B:64:0x00d5, B:16:0x002d, B:21:0x0048, B:38:0x0092, B:40:0x0098, B:41:0x00a3, B:29:0x006b, B:31:0x0072), top: B:118:0x000a, inners: #1, #4, #9 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ba A[Catch: all -> 0x00cc, TryCatch #8 {, blocks: (B:49:0x00b4, B:51:0x00ba, B:52:0x00bd), top: B:122:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0130 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Throwable invalidation;
        boolean zBooleanValue;
        Object obj3;
        ConnectionLifecycleQueue.InitFlight initFlight;
        Function1<Boolean, Unit> function1;
        ConnectionLifecycleQueue connectionLifecycleQueue;
        ConnectionLifecycleQueue.InitFlight initFlight2;
        Object obj4;
        ConnectionLifecycleQueue.InitFlight initFlight3;
        Throwable invalidation2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    obj3 = this.this$0.lock;
                    initFlight = this.$flight;
                    function1 = this.$onCommitted;
                    synchronized (obj3) {
                        if (initFlight.getInvalidation() == null) {
                            function1.invoke(Boxing.boxBoolean(zBooleanValue));
                            initFlight.getResult().complete(Boxing.boxBoolean(zBooleanValue));
                        } else {
                            z = false;
                        }
                    }
                    if (!z) {
                        obj4 = this.this$0.lock;
                        initFlight3 = this.$flight;
                        synchronized (obj4) {
                            invalidation2 = initFlight3.getInvalidation();
                            if (invalidation2 == null) {
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                        }
                        throw invalidation2;
                    }
                    obj2 = this.this$0.lock;
                    connectionLifecycleQueue = this.this$0;
                    initFlight2 = this.$flight;
                    synchronized (obj2) {
                        if (connectionLifecycleQueue.joinableInit == initFlight2) {
                            connectionLifecycleQueue.joinableInit = null;
                        }
                        Unit unit = Unit.INSTANCE;
                        this.$flight.getCompletion().complete(Unit.INSTANCE);
                        this.label = 3;
                        obj = this.$flight.getResult().await(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$flight.getPredecessor().await(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            Object obj5 = this.this$0.lock;
            ConnectionLifecycleQueue.InitFlight initFlight4 = this.$flight;
            synchronized (obj5) {
                invalidation = initFlight4.getInvalidation();
            }
            if (invalidation != null) {
                throw invalidation;
            }
            Function1<Continuation<? super Boolean>, Object> function2 = this.$operation;
            this.label = 2;
            obj = function2.invoke(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            obj3 = this.this$0.lock;
            initFlight = this.$flight;
            function1 = this.$onCommitted;
            synchronized (obj3) {
                if (initFlight.getInvalidation() == null) {
                    function1.invoke(Boxing.boxBoolean(zBooleanValue));
                    initFlight.getResult().complete(Boxing.boxBoolean(zBooleanValue));
                } else {
                    z = false;
                }
                if (!z) {
                    obj4 = this.this$0.lock;
                    initFlight3 = this.$flight;
                    synchronized (obj4) {
                        invalidation2 = initFlight3.getInvalidation();
                        if (invalidation2 == null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        throw invalidation2;
                    }
                }
                obj2 = this.this$0.lock;
                connectionLifecycleQueue = this.this$0;
                initFlight2 = this.$flight;
                synchronized (obj2) {
                    if (connectionLifecycleQueue.joinableInit == initFlight2) {
                        connectionLifecycleQueue.joinableInit = null;
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
                this.$flight.getCompletion().complete(Unit.INSTANCE);
                this.label = 3;
                obj = this.$flight.getResult().await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return obj;
            }
        } catch (Throwable th) {
            th = th;
            try {
                Object obj6 = this.this$0.lock;
                ConnectionLifecycleQueue.InitFlight initFlight5 = this.$flight;
                synchronized (obj6) {
                    Throwable invalidation3 = initFlight5.getInvalidation();
                    if (invalidation3 != null) {
                        th = invalidation3;
                    }
                    Function1<Throwable, Unit> function3 = this.$onFailed;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        function3.invoke(th);
                        Result.m4249constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4249constructorimpl(ResultKt.createFailure(th2));
                    }
                    this.$flight.getResult().completeExceptionally(th);
                    obj2 = this.this$0.lock;
                    ConnectionLifecycleQueue connectionLifecycleQueue2 = this.this$0;
                    ConnectionLifecycleQueue.InitFlight initFlight6 = this.$flight;
                    synchronized (obj2) {
                        if (connectionLifecycleQueue2.joinableInit == initFlight6) {
                            connectionLifecycleQueue2.joinableInit = null;
                        }
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
            } catch (Throwable th3) {
                Object obj7 = this.this$0.lock;
                ConnectionLifecycleQueue connectionLifecycleQueue3 = this.this$0;
                ConnectionLifecycleQueue.InitFlight initFlight7 = this.$flight;
                synchronized (obj7) {
                    if (connectionLifecycleQueue3.joinableInit == initFlight7) {
                        connectionLifecycleQueue3.joinableInit = null;
                    }
                    Unit unit4 = Unit.INSTANCE;
                    this.$flight.getCompletion().complete(Unit.INSTANCE);
                    throw th3;
                }
            }
        }
    }
}
