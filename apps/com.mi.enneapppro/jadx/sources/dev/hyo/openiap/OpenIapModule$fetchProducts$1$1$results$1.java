package dev.hyo.openiap;

import com.android.billingclient.api.BillingClient;
import dev.hyo.openiap.helpers.HelpersKt;
import dev.hyo.openiap.helpers.ProductQueryResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/helpers/ProductQueryResult;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$fetchProducts$1$1$results$1", f = "OpenIapModule.kt", i = {}, l = {910}, m = "invokeSuspend", n = {}, s = {})
final class OpenIapModule$fetchProducts$1$1$results$1 extends SuspendLambda implements Function1<Continuation<? super ProductQueryResult>, Object> {
    final /* synthetic */ BillingClient $client;
    final /* synthetic */ ProductRequest $params;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$fetchProducts$1$1$results$1(BillingClient billingClient, OpenIapModule openIapModule, ProductRequest productRequest, Continuation<? super OpenIapModule$fetchProducts$1$1$results$1> continuation) {
        super(1, continuation);
        this.$client = billingClient;
        this.this$0 = openIapModule;
        this.$params = productRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new OpenIapModule$fetchProducts$1$1$results$1(this.$client, this.this$0, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ProductQueryResult> continuation) {
        return ((OpenIapModule$fetchProducts$1$1$results$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws OpenIapError.NotPrepared {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = HelpersKt.queryProductDetailsWithStatus(this.$client, this.this$0.productManager, this.this$0.activeOperations, this.$params.getSkus(), BillingClient.ProductType.INAPP, this);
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
