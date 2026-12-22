package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NitroReceiptValidationParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/margelo/nitro/iap/NitroReceiptValidationParams;", "", "apple", "Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationAppleOptions;", "google", "Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationGoogleOptions;", "horizon", "Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationHorizonOptions;", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationAppleOptions;Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationGoogleOptions;Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationHorizonOptions;)V", "getApple", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationAppleOptions;", "getGoogle", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationGoogleOptions;", "getHorizon", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationHorizonOptions;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroReceiptValidationParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_NitroReceiptValidationAppleOptions apple;
    private final Variant_NullType_NitroReceiptValidationGoogleOptions google;
    private final Variant_NullType_NitroReceiptValidationHorizonOptions horizon;

    public static /* synthetic */ NitroReceiptValidationParams copy$default(NitroReceiptValidationParams nitroReceiptValidationParams, Variant_NullType_NitroReceiptValidationAppleOptions variant_NullType_NitroReceiptValidationAppleOptions, Variant_NullType_NitroReceiptValidationGoogleOptions variant_NullType_NitroReceiptValidationGoogleOptions, Variant_NullType_NitroReceiptValidationHorizonOptions variant_NullType_NitroReceiptValidationHorizonOptions, int i, Object obj) {
        if ((i & 1) != 0) {
            variant_NullType_NitroReceiptValidationAppleOptions = nitroReceiptValidationParams.apple;
        }
        if ((i & 2) != 0) {
            variant_NullType_NitroReceiptValidationGoogleOptions = nitroReceiptValidationParams.google;
        }
        if ((i & 4) != 0) {
            variant_NullType_NitroReceiptValidationHorizonOptions = nitroReceiptValidationParams.horizon;
        }
        return nitroReceiptValidationParams.copy(variant_NullType_NitroReceiptValidationAppleOptions, variant_NullType_NitroReceiptValidationGoogleOptions, variant_NullType_NitroReceiptValidationHorizonOptions);
    }

    @JvmStatic
    private static final NitroReceiptValidationParams fromCpp(Variant_NullType_NitroReceiptValidationAppleOptions variant_NullType_NitroReceiptValidationAppleOptions, Variant_NullType_NitroReceiptValidationGoogleOptions variant_NullType_NitroReceiptValidationGoogleOptions, Variant_NullType_NitroReceiptValidationHorizonOptions variant_NullType_NitroReceiptValidationHorizonOptions) {
        return INSTANCE.fromCpp(variant_NullType_NitroReceiptValidationAppleOptions, variant_NullType_NitroReceiptValidationGoogleOptions, variant_NullType_NitroReceiptValidationHorizonOptions);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_NitroReceiptValidationAppleOptions getApple() {
        return this.apple;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_NitroReceiptValidationGoogleOptions getGoogle() {
        return this.google;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_NitroReceiptValidationHorizonOptions getHorizon() {
        return this.horizon;
    }

    public final NitroReceiptValidationParams copy(Variant_NullType_NitroReceiptValidationAppleOptions apple, Variant_NullType_NitroReceiptValidationGoogleOptions google, Variant_NullType_NitroReceiptValidationHorizonOptions horizon) {
        return new NitroReceiptValidationParams(apple, google, horizon);
    }

    public String toString() {
        return "NitroReceiptValidationParams(apple=" + this.apple + ", google=" + this.google + ", horizon=" + this.horizon + ")";
    }

    public NitroReceiptValidationParams(Variant_NullType_NitroReceiptValidationAppleOptions variant_NullType_NitroReceiptValidationAppleOptions, Variant_NullType_NitroReceiptValidationGoogleOptions variant_NullType_NitroReceiptValidationGoogleOptions, Variant_NullType_NitroReceiptValidationHorizonOptions variant_NullType_NitroReceiptValidationHorizonOptions) {
        this.apple = variant_NullType_NitroReceiptValidationAppleOptions;
        this.google = variant_NullType_NitroReceiptValidationGoogleOptions;
        this.horizon = variant_NullType_NitroReceiptValidationHorizonOptions;
    }

    public final Variant_NullType_NitroReceiptValidationAppleOptions getApple() {
        return this.apple;
    }

    public final Variant_NullType_NitroReceiptValidationGoogleOptions getGoogle() {
        return this.google;
    }

    public final Variant_NullType_NitroReceiptValidationHorizonOptions getHorizon() {
        return this.horizon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroReceiptValidationParams)) {
            return false;
        }
        NitroReceiptValidationParams nitroReceiptValidationParams = (NitroReceiptValidationParams) other;
        return Objects.deepEquals(this.apple, nitroReceiptValidationParams.apple) && Objects.deepEquals(this.google, nitroReceiptValidationParams.google) && Objects.deepEquals(this.horizon, nitroReceiptValidationParams.horizon);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.apple, this.google, this.horizon});
    }

    /* JADX INFO: compiled from: NitroReceiptValidationParams.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0003¨\u0006\f"}, d2 = {"Lcom/margelo/nitro/iap/NitroReceiptValidationParams$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroReceiptValidationParams;", "apple", "Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationAppleOptions;", "google", "Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationGoogleOptions;", "horizon", "Lcom/margelo/nitro/iap/Variant_NullType_NitroReceiptValidationHorizonOptions;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroReceiptValidationParams fromCpp(Variant_NullType_NitroReceiptValidationAppleOptions apple, Variant_NullType_NitroReceiptValidationGoogleOptions google, Variant_NullType_NitroReceiptValidationHorizonOptions horizon) {
            return new NitroReceiptValidationParams(apple, google, horizon);
        }
    }
}
