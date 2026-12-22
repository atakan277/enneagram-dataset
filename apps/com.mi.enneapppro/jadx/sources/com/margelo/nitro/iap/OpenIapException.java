package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HybridRnIap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/margelo/nitro/iap/OpenIapException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorJson", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "message", "getMessage", "()Ljava/lang/String;", InAppPurchaseConstants.METHOD_TO_STRING, "fillInStackTrace", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpenIapException extends Exception {
    private final String errorJson;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenIapException(String errorJson, Throwable th) {
        super(th);
        Intrinsics.checkNotNullParameter(errorJson, "errorJson");
        this.errorJson = errorJson;
    }

    public /* synthetic */ OpenIapException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.errorJson;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.errorJson;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
