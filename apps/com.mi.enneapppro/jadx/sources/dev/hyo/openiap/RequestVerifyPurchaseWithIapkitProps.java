package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0001*BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBO\b\u0016\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010%\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R$\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitProps;", "", "amazon", "Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAmazonProps;", "apiKey", "", "apple", "Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAppleProps;", "baseUrl", "google", "Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitGoogleProps;", "<init>", "(Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAmazonProps;Ljava/lang/String;Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAppleProps;Ljava/lang/String;Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitGoogleProps;)V", "includeClientPayload", "", "(Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAmazonProps;Ljava/lang/String;Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAppleProps;Ljava/lang/String;Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitGoogleProps;Ljava/lang/Boolean;)V", "getAmazon", "()Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAmazonProps;", "getApiKey", "()Ljava/lang/String;", "getApple", "()Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitAppleProps;", "getBaseUrl", "getGoogle", "()Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitGoogleProps;", "value", "getIncludeClientPayload", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "toJson", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RequestVerifyPurchaseWithIapkitProps {
    private final RequestVerifyPurchaseWithIapkitAmazonProps amazon;
    private final String apiKey;
    private final RequestVerifyPurchaseWithIapkitAppleProps apple;
    private final String baseUrl;
    private final RequestVerifyPurchaseWithIapkitGoogleProps google;
    private Boolean includeClientPayload;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public RequestVerifyPurchaseWithIapkitProps() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ RequestVerifyPurchaseWithIapkitProps copy$default(RequestVerifyPurchaseWithIapkitProps requestVerifyPurchaseWithIapkitProps, RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonProps, String str, RequestVerifyPurchaseWithIapkitAppleProps requestVerifyPurchaseWithIapkitAppleProps, String str2, RequestVerifyPurchaseWithIapkitGoogleProps requestVerifyPurchaseWithIapkitGoogleProps, int i, Object obj) {
        if ((i & 1) != 0) {
            requestVerifyPurchaseWithIapkitAmazonProps = requestVerifyPurchaseWithIapkitProps.amazon;
        }
        if ((i & 2) != 0) {
            str = requestVerifyPurchaseWithIapkitProps.apiKey;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            requestVerifyPurchaseWithIapkitAppleProps = requestVerifyPurchaseWithIapkitProps.apple;
        }
        RequestVerifyPurchaseWithIapkitAppleProps requestVerifyPurchaseWithIapkitAppleProps2 = requestVerifyPurchaseWithIapkitAppleProps;
        if ((i & 8) != 0) {
            str2 = requestVerifyPurchaseWithIapkitProps.baseUrl;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            requestVerifyPurchaseWithIapkitGoogleProps = requestVerifyPurchaseWithIapkitProps.google;
        }
        return requestVerifyPurchaseWithIapkitProps.copy(requestVerifyPurchaseWithIapkitAmazonProps, str3, requestVerifyPurchaseWithIapkitAppleProps2, str4, requestVerifyPurchaseWithIapkitGoogleProps);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RequestVerifyPurchaseWithIapkitAmazonProps getAmazon() {
        return this.amazon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RequestVerifyPurchaseWithIapkitAppleProps getApple() {
        return this.apple;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RequestVerifyPurchaseWithIapkitGoogleProps getGoogle() {
        return this.google;
    }

    public final RequestVerifyPurchaseWithIapkitProps copy(RequestVerifyPurchaseWithIapkitAmazonProps amazon, String apiKey, RequestVerifyPurchaseWithIapkitAppleProps apple, String baseUrl, RequestVerifyPurchaseWithIapkitGoogleProps google) {
        return new RequestVerifyPurchaseWithIapkitProps(amazon, apiKey, apple, baseUrl, google);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestVerifyPurchaseWithIapkitProps)) {
            return false;
        }
        RequestVerifyPurchaseWithIapkitProps requestVerifyPurchaseWithIapkitProps = (RequestVerifyPurchaseWithIapkitProps) other;
        return Intrinsics.areEqual(this.amazon, requestVerifyPurchaseWithIapkitProps.amazon) && Intrinsics.areEqual(this.apiKey, requestVerifyPurchaseWithIapkitProps.apiKey) && Intrinsics.areEqual(this.apple, requestVerifyPurchaseWithIapkitProps.apple) && Intrinsics.areEqual(this.baseUrl, requestVerifyPurchaseWithIapkitProps.baseUrl) && Intrinsics.areEqual(this.google, requestVerifyPurchaseWithIapkitProps.google);
    }

    public int hashCode() {
        RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonProps = this.amazon;
        int iHashCode = (requestVerifyPurchaseWithIapkitAmazonProps == null ? 0 : requestVerifyPurchaseWithIapkitAmazonProps.hashCode()) * 31;
        String str = this.apiKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        RequestVerifyPurchaseWithIapkitAppleProps requestVerifyPurchaseWithIapkitAppleProps = this.apple;
        int iHashCode3 = (iHashCode2 + (requestVerifyPurchaseWithIapkitAppleProps == null ? 0 : requestVerifyPurchaseWithIapkitAppleProps.hashCode())) * 31;
        String str2 = this.baseUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        RequestVerifyPurchaseWithIapkitGoogleProps requestVerifyPurchaseWithIapkitGoogleProps = this.google;
        return iHashCode4 + (requestVerifyPurchaseWithIapkitGoogleProps != null ? requestVerifyPurchaseWithIapkitGoogleProps.hashCode() : 0);
    }

    public String toString() {
        return "RequestVerifyPurchaseWithIapkitProps(amazon=" + this.amazon + ", apiKey=" + this.apiKey + ", apple=" + this.apple + ", baseUrl=" + this.baseUrl + ", google=" + this.google + ")";
    }

    public RequestVerifyPurchaseWithIapkitProps(RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonProps, String str, RequestVerifyPurchaseWithIapkitAppleProps requestVerifyPurchaseWithIapkitAppleProps, String str2, RequestVerifyPurchaseWithIapkitGoogleProps requestVerifyPurchaseWithIapkitGoogleProps) {
        this.amazon = requestVerifyPurchaseWithIapkitAmazonProps;
        this.apiKey = str;
        this.apple = requestVerifyPurchaseWithIapkitAppleProps;
        this.baseUrl = str2;
        this.google = requestVerifyPurchaseWithIapkitGoogleProps;
    }

    public /* synthetic */ RequestVerifyPurchaseWithIapkitProps(RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonProps, String str, RequestVerifyPurchaseWithIapkitAppleProps requestVerifyPurchaseWithIapkitAppleProps, String str2, RequestVerifyPurchaseWithIapkitGoogleProps requestVerifyPurchaseWithIapkitGoogleProps, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : requestVerifyPurchaseWithIapkitAmazonProps, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : requestVerifyPurchaseWithIapkitAppleProps, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : requestVerifyPurchaseWithIapkitGoogleProps);
    }

    public final RequestVerifyPurchaseWithIapkitAmazonProps getAmazon() {
        return this.amazon;
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final RequestVerifyPurchaseWithIapkitAppleProps getApple() {
        return this.apple;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final RequestVerifyPurchaseWithIapkitGoogleProps getGoogle() {
        return this.google;
    }

    public final Boolean getIncludeClientPayload() {
        return this.includeClientPayload;
    }

    public /* synthetic */ RequestVerifyPurchaseWithIapkitProps(RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonProps, String str, RequestVerifyPurchaseWithIapkitAppleProps requestVerifyPurchaseWithIapkitAppleProps, String str2, RequestVerifyPurchaseWithIapkitGoogleProps requestVerifyPurchaseWithIapkitGoogleProps, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : requestVerifyPurchaseWithIapkitAmazonProps, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : requestVerifyPurchaseWithIapkitAppleProps, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : requestVerifyPurchaseWithIapkitGoogleProps, bool);
    }

    public RequestVerifyPurchaseWithIapkitProps(RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonProps, String str, RequestVerifyPurchaseWithIapkitAppleProps requestVerifyPurchaseWithIapkitAppleProps, String str2, RequestVerifyPurchaseWithIapkitGoogleProps requestVerifyPurchaseWithIapkitGoogleProps, Boolean bool) {
        this(requestVerifyPurchaseWithIapkitAmazonProps, str, requestVerifyPurchaseWithIapkitAppleProps, str2, requestVerifyPurchaseWithIapkitGoogleProps);
        this.includeClientPayload = bool;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitProps$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/RequestVerifyPurchaseWithIapkitProps;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RequestVerifyPurchaseWithIapkitProps fromJson(Map<String, ? extends Object> json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("amazon");
            Map<String, ? extends Object> map = obj instanceof Map ? (Map) obj : null;
            RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonPropsFromJson = map != null ? RequestVerifyPurchaseWithIapkitAmazonProps.INSTANCE.fromJson(map) : null;
            Object obj2 = json.get("apiKey");
            String str = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = json.get("apple");
            Map<String, ? extends Object> map2 = obj3 instanceof Map ? (Map) obj3 : null;
            RequestVerifyPurchaseWithIapkitAppleProps requestVerifyPurchaseWithIapkitApplePropsFromJson = map2 != null ? RequestVerifyPurchaseWithIapkitAppleProps.INSTANCE.fromJson(map2) : null;
            Object obj4 = json.get("baseUrl");
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            Object obj5 = json.get("google");
            Map<String, ? extends Object> map3 = obj5 instanceof Map ? (Map) obj5 : null;
            RequestVerifyPurchaseWithIapkitGoogleProps requestVerifyPurchaseWithIapkitGooglePropsFromJson = map3 != null ? RequestVerifyPurchaseWithIapkitGoogleProps.INSTANCE.fromJson(map3) : null;
            Object obj6 = json.get("includeClientPayload");
            return new RequestVerifyPurchaseWithIapkitProps(requestVerifyPurchaseWithIapkitAmazonPropsFromJson, str, requestVerifyPurchaseWithIapkitApplePropsFromJson, str2, requestVerifyPurchaseWithIapkitGooglePropsFromJson, obj6 instanceof Boolean ? (Boolean) obj6 : null);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("apiKey", this.apiKey);
        pairArr[1] = TuplesKt.to("baseUrl", this.baseUrl);
        pairArr[2] = TuplesKt.to("includeClientPayload", this.includeClientPayload);
        RequestVerifyPurchaseWithIapkitAppleProps requestVerifyPurchaseWithIapkitAppleProps = this.apple;
        pairArr[3] = TuplesKt.to("apple", requestVerifyPurchaseWithIapkitAppleProps != null ? requestVerifyPurchaseWithIapkitAppleProps.toJson() : null);
        RequestVerifyPurchaseWithIapkitGoogleProps requestVerifyPurchaseWithIapkitGoogleProps = this.google;
        pairArr[4] = TuplesKt.to("google", requestVerifyPurchaseWithIapkitGoogleProps != null ? requestVerifyPurchaseWithIapkitGoogleProps.toJson() : null);
        RequestVerifyPurchaseWithIapkitAmazonProps requestVerifyPurchaseWithIapkitAmazonProps = this.amazon;
        pairArr[5] = TuplesKt.to("amazon", requestVerifyPurchaseWithIapkitAmazonProps != null ? requestVerifyPurchaseWithIapkitAmazonProps.toJson() : null);
        return MapsKt.mapOf(pairArr);
    }
}
