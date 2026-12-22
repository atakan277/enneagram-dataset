package com.margelo.nitro.iap;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingEventBuffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00028\u0000¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\rJ\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/margelo/nitro/iap/PendingEventBuffer;", ExifInterface.GPS_DIRECTION_TRUE, "", "capacity", "", "onOverflow", "Lkotlin/Function0;", "", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "events", "Lkotlin/collections/ArrayDeque;", "isFlushing", "", "enqueueIfNeeded", "hasListeners", NotificationCompat.CATEGORY_EVENT, "(ZLjava/lang/Object;)Z", "beginFlushIfNeeded", "takeBatchOrFinish", "", "clear", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PendingEventBuffer<T> {
    private final int capacity;
    private final ArrayDeque<T> events;
    private boolean isFlushing;
    private final Function0<Unit> onOverflow;

    public PendingEventBuffer(int i, Function0<Unit> onOverflow) {
        Intrinsics.checkNotNullParameter(onOverflow, "onOverflow");
        this.capacity = i;
        this.onOverflow = onOverflow;
        this.events = new ArrayDeque<>();
        if (i <= 0) {
            throw new IllegalArgumentException("capacity must be greater than zero".toString());
        }
    }

    public final boolean enqueueIfNeeded(boolean hasListeners, T event) {
        if (hasListeners && !this.isFlushing) {
            return false;
        }
        if (this.events.size() >= this.capacity) {
            this.events.removeFirst();
            this.onOverflow.invoke();
        }
        this.events.addLast(event);
        return true;
    }

    public final boolean beginFlushIfNeeded() {
        if (this.isFlushing || this.events.isEmpty()) {
            return false;
        }
        this.isFlushing = true;
        return true;
    }

    public final List<T> takeBatchOrFinish() {
        if (this.events.isEmpty()) {
            this.isFlushing = false;
            return null;
        }
        List<T> list = CollectionsKt.toList(this.events);
        this.events.clear();
        return list;
    }

    public final void clear() {
        this.events.clear();
        this.isFlushing = false;
    }
}
