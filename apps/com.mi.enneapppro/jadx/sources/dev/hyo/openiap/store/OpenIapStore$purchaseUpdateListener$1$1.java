package dev.hyo.openiap.store;

import dev.hyo.openiap.OpenIapLog;
import dev.hyo.openiap.Purchase;
import dev.hyo.openiap.PurchaseOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OpenIapStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.store.OpenIapStore$purchaseUpdateListener$1$1", f = "OpenIapStore.kt", i = {}, l = {185, 196}, m = "invokeSuspend", n = {}, s = {})
final class OpenIapStore$purchaseUpdateListener$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OpenIapStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapStore$purchaseUpdateListener$1$1(OpenIapStore openIapStore, Continuation<? super OpenIapStore$purchaseUpdateListener$1$1> continuation) {
        super(2, continuation);
        this.this$0 = openIapStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenIapStore$purchaseUpdateListener$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OpenIapStore$purchaseUpdateListener$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:6:0x0014, B:25:0x0076, B:26:0x009a, B:28:0x00a0, B:30:0x00a8, B:31:0x00ab, B:32:0x00d5, B:10:0x0020, B:18:0x003f, B:20:0x0051, B:22:0x005b, B:15:0x002a), top: B:37:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a8 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:6:0x0014, B:25:0x0076, B:26:0x009a, B:28:0x00a0, B:30:0x00a8, B:31:0x00ab, B:32:0x00d5, B:10:0x0020, B:18:0x003f, B:20:0x0051, B:22:0x005b, B:15:0x002a), top: B:37:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                OpenIapLog.INSTANCE.info("module.getAvailablePurchases returned: " + list.size() + " purchases", "OpenIapStore");
                i = 0;
                for (Object obj2 : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    OpenIapLog.INSTANCE.info("  Purchase[" + i + "]: " + ((Purchase) obj2).getProductId(), "OpenIapStore");
                    i = i3;
                }
                this.this$0._availablePurchases.setValue(list);
                OpenIapLog.INSTANCE.info("Available purchases updated: " + list.size() + " purchases", "OpenIapStore");
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            OpenIapLog.INSTANCE.info("Purchase update received, refreshing available purchases", "OpenIapStore");
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (!this.this$0.isConnected().getValue().booleanValue()) {
                OpenIapLog.INSTANCE.warn("Not connected, skipping purchase refresh (connection will be restored on next app start)", "OpenIapStore");
                return Unit.INSTANCE;
            }
            OpenIapLog.INSTANCE.info("About to call module.getAvailablePurchases(null)", "OpenIapStore");
            Function2<PurchaseOptions, Continuation<? super List<? extends Purchase>>, Object> getAvailablePurchases = this.this$0.module.getGetAvailablePurchases();
            this.label = 2;
            obj = getAvailablePurchases.invoke(null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            List list2 = (List) obj;
            OpenIapLog.INSTANCE.info("module.getAvailablePurchases returned: " + list2.size() + " purchases", "OpenIapStore");
            i = 0;
            while (r1.hasNext()) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OpenIapLog.INSTANCE.info("  Purchase[" + i + "]: " + ((Purchase) obj2).getProductId(), "OpenIapStore");
                i = i4;
            }
            this.this$0._availablePurchases.setValue(list2);
            OpenIapLog.INSTANCE.info("Available purchases updated: " + list2.size() + " purchases", "OpenIapStore");
            return Unit.INSTANCE;
        } catch (Exception e) {
            OpenIapLog.INSTANCE.error("Failed to refresh purchases after update", e, "OpenIapStore");
        }
    }
}
