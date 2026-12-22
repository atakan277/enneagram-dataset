package dev.hyo.openiap.store;

import dev.hyo.openiap.OpenIapError;
import dev.hyo.openiap.RequestPurchaseProps;
import dev.hyo.openiap.RequestPurchaseResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: OpenIapStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/RequestPurchaseResult;", "props", "Ldev/hyo/openiap/RequestPurchaseProps;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.store.OpenIapStore$requestPurchase$1", f = "OpenIapStore.kt", i = {0, 0}, l = {510}, m = "invokeSuspend", n = {"props", "skuForStatus"}, s = {"L$0", "L$1"})
final class OpenIapStore$requestPurchase$1 extends SuspendLambda implements Function2<RequestPurchaseProps, Continuation<? super RequestPurchaseResult>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OpenIapStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapStore$requestPurchase$1(OpenIapStore openIapStore, Continuation<? super OpenIapStore$requestPurchase$1> continuation) {
        super(2, continuation);
        this.this$0 = openIapStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenIapStore$requestPurchase$1 openIapStore$requestPurchase$1 = new OpenIapStore$requestPurchase$1(this.this$0, continuation);
        openIapStore$requestPurchase$1.L$0 = obj;
        return openIapStore$requestPurchase$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RequestPurchaseProps requestPurchaseProps, Continuation<? super RequestPurchaseResult> continuation) {
        return ((OpenIapStore$requestPurchase$1) create(requestPurchaseProps, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Throwable th;
        RequestPurchaseProps requestPurchaseProps = (RequestPurchaseProps) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strSku$default = OpenIapStorePurchaseRequestResolver.sku$default(OpenIapStorePurchaseRequestResolver.INSTANCE, requestPurchaseProps, null, null, 6, null);
            if (strSku$default != null) {
                this.this$0.addPurchasing(strSku$default);
                this.this$0.pendingRequestProductId = strSku$default;
            }
            try {
                Function2<RequestPurchaseProps, Continuation<? super RequestPurchaseResult>, Object> requestPurchase = this.this$0.module.getMutationHandlers().getRequestPurchase();
                if (requestPurchase != null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(requestPurchaseProps);
                    this.L$1 = strSku$default;
                    this.label = 1;
                    Object objInvoke = requestPurchase.invoke(requestPurchaseProps, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strSku$default;
                    obj = objInvoke;
                } else {
                    str = strSku$default;
                }
                throw new OpenIapError.FeatureNotSupported(null, 1, null);
            } catch (Throwable th2) {
                str = strSku$default;
                th = th2;
                if (str != null) {
                    this.this$0.removePurchasing(str);
                }
                throw th;
            }
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = (String) this.L$1;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Throwable th3) {
            th = th3;
            if (str != null) {
                this.this$0.removePurchasing(str);
            }
            throw th;
        }
        RequestPurchaseResult requestPurchaseResult = (RequestPurchaseResult) obj;
        if (requestPurchaseResult != null) {
            if (str != null) {
                this.this$0.removePurchasing(str);
            }
            return requestPurchaseResult;
        }
        throw new OpenIapError.FeatureNotSupported(null, 1, null);
    }
}
