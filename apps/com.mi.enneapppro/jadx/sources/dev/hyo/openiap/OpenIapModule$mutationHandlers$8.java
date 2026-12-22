package dev.hyo.openiap;

import android.app.Activity;
import java.lang.ref.WeakReference;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/BillingResultAndroid;", "params", "Ldev/hyo/openiap/BillingProgramInformationDialogParamsAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$mutationHandlers$8", f = "OpenIapModule.kt", i = {0, 0}, l = {2408}, m = "invokeSuspend", n = {"params", "activity"}, s = {"L$0", "L$1"})
final class OpenIapModule$mutationHandlers$8 extends SuspendLambda implements Function2<BillingProgramInformationDialogParamsAndroid, Continuation<? super BillingResultAndroid>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$mutationHandlers$8(OpenIapModule openIapModule, Continuation<? super OpenIapModule$mutationHandlers$8> continuation) {
        super(2, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenIapModule$mutationHandlers$8 openIapModule$mutationHandlers$8 = new OpenIapModule$mutationHandlers$8(this.this$0, continuation);
        openIapModule$mutationHandlers$8.L$0 = obj;
        return openIapModule$mutationHandlers$8;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid, Continuation<? super BillingResultAndroid> continuation) {
        return ((OpenIapModule$mutationHandlers$8) create(billingProgramInformationDialogParamsAndroid, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws OpenIapError.MissingCurrentActivity {
        Activity activity;
        BillingProgramInformationDialogParamsAndroid billingProgramInformationDialogParamsAndroid = (BillingProgramInformationDialogParamsAndroid) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WeakReference weakReference = this.this$0.currentActivityRef;
            if ((weakReference == null || (activity = (Activity) weakReference.get()) == null) && (activity = this.this$0.fallbackActivity) == null) {
                throw OpenIapError.MissingCurrentActivity.INSTANCE;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(billingProgramInformationDialogParamsAndroid);
            this.L$1 = SpillingKt.nullOutSpilledVariable(activity);
            this.label = 1;
            obj = this.this$0.showBillingProgramInformationDialog(activity, billingProgramInformationDialogParamsAndroid, this);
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
