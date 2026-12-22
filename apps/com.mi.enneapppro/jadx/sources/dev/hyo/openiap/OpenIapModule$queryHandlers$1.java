package dev.hyo.openiap;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/BillingChoiceInfoAndroid;", "params", "Ldev/hyo/openiap/GetBillingChoiceInfoParamsAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$queryHandlers$1", f = "OpenIapModule.kt", i = {0}, l = {2362}, m = "invokeSuspend", n = {"params"}, s = {"L$0"})
final class OpenIapModule$queryHandlers$1 extends SuspendLambda implements Function2<GetBillingChoiceInfoParamsAndroid, Continuation<? super BillingChoiceInfoAndroid>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$queryHandlers$1(OpenIapModule openIapModule, Continuation<? super OpenIapModule$queryHandlers$1> continuation) {
        super(2, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenIapModule$queryHandlers$1 openIapModule$queryHandlers$1 = new OpenIapModule$queryHandlers$1(this.this$0, continuation);
        openIapModule$queryHandlers$1.L$0 = obj;
        return openIapModule$queryHandlers$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(GetBillingChoiceInfoParamsAndroid getBillingChoiceInfoParamsAndroid, Continuation<? super BillingChoiceInfoAndroid> continuation) {
        return ((OpenIapModule$queryHandlers$1) create(getBillingChoiceInfoParamsAndroid, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GetBillingChoiceInfoParamsAndroid getBillingChoiceInfoParamsAndroid = (GetBillingChoiceInfoParamsAndroid) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(getBillingChoiceInfoParamsAndroid);
            this.label = 1;
            obj = this.this$0.getBillingChoiceInfo(getBillingChoiceInfoParamsAndroid, this);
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
