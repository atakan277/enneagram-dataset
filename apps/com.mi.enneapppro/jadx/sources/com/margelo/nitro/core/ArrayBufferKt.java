package com.margelo.nitro.core;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayBuffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002*\n\u0010\u0002\"\u00020\u00032\u00020\u0003¨\u0006\u0004"}, d2 = {"arrayBufferView", "Ljava/nio/ByteBuffer;", "BoxedHardwareBuffer", "", "react-native-nitro-modules_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ArrayBufferKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteBuffer arrayBufferView(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.nativeOrder());
        byteBufferDuplicate.clear();
        Intrinsics.checkNotNull(byteBufferDuplicate);
        return byteBufferDuplicate;
    }
}
