package dev.hyo.openiap;

import com.android.billingclient.api.BillingClient;
import dev.hyo.openiap.helpers.ActiveStoreOperationRegistry;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$endConnection$1", f = "OpenIapModule.kt", i = {}, l = {719}, m = "invokeSuspend", n = {}, s = {})
final class OpenIapModule$endConnection$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$endConnection$1(OpenIapModule openIapModule, Continuation<? super OpenIapModule$endConnection$1> continuation) {
        super(1, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new OpenIapModule$endConnection$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((OpenIapModule$endConnection$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$endConnection$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$endConnection$1$1", f = "OpenIapModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OpenIapModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OpenIapModule openIapModule, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = openIapModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM4249constructorimpl;
            Unit unit;
            OpenIapModule.ConnectionEnd connectionEnd;
            CompletableDeferred<Boolean> completion;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OpenIapModule openIapModule = this.this$0;
            try {
                Result.Companion companion = Result.INSTANCE;
                synchronized (openIapModule.connectionLifecycleLock) {
                    openIapModule.connectionGeneration++;
                    unit = null;
                    BillingClient billingClientReplaceBillingClientLocked = openIapModule.replaceBillingClientLocked(null);
                    OpenIapModule.ConnectionAttempt connectionAttempt = openIapModule.connectionAttempt;
                    openIapModule.connectionAttempt = null;
                    openIapModule.pendingBillingPrograms.clear();
                    OpenIapModule.PendingPurchaseSnapshot pendingPurchaseSnapshot = openIapModule.pendingPurchase;
                    openIapModule.clearPurchaseStateLocked();
                    connectionEnd = new OpenIapModule.ConnectionEnd(billingClientReplaceBillingClientLocked, connectionAttempt, pendingPurchaseSnapshot, ActiveStoreOperationRegistry.invalidate$default(openIapModule.activeOperations, null, new Function0() { // from class: dev.hyo.openiap.OpenIapModule$endConnection$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OpenIapModule$endConnection$1.AnonymousClass1.invokeSuspend$lambda$3$lambda$1$lambda$0();
                        }
                    }, 1, null));
                }
                Iterator<T> it = connectionEnd.getOperationFailures().iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                OpenIapModule.ConnectionAttempt initAttempt = connectionEnd.getInitAttempt();
                if (initAttempt != null && (completion = initAttempt.getCompletion()) != null) {
                    Boxing.boxBoolean(completion.complete(Boxing.boxBoolean(false)));
                }
                OpenIapError.ServiceDisconnected serviceDisconnected = new OpenIapError.ServiceDisconnected("Billing connection ended while a purchase request was in progress");
                if (connectionEnd.getPendingPurchase() != null) {
                    serviceDisconnected.withProductId$openiap_playRelease((String) CollectionsKt.singleOrNull(connectionEnd.getPendingPurchase().getRequestedSkus()));
                    openIapModule.emitPurchaseError(serviceDisconnected);
                    Function1<Result<? extends List<? extends Purchase>>, Unit> callback = connectionEnd.getPendingPurchase().getCallback();
                    Result.Companion companion2 = Result.INSTANCE;
                    callback.invoke(Result.m4248boximpl(Result.m4249constructorimpl(ResultKt.createFailure(serviceDisconnected))));
                }
                BillingClient client = connectionEnd.getClient();
                if (client != null) {
                    client.endConnection();
                    unit = Unit.INSTANCE;
                }
                objM4249constructorimpl = Result.m4249constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4252exceptionOrNullimpl(objM4249constructorimpl) != null) {
                return Boxing.boxBoolean(false);
            }
            return Boxing.boxBoolean(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final OpenIapError invokeSuspend$lambda$3$lambda$1$lambda$0() {
            return new OpenIapError.ServiceDisconnected("Billing connection ended");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, null), this);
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
