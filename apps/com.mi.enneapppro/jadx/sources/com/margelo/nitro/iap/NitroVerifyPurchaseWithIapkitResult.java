package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.ServerProtocol;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroVerifyPurchaseWithIapkitResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J?\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithIapkitResult;", "", "clientPayload", "Lcom/margelo/nitro/iap/Variant_NullType_NitroIapkitProductClientPayload;", "isValid", "", "productId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/margelo/nitro/iap/IapkitPurchaseState;", "store", "Lcom/margelo/nitro/iap/IapStore;", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_NitroIapkitProductClientPayload;ZLcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/IapkitPurchaseState;Lcom/margelo/nitro/iap/IapStore;)V", "getClientPayload", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroIapkitProductClientPayload;", "()Z", "getProductId", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getState", "()Lcom/margelo/nitro/iap/IapkitPurchaseState;", "getStore", "()Lcom/margelo/nitro/iap/IapStore;", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroVerifyPurchaseWithIapkitResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_NitroIapkitProductClientPayload clientPayload;
    private final boolean isValid;
    private final Variant_NullType_String productId;
    private final IapkitPurchaseState state;
    private final IapStore store;

    public static /* synthetic */ NitroVerifyPurchaseWithIapkitResult copy$default(NitroVerifyPurchaseWithIapkitResult nitroVerifyPurchaseWithIapkitResult, Variant_NullType_NitroIapkitProductClientPayload variant_NullType_NitroIapkitProductClientPayload, boolean z, Variant_NullType_String variant_NullType_String, IapkitPurchaseState iapkitPurchaseState, IapStore iapStore, int i, Object obj) {
        if ((i & 1) != 0) {
            variant_NullType_NitroIapkitProductClientPayload = nitroVerifyPurchaseWithIapkitResult.clientPayload;
        }
        if ((i & 2) != 0) {
            z = nitroVerifyPurchaseWithIapkitResult.isValid;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            variant_NullType_String = nitroVerifyPurchaseWithIapkitResult.productId;
        }
        Variant_NullType_String variant_NullType_String2 = variant_NullType_String;
        if ((i & 8) != 0) {
            iapkitPurchaseState = nitroVerifyPurchaseWithIapkitResult.state;
        }
        IapkitPurchaseState iapkitPurchaseState2 = iapkitPurchaseState;
        if ((i & 16) != 0) {
            iapStore = nitroVerifyPurchaseWithIapkitResult.store;
        }
        return nitroVerifyPurchaseWithIapkitResult.copy(variant_NullType_NitroIapkitProductClientPayload, z2, variant_NullType_String2, iapkitPurchaseState2, iapStore);
    }

    @JvmStatic
    private static final NitroVerifyPurchaseWithIapkitResult fromCpp(Variant_NullType_NitroIapkitProductClientPayload variant_NullType_NitroIapkitProductClientPayload, boolean z, Variant_NullType_String variant_NullType_String, IapkitPurchaseState iapkitPurchaseState, IapStore iapStore) {
        return INSTANCE.fromCpp(variant_NullType_NitroIapkitProductClientPayload, z, variant_NullType_String, iapkitPurchaseState, iapStore);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_NitroIapkitProductClientPayload getClientPayload() {
        return this.clientPayload;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IapkitPurchaseState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final IapStore getStore() {
        return this.store;
    }

    public final NitroVerifyPurchaseWithIapkitResult copy(Variant_NullType_NitroIapkitProductClientPayload clientPayload, boolean isValid, Variant_NullType_String productId, IapkitPurchaseState state, IapStore store) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(store, "store");
        return new NitroVerifyPurchaseWithIapkitResult(clientPayload, isValid, productId, state, store);
    }

    public String toString() {
        return "NitroVerifyPurchaseWithIapkitResult(clientPayload=" + this.clientPayload + ", isValid=" + this.isValid + ", productId=" + this.productId + ", state=" + this.state + ", store=" + this.store + ")";
    }

    public NitroVerifyPurchaseWithIapkitResult(Variant_NullType_NitroIapkitProductClientPayload variant_NullType_NitroIapkitProductClientPayload, boolean z, Variant_NullType_String variant_NullType_String, IapkitPurchaseState state, IapStore store) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(store, "store");
        this.clientPayload = variant_NullType_NitroIapkitProductClientPayload;
        this.isValid = z;
        this.productId = variant_NullType_String;
        this.state = state;
        this.store = store;
    }

    public final Variant_NullType_NitroIapkitProductClientPayload getClientPayload() {
        return this.clientPayload;
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public final Variant_NullType_String getProductId() {
        return this.productId;
    }

    public final IapkitPurchaseState getState() {
        return this.state;
    }

    public final IapStore getStore() {
        return this.store;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroVerifyPurchaseWithIapkitResult)) {
            return false;
        }
        NitroVerifyPurchaseWithIapkitResult nitroVerifyPurchaseWithIapkitResult = (NitroVerifyPurchaseWithIapkitResult) other;
        return Objects.deepEquals(this.clientPayload, nitroVerifyPurchaseWithIapkitResult.clientPayload) && Objects.deepEquals(Boolean.valueOf(this.isValid), Boolean.valueOf(nitroVerifyPurchaseWithIapkitResult.isValid)) && Objects.deepEquals(this.productId, nitroVerifyPurchaseWithIapkitResult.productId) && Objects.deepEquals(this.state, nitroVerifyPurchaseWithIapkitResult.state) && Objects.deepEquals(this.store, nitroVerifyPurchaseWithIapkitResult.store);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.clientPayload, Boolean.valueOf(this.isValid), this.productId, this.state, this.store});
    }

    /* JADX INFO: compiled from: NitroVerifyPurchaseWithIapkitResult.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¨\u0006\u0010"}, d2 = {"Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithIapkitResult$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithIapkitResult;", "clientPayload", "Lcom/margelo/nitro/iap/Variant_NullType_NitroIapkitProductClientPayload;", "isValid", "", "productId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/margelo/nitro/iap/IapkitPurchaseState;", "store", "Lcom/margelo/nitro/iap/IapStore;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroVerifyPurchaseWithIapkitResult fromCpp(Variant_NullType_NitroIapkitProductClientPayload clientPayload, boolean isValid, Variant_NullType_String productId, IapkitPurchaseState state, IapStore store) {
            return new NitroVerifyPurchaseWithIapkitResult(clientPayload, isValid, productId, state, store);
        }
    }
}
