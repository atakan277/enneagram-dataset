package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroPurchaseResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 42\u00020\u0001:\u00014Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010#\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010%\u001a\u00020&H\u0016J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00100\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0086\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00102J\t\u00103\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R \u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\r\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00065"}, d2 = {"Lcom/margelo/nitro/iap/NitroPurchaseResult;", "", "responseCode", "", "debugMessage", "", "code", "message", "purchaseToken", "productId", InAppPurchaseConstants.PRODUCT_IDS, "", "productType", "isEmptyProductList", "", "subResponseCodeAndroid", "Lcom/margelo/nitro/iap/SubResponseCodeAndroid;", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/margelo/nitro/iap/SubResponseCodeAndroid;)V", InAppPurchaseConstants.METHOD_GET_RESPONSE_CODE, "()D", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "getCode", "getMessage", "getPurchaseToken", "getProductId", "getProductIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getProductType", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSubResponseCodeAndroid", "()Lcom/margelo/nitro/iap/SubResponseCodeAndroid;", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/margelo/nitro/iap/SubResponseCodeAndroid;)Lcom/margelo/nitro/iap/NitroPurchaseResult;", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroPurchaseResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String code;
    private final String debugMessage;
    private final Boolean isEmptyProductList;
    private final String message;
    private final String productId;
    private final String[] productIds;
    private final String productType;
    private final String purchaseToken;
    private final double responseCode;
    private final SubResponseCodeAndroid subResponseCodeAndroid;

    @JvmStatic
    private static final NitroPurchaseResult fromCpp(double d, String str, String str2, String str3, String str4, String str5, String[] strArr, String str6, Boolean bool, SubResponseCodeAndroid subResponseCodeAndroid) {
        return INSTANCE.fromCpp(d, str, str2, str3, str4, str5, strArr, str6, bool, subResponseCodeAndroid);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SubResponseCodeAndroid getSubResponseCodeAndroid() {
        return this.subResponseCodeAndroid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDebugMessage() {
        return this.debugMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String[] getProductIds() {
        return this.productIds;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsEmptyProductList() {
        return this.isEmptyProductList;
    }

    public final NitroPurchaseResult copy(double responseCode, String debugMessage, String code, String message, String purchaseToken, String productId, String[] productIds, String productType, Boolean isEmptyProductList, SubResponseCodeAndroid subResponseCodeAndroid) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        return new NitroPurchaseResult(responseCode, debugMessage, code, message, purchaseToken, productId, productIds, productType, isEmptyProductList, subResponseCodeAndroid);
    }

    public String toString() {
        return "NitroPurchaseResult(responseCode=" + this.responseCode + ", debugMessage=" + this.debugMessage + ", code=" + this.code + ", message=" + this.message + ", purchaseToken=" + this.purchaseToken + ", productId=" + this.productId + ", productIds=" + Arrays.toString(this.productIds) + ", productType=" + this.productType + ", isEmptyProductList=" + this.isEmptyProductList + ", subResponseCodeAndroid=" + this.subResponseCodeAndroid + ")";
    }

    public NitroPurchaseResult(double d, String str, String code, String message, String str2, String str3, String[] strArr, String str4, Boolean bool, SubResponseCodeAndroid subResponseCodeAndroid) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        this.responseCode = d;
        this.debugMessage = str;
        this.code = code;
        this.message = message;
        this.purchaseToken = str2;
        this.productId = str3;
        this.productIds = strArr;
        this.productType = str4;
        this.isEmptyProductList = bool;
        this.subResponseCodeAndroid = subResponseCodeAndroid;
    }

    public final double getResponseCode() {
        return this.responseCode;
    }

    public final String getDebugMessage() {
        return this.debugMessage;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String[] getProductIds() {
        return this.productIds;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final Boolean isEmptyProductList() {
        return this.isEmptyProductList;
    }

    public final SubResponseCodeAndroid getSubResponseCodeAndroid() {
        return this.subResponseCodeAndroid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroPurchaseResult)) {
            return false;
        }
        NitroPurchaseResult nitroPurchaseResult = (NitroPurchaseResult) other;
        return Objects.deepEquals(Double.valueOf(this.responseCode), Double.valueOf(nitroPurchaseResult.responseCode)) && Objects.deepEquals(this.debugMessage, nitroPurchaseResult.debugMessage) && Objects.deepEquals(this.code, nitroPurchaseResult.code) && Objects.deepEquals(this.message, nitroPurchaseResult.message) && Objects.deepEquals(this.purchaseToken, nitroPurchaseResult.purchaseToken) && Objects.deepEquals(this.productId, nitroPurchaseResult.productId) && Objects.deepEquals(this.productIds, nitroPurchaseResult.productIds) && Objects.deepEquals(this.productType, nitroPurchaseResult.productType) && Objects.deepEquals(this.isEmptyProductList, nitroPurchaseResult.isEmptyProductList) && Objects.deepEquals(this.subResponseCodeAndroid, nitroPurchaseResult.subResponseCodeAndroid);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{Double.valueOf(this.responseCode), this.debugMessage, this.code, this.message, this.purchaseToken, this.productId, this.productIds, this.productType, this.isEmptyProductList, this.subResponseCodeAndroid});
    }

    /* JADX INFO: compiled from: NitroPurchaseResult.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jq\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/margelo/nitro/iap/NitroPurchaseResult$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroPurchaseResult;", "responseCode", "", "debugMessage", "", "code", "message", "purchaseToken", "productId", InAppPurchaseConstants.PRODUCT_IDS, "", "productType", "isEmptyProductList", "", "subResponseCodeAndroid", "Lcom/margelo/nitro/iap/SubResponseCodeAndroid;", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/margelo/nitro/iap/SubResponseCodeAndroid;)Lcom/margelo/nitro/iap/NitroPurchaseResult;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroPurchaseResult fromCpp(double responseCode, String debugMessage, String code, String message, String purchaseToken, String productId, String[] productIds, String productType, Boolean isEmptyProductList, SubResponseCodeAndroid subResponseCodeAndroid) {
            return new NitroPurchaseResult(responseCode, debugMessage, code, message, purchaseToken, productId, productIds, productType, isEmptyProductList, subResponseCodeAndroid);
        }
    }
}
