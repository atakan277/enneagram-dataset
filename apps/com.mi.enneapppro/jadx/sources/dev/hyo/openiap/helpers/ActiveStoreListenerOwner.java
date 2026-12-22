package dev.hyo.openiap.helpers;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActiveStoreOperationRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u0004\u0018\u0001H\r\"\u0004\b\u0001\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0005¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005J\b\u0010\u0013\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Ldev/hyo/openiap/helpers/ActiveStoreListenerOwner;", "Client", "", "lock", "current", "Lkotlin/Function0;", "Ldev/hyo/openiap/helpers/ActiveStoreConnection;", "source", "generation", "", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;J)V", "claim", ExifInterface.GPS_DIRECTION_TRUE, "block", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "deliver", "", "", "isActiveLocked", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActiveStoreListenerOwner<Client> {
    public static final int $stable = 8;
    private final Function0<ActiveStoreConnection<Client>> current;
    private final long generation;
    private final Object lock;
    private final Function0<Client> source;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deliver$lambda$1() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActiveStoreListenerOwner(Object lock, Function0<ActiveStoreConnection<Client>> current, Function0<? extends Client> source, long j) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(source, "source");
        this.lock = lock;
        this.current = current;
        this.source = source;
        this.generation = j;
    }

    public final <T> T claim(Function0<? extends T> block) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this.lock) {
            tInvoke = !isActiveLocked() ? null : block.invoke();
        }
        return tInvoke;
    }

    public final boolean deliver(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        boolean zAreEqual = Intrinsics.areEqual(claim(new Function0() { // from class: dev.hyo.openiap.helpers.ActiveStoreListenerOwner$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ActiveStoreListenerOwner.deliver$lambda$1());
            }
        }), (Object) true);
        if (zAreEqual) {
            block.invoke();
        }
        return zAreEqual;
    }

    private final boolean isActiveLocked() {
        Client clientInvoke = this.source.invoke();
        if (clientInvoke == null) {
            return false;
        }
        ActiveStoreConnection<Client> activeStoreConnectionInvoke = this.current.invoke();
        return activeStoreConnectionInvoke.getClient() == clientInvoke && activeStoreConnectionInvoke.getGeneration() == this.generation;
    }
}
