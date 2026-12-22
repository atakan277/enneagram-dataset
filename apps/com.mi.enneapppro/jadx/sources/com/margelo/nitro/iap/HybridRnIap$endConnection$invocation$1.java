package com.margelo.nitro.iap;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: HybridRnIap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$endConnection$invocation$1", f = "HybridRnIap.kt", i = {}, l = {399}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class HybridRnIap$endConnection$invocation$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ HybridRnIap this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HybridRnIap$endConnection$invocation$1(HybridRnIap hybridRnIap, Continuation<? super HybridRnIap$endConnection$invocation$1> continuation) {
        super(1, continuation);
        this.this$0 = hybridRnIap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HybridRnIap$endConnection$invocation$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((HybridRnIap$endConnection$invocation$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RnIapLog.INSTANCE.payload("endConnection", null);
            HybridRnIap$endConnection$invocation$1$result$1 hybridRnIap$endConnection$invocation$1$result$1 = new HybridRnIap$endConnection$invocation$1$result$1(this.this$0, null);
            final HybridRnIap hybridRnIap = this.this$0;
            this.label = 1;
            obj = HybridRnIapKt.endRnConnectionWithCleanup(hybridRnIap$endConnection$invocation$1$result$1, new Function0() { // from class: com.margelo.nitro.iap.HybridRnIap$endConnection$invocation$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HybridRnIap$endConnection$invocation$1.invokeSuspend$lambda$0(hybridRnIap);
                }
            }, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        RnIapLog.INSTANCE.result("endConnection", Boxing.boxBoolean(zBooleanValue));
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(HybridRnIap hybridRnIap) {
        hybridRnIap.productTypeBySku.clear();
        hybridRnIap.isInitialized = false;
        synchronized (hybridRnIap.purchaseUpdatedListeners) {
            hybridRnIap.purchaseUpdatedListeners.clear();
            hybridRnIap.nextPurchaseUpdatedListenerToken = 1.0d;
            hybridRnIap.pendingPurchaseUpdates.clear();
            Unit unit = Unit.INSTANCE;
        }
        synchronized (hybridRnIap.purchaseErrorListeners) {
            hybridRnIap.purchaseErrorListeners.clear();
            hybridRnIap.pendingPurchaseErrors.clear();
            Unit unit2 = Unit.INSTANCE;
        }
        hybridRnIap.promotedProductListenersIOS.clear();
        synchronized (hybridRnIap.userChoiceBillingListenersAndroid) {
            hybridRnIap.userChoiceBillingListenersAndroid.clear();
            Unit unit3 = Unit.INSTANCE;
        }
        synchronized (hybridRnIap.developerProvidedBillingListenersAndroid) {
            hybridRnIap.developerProvidedBillingListenersAndroid.clear();
            Unit unit4 = Unit.INSTANCE;
        }
        hybridRnIap.clearSubscriptionBillingIssueListeners();
        return Unit.INSTANCE;
    }
}
