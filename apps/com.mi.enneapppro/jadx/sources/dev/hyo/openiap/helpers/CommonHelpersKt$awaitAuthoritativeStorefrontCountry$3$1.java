package dev.hyo.openiap.helpers;

import dev.hyo.openiap.OpenIapError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonHelpers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CommonHelpersKt$awaitAuthoritativeStorefrontCountry$3$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    final /* synthetic */ Function1<OpenIapError, Unit> $emitError;
    final /* synthetic */ ContinuationResumeGuard<String> $resumer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CommonHelpersKt$awaitAuthoritativeStorefrontCountry$3$1(ContinuationResumeGuard<String> continuationResumeGuard, Function1<? super OpenIapError, Unit> function1) {
        super(1, Intrinsics.Kotlin.class, "succeed", "awaitAuthoritativeStorefrontCountry$lambda$9$succeed(Ldev/hyo/openiap/helpers/ContinuationResumeGuard;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", 0);
        this.$resumer = continuationResumeGuard;
        this.$emitError = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        CommonHelpersKt.awaitAuthoritativeStorefrontCountry$lambda$9$succeed(this.$resumer, this.$emitError, str);
    }
}
