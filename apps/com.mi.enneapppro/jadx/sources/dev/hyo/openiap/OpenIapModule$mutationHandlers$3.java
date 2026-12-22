package dev.hyo.openiap;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/BillingProgramReportingDetailsAndroid;", "program", "Ldev/hyo/openiap/BillingProgramAndroid;", "developerBillingType", "Ldev/hyo/openiap/DeveloperBillingTypeAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$mutationHandlers$3", f = "OpenIapModule.kt", i = {0, 0}, l = {2379}, m = "invokeSuspend", n = {"program", "developerBillingType"}, s = {"L$0", "L$1"})
final class OpenIapModule$mutationHandlers$3 extends SuspendLambda implements Function3<BillingProgramAndroid, DeveloperBillingTypeAndroid, Continuation<? super BillingProgramReportingDetailsAndroid>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$mutationHandlers$3(OpenIapModule openIapModule, Continuation<? super OpenIapModule$mutationHandlers$3> continuation) {
        super(3, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(BillingProgramAndroid billingProgramAndroid, DeveloperBillingTypeAndroid developerBillingTypeAndroid, Continuation<? super BillingProgramReportingDetailsAndroid> continuation) {
        OpenIapModule$mutationHandlers$3 openIapModule$mutationHandlers$3 = new OpenIapModule$mutationHandlers$3(this.this$0, continuation);
        openIapModule$mutationHandlers$3.L$0 = billingProgramAndroid;
        openIapModule$mutationHandlers$3.L$1 = developerBillingTypeAndroid;
        return openIapModule$mutationHandlers$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BillingProgramAndroid billingProgramAndroid = (BillingProgramAndroid) this.L$0;
        DeveloperBillingTypeAndroid developerBillingTypeAndroid = (DeveloperBillingTypeAndroid) this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(billingProgramAndroid);
            this.L$1 = SpillingKt.nullOutSpilledVariable(developerBillingTypeAndroid);
            this.label = 1;
            obj = this.this$0.createBillingProgramReportingDetails(billingProgramAndroid, developerBillingTypeAndroid, this);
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
