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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, d2 = {"Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAmazonProps;", "", "receiptId", "", "sandbox", "", "userId", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getReceiptId", "()Ljava/lang/String;", "getSandbox", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUserId", "toJson", "", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAmazonProps;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RequestVerifyPurchaseWithIapkitAmazonProps {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String receiptId;
    private final Boolean sandbox;
    private final String userId;

    public static /* synthetic */ RequestVerifyPurchaseWithIapkitAmazonProps copy$default(RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonProps, String str, Boolean bool, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = requestVerifyPurchaseWithIapkitAmazonProps.receiptId;
        }
        if ((i & 2) != 0) {
            bool = requestVerifyPurchaseWithIapkitAmazonProps.sandbox;
        }
        if ((i & 4) != 0) {
            str2 = requestVerifyPurchaseWithIapkitAmazonProps.userId;
        }
        return requestVerifyPurchaseWithIapkitAmazonProps.copy(str, bool, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReceiptId() {
        return this.receiptId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getSandbox() {
        return this.sandbox;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final RequestVerifyPurchaseWithIapkitAmazonProps copy(String receiptId, Boolean sandbox, String userId) {
        Intrinsics.checkNotNullParameter(receiptId, "receiptId");
        return new RequestVerifyPurchaseWithIapkitAmazonProps(receiptId, sandbox, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestVerifyPurchaseWithIapkitAmazonProps)) {
            return false;
        }
        RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonProps = (RequestVerifyPurchaseWithIapkitAmazonProps) other;
        return Intrinsics.areEqual(this.receiptId, requestVerifyPurchaseWithIapkitAmazonProps.receiptId) && Intrinsics.areEqual(this.sandbox, requestVerifyPurchaseWithIapkitAmazonProps.sandbox) && Intrinsics.areEqual(this.userId, requestVerifyPurchaseWithIapkitAmazonProps.userId);
    }

    public int hashCode() {
        int iHashCode = this.receiptId.hashCode() * 31;
        Boolean bool = this.sandbox;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.userId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "RequestVerifyPurchaseWithIapkitAmazonProps(receiptId=" + this.receiptId + ", sandbox=" + this.sandbox + ", userId=" + this.userId + ")";
    }

    public RequestVerifyPurchaseWithIapkitAmazonProps(String receiptId, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(receiptId, "receiptId");
        this.receiptId = receiptId;
        this.sandbox = bool;
        this.userId = str;
    }

    public /* synthetic */ RequestVerifyPurchaseWithIapkitAmazonProps(String str, Boolean bool, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : str2);
    }

    public final String getReceiptId() {
        return this.receiptId;
    }

    public final Boolean getSandbox() {
        return this.sandbox;
    }

    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAmazonProps$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAmazonProps;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RequestVerifyPurchaseWithIapkitAmazonProps fromJson(Map<String, ? extends Object> json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("receiptId");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = json.get("sandbox");
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            Object obj3 = json.get("userId");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (str == null) {
                return null;
            }
            return new RequestVerifyPurchaseWithIapkitAmazonProps(str, bool, str2);
        }
    }

    public final Map<String, Object> toJson() {
        return MapsKt.mapOf(TuplesKt.to("receiptId", this.receiptId), TuplesKt.to("sandbox", this.sandbox), TuplesKt.to("userId", this.userId));
    }
}
