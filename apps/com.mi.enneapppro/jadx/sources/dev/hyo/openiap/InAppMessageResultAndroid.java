package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Ldev/hyo/openiap/InAppMessageResultAndroid;", "", "purchaseToken", "", "responseCode", "Ldev/hyo/openiap/InAppMessageResponseCodeAndroid;", "<init>", "(Ljava/lang/String;Ldev/hyo/openiap/InAppMessageResponseCodeAndroid;)V", "getPurchaseToken", "()Ljava/lang/String;", InAppPurchaseConstants.METHOD_GET_RESPONSE_CODE, "()Ldev/hyo/openiap/InAppMessageResponseCodeAndroid;", "toJson", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InAppMessageResultAndroid {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String purchaseToken;
    private final InAppMessageResponseCodeAndroid responseCode;

    public static /* synthetic */ InAppMessageResultAndroid copy$default(InAppMessageResultAndroid inAppMessageResultAndroid, String str, InAppMessageResponseCodeAndroid inAppMessageResponseCodeAndroid, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inAppMessageResultAndroid.purchaseToken;
        }
        if ((i & 2) != 0) {
            inAppMessageResponseCodeAndroid = inAppMessageResultAndroid.responseCode;
        }
        return inAppMessageResultAndroid.copy(str, inAppMessageResponseCodeAndroid);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InAppMessageResponseCodeAndroid getResponseCode() {
        return this.responseCode;
    }

    public final InAppMessageResultAndroid copy(String purchaseToken, InAppMessageResponseCodeAndroid responseCode) {
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        return new InAppMessageResultAndroid(purchaseToken, responseCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InAppMessageResultAndroid)) {
            return false;
        }
        InAppMessageResultAndroid inAppMessageResultAndroid = (InAppMessageResultAndroid) other;
        return Intrinsics.areEqual(this.purchaseToken, inAppMessageResultAndroid.purchaseToken) && this.responseCode == inAppMessageResultAndroid.responseCode;
    }

    public int hashCode() {
        String str = this.purchaseToken;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.responseCode.hashCode();
    }

    public String toString() {
        return "InAppMessageResultAndroid(purchaseToken=" + this.purchaseToken + ", responseCode=" + this.responseCode + ")";
    }

    public InAppMessageResultAndroid(String str, InAppMessageResponseCodeAndroid responseCode) {
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        this.purchaseToken = str;
        this.responseCode = responseCode;
    }

    public /* synthetic */ InAppMessageResultAndroid(String str, InAppMessageResponseCodeAndroid inAppMessageResponseCodeAndroid, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, inAppMessageResponseCodeAndroid);
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final InAppMessageResponseCodeAndroid getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/InAppMessageResultAndroid$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/InAppMessageResultAndroid;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InAppMessageResultAndroid fromJson(Map<String, ? extends Object> json) {
            InAppMessageResponseCodeAndroid inAppMessageResponseCodeAndroidFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("purchaseToken");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = json.get("responseCode");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null || (inAppMessageResponseCodeAndroidFromJson = InAppMessageResponseCodeAndroid.INSTANCE.fromJson(str2)) == null) {
                inAppMessageResponseCodeAndroidFromJson = InAppMessageResponseCodeAndroid.NoActionNeeded;
            }
            return new InAppMessageResultAndroid(str, inAppMessageResponseCodeAndroidFromJson);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("__typename", "InAppMessageResultAndroid"), TuplesKt.to("purchaseToken", this.purchaseToken), TuplesKt.to("responseCode", this.responseCode.toJson()));
    }
}
