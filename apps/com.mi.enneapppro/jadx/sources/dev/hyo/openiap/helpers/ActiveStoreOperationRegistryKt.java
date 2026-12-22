package dev.hyo.openiap.helpers;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActiveStoreOperationRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a?\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u0001H\u00012\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"transitionStoreConnection", "Client", "", "current", "next", "resetDerivedState", "Lkotlin/Function0;", "", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "openiap_playRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ActiveStoreOperationRegistryKt {
    public static final <Client> Client transitionStoreConnection(Client client, Client client2, Function0<Unit> resetDerivedState) {
        Intrinsics.checkNotNullParameter(resetDerivedState, "resetDerivedState");
        if (client != client2 || client2 == null) {
            resetDerivedState.invoke();
        }
        return client2;
    }
}
