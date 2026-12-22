package dev.hyo.openiap;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OpenIapModule$getStorefront$2$client$1 extends FunctionReferenceImpl implements Function1<OpenIapError, Unit> {
    OpenIapModule$getStorefront$2$client$1(Object obj) {
        super(1, obj, OpenIapModule.class, "emitPurchaseError", "emitPurchaseError(Ldev/hyo/openiap/OpenIapError;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OpenIapError openIapError) {
        invoke2(openIapError);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(OpenIapError p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((OpenIapModule) this.receiver).emitPurchaseError(p0);
    }
}
