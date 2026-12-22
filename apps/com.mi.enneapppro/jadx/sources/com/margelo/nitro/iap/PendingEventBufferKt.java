package com.margelo.nitro.iap;

import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingEventBuffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u001a8\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u00050\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0000¨\u0006\t"}, d2 = {"drainPendingEvents", "", ExifInterface.GPS_DIRECTION_TRUE, "takeDelivery", "Lkotlin/Function0;", "Lcom/margelo/nitro/iap/PendingEventDelivery;", "onDeliveryFailure", "Lkotlin/Function1;", "", "react-native-iap_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PendingEventBufferKt {
    public static final <T> void drainPendingEvents(Function0<PendingEventDelivery<T>> takeDelivery, Function1<? super Throwable, Unit> onDeliveryFailure) {
        Object objM4249constructorimpl;
        Intrinsics.checkNotNullParameter(takeDelivery, "takeDelivery");
        Intrinsics.checkNotNullParameter(onDeliveryFailure, "onDeliveryFailure");
        while (true) {
            PendingEventDelivery<T> pendingEventDeliveryInvoke = takeDelivery.invoke();
            if (pendingEventDeliveryInvoke == null) {
                return;
            }
            for (T t : pendingEventDeliveryInvoke.getEvents()) {
                Iterator<T> it = pendingEventDeliveryInvoke.getListeners().iterator();
                while (it.hasNext()) {
                    Function1 function1 = (Function1) it.next();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        function1.invoke(t);
                        objM4249constructorimpl = Result.m4249constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM4252exceptionOrNullimpl = Result.m4252exceptionOrNullimpl(objM4249constructorimpl);
                    if (thM4252exceptionOrNullimpl != null) {
                        onDeliveryFailure.invoke(thM4252exceptionOrNullimpl);
                    }
                }
            }
        }
    }
}
