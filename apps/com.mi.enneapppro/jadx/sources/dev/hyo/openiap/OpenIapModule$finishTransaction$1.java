package dev.hyo.openiap;

import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import dev.hyo.openiap.helpers.ActiveStoreOperationCompletion;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\n"}, d2 = {"<anonymous>", "", FirebaseAnalytics.Event.PURCHASE, "Ldev/hyo/openiap/Purchase;", "Ldev/hyo/openiap/PurchaseInput;", "isConsumable", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$finishTransaction$1", f = "OpenIapModule.kt", i = {0, 0}, l = {2226}, m = "invokeSuspend", n = {FirebaseAnalytics.Event.PURCHASE, "isConsumable"}, s = {"L$0", "L$1"})
final class OpenIapModule$finishTransaction$1 extends SuspendLambda implements Function3<Purchase, Boolean, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$finishTransaction$1(OpenIapModule openIapModule, Continuation<? super OpenIapModule$finishTransaction$1> continuation) {
        super(3, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Purchase purchase, Boolean bool, Continuation<? super Unit> continuation) {
        OpenIapModule$finishTransaction$1 openIapModule$finishTransaction$1 = new OpenIapModule$finishTransaction$1(this.this$0, continuation);
        openIapModule$finishTransaction$1.L$0 = purchase;
        openIapModule$finishTransaction$1.L$1 = bool;
        return openIapModule$finishTransaction$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$finishTransaction$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$finishTransaction$1$1", f = "OpenIapModule.kt", i = {0, 0, 0, 1, 1, 1}, l = {2236, 2243}, m = "invokeSuspend", n = {"client", "token", "params", "client", "token", "params"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Boolean $isConsumable;
        final /* synthetic */ Purchase $purchase;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OpenIapModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OpenIapModule openIapModule, Purchase purchase, Boolean bool, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = openIapModule;
            this.$purchase = purchase;
            this.$isConsumable = bool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$purchase, this.$isConsumable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws OpenIapError {
            BillingResult billingResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final BillingClient billingClient = this.this$0.billingClient;
                if (billingClient == null) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                if (!billingClient.isReady()) {
                    throw OpenIapError.NotPrepared.INSTANCE;
                }
                String purchaseToken = this.$purchase.getPurchaseToken();
                if (purchaseToken == null) {
                    purchaseToken = "";
                }
                if (StringsKt.isBlank(purchaseToken)) {
                    throw new OpenIapError.PurchaseFailed("Missing purchase token on purchase");
                }
                if (Intrinsics.areEqual(this.$isConsumable, Boxing.boxBoolean(true))) {
                    final ConsumeParams consumeParamsBuild = ConsumeParams.newBuilder().setPurchaseToken(purchaseToken).build();
                    Intrinsics.checkNotNullExpressionValue(consumeParamsBuild, "build(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(purchaseToken);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(consumeParamsBuild);
                    this.label = 1;
                    obj = this.this$0.activeOperations.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$finishTransaction$1$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OpenIapModule$finishTransaction$1.AnonymousClass1.invokeSuspend$lambda$1(billingClient, consumeParamsBuild, (ActiveStoreOperationCompletion) obj2);
                        }
                    }, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    billingResult = (BillingResult) obj;
                } else {
                    final AcknowledgePurchaseParams acknowledgePurchaseParamsBuild = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchaseToken).build();
                    Intrinsics.checkNotNullExpressionValue(acknowledgePurchaseParamsBuild, "build(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(billingClient);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(purchaseToken);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(acknowledgePurchaseParamsBuild);
                    this.label = 2;
                    obj = this.this$0.activeOperations.await(billingClient, new Function1() { // from class: dev.hyo.openiap.OpenIapModule$finishTransaction$1$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OpenIapModule$finishTransaction$1.AnonymousClass1.invokeSuspend$lambda$3(billingClient, acknowledgePurchaseParamsBuild, (ActiveStoreOperationCompletion) obj2);
                        }
                    }, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    billingResult = (BillingResult) obj;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                billingResult = (BillingResult) obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                billingResult = (BillingResult) obj;
            }
            Intrinsics.checkNotNull(billingResult);
            if (billingResult.getResponseCode() != 0) {
                throw OpenIapErrorExtensionsKt.fromBillingResponseCode(OpenIapError.INSTANCE, billingResult.getResponseCode(), billingResult.getDebugMessage());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(BillingClient billingClient, ConsumeParams consumeParams, final ActiveStoreOperationCompletion activeStoreOperationCompletion) {
            billingClient.consumeAsync(consumeParams, new ConsumeResponseListener() { // from class: dev.hyo.openiap.OpenIapModule$finishTransaction$1$1$$ExternalSyntheticLambda3
                @Override // com.android.billingclient.api.ConsumeResponseListener
                public final void onConsumeResponse(BillingResult billingResult, String str) {
                    OpenIapModule$finishTransaction$1.AnonymousClass1.invokeSuspend$lambda$1$lambda$0(activeStoreOperationCompletion, billingResult, str);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(ActiveStoreOperationCompletion activeStoreOperationCompletion, BillingResult billingResult, String str) {
            Intrinsics.checkNotNull(billingResult);
            ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, billingResult, null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(BillingClient billingClient, AcknowledgePurchaseParams acknowledgePurchaseParams, final ActiveStoreOperationCompletion activeStoreOperationCompletion) {
            billingClient.acknowledgePurchase(acknowledgePurchaseParams, new AcknowledgePurchaseResponseListener() { // from class: dev.hyo.openiap.OpenIapModule$finishTransaction$1$1$$ExternalSyntheticLambda0
                @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
                public final void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                    OpenIapModule$finishTransaction$1.AnonymousClass1.invokeSuspend$lambda$3$lambda$2(activeStoreOperationCompletion, billingResult);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3$lambda$2(ActiveStoreOperationCompletion activeStoreOperationCompletion, BillingResult billingResult) {
            Intrinsics.checkNotNull(billingResult);
            ActiveStoreOperationCompletion.succeed$default(activeStoreOperationCompletion, billingResult, null, 2, null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Purchase purchase = (Purchase) this.L$0;
        Boolean bool = (Boolean) this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(purchase);
            this.L$1 = SpillingKt.nullOutSpilledVariable(bool);
            this.label = 1;
            if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, purchase, bool, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
