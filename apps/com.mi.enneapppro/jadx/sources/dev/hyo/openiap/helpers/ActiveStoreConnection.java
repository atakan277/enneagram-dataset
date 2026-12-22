package dev.hyo.openiap.helpers;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActiveStoreOperationRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Ldev/hyo/openiap/helpers/ActiveStoreConnection;", "Client", "", "client", "generation", "", "<init>", "(Ljava/lang/Object;J)V", "getClient", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getGeneration", "()J", "component1", "component2", "copy", "(Ljava/lang/Object;J)Ldev/hyo/openiap/helpers/ActiveStoreConnection;", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ActiveStoreConnection<Client> {
    public static final int $stable = 0;
    private final Client client;
    private final long generation;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActiveStoreConnection copy$default(ActiveStoreConnection activeStoreConnection, Object obj, long j, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = activeStoreConnection.client;
        }
        if ((i & 2) != 0) {
            j = activeStoreConnection.generation;
        }
        return activeStoreConnection.copy(obj, j);
    }

    public final Client component1() {
        return this.client;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getGeneration() {
        return this.generation;
    }

    public final ActiveStoreConnection<Client> copy(Client client, long generation) {
        return new ActiveStoreConnection<>(client, generation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveStoreConnection)) {
            return false;
        }
        ActiveStoreConnection activeStoreConnection = (ActiveStoreConnection) other;
        return Intrinsics.areEqual(this.client, activeStoreConnection.client) && this.generation == activeStoreConnection.generation;
    }

    public int hashCode() {
        Client client = this.client;
        return ((client == null ? 0 : client.hashCode()) * 31) + Long.hashCode(this.generation);
    }

    public String toString() {
        return "ActiveStoreConnection(client=" + this.client + ", generation=" + this.generation + ")";
    }

    public ActiveStoreConnection(Client client, long j) {
        this.client = client;
        this.generation = j;
    }

    public final Client getClient() {
        return this.client;
    }

    public final long getGeneration() {
        return this.generation;
    }
}
