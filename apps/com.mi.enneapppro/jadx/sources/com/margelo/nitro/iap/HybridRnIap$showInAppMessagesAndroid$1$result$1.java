package com.margelo.nitro.iap;

import android.app.Activity;
import dev.hyo.openiap.InAppMessageParamsAndroid;
import dev.hyo.openiap.InAppMessageResultAndroid;
import dev.hyo.openiap.store.OpenIapStore;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HybridRnIap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/InAppMessageResultAndroid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.margelo.nitro.iap.HybridRnIap$showInAppMessagesAndroid$1$result$1", f = "HybridRnIap.kt", i = {}, l = {2056}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class HybridRnIap$showInAppMessagesAndroid$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InAppMessageResultAndroid>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ InAppMessageCategoryAndroid[] $categories;
    final /* synthetic */ NitroInAppMessageParamsAndroid $messageParams;
    int label;
    final /* synthetic */ HybridRnIap this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HybridRnIap$showInAppMessagesAndroid$1$result$1(HybridRnIap hybridRnIap, Activity activity, NitroInAppMessageParamsAndroid nitroInAppMessageParamsAndroid, InAppMessageCategoryAndroid[] inAppMessageCategoryAndroidArr, Continuation<? super HybridRnIap$showInAppMessagesAndroid$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = hybridRnIap;
        this.$activity = activity;
        this.$messageParams = nitroInAppMessageParamsAndroid;
        this.$categories = inAppMessageCategoryAndroidArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HybridRnIap$showInAppMessagesAndroid$1$result$1(this.this$0, this.$activity, this.$messageParams, this.$categories, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InAppMessageResultAndroid> continuation) {
        return ((HybridRnIap$showInAppMessagesAndroid$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OpenIapStore openIapStore = this.this$0.getOpenIapStore();
            Activity activity = this.$activity;
            InAppMessageParamsAndroid inAppMessageParamsAndroid = null;
            ArrayList arrayList = null;
            if (this.$messageParams != null) {
                InAppMessageCategoryAndroid[] inAppMessageCategoryAndroidArr = this.$categories;
                HybridRnIap hybridRnIap = this.this$0;
                if (inAppMessageCategoryAndroidArr != null) {
                    ArrayList arrayList2 = new ArrayList(inAppMessageCategoryAndroidArr.length);
                    for (InAppMessageCategoryAndroid inAppMessageCategoryAndroid : inAppMessageCategoryAndroidArr) {
                        arrayList2.add(hybridRnIap.mapInAppMessageCategory(inAppMessageCategoryAndroid));
                    }
                    arrayList = arrayList2;
                }
                inAppMessageParamsAndroid = new InAppMessageParamsAndroid(arrayList);
            }
            this.label = 1;
            obj = openIapStore.showInAppMessages(activity, inAppMessageParamsAndroid, this);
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
