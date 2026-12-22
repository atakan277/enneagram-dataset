package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExternalPurchaseNoticeResultIOS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/margelo/nitro/iap/ExternalPurchaseNoticeResultIOS;", "", "error", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "externalPurchaseToken", "result", "Lcom/margelo/nitro/iap/ExternalPurchaseNoticeAction;", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/ExternalPurchaseNoticeAction;)V", "getError", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getExternalPurchaseToken", "getResult", "()Lcom/margelo/nitro/iap/ExternalPurchaseNoticeAction;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExternalPurchaseNoticeResultIOS {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_String error;
    private final Variant_NullType_String externalPurchaseToken;
    private final ExternalPurchaseNoticeAction result;

    public static /* synthetic */ ExternalPurchaseNoticeResultIOS copy$default(ExternalPurchaseNoticeResultIOS externalPurchaseNoticeResultIOS, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, ExternalPurchaseNoticeAction externalPurchaseNoticeAction, int i, Object obj) {
        if ((i & 1) != 0) {
            variant_NullType_String = externalPurchaseNoticeResultIOS.error;
        }
        if ((i & 2) != 0) {
            variant_NullType_String2 = externalPurchaseNoticeResultIOS.externalPurchaseToken;
        }
        if ((i & 4) != 0) {
            externalPurchaseNoticeAction = externalPurchaseNoticeResultIOS.result;
        }
        return externalPurchaseNoticeResultIOS.copy(variant_NullType_String, variant_NullType_String2, externalPurchaseNoticeAction);
    }

    @JvmStatic
    private static final ExternalPurchaseNoticeResultIOS fromCpp(Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, ExternalPurchaseNoticeAction externalPurchaseNoticeAction) {
        return INSTANCE.fromCpp(variant_NullType_String, variant_NullType_String2, externalPurchaseNoticeAction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getExternalPurchaseToken() {
        return this.externalPurchaseToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExternalPurchaseNoticeAction getResult() {
        return this.result;
    }

    public final ExternalPurchaseNoticeResultIOS copy(Variant_NullType_String error, Variant_NullType_String externalPurchaseToken, ExternalPurchaseNoticeAction result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new ExternalPurchaseNoticeResultIOS(error, externalPurchaseToken, result);
    }

    public String toString() {
        return "ExternalPurchaseNoticeResultIOS(error=" + this.error + ", externalPurchaseToken=" + this.externalPurchaseToken + ", result=" + this.result + ")";
    }

    public ExternalPurchaseNoticeResultIOS(Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, ExternalPurchaseNoticeAction result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.error = variant_NullType_String;
        this.externalPurchaseToken = variant_NullType_String2;
        this.result = result;
    }

    public final Variant_NullType_String getError() {
        return this.error;
    }

    public final Variant_NullType_String getExternalPurchaseToken() {
        return this.externalPurchaseToken;
    }

    public final ExternalPurchaseNoticeAction getResult() {
        return this.result;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExternalPurchaseNoticeResultIOS)) {
            return false;
        }
        ExternalPurchaseNoticeResultIOS externalPurchaseNoticeResultIOS = (ExternalPurchaseNoticeResultIOS) other;
        return Objects.deepEquals(this.error, externalPurchaseNoticeResultIOS.error) && Objects.deepEquals(this.externalPurchaseToken, externalPurchaseNoticeResultIOS.externalPurchaseToken) && Objects.deepEquals(this.result, externalPurchaseNoticeResultIOS.result);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.error, this.externalPurchaseToken, this.result});
    }

    /* JADX INFO: compiled from: ExternalPurchaseNoticeResultIOS.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0003¨\u0006\u000b"}, d2 = {"Lcom/margelo/nitro/iap/ExternalPurchaseNoticeResultIOS$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/ExternalPurchaseNoticeResultIOS;", "error", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "externalPurchaseToken", "result", "Lcom/margelo/nitro/iap/ExternalPurchaseNoticeAction;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final ExternalPurchaseNoticeResultIOS fromCpp(Variant_NullType_String error, Variant_NullType_String externalPurchaseToken, ExternalPurchaseNoticeAction result) {
            return new ExternalPurchaseNoticeResultIOS(error, externalPurchaseToken, result);
        }
    }
}
