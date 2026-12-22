package dev.hyo.openiap;

import dev.hyo.openiap.helpers.CommonHelpersKt;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/Purchase;", "it", "Ldev/hyo/openiap/PurchaseUpdatedListenerOptions;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$purchaseUpdated$1", f = "OpenIapModule.kt", i = {}, l = {2339}, m = "invokeSuspend", n = {}, s = {})
final class OpenIapModule$purchaseUpdated$1 extends SuspendLambda implements Function2<PurchaseUpdatedListenerOptions, Continuation<? super Purchase>, Object> {
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$purchaseUpdated$1(OpenIapModule openIapModule, Continuation<? super OpenIapModule$purchaseUpdated$1> continuation) {
        super(2, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenIapModule$purchaseUpdated$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PurchaseUpdatedListenerOptions purchaseUpdatedListenerOptions, Continuation<? super Purchase> continuation) {
        return ((OpenIapModule$purchaseUpdated$1) create(purchaseUpdatedListenerOptions, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$purchaseUpdated$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<OpenIapPurchaseUpdateListener, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, OpenIapModule.class, "addPurchaseUpdateListener", "addPurchaseUpdateListener(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener) {
            invoke2(openIapPurchaseUpdateListener);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(OpenIapPurchaseUpdateListener p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((OpenIapModule) this.receiver).addPurchaseUpdateListener(p0);
        }
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$purchaseUpdated$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<OpenIapPurchaseUpdateListener, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, OpenIapModule.class, "removePurchaseUpdateListener", "removePurchaseUpdateListener(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener) {
            invoke2(openIapPurchaseUpdateListener);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(OpenIapPurchaseUpdateListener p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((OpenIapModule) this.receiver).removePurchaseUpdateListener(p0);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = CommonHelpersKt.onPurchaseUpdated(new AnonymousClass1(this.this$0), new AnonymousClass2(this.this$0), this);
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
