package com.margelo.nitro.iap;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingEventBuffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B/\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003J\u001b\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u0004HÆ\u0003J;\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u0004HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR#\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/margelo/nitro/iap/PendingEventDelivery;", ExifInterface.GPS_DIRECTION_TRUE, "", "events", "", "listeners", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getEvents", "()Ljava/util/List;", "getListeners", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PendingEventDelivery<T> {
    private final List<T> events;
    private final List<Function1<T, Unit>> listeners;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingEventDelivery copy$default(PendingEventDelivery pendingEventDelivery, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pendingEventDelivery.events;
        }
        if ((i & 2) != 0) {
            list2 = pendingEventDelivery.listeners;
        }
        return pendingEventDelivery.copy(list, list2);
    }

    public final List<T> component1() {
        return this.events;
    }

    public final List<Function1<T, Unit>> component2() {
        return this.listeners;
    }

    public final PendingEventDelivery<T> copy(List<? extends T> events, List<? extends Function1<? super T, Unit>> listeners) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new PendingEventDelivery<>(events, listeners);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingEventDelivery)) {
            return false;
        }
        PendingEventDelivery pendingEventDelivery = (PendingEventDelivery) other;
        return Intrinsics.areEqual(this.events, pendingEventDelivery.events) && Intrinsics.areEqual(this.listeners, pendingEventDelivery.listeners);
    }

    public int hashCode() {
        return (this.events.hashCode() * 31) + this.listeners.hashCode();
    }

    public String toString() {
        return "PendingEventDelivery(events=" + this.events + ", listeners=" + this.listeners + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PendingEventDelivery(List<? extends T> events, List<? extends Function1<? super T, Unit>> listeners) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.events = events;
        this.listeners = listeners;
    }

    public final List<T> getEvents() {
        return this.events;
    }

    public final List<Function1<T, Unit>> getListeners() {
        return this.listeners;
    }
}
