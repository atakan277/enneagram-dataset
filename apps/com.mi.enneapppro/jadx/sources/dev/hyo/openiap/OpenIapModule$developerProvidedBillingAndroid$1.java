package dev.hyo.openiap;

import dev.hyo.openiap.helpers.CommonHelpersKt;
import dev.hyo.openiap.listener.OpenIapDeveloperProvidedBillingListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ldev/hyo/openiap/DeveloperProvidedBillingDetailsAndroid;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModule$developerProvidedBillingAndroid$1", f = "OpenIapModule.kt", i = {}, l = {2351}, m = "invokeSuspend", n = {}, s = {})
final class OpenIapModule$developerProvidedBillingAndroid$1 extends SuspendLambda implements Function1<Continuation<? super DeveloperProvidedBillingDetailsAndroid>, Object> {
    int label;
    final /* synthetic */ OpenIapModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenIapModule$developerProvidedBillingAndroid$1(OpenIapModule openIapModule, Continuation<? super OpenIapModule$developerProvidedBillingAndroid$1> continuation) {
        super(1, continuation);
        this.this$0 = openIapModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new OpenIapModule$developerProvidedBillingAndroid$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super DeveloperProvidedBillingDetailsAndroid> continuation) {
        return ((OpenIapModule$developerProvidedBillingAndroid$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = CommonHelpersKt.onDeveloperProvidedBilling(new AnonymousClass1(this.this$0), new AnonymousClass2(this.this$0), this);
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

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$developerProvidedBillingAndroid$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<OpenIapDeveloperProvidedBillingListener, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, OpenIapModule.class, "addDeveloperProvidedBillingListener", "addDeveloperProvidedBillingListener(Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener) {
            invoke2(openIapDeveloperProvidedBillingListener);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(OpenIapDeveloperProvidedBillingListener p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((OpenIapModule) this.receiver).addDeveloperProvidedBillingListener(p0);
        }
    }

    /* JADX INFO: renamed from: dev.hyo.openiap.OpenIapModule$developerProvidedBillingAndroid$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenIapModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<OpenIapDeveloperProvidedBillingListener, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, OpenIapModule.class, "removeDeveloperProvidedBillingListener", "removeDeveloperProvidedBillingListener(Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OpenIapDeveloperProvidedBillingListener openIapDeveloperProvidedBillingListener) {
            invoke2(openIapDeveloperProvidedBillingListener);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(OpenIapDeveloperProvidedBillingListener p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((OpenIapModule) this.receiver).removeDeveloperProvidedBillingListener(p0);
        }
    }
}
