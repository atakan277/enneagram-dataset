package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.ServerProtocol;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J'\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitResult;", "", "isValid", "", ServerProtocol.DIALOG_PARAM_STATE, "Ldev/hyo/openiap/IapkitPurchaseState;", "store", "Ldev/hyo/openiap/IapStore;", "<init>", "(ZLdev/hyo/openiap/IapkitPurchaseState;Ldev/hyo/openiap/IapStore;)V", "clientPayload", "Ldev/hyo/openiap/IapkitProductClientPayload;", "productId", "", "(ZLdev/hyo/openiap/IapkitPurchaseState;Ldev/hyo/openiap/IapStore;Ldev/hyo/openiap/IapkitProductClientPayload;Ljava/lang/String;)V", "()Z", "getState", "()Ldev/hyo/openiap/IapkitPurchaseState;", "getStore", "()Ldev/hyo/openiap/IapStore;", "value", "getClientPayload", "()Ldev/hyo/openiap/IapkitProductClientPayload;", "getProductId", "()Ljava/lang/String;", "toJson", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RequestVerifyPurchaseWithIapkitResult {
    private IapkitProductClientPayload clientPayload;
    private final boolean isValid;
    private String productId;
    private final IapkitPurchaseState state;
    private final IapStore store;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ RequestVerifyPurchaseWithIapkitResult copy$default(RequestVerifyPurchaseWithIapkitResult requestVerifyPurchaseWithIapkitResult, boolean z, IapkitPurchaseState iapkitPurchaseState, IapStore iapStore, int i, Object obj) {
        if ((i & 1) != 0) {
            z = requestVerifyPurchaseWithIapkitResult.isValid;
        }
        if ((i & 2) != 0) {
            iapkitPurchaseState = requestVerifyPurchaseWithIapkitResult.state;
        }
        if ((i & 4) != 0) {
            iapStore = requestVerifyPurchaseWithIapkitResult.store;
        }
        return requestVerifyPurchaseWithIapkitResult.copy(z, iapkitPurchaseState, iapStore);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IapkitPurchaseState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IapStore getStore() {
        return this.store;
    }

    public final RequestVerifyPurchaseWithIapkitResult copy(boolean isValid, IapkitPurchaseState state, IapStore store) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(store, "store");
        return new RequestVerifyPurchaseWithIapkitResult(isValid, state, store);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestVerifyPurchaseWithIapkitResult)) {
            return false;
        }
        RequestVerifyPurchaseWithIapkitResult requestVerifyPurchaseWithIapkitResult = (RequestVerifyPurchaseWithIapkitResult) other;
        return this.isValid == requestVerifyPurchaseWithIapkitResult.isValid && this.state == requestVerifyPurchaseWithIapkitResult.state && this.store == requestVerifyPurchaseWithIapkitResult.store;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isValid) * 31) + this.state.hashCode()) * 31) + this.store.hashCode();
    }

    public String toString() {
        return "RequestVerifyPurchaseWithIapkitResult(isValid=" + this.isValid + ", state=" + this.state + ", store=" + this.store + ")";
    }

    public RequestVerifyPurchaseWithIapkitResult(boolean z, IapkitPurchaseState state, IapStore store) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(store, "store");
        this.isValid = z;
        this.state = state;
        this.store = store;
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public final IapkitPurchaseState getState() {
        return this.state;
    }

    public final IapStore getStore() {
        return this.store;
    }

    public final IapkitProductClientPayload getClientPayload() {
        return this.clientPayload;
    }

    public final String getProductId() {
        return this.productId;
    }

    public /* synthetic */ RequestVerifyPurchaseWithIapkitResult(boolean z, IapkitPurchaseState iapkitPurchaseState, IapStore iapStore, IapkitProductClientPayload iapkitProductClientPayload, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, iapkitPurchaseState, iapStore, iapkitProductClientPayload, (i & 16) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RequestVerifyPurchaseWithIapkitResult(boolean z, IapkitPurchaseState state, IapStore store, IapkitProductClientPayload iapkitProductClientPayload, String str) {
        this(z, state, store);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(store, "store");
        this.clientPayload = iapkitProductClientPayload;
        this.productId = str;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitResult$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitResult;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RequestVerifyPurchaseWithIapkitResult fromJson(Map<String, ? extends Object> json) {
            Object objM4249constructorimpl;
            Object objM4249constructorimpl2;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("isValid");
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Object obj2 = json.get(ServerProtocol.DIALOG_PARAM_STATE);
                String str = obj2 instanceof String ? (String) obj2 : null;
                objM4249constructorimpl = Result.m4249constructorimpl(str != null ? IapkitPurchaseState.INSTANCE.fromJson(str) : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                objM4249constructorimpl = null;
            }
            IapkitPurchaseState iapkitPurchaseState = (IapkitPurchaseState) objM4249constructorimpl;
            if (iapkitPurchaseState == null) {
                iapkitPurchaseState = IapkitPurchaseState.Unknown;
            }
            IapkitPurchaseState iapkitPurchaseState2 = iapkitPurchaseState;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                Object obj3 = json.get("store");
                String str2 = obj3 instanceof String ? (String) obj3 : null;
                objM4249constructorimpl2 = Result.m4249constructorimpl(str2 != null ? IapStore.INSTANCE.fromJson(str2) : null);
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl2)) {
                objM4249constructorimpl2 = null;
            }
            IapStore iapStore = (IapStore) objM4249constructorimpl2;
            if (iapStore == null) {
                iapStore = IapStore.Unknown;
            }
            IapStore iapStore2 = iapStore;
            Object obj4 = json.get("clientPayload");
            Map<String, ? extends Object> map = obj4 instanceof Map ? (Map) obj4 : null;
            IapkitProductClientPayload iapkitProductClientPayloadFromJson = map != null ? IapkitProductClientPayload.INSTANCE.fromJson(map) : null;
            Object obj5 = json.get("productId");
            return new RequestVerifyPurchaseWithIapkitResult(zBooleanValue, iapkitPurchaseState2, iapStore2, iapkitProductClientPayloadFromJson, obj5 instanceof String ? (String) obj5 : null);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("__typename", "RequestVerifyPurchaseWithIapkitResult");
        pairArr[1] = TuplesKt.to("store", this.store.toJson());
        pairArr[2] = TuplesKt.to("isValid", Boolean.valueOf(this.isValid));
        pairArr[3] = TuplesKt.to(ServerProtocol.DIALOG_PARAM_STATE, this.state.toJson());
        pairArr[4] = TuplesKt.to("productId", this.productId);
        IapkitProductClientPayload iapkitProductClientPayload = this.clientPayload;
        pairArr[5] = TuplesKt.to("clientPayload", iapkitProductClientPayload != null ? iapkitProductClientPayload.toJson() : null);
        return MapsKt.mapOf(pairArr);
    }
}
