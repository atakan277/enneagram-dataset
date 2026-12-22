package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.NativeProtocol;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenIapError.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 =2\u00060\u0001j\u0002`\u0002:#\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\b\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b\u0015J\u0016\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0016R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\bR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\b\u0082\u0001\">?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_¨\u0006`"}, d2 = {"Ldev/hyo/openiap/OpenIapError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "code", "", "getCode", "()Ljava/lang/String;", "message", "getMessage", "value", "Ldev/hyo/openiap/SubResponseCodeAndroid;", "subResponseCode", "getSubResponseCode", "()Ldev/hyo/openiap/SubResponseCodeAndroid;", "withSubResponseCode", "withSubResponseCode$openiap_playRelease", "requestProductId", "getRequestProductId$openiap_playRelease", "withProductId", "withProductId$openiap_playRelease", "debugMessage", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "toJSON", "", "", "ProductNotFound", "PurchaseFailed", "PurchaseCancelled", "PurchaseDeferred", "DeferredPurchase", "PaymentNotAllowed", "BillingError", "InvalidReceipt", "InvalidPurchaseVerification", "PurchaseVerificationFailed", NativeProtocol.ERROR_NETWORK_ERROR, "NetworkFailure", "VerificationFailed", "RestoreFailed", NativeProtocol.ERROR_UNKNOWN_ERROR, "NotPrepared", "InitConnection", "QueryProduct", "EmptySkuList", "SkuNotFound", "SkuOfferMismatch", "SkuOfferMismatchFailure", "MissingCurrentActivity", "UserCancelled", "ItemAlreadyOwned", "ItemNotOwned", "ServiceUnavailable", "BillingUnavailable", "ItemUnavailable", "DeveloperError", "FeatureNotSupported", "ServiceDisconnected", "ServiceTimeout", "AlternativeBillingUnavailable", "Companion", "Ldev/hyo/openiap/OpenIapError$AlternativeBillingUnavailable;", "Ldev/hyo/openiap/OpenIapError$BillingError;", "Ldev/hyo/openiap/OpenIapError$BillingUnavailable;", "Ldev/hyo/openiap/OpenIapError$DeferredPurchase;", "Ldev/hyo/openiap/OpenIapError$DeveloperError;", "Ldev/hyo/openiap/OpenIapError$EmptySkuList;", "Ldev/hyo/openiap/OpenIapError$FeatureNotSupported;", "Ldev/hyo/openiap/OpenIapError$InitConnection;", "Ldev/hyo/openiap/OpenIapError$InvalidPurchaseVerification;", "Ldev/hyo/openiap/OpenIapError$InvalidReceipt;", "Ldev/hyo/openiap/OpenIapError$ItemAlreadyOwned;", "Ldev/hyo/openiap/OpenIapError$ItemNotOwned;", "Ldev/hyo/openiap/OpenIapError$ItemUnavailable;", "Ldev/hyo/openiap/OpenIapError$MissingCurrentActivity;", "Ldev/hyo/openiap/OpenIapError$NetworkError;", "Ldev/hyo/openiap/OpenIapError$NetworkFailure;", "Ldev/hyo/openiap/OpenIapError$NotPrepared;", "Ldev/hyo/openiap/OpenIapError$PaymentNotAllowed;", "Ldev/hyo/openiap/OpenIapError$ProductNotFound;", "Ldev/hyo/openiap/OpenIapError$PurchaseCancelled;", "Ldev/hyo/openiap/OpenIapError$PurchaseDeferred;", "Ldev/hyo/openiap/OpenIapError$PurchaseFailed;", "Ldev/hyo/openiap/OpenIapError$PurchaseVerificationFailed;", "Ldev/hyo/openiap/OpenIapError$QueryProduct;", "Ldev/hyo/openiap/OpenIapError$RestoreFailed;", "Ldev/hyo/openiap/OpenIapError$ServiceDisconnected;", "Ldev/hyo/openiap/OpenIapError$ServiceTimeout;", "Ldev/hyo/openiap/OpenIapError$ServiceUnavailable;", "Ldev/hyo/openiap/OpenIapError$SkuNotFound;", "Ldev/hyo/openiap/OpenIapError$SkuOfferMismatch;", "Ldev/hyo/openiap/OpenIapError$SkuOfferMismatchFailure;", "Ldev/hyo/openiap/OpenIapError$UnknownError;", "Ldev/hyo/openiap/OpenIapError$UserCancelled;", "Ldev/hyo/openiap/OpenIapError$VerificationFailed;", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OpenIapError extends Exception {
    private final String debugMessage;
    private String requestProductId;
    private SubResponseCodeAndroid subResponseCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<Map<String, String>> defaultMessages$delegate = LazyKt.lazy(new Function0() { // from class: dev.hyo.openiap.OpenIapError$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OpenIapError.defaultMessages_delegate$lambda$3();
        }
    });

    public /* synthetic */ OpenIapError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getCode();

    @Override // java.lang.Throwable
    public abstract String getMessage();

    private OpenIapError() {
    }

    public final SubResponseCodeAndroid getSubResponseCode() {
        return this.subResponseCode;
    }

    public final OpenIapError withSubResponseCode$openiap_playRelease(SubResponseCodeAndroid value) {
        this.subResponseCode = value;
        return this;
    }

    /* JADX INFO: renamed from: getRequestProductId$openiap_playRelease, reason: from getter */
    public final String getRequestProductId() {
        return this.requestProductId;
    }

    public final OpenIapError withProductId$openiap_playRelease(String value) {
        this.requestProductId = value;
        return this;
    }

    public String getDebugMessage() {
        return this.debugMessage;
    }

    public Map<String, Object> toJSON() {
        String sku;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("code", INSTANCE.toCode(this));
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        mapCreateMapBuilder.put("message", message);
        mapCreateMapBuilder.put("platform", "android");
        mapCreateMapBuilder.put("debugMessage", getDebugMessage());
        SubResponseCodeAndroid subResponseCodeAndroid = this.subResponseCode;
        mapCreateMapBuilder.put("subResponseCodeAndroid", subResponseCodeAndroid != null ? subResponseCodeAndroid.toJson() : null);
        if (this instanceof ProductNotFound) {
            sku = ((ProductNotFound) this).getProductId();
        } else {
            sku = this instanceof SkuNotFound ? ((SkuNotFound) this).getSku() : this.requestProductId;
        }
        if (sku != null) {
            mapCreateMapBuilder.put("productId", sku);
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\b\n\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0010"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ProductNotFound;", "Ldev/hyo/openiap/OpenIapError;", "productId", "", "<init>", "(Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "CODE", "getCODE", "CODE$1", "code", "getCode", "message", "getMessage", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProductNotFound extends OpenIapError {
        public static final String MESSAGE = "Product not found";

        /* JADX INFO: renamed from: CODE$1, reason: from kotlin metadata */
        private final String CODE;
        private final String code;
        private final String message;
        private final String productId;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.SkuNotFound.getRawValue();

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductNotFound(String productId) {
            super(null);
            Intrinsics.checkNotNullParameter(productId, "productId");
            this.productId = productId;
            String rawValue = ErrorCode.SkuNotFound.getRawValue();
            this.CODE = rawValue;
            this.code = rawValue;
            this.message = MESSAGE;
        }

        public final String getProductId() {
            return this.productId;
        }

        public final String getCODE() {
            return this.CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ProductNotFound$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return ProductNotFound.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$PurchaseFailed;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PurchaseFailed extends OpenIapError {
        public static final String MESSAGE = "Purchase failed";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.PurchaseError.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public PurchaseFailed() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ PurchaseFailed copy$default(PurchaseFailed purchaseFailed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = purchaseFailed.debugMessage;
            }
            return purchaseFailed.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final PurchaseFailed copy(String debugMessage) {
            return new PurchaseFailed(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PurchaseFailed) && Intrinsics.areEqual(this.debugMessage, ((PurchaseFailed) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "PurchaseFailed(debugMessage=" + this.debugMessage + ")";
        }

        public PurchaseFailed(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ PurchaseFailed(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$PurchaseFailed$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return PurchaseFailed.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$PurchaseCancelled;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PurchaseCancelled extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final PurchaseCancelled INSTANCE = new PurchaseCancelled();
        public static final String MESSAGE = "Purchase was cancelled by the user";
        private static final String code;
        private static final String message;

        private PurchaseCancelled() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.UserCancelled.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = MESSAGE;
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$PurchaseDeferred;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PurchaseDeferred extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final PurchaseDeferred INSTANCE = new PurchaseDeferred();
        public static final String MESSAGE = "Purchase was deferred";
        private static final String code;
        private static final String message;

        private PurchaseDeferred() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.DeferredPayment.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = MESSAGE;
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0015"}, d2 = {"Ldev/hyo/openiap/OpenIapError$DeferredPurchase;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeferredPurchase extends OpenIapError {
        public static final int $stable = 8;
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX WARN: Multi-variable type inference failed */
        public DeferredPurchase() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ DeferredPurchase copy$default(DeferredPurchase deferredPurchase, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = deferredPurchase.debugMessage;
            }
            return deferredPurchase.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final DeferredPurchase copy(String debugMessage) {
            return new DeferredPurchase(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeferredPurchase) && Intrinsics.areEqual(this.debugMessage, ((DeferredPurchase) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "DeferredPurchase(debugMessage=" + this.debugMessage + ")";
        }

        public DeferredPurchase(String str) {
            super(null);
            this.debugMessage = str;
            this.code = PurchaseDeferred.INSTANCE.getCODE();
            this.message = PurchaseDeferred.MESSAGE;
        }

        public /* synthetic */ DeferredPurchase(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$PaymentNotAllowed;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PaymentNotAllowed extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final PaymentNotAllowed INSTANCE = new PaymentNotAllowed();
        public static final String MESSAGE = "Payment not allowed";
        private static final String code;
        private static final String message;

        private PaymentNotAllowed() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.UserError.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = MESSAGE;
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$BillingError;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BillingError extends OpenIapError {
        public static final String MESSAGE = "Billing error";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.ServiceError.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public BillingError() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ BillingError copy$default(BillingError billingError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = billingError.debugMessage;
            }
            return billingError.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final BillingError copy(String debugMessage) {
            return new BillingError(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BillingError) && Intrinsics.areEqual(this.debugMessage, ((BillingError) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "BillingError(debugMessage=" + this.debugMessage + ")";
        }

        public BillingError(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ BillingError(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$BillingError$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return BillingError.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Deprecated(message = "Use InvalidPurchaseVerification instead. Scheduled for removal in OpenIAP 3.0.", replaceWith = @ReplaceWith(expression = "InvalidPurchaseVerification", imports = {}))
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$InvalidReceipt;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidReceipt extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final InvalidReceipt INSTANCE = new InvalidReceipt();
        public static final String MESSAGE = "Purchase verification failed";
        private static final String code;
        private static final String message;

        private InvalidReceipt() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.PurchaseVerificationFailed.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = "Purchase verification failed";
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$InvalidPurchaseVerification;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvalidPurchaseVerification extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final InvalidPurchaseVerification INSTANCE = new InvalidPurchaseVerification();
        public static final String MESSAGE = "Purchase verification failed";
        private static final String code;
        private static final String message;

        private InvalidPurchaseVerification() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.PurchaseVerificationFailed.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = "Purchase verification failed";
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$PurchaseVerificationFailed;", "Ldev/hyo/openiap/OpenIapError;", "providerError", "", "<init>", "(Ljava/lang/String;)V", "getProviderError", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PurchaseVerificationFailed extends OpenIapError {
        private final String code;
        private final String message;
        private final String providerError;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.PurchaseVerificationFailed.getRawValue();

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PurchaseVerificationFailed(String providerError) {
            super(null);
            Intrinsics.checkNotNullParameter(providerError, "providerError");
            this.providerError = providerError;
            this.code = ErrorCode.PurchaseVerificationFailed.getRawValue();
            this.message = "Purchase verification failed: " + providerError;
        }

        public final String getProviderError() {
            return this.providerError;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ldev/hyo/openiap/OpenIapError$PurchaseVerificationFailed$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return PurchaseVerificationFailed.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$NetworkError;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "code", "getCode", "message", "getMessage", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NetworkError extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final NetworkError INSTANCE = new NetworkError();
        public static final String MESSAGE = "Network connection error";
        private static final String code;
        private static final String message;

        private NetworkError() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.NetworkError.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = MESSAGE;
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0015"}, d2 = {"Ldev/hyo/openiap/OpenIapError$NetworkFailure;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NetworkFailure extends OpenIapError {
        public static final int $stable = 8;
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX WARN: Multi-variable type inference failed */
        public NetworkFailure() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ NetworkFailure copy$default(NetworkFailure networkFailure, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = networkFailure.debugMessage;
            }
            return networkFailure.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final NetworkFailure copy(String debugMessage) {
            return new NetworkFailure(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NetworkFailure) && Intrinsics.areEqual(this.debugMessage, ((NetworkFailure) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "NetworkFailure(debugMessage=" + this.debugMessage + ")";
        }

        public NetworkFailure(String str) {
            super(null);
            this.debugMessage = str;
            this.code = NetworkError.INSTANCE.getCODE();
            this.message = NetworkError.MESSAGE;
        }

        public /* synthetic */ NetworkFailure(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$VerificationFailed;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VerificationFailed extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final VerificationFailed INSTANCE = new VerificationFailed();
        public static final String MESSAGE = "Verification failed";
        private static final String code;
        private static final String message;

        private VerificationFailed() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.TransactionValidationFailed.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = MESSAGE;
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$RestoreFailed;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RestoreFailed extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final RestoreFailed INSTANCE = new RestoreFailed();
        public static final String MESSAGE = "Restore failed";
        private static final String code;
        private static final String message;

        private RestoreFailed() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.SyncError.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = MESSAGE;
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$UnknownError;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UnknownError extends OpenIapError {
        public static final String MESSAGE = "Unknown error";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.Unknown.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public UnknownError() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ UnknownError copy$default(UnknownError unknownError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unknownError.debugMessage;
            }
            return unknownError.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final UnknownError copy(String debugMessage) {
            return new UnknownError(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnknownError) && Intrinsics.areEqual(this.debugMessage, ((UnknownError) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "UnknownError(debugMessage=" + this.debugMessage + ")";
        }

        public UnknownError(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ UnknownError(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$UnknownError$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return UnknownError.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Ldev/hyo/openiap/OpenIapError$NotPrepared;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "MESSAGE", "code", "getCode", "()Ljava/lang/String;", "message", "getMessage", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotPrepared extends OpenIapError {
        public static final NotPrepared INSTANCE = new NotPrepared();
        public static final String CODE = "not-prepared";
        private static final String code = CODE;
        public static final String MESSAGE = "Billing client not ready";
        private static final String message = MESSAGE;
        public static final int $stable = 8;

        private NotPrepared() {
            super(null);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$InitConnection;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InitConnection extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final InitConnection INSTANCE = new InitConnection();
        public static final String MESSAGE = "Failed to initialize billing connection";
        private static final String code;
        private static final String message;

        private InitConnection() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.InitConnection.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = MESSAGE;
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0017\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eBG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001cH\u0016R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\t\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001f"}, d2 = {"Ldev/hyo/openiap/OpenIapError$QueryProduct;", "Ldev/hyo/openiap/OpenIapError;", "responseCode", "", "debugMessage", "", InAppPurchaseConstants.PRODUCT_IDS, "", "productType", "isEmptyProductList", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)V", InAppPurchaseConstants.METHOD_GET_RESPONSE_CODE, "()Ljava/lang/Integer;", "Ljava/lang/Integer;", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "getProductIds", "()Ljava/util/List;", "getProductType", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "code", "getCode", "message", "getMessage", "toJSON", "", "", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class QueryProduct extends OpenIapError {
        public static final String MESSAGE = "Failed to query product";
        private final String code;
        private final String debugMessage;
        private final Boolean isEmptyProductList;
        private final String message;
        private final List<String> productIds;
        private final String productType;
        private final Integer responseCode;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.QueryProduct.getRawValue();

        public QueryProduct() {
            this(null, null, null, null, null, 31, null);
        }

        public final Integer getResponseCode() {
            return this.responseCode;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        public /* synthetic */ QueryProduct(Integer num, String str, List list, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : bool);
        }

        public final List<String> getProductIds() {
            return this.productIds;
        }

        public final String getProductType() {
            return this.productType;
        }

        /* JADX INFO: renamed from: isEmptyProductList, reason: from getter */
        public final Boolean getIsEmptyProductList() {
            return this.isEmptyProductList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QueryProduct(Integer num, String str, List<String> productIds, String str2, Boolean bool) {
            super(null);
            Intrinsics.checkNotNullParameter(productIds, "productIds");
            this.responseCode = num;
            this.debugMessage = str;
            this.productIds = productIds;
            this.productType = str2;
            this.isEmptyProductList = bool;
            this.code = ErrorCode.QueryProduct.getRawValue();
            this.message = MESSAGE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\t\u001a\u00020\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Ldev/hyo/openiap/OpenIapError$QueryProduct$Companion;", "Ldev/hyo/openiap/OpenIapError$QueryProduct;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "withDiagnostics", "responseCode", "", "debugMessage", InAppPurchaseConstants.PRODUCT_IDS, "", "productType", "isEmptyProductList", "", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Ldev/hyo/openiap/OpenIapError$QueryProduct;", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion extends QueryProduct {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
                super(null, null, null, null, null, 31, null);
            }

            public final String getCODE() {
                return QueryProduct.CODE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ QueryProduct withDiagnostics$default(Companion companion, Integer num, String str, List list, String str2, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    num = null;
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                if ((i & 4) != 0) {
                    list = CollectionsKt.emptyList();
                }
                if ((i & 8) != 0) {
                    str2 = null;
                }
                if ((i & 16) != 0) {
                    bool = null;
                }
                return companion.withDiagnostics(num, str, list, str2, bool);
            }

            public final QueryProduct withDiagnostics(Integer responseCode, String debugMessage, List<String> productIds, String productType, Boolean isEmptyProductList) {
                Intrinsics.checkNotNullParameter(productIds, "productIds");
                return new QueryProduct(responseCode, debugMessage, productIds, productType, isEmptyProductList);
            }
        }

        @Override // dev.hyo.openiap.OpenIapError
        public Map<String, Object> toJSON() {
            if (this.responseCode == null && this.productIds.isEmpty() && this.productType == null && this.isEmptyProductList == null) {
                return super.toJSON();
            }
            return MapsKt.plus(super.toJSON(), MapsKt.mapOf(TuplesKt.to("responseCode", this.responseCode), TuplesKt.to(InAppPurchaseConstants.PRODUCT_IDS, this.productIds), TuplesKt.to("productType", this.productType), TuplesKt.to("isEmptyProductList", this.isEmptyProductList)));
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Ldev/hyo/openiap/OpenIapError$EmptySkuList;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "MESSAGE", "code", "getCode", "()Ljava/lang/String;", "message", "getMessage", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EmptySkuList extends OpenIapError {
        public static final EmptySkuList INSTANCE = new EmptySkuList();
        public static final String CODE = "empty-sku-list";
        private static final String code = CODE;
        public static final String MESSAGE = "SKU list cannot be empty";
        private static final String message = MESSAGE;
        public static final int $stable = 8;

        private EmptySkuList() {
            super(null);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\b\n\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0010"}, d2 = {"Ldev/hyo/openiap/OpenIapError$SkuNotFound;", "Ldev/hyo/openiap/OpenIapError;", "sku", "", "<init>", "(Ljava/lang/String;)V", "getSku", "()Ljava/lang/String;", "CODE", "getCODE", "CODE$1", "code", "getCode", "message", "getMessage", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SkuNotFound extends OpenIapError {
        public static final String MESSAGE = "SKU not found";

        /* JADX INFO: renamed from: CODE$1, reason: from kotlin metadata */
        private final String CODE;
        private final String code;
        private final String message;
        private final String sku;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.SkuNotFound.getRawValue();

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SkuNotFound(String sku) {
            super(null);
            Intrinsics.checkNotNullParameter(sku, "sku");
            this.sku = sku;
            String rawValue = ErrorCode.SkuNotFound.getRawValue();
            this.CODE = rawValue;
            this.code = rawValue;
            this.message = MESSAGE;
        }

        public final String getSku() {
            return this.sku;
        }

        public final String getCODE() {
            return this.CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$SkuNotFound$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return SkuNotFound.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Ldev/hyo/openiap/OpenIapError$SkuOfferMismatch;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "MESSAGE", "code", "getCode", "()Ljava/lang/String;", "message", "getMessage", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SkuOfferMismatch extends OpenIapError {
        public static final SkuOfferMismatch INSTANCE = new SkuOfferMismatch();
        public static final String CODE = "sku-offer-mismatch";
        private static final String code = CODE;
        public static final String MESSAGE = "SKU and offer token count mismatch";
        private static final String message = MESSAGE;
        public static final int $stable = 8;

        private SkuOfferMismatch() {
            super(null);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Ldev/hyo/openiap/OpenIapError$SkuOfferMismatchFailure;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "code", "", "getCode", "()Ljava/lang/String;", "message", "getMessage", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SkuOfferMismatchFailure extends OpenIapError {
        public static final int $stable = 8;
        private final String code;
        private final String message;

        public SkuOfferMismatchFailure() {
            super(null);
            this.code = SkuOfferMismatch.CODE;
            this.message = SkuOfferMismatch.MESSAGE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Ldev/hyo/openiap/OpenIapError$MissingCurrentActivity;", "Ldev/hyo/openiap/OpenIapError;", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MissingCurrentActivity extends OpenIapError {
        public static final int $stable;
        private static final String CODE;
        public static final MissingCurrentActivity INSTANCE = new MissingCurrentActivity();
        public static final String MESSAGE = "Current activity is not available";
        private static final String code;
        private static final String message;

        private MissingCurrentActivity() {
            super(null);
        }

        static {
            String rawValue = ErrorCode.ActivityUnavailable.getRawValue();
            CODE = rawValue;
            code = rawValue;
            message = MESSAGE;
            $stable = 8;
        }

        public final String getCODE() {
            return CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return message;
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$UserCancelled;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UserCancelled extends OpenIapError {
        public static final String MESSAGE = "User cancelled the operation";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.UserCancelled.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public UserCancelled() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ UserCancelled copy$default(UserCancelled userCancelled, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = userCancelled.debugMessage;
            }
            return userCancelled.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final UserCancelled copy(String debugMessage) {
            return new UserCancelled(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserCancelled) && Intrinsics.areEqual(this.debugMessage, ((UserCancelled) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "UserCancelled(debugMessage=" + this.debugMessage + ")";
        }

        public UserCancelled(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ UserCancelled(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$UserCancelled$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return UserCancelled.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ItemAlreadyOwned;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ItemAlreadyOwned extends OpenIapError {
        public static final String MESSAGE = "Item is already owned";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.AlreadyOwned.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public ItemAlreadyOwned() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ItemAlreadyOwned copy$default(ItemAlreadyOwned itemAlreadyOwned, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = itemAlreadyOwned.debugMessage;
            }
            return itemAlreadyOwned.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final ItemAlreadyOwned copy(String debugMessage) {
            return new ItemAlreadyOwned(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ItemAlreadyOwned) && Intrinsics.areEqual(this.debugMessage, ((ItemAlreadyOwned) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ItemAlreadyOwned(debugMessage=" + this.debugMessage + ")";
        }

        public ItemAlreadyOwned(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ ItemAlreadyOwned(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ItemAlreadyOwned$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return ItemAlreadyOwned.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ItemNotOwned;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ItemNotOwned extends OpenIapError {
        public static final String MESSAGE = "Item is not owned";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.ItemNotOwned.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public ItemNotOwned() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ItemNotOwned copy$default(ItemNotOwned itemNotOwned, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = itemNotOwned.debugMessage;
            }
            return itemNotOwned.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final ItemNotOwned copy(String debugMessage) {
            return new ItemNotOwned(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ItemNotOwned) && Intrinsics.areEqual(this.debugMessage, ((ItemNotOwned) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ItemNotOwned(debugMessage=" + this.debugMessage + ")";
        }

        public ItemNotOwned(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ ItemNotOwned(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ItemNotOwned$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return ItemNotOwned.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ServiceUnavailable;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ServiceUnavailable extends OpenIapError {
        public static final String MESSAGE = "Billing service is unavailable";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.ServiceError.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public ServiceUnavailable() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ServiceUnavailable copy$default(ServiceUnavailable serviceUnavailable, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = serviceUnavailable.debugMessage;
            }
            return serviceUnavailable.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final ServiceUnavailable copy(String debugMessage) {
            return new ServiceUnavailable(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServiceUnavailable) && Intrinsics.areEqual(this.debugMessage, ((ServiceUnavailable) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ServiceUnavailable(debugMessage=" + this.debugMessage + ")";
        }

        public ServiceUnavailable(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ ServiceUnavailable(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ServiceUnavailable$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return ServiceUnavailable.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$BillingUnavailable;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BillingUnavailable extends OpenIapError {
        public static final String MESSAGE = "Billing API version is not supported";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.BillingUnavailable.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public BillingUnavailable() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ BillingUnavailable copy$default(BillingUnavailable billingUnavailable, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = billingUnavailable.debugMessage;
            }
            return billingUnavailable.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final BillingUnavailable copy(String debugMessage) {
            return new BillingUnavailable(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BillingUnavailable) && Intrinsics.areEqual(this.debugMessage, ((BillingUnavailable) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "BillingUnavailable(debugMessage=" + this.debugMessage + ")";
        }

        public BillingUnavailable(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ BillingUnavailable(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$BillingUnavailable$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return BillingUnavailable.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ItemUnavailable;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ItemUnavailable extends OpenIapError {
        public static final String MESSAGE = "Requested product is not available for purchase";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.ItemUnavailable.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public ItemUnavailable() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ItemUnavailable copy$default(ItemUnavailable itemUnavailable, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = itemUnavailable.debugMessage;
            }
            return itemUnavailable.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final ItemUnavailable copy(String debugMessage) {
            return new ItemUnavailable(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ItemUnavailable) && Intrinsics.areEqual(this.debugMessage, ((ItemUnavailable) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ItemUnavailable(debugMessage=" + this.debugMessage + ")";
        }

        public ItemUnavailable(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ ItemUnavailable(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ItemUnavailable$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return ItemUnavailable.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$DeveloperError;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeveloperError extends OpenIapError {
        public static final String MESSAGE = "Invalid arguments provided to the API";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.DeveloperError.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public DeveloperError() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ DeveloperError copy$default(DeveloperError developerError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = developerError.debugMessage;
            }
            return developerError.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final DeveloperError copy(String debugMessage) {
            return new DeveloperError(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeveloperError) && Intrinsics.areEqual(this.debugMessage, ((DeveloperError) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "DeveloperError(debugMessage=" + this.debugMessage + ")";
        }

        public DeveloperError(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ DeveloperError(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$DeveloperError$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return DeveloperError.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$FeatureNotSupported;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FeatureNotSupported extends OpenIapError {
        public static final String MESSAGE = "Requested feature is not supported by Play Store";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.FeatureNotSupported.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public FeatureNotSupported() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ FeatureNotSupported copy$default(FeatureNotSupported featureNotSupported, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = featureNotSupported.debugMessage;
            }
            return featureNotSupported.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final FeatureNotSupported copy(String debugMessage) {
            return new FeatureNotSupported(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FeatureNotSupported) && Intrinsics.areEqual(this.debugMessage, ((FeatureNotSupported) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "FeatureNotSupported(debugMessage=" + this.debugMessage + ")";
        }

        public FeatureNotSupported(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ FeatureNotSupported(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$FeatureNotSupported$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return FeatureNotSupported.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ServiceDisconnected;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ServiceDisconnected extends OpenIapError {
        public static final String MESSAGE = "Play Store service is not connected";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.ServiceDisconnected.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public ServiceDisconnected() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ServiceDisconnected copy$default(ServiceDisconnected serviceDisconnected, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = serviceDisconnected.debugMessage;
            }
            return serviceDisconnected.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final ServiceDisconnected copy(String debugMessage) {
            return new ServiceDisconnected(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServiceDisconnected) && Intrinsics.areEqual(this.debugMessage, ((ServiceDisconnected) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ServiceDisconnected(debugMessage=" + this.debugMessage + ")";
        }

        public ServiceDisconnected(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ ServiceDisconnected(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ServiceDisconnected$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return ServiceDisconnected.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0016"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ServiceTimeout;", "Ldev/hyo/openiap/OpenIapError;", "debugMessage", "", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_GET_DEBUG_MESSAGE, "()Ljava/lang/String;", "code", "getCode", "message", "getMessage", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ServiceTimeout extends OpenIapError {
        public static final String MESSAGE = "The request has reached the maximum timeout before billing service responds";
        private final String code;
        private final String debugMessage;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.ServiceTimeout.getRawValue();

        /* JADX WARN: Multi-variable type inference failed */
        public ServiceTimeout() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ServiceTimeout copy$default(ServiceTimeout serviceTimeout, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = serviceTimeout.debugMessage;
            }
            return serviceTimeout.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDebugMessage() {
            return this.debugMessage;
        }

        public final ServiceTimeout copy(String debugMessage) {
            return new ServiceTimeout(debugMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServiceTimeout) && Intrinsics.areEqual(this.debugMessage, ((ServiceTimeout) other).debugMessage);
        }

        public int hashCode() {
            String str = this.debugMessage;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ServiceTimeout(debugMessage=" + this.debugMessage + ")";
        }

        public ServiceTimeout(String str) {
            super(null);
            this.debugMessage = str;
            this.code = CODE;
            this.message = MESSAGE;
        }

        public /* synthetic */ ServiceTimeout(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getDebugMessage() {
            return this.debugMessage;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/OpenIapError$ServiceTimeout$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "MESSAGE", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return ServiceTimeout.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\b\n\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0010"}, d2 = {"Ldev/hyo/openiap/OpenIapError$AlternativeBillingUnavailable;", "Ldev/hyo/openiap/OpenIapError;", "details", "", "<init>", "(Ljava/lang/String;)V", "getDetails", "()Ljava/lang/String;", "CODE", "getCODE", "CODE$1", "code", "getCode", "message", "getMessage", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AlternativeBillingUnavailable extends OpenIapError {

        /* JADX INFO: renamed from: CODE$1, reason: from kotlin metadata */
        private final String CODE;
        private final String code;
        private final String details;
        private final String message;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String CODE = ErrorCode.BillingUnavailable.getRawValue();

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AlternativeBillingUnavailable(String details) {
            super(null);
            Intrinsics.checkNotNullParameter(details, "details");
            this.details = details;
            String rawValue = ErrorCode.BillingUnavailable.getRawValue();
            this.CODE = rawValue;
            this.code = rawValue;
            this.message = details;
        }

        public final String getDetails() {
            return this.details;
        }

        public final String getCODE() {
            return this.CODE;
        }

        @Override // dev.hyo.openiap.OpenIapError
        public String getCode() {
            return this.code;
        }

        @Override // dev.hyo.openiap.OpenIapError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        /* JADX INFO: compiled from: OpenIapError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ldev/hyo/openiap/OpenIapError$AlternativeBillingUnavailable$Companion;", "", "<init>", "()V", "CODE", "", "getCODE", "()Ljava/lang/String;", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getCODE() {
                return AlternativeBillingUnavailable.CODE;
            }
        }
    }

    /* JADX INFO: compiled from: OpenIapError.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006J\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Ldev/hyo/openiap/OpenIapError$Companion;", "", "<init>", "()V", "defaultMessages", "", "", "getDefaultMessages", "()Ljava/util/Map;", "defaultMessages$delegate", "Lkotlin/Lazy;", "toCode", "error", "Ldev/hyo/openiap/OpenIapError;", "defaultMessage", "code", "getAllErrorCodes", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final Map<String, String> getDefaultMessages() {
            return (Map) OpenIapError.defaultMessages$delegate.getValue();
        }

        public final String toCode(OpenIapError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return error.getCode();
        }

        public final String defaultMessage(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            String str = getDefaultMessages().get(code);
            return str == null ? "Unknown error occurred" : str;
        }

        public final Map<String, String> getAllErrorCodes() {
            return getDefaultMessages();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map defaultMessages_delegate$lambda$3() {
        return MapsKt.mapOf(TuplesKt.to(ProductNotFound.INSTANCE.getCODE(), ProductNotFound.MESSAGE), TuplesKt.to(PurchaseFailed.INSTANCE.getCODE(), PurchaseFailed.MESSAGE), TuplesKt.to(PurchaseCancelled.INSTANCE.getCODE(), PurchaseCancelled.MESSAGE), TuplesKt.to(PurchaseDeferred.INSTANCE.getCODE(), PurchaseDeferred.MESSAGE), TuplesKt.to(NetworkError.INSTANCE.getCODE(), NetworkError.MESSAGE), TuplesKt.to(UnknownError.INSTANCE.getCODE(), UnknownError.MESSAGE), TuplesKt.to(NotPrepared.CODE, NotPrepared.MESSAGE), TuplesKt.to(InitConnection.INSTANCE.getCODE(), InitConnection.MESSAGE), TuplesKt.to(QueryProduct.INSTANCE.getCODE(), QueryProduct.MESSAGE), TuplesKt.to(EmptySkuList.CODE, EmptySkuList.MESSAGE), TuplesKt.to(SkuNotFound.INSTANCE.getCODE(), SkuNotFound.MESSAGE), TuplesKt.to(SkuOfferMismatch.CODE, SkuOfferMismatch.MESSAGE), TuplesKt.to(UserCancelled.INSTANCE.getCODE(), UserCancelled.MESSAGE), TuplesKt.to(ItemAlreadyOwned.INSTANCE.getCODE(), ItemAlreadyOwned.MESSAGE), TuplesKt.to(ItemNotOwned.INSTANCE.getCODE(), ItemNotOwned.MESSAGE), TuplesKt.to(ServiceUnavailable.INSTANCE.getCODE(), ServiceUnavailable.MESSAGE), TuplesKt.to(BillingUnavailable.INSTANCE.getCODE(), BillingUnavailable.MESSAGE), TuplesKt.to(ItemUnavailable.INSTANCE.getCODE(), ItemUnavailable.MESSAGE), TuplesKt.to(DeveloperError.INSTANCE.getCODE(), DeveloperError.MESSAGE), TuplesKt.to(FeatureNotSupported.INSTANCE.getCODE(), FeatureNotSupported.MESSAGE), TuplesKt.to(ServiceDisconnected.INSTANCE.getCODE(), ServiceDisconnected.MESSAGE), TuplesKt.to(ServiceTimeout.INSTANCE.getCODE(), ServiceTimeout.MESSAGE), TuplesKt.to(PaymentNotAllowed.INSTANCE.getCODE(), PaymentNotAllowed.MESSAGE), TuplesKt.to(BillingError.INSTANCE.getCODE(), BillingError.MESSAGE), TuplesKt.to(InvalidPurchaseVerification.INSTANCE.getCODE(), "Purchase verification failed"), TuplesKt.to(VerificationFailed.INSTANCE.getCODE(), VerificationFailed.MESSAGE), TuplesKt.to(RestoreFailed.INSTANCE.getCODE(), RestoreFailed.MESSAGE), TuplesKt.to(MissingCurrentActivity.INSTANCE.getCODE(), MissingCurrentActivity.MESSAGE));
    }
}
