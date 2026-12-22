package dev.hyo.openiap;

import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: OpenIapModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "dev.hyo.openiap.OpenIapModuleKt", f = "OpenIapModule.kt", i = {0}, l = {146}, m = "collectAllProductQueryResults$capture", n = {SearchIntents.EXTRA_QUERY}, s = {"L$0"})
final class OpenIapModuleKt$collectAllProductQueryResults$capture$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    OpenIapModuleKt$collectAllProductQueryResults$capture$1(Continuation<? super OpenIapModuleKt$collectAllProductQueryResults$capture$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objCollectAllProductQueryResults$capture = OpenIapModuleKt.collectAllProductQueryResults$capture(null, this);
        return objCollectAllProductQueryResults$capture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectAllProductQueryResults$capture : Result.m4248boximpl(objCollectAllProductQueryResults$capture);
    }
}
