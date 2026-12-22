package dev.hyo.openiap;

import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import dev.hyo.openiap.helpers.ActiveStoreOperationCompletion;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "purchaseToken", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$acknowledgePurchaseAndroid$1", f = "OpenIapModule.kt", i = {0}, l = {2260}, m = "invokeSuspend", n = {"purchaseToken"}, s = {"L$0"})
final class OpenIapModule$acknowledgePurchaseAndroid$1 extends SuspendLambda implements Function2<String, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$acknowledgePurchaseAndroid$1(OpenIapModule openIapModule, Continuation<? super OpenIapModule$acknowledgePurchaseAndroid$1> continuation) {
        super(2, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenIapModule$acknowledgePurchaseAndroid$1 openIapModule$acknowledgePurchaseAndroid$1 = new OpenIapModule$acknowledgePurchaseAndroid$1(this.this$0, continuation);
        openIapModule$acknowledgePurchaseAndroid$1.L$0 = obj;
        return openIapModule$acknowledgePurchaseAndroid$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Boolean> continuation) {
        return ((OpenIapModule$acknowledgePurchaseAndroid$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$acknowledgePurchaseAndroid$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$acknowledgePurchaseAndroid$1$1", f = "OpenIapModule.kt", i = {0, 0}, l = {2263}, m = "invokeSuspend", n = {"client", "params"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $purchaseToken;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ OpenIapModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OpenIapModule openIapModule, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = openIapModule;
            this.$purchaseToken = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$purchaseToken, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = this.this$0.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                final AcknowledgePurchaseParams acknowledgePurchaseParamsBuild = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(this.$purchaseToken).build();
                Intrinsics.checkNotNullExpressionValue(acknowledgePurchaseParamsBuild, "build(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                this.L$1 = SpillingKt.nullOutSpilledVariable(acknowledgePurchaseParamsBuild);
                this.label = 1;
                obj = this.this$0.activeOperations.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$acknowledgePurchaseAndroid$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OpenIapModule$acknowledgePurchaseAndroid$1.AnonymousClass1.invokeSuspend$lambda$1(billingClient, acknowledgePurchaseParamsBuild, (ActiveStoreOperationCompletion) obj2);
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
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(BillingClient billingClient, AcknowledgePurchaseParams acknowledgePurchaseParams, final ActiveStoreOperationCompletion activeStoreOperationCompletion) {
            billingClient.acknowledgePurchase(acknowledgePurchaseParams, new AcknowledgePurchaseResponseListener() { // from class: dev.hyo.openiap.OpenIapModule$acknowledgePurchaseAndroid$1$1$$ExternalSyntheticLambda0
                @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
                public final void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                    OpenIapModule$acknowledgePurchaseAndroid$1.AnonymousClass1.invokeSuspend$lambda$1$lambda$0(activeStoreOperationCompletion, billingResult);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(ActiveStoreOperationCompletion activeStoreOperationCompletion, BillingResult billingResult) {
            if (billingResult.getResponseCode() != 0) {
                OpenIapLog.INSTANCE.warn("Failed to acknowledge purchase: " + billingResult.getDebugMessage(), "OpenIapModule");
                ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, false, null, 2, null);
                return;
            }
            ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, true, null, 2, null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, str, null), this);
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
