package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.List;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\b\u0010\b\u0087\b\u0018\u0000 52\u00020\u0001:\u00015Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bq\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000f\u0010\u0013J\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010&J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010 Jp\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u000eHÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0006\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00066"}, d2 = {"Ldev/hyo/openiap/PurchaseError;", "", "code", "Ldev/hyo/openiap/ErrorCode;", "debugMessage", "", "isEmptyProductList", "", "message", "productId", InAppPurchaseConstants.PRODUCT_IDS, "", "productType", "responseCode", "", "<init>", "(Ldev/hyo/openiap/ErrorCode;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "subResponseCodeAndroid", "Ldev/hyo/openiap/SubResponseCodeAndroid;", "(Ldev/hyo/openiap/ErrorCode;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ldev/hyo/openiap/SubResponseCodeAndroid;)V", "getCode", "()Ldev/hyo/openiap/ErrorCode;", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMessage", "getProductId", "getProductIds", "()Ljava/util/List;", "getProductType", InAppPurchaseConstants.METHOD_GET_RESPONSE_CODE, "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "value", "getSubResponseCodeAndroid", "()Ldev/hyo/openiap/SubResponseCodeAndroid;", "toJson", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ldev/hyo/openiap/ErrorCode;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Ldev/hyo/openiap/PurchaseError;", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PurchaseError {
    private final ErrorCode code;
    private final String debugMessage;
    private final Boolean isEmptyProductList;
    private final String message;
    private final String productId;
    private final List<String> productIds;
    private final String productType;
    private final Integer responseCode;
    private SubResponseCodeAndroid subResponseCodeAndroid;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorCode getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDebugMessage() {
        return this.debugMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsEmptyProductList() {
        return this.isEmptyProductList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public final List<String> component6() {
        return this.productIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final PurchaseError copy(ErrorCode code, String debugMessage, Boolean isEmptyProductList, String message, String productId, List<String> productIds, String productType, Integer responseCode) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        return new PurchaseError(code, debugMessage, isEmptyProductList, message, productId, productIds, productType, responseCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseError)) {
            return false;
        }
        PurchaseError purchaseError = (PurchaseError) other;
        return this.code == purchaseError.code && Intrinsics.areEqual(this.debugMessage, purchaseError.debugMessage) && Intrinsics.areEqual(this.isEmptyProductList, purchaseError.isEmptyProductList) && Intrinsics.areEqual(this.message, purchaseError.message) && Intrinsics.areEqual(this.productId, purchaseError.productId) && Intrinsics.areEqual(this.productIds, purchaseError.productIds) && Intrinsics.areEqual(this.productType, purchaseError.productType) && Intrinsics.areEqual(this.responseCode, purchaseError.responseCode);
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        String str = this.debugMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isEmptyProductList;
        int iHashCode3 = (((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + this.message.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.productIds;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.productType;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.responseCode;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PurchaseError(code=" + this.code + ", debugMessage=" + this.debugMessage + ", isEmptyProductList=" + this.isEmptyProductList + ", message=" + this.message + ", productId=" + this.productId + ", productIds=" + this.productIds + ", productType=" + this.productType + ", responseCode=" + this.responseCode + ")";
    }

    public PurchaseError(ErrorCode code, String str, Boolean bool, String message, String str2, List<String> list, String str3, Integer num) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = code;
        this.debugMessage = str;
        this.isEmptyProductList = bool;
        this.message = message;
        this.productId = str2;
        this.productIds = list;
        this.productType = str3;
        this.responseCode = num;
    }

    public /* synthetic */ PurchaseError(ErrorCode errorCode, String str, Boolean bool, String str2, String str3, List list, String str4, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(errorCode, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : bool, str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : num);
    }

    public final ErrorCode getCode() {
        return this.code;
    }

    public final String getDebugMessage() {
        return this.debugMessage;
    }

    public final Boolean isEmptyProductList() {
        return this.isEmptyProductList;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final List<String> getProductIds() {
        return this.productIds;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final SubResponseCodeAndroid getSubResponseCodeAndroid() {
        return this.subResponseCodeAndroid;
    }

    public /* synthetic */ PurchaseError(ErrorCode errorCode, String str, Boolean bool, String str2, String str3, List list, String str4, Integer num, SubResponseCodeAndroid subResponseCodeAndroid, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(errorCode, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : bool, str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : num, subResponseCodeAndroid);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PurchaseError(ErrorCode code, String str, Boolean bool, String message, String str2, List<String> list, String str3, Integer num, SubResponseCodeAndroid subResponseCodeAndroid) {
        this(code, str, bool, message, str2, list, str3, num);
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        this.subResponseCodeAndroid = subResponseCodeAndroid;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/PurchaseError$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/PurchaseError;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PurchaseError fromJson(Map<String, ? extends Object> json) {
            Object objM4249constructorimpl;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Object obj = json.get("code");
                String str = obj instanceof String ? (String) obj : null;
                objM4249constructorimpl = Result.m4249constructorimpl(str != null ? ErrorCode.INSTANCE.fromJson(str) : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                objM4249constructorimpl = null;
            }
            ErrorCode errorCode = (ErrorCode) objM4249constructorimpl;
            if (errorCode == null) {
                errorCode = ErrorCode.Unknown;
            }
            ErrorCode errorCode2 = errorCode;
            Object obj2 = json.get("debugMessage");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = json.get("isEmptyProductList");
            Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
            Object obj4 = json.get("message");
            String str3 = obj4 instanceof String ? (String) obj4 : null;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = str3;
            Object obj5 = json.get("productId");
            String str5 = obj5 instanceof String ? (String) obj5 : null;
            Object obj6 = json.get(InAppPurchaseConstants.PRODUCT_IDS);
            List list = obj6 instanceof List ? (List) obj6 : null;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj7 : list) {
                    String str6 = obj7 instanceof String ? (String) obj7 : null;
                    if (str6 != null) {
                        arrayList2.add(str6);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            Object obj8 = json.get("productType");
            String str7 = obj8 instanceof String ? (String) obj8 : null;
            Object obj9 = json.get("responseCode");
            Number number = obj9 instanceof Number ? (Number) obj9 : null;
            Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
            Object obj10 = json.get("subResponseCodeAndroid");
            String str8 = obj10 instanceof String ? (String) obj10 : null;
            return new PurchaseError(errorCode2, str2, bool, str4, str5, arrayList, str7, numValueOf, str8 != null ? SubResponseCodeAndroid.INSTANCE.fromJson(str8) : null);
        }
    }

    public final Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("__typename", "PurchaseError");
        pairArr[1] = TuplesKt.to("code", this.code.toJson());
        pairArr[2] = TuplesKt.to("message", this.message);
        pairArr[3] = TuplesKt.to("productId", this.productId);
        pairArr[4] = TuplesKt.to("debugMessage", this.debugMessage);
        pairArr[5] = TuplesKt.to("responseCode", this.responseCode);
        SubResponseCodeAndroid subResponseCodeAndroid = this.subResponseCodeAndroid;
        pairArr[6] = TuplesKt.to("subResponseCodeAndroid", subResponseCodeAndroid != null ? subResponseCodeAndroid.toJson() : null);
        pairArr[7] = TuplesKt.to(InAppPurchaseConstants.PRODUCT_IDS, this.productIds);
        pairArr[8] = TuplesKt.to("productType", this.productType);
        pairArr[9] = TuplesKt.to("isEmptyProductList", this.isEmptyProductList);
        return MapsKt.mapOf(pairArr);
    }
}
