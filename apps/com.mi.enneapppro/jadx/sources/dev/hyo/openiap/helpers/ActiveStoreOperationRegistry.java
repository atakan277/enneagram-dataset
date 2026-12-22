package dev.hyo.openiap.helpers;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import dev.hyo.openiap.OpenIapError;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: ActiveStoreOperationRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0002&'B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\f\u001a\u0002H\r\"\u0004\b\u0001\u0010\r2\u0006\u0010\u000e\u001a\u00028\u00002\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\r0\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0086@¢\u0006\u0002\u0010\u0013J1\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00050\u00152\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00018\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\u0002\u0010\u0018J\r\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJ1\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00028\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00120\u0010H\u0002¢\u0006\u0002\u0010\u001eJ$\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005H\u0002J\u0016\u0010#\u001a\u00020\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0002J\u0016\u0010$\u001a\u00020%2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry;", "Client", "", "lock", "current", "Lkotlin/Function0;", "Ldev/hyo/openiap/helpers/ActiveStoreConnection;", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "owners", "", "Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry$Owner;", "await", ExifInterface.GPS_DIRECTION_TRUE, "client", "issue", "Lkotlin/Function1;", "Ldev/hyo/openiap/helpers/ActiveStoreOperationCompletion;", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidate", "", "error", "Ldev/hyo/openiap/OpenIapError;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "size", "", "size$openiap_playRelease", "register", "disconnect", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry$Owner;", "complete", "Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry$CompletionClaim;", "owner", "beforeResume", "cancel", "isActive", "", "Owner", "CompletionClaim", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActiveStoreOperationRegistry<Client> {
    public static final int $stable = 8;
    private final Function0<ActiveStoreConnection<Client>> current;
    private final Object lock;
    private final Set<Owner<Client>> owners;

    public ActiveStoreOperationRegistry(Object lock, Function0<ActiveStoreConnection<Client>> current) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(current, "current");
        this.lock = lock;
        this.current = current;
        this.owners = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ActiveStoreOperationRegistry.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0002B+\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry$Owner;", "Client", "", "client", "generation", "", "disconnect", "Lkotlin/Function1;", "Ldev/hyo/openiap/OpenIapError;", "", "<init>", "(Ljava/lang/Object;JLkotlin/jvm/functions/Function1;)V", "getClient", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getGeneration", "()J", "getDisconnect", "()Lkotlin/jvm/functions/Function1;", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Owner<Client> {
        private final Client client;
        private final Function1<OpenIapError, Unit> disconnect;
        private final long generation;

        /* JADX WARN: Multi-variable type inference failed */
        public Owner(Client client, long j, Function1<? super OpenIapError, Unit> disconnect) {
            Intrinsics.checkNotNullParameter(client, "client");
            Intrinsics.checkNotNullParameter(disconnect, "disconnect");
            this.client = client;
            this.generation = j;
            this.disconnect = disconnect;
        }

        public final Client getClient() {
            return this.client;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final Function1<OpenIapError, Unit> getDisconnect() {
            return this.disconnect;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ActiveStoreOperationRegistry.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Ldev/hyo/openiap/helpers/ActiveStoreOperationRegistry$CompletionClaim;", "", "claimed", "", "error", "", "<init>", "(ZLjava/lang/Throwable;)V", "getClaimed", "()Z", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class CompletionClaim {
        private final boolean claimed;
        private final Throwable error;

        public static /* synthetic */ CompletionClaim copy$default(CompletionClaim completionClaim, boolean z, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                z = completionClaim.claimed;
            }
            if ((i & 2) != 0) {
                th = completionClaim.error;
            }
            return completionClaim.copy(z, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getClaimed() {
            return this.claimed;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final CompletionClaim copy(boolean claimed, Throwable error) {
            return new CompletionClaim(claimed, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompletionClaim)) {
                return false;
            }
            CompletionClaim completionClaim = (CompletionClaim) other;
            return this.claimed == completionClaim.claimed && Intrinsics.areEqual(this.error, completionClaim.error);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.claimed) * 31;
            Throwable th = this.error;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        public String toString() {
            return "CompletionClaim(claimed=" + this.claimed + ", error=" + this.error + ")";
        }

        public CompletionClaim(boolean z, Throwable th) {
            this.claimed = z;
            this.error = th;
        }

        public /* synthetic */ CompletionClaim(boolean z, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : th);
        }

        public final boolean getClaimed() {
            return this.claimed;
        }

        public final Throwable getError() {
            return this.error;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List invalidate$default(ActiveStoreOperationRegistry activeStoreOperationRegistry, Object obj, Function0 function0, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        return activeStoreOperationRegistry.invalidate(obj, function0);
    }

    public final List<Function0<Unit>> invalidate(Client client, final Function0<? extends OpenIapError> error) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(error, "error");
        synchronized (this.lock) {
            Set<Owner<Client>> set = this.owners;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set) {
                Owner owner = (Owner) obj;
                if (client == null || owner.getClient() == client) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            this.owners.removeAll(arrayList3);
            ArrayList<Owner> arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            for (final Owner owner2 : arrayList4) {
                arrayList5.add(new Function0() { // from class: dev.hyo.openiap.helpers.ActiveStoreOperationRegistry$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ActiveStoreOperationRegistry.invalidate$lambda$4$lambda$3$lambda$2(owner2, error);
                    }
                });
            }
            arrayList = arrayList5;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit invalidate$lambda$4$lambda$3$lambda$2(Owner owner, Function0 function0) {
        owner.getDisconnect().invoke(function0.invoke());
        return Unit.INSTANCE;
    }

    public final int size$openiap_playRelease() {
        int size;
        synchronized (this.lock) {
            size = this.owners.size();
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Owner<Client> register(Client client, Function1<? super OpenIapError, Unit> disconnect) {
        Owner<Client> owner;
        synchronized (this.lock) {
            ActiveStoreConnection<Client> activeStoreConnectionInvoke = this.current.invoke();
            if (activeStoreConnectionInvoke.getClient() != client) {
                owner = null;
            } else {
                Owner<Client> owner2 = new Owner<>(client, activeStoreConnectionInvoke.getGeneration(), disconnect);
                this.owners.add(owner2);
                owner = owner2;
            }
        }
        return owner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final CompletionClaim complete(Owner<Client> owner, Function0<Unit> beforeResume) {
        CompletionClaim completionClaim;
        Object objM4249constructorimpl;
        synchronized (this.lock) {
            int i = 2;
            boolean z = false;
            Throwable th = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (this.owners.contains(owner)) {
                ActiveStoreConnection<Client> activeStoreConnectionInvoke = this.current.invoke();
                if (activeStoreConnectionInvoke.getClient() != owner.getClient() || activeStoreConnectionInvoke.getGeneration() != owner.getGeneration()) {
                    completionClaim = new CompletionClaim(z, objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
                } else {
                    this.owners.remove(owner);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl(beforeResume.invoke());
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th2));
                    }
                    completionClaim = new CompletionClaim(true, Result.m4252exceptionOrNullimpl(objM4249constructorimpl));
                }
            } else {
                completionClaim = new CompletionClaim(z, th, i, objArr3 == true ? 1 : 0);
            }
        }
        return completionClaim;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancel(Owner<Client> owner) {
        synchronized (this.lock) {
            this.owners.remove(owner);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isActive(Owner<Client> owner) {
        boolean z;
        synchronized (this.lock) {
            ActiveStoreConnection<Client> activeStoreConnectionInvoke = this.current.invoke();
            z = this.owners.contains(owner) && activeStoreConnectionInvoke.getClient() == owner.getClient() && activeStoreConnectionInvoke.getGeneration() == owner.getGeneration();
        }
        return z;
    }

    public final <T> Object await(Client client, Function1<? super ActiveStoreOperationCompletion<T>, Unit> function1, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final AtomicReference atomicReference = new AtomicReference(null);
        final ContinuationResumeGuard continuationResumeGuardResumeGuard = ContinuationResumeGuardKt.resumeGuard(cancellableContinuationImpl2, new Function0<Unit>() { // from class: dev.hyo.openiap.helpers.ActiveStoreOperationRegistry$await$2$resumer$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ActiveStoreOperationRegistry.Owner owner = (ActiveStoreOperationRegistry.Owner) atomicReference.get();
                if (owner != null) {
                    this.cancel(owner);
                }
            }
        });
        final Owner ownerRegister = register(client, new Function1<OpenIapError, Unit>() { // from class: dev.hyo.openiap.helpers.ActiveStoreOperationRegistry$await$2$owner$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OpenIapError openIapError) {
                invoke2(openIapError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OpenIapError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                continuationResumeGuardResumeGuard.resumeWithException(error);
            }
        });
        if (ownerRegister == null) {
            continuationResumeGuardResumeGuard.resumeWithException(new OpenIapError.ServiceDisconnected("Billing connection changed before the operation could start"));
        } else {
            atomicReference.set(ownerRegister);
            if (!cancellableContinuationImpl2.isActive()) {
                cancel(ownerRegister);
            } else {
                ActiveStoreOperationCompletion activeStoreOperationCompletion = new ActiveStoreOperationCompletion(new Function0<Boolean>(this) { // from class: dev.hyo.openiap.helpers.ActiveStoreOperationRegistry$await$2$completion$1
                    final /* synthetic */ ActiveStoreOperationRegistry<Client> this$0;

                    {
                        this.this$0 = this;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(this.this$0.isActive(ownerRegister));
                    }
                }, new Function2<T, Function0<? extends Unit>, Unit>(this) { // from class: dev.hyo.openiap.helpers.ActiveStoreOperationRegistry$await$2$completion$2
                    final /* synthetic */ ActiveStoreOperationRegistry<Client> this$0;

                    {
                        this.this$0 = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object obj, Function0<? extends Unit> function0) {
                        invoke2(obj, (Function0<Unit>) function0);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(T t, Function0<Unit> beforeResume) {
                        Intrinsics.checkNotNullParameter(beforeResume, "beforeResume");
                        ActiveStoreOperationRegistry.CompletionClaim completionClaimComplete = this.this$0.complete(ownerRegister, beforeResume);
                        if (completionClaimComplete.getClaimed()) {
                            Throwable error = completionClaimComplete.getError();
                            if (error != null) {
                                continuationResumeGuardResumeGuard.resumeWithException(error);
                            } else {
                                continuationResumeGuardResumeGuard.resume(t);
                            }
                        }
                    }
                }, new Function2<Throwable, Function0<? extends Unit>, Unit>(this) { // from class: dev.hyo.openiap.helpers.ActiveStoreOperationRegistry$await$2$completion$3
                    final /* synthetic */ ActiveStoreOperationRegistry<Client> this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th, Function0<? extends Unit> function0) {
                        invoke2(th, (Function0<Unit>) function0);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable error, Function0<Unit> beforeResume) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Intrinsics.checkNotNullParameter(beforeResume, "beforeResume");
                        ActiveStoreOperationRegistry.CompletionClaim completionClaimComplete = this.this$0.complete(ownerRegister, beforeResume);
                        if (completionClaimComplete.getClaimed()) {
                            ContinuationResumeGuard<T> continuationResumeGuard = continuationResumeGuardResumeGuard;
                            Throwable error2 = completionClaimComplete.getError();
                            if (error2 != null) {
                                error = error2;
                            }
                            continuationResumeGuard.resumeWithException(error);
                        }
                    }
                });
                try {
                    function1.invoke(activeStoreOperationCompletion);
                } catch (Throwable th) {
                    if (th instanceof Error) {
                        cancel(ownerRegister);
                        throw th;
                    }
                    ActiveStoreOperationCompletion.fail$default(activeStoreOperationCompletion, th, null, 2, null);
                }
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
