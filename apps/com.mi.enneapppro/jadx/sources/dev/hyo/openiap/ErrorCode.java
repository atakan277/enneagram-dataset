package dev.hyo.openiap;

import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b.\b\u0086\u0081\u0002\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010/\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.¨\u00061"}, d2 = {"Ldev/hyo/openiap/ErrorCode;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, "UserCancelled", "UserError", "ItemUnavailable", "RemoteError", NativeProtocol.ERROR_NETWORK_ERROR, "ServiceError", "ReceiptFailed", "ReceiptFinished", "ReceiptFinishedFailed", "PurchaseVerificationFailed", "PurchaseVerificationFinished", "PurchaseVerificationFinishFailed", "NotPrepared", "NotEnded", "AlreadyOwned", "DeveloperError", "BillingResponseJsonParseError", "DeferredPayment", "Interrupted", "IapNotAvailable", "PurchaseError", "SyncError", "TransactionValidationFailed", "ActivityUnavailable", "AlreadyPrepared", "Pending", "ConnectionClosed", "InitConnection", "ServiceDisconnected", "ServiceTimeout", "QueryProduct", "SkuNotFound", "SkuOfferMismatch", "ItemNotOwned", "BillingUnavailable", "FeatureNotSupported", "EmptySkuList", "DuplicatePurchase", "toJson", "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ErrorCode {
    Unknown("unknown"),
    UserCancelled("user-cancelled"),
    UserError("user-error"),
    ItemUnavailable("item-unavailable"),
    RemoteError("remote-error"),
    NetworkError("network-error"),
    ServiceError("service-error"),
    ReceiptFailed("receipt-failed"),
    ReceiptFinished("receipt-finished"),
    ReceiptFinishedFailed("receipt-finished-failed"),
    PurchaseVerificationFailed("purchase-verification-failed"),
    PurchaseVerificationFinished("purchase-verification-finished"),
    PurchaseVerificationFinishFailed("purchase-verification-finish-failed"),
    NotPrepared(OpenIapError.NotPrepared.CODE),
    NotEnded("not-ended"),
    AlreadyOwned("already-owned"),
    DeveloperError("developer-error"),
    BillingResponseJsonParseError("billing-response-json-parse-error"),
    DeferredPayment("deferred-payment"),
    Interrupted("interrupted"),
    IapNotAvailable("iap-not-available"),
    PurchaseError("purchase-error"),
    SyncError("sync-error"),
    TransactionValidationFailed("transaction-validation-failed"),
    ActivityUnavailable("activity-unavailable"),
    AlreadyPrepared("already-prepared"),
    Pending("pending"),
    ConnectionClosed("connection-closed"),
    InitConnection("init-connection"),
    ServiceDisconnected("service-disconnected"),
    ServiceTimeout("service-timeout"),
    QueryProduct("query-product"),
    SkuNotFound("sku-not-found"),
    SkuOfferMismatch(OpenIapError.SkuOfferMismatch.CODE),
    ItemNotOwned("item-not-owned"),
    BillingUnavailable("billing-unavailable"),
    FeatureNotSupported("feature-not-supported"),
    EmptySkuList(OpenIapError.EmptySkuList.CODE),
    DuplicatePurchase("duplicate-purchase");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ErrorCode> getEntries() {
        return $ENTRIES;
    }

    ErrorCode(String str) {
        this.rawValue = str;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Ldev/hyo/openiap/ErrorCode$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/ErrorCode;", "value", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final ErrorCode fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -2130504259:
                    if (value.equals("USER_CANCELLED")) {
                        return ErrorCode.UserCancelled;
                    }
                    break;
                case -2125705996:
                    if (value.equals("TransactionValidationFailed")) {
                        return ErrorCode.TransactionValidationFailed;
                    }
                    break;
                case -2070993780:
                    if (value.equals("SkuNotFound")) {
                        return ErrorCode.SkuNotFound;
                    }
                    break;
                case -2069606034:
                    if (value.equals("EmptySkuList")) {
                        return ErrorCode.EmptySkuList;
                    }
                    break;
                case -2048694871:
                    if (value.equals("network-error")) {
                        return ErrorCode.NetworkError;
                    }
                    break;
                case -2004214414:
                    if (value.equals("receipt-failed")) {
                        return ErrorCode.ReceiptFailed;
                    }
                    break;
                case -1999008834:
                    if (value.equals("SERVICE_ERROR")) {
                        return ErrorCode.ServiceError;
                    }
                    break;
                case -1975534371:
                    if (value.equals("UserError")) {
                        return ErrorCode.UserError;
                    }
                    break;
                case -1947652542:
                    if (value.equals("interrupted")) {
                        return ErrorCode.Interrupted;
                    }
                    break;
                case -1940352027:
                    if (value.equals("ItemNotOwned")) {
                        return ErrorCode.ItemNotOwned;
                    }
                    break;
                case -1875591534:
                    if (value.equals("activity-unavailable")) {
                        return ErrorCode.ActivityUnavailable;
                    }
                    break;
                case -1820504051:
                    if (value.equals("SyncError")) {
                        return ErrorCode.SyncError;
                    }
                    break;
                case -1809505507:
                    if (value.equals("ItemUnavailable")) {
                        return ErrorCode.ItemUnavailable;
                    }
                    break;
                case -1760074802:
                    if (value.equals(OpenIapError.EmptySkuList.CODE)) {
                        return ErrorCode.EmptySkuList;
                    }
                    break;
                case -1756432328:
                    if (value.equals("QUERY_PRODUCT")) {
                        return ErrorCode.QueryProduct;
                    }
                    break;
                case -1754234646:
                    if (value.equals("query-product")) {
                        return ErrorCode.QueryProduct;
                    }
                    break;
                case -1752474254:
                    if (value.equals("EMPTY_SKU_LIST")) {
                        return ErrorCode.EmptySkuList;
                    }
                    break;
                case -1725642728:
                    if (value.equals("purchase-verification-finished")) {
                        return ErrorCode.PurchaseVerificationFinished;
                    }
                    break;
                case -1646973954:
                    if (value.equals("billing-unavailable")) {
                        return ErrorCode.BillingUnavailable;
                    }
                    break;
                case -1604503292:
                    if (value.equals("ITEM_UNAVAILABLE")) {
                        return ErrorCode.ItemUnavailable;
                    }
                    break;
                case -1593116262:
                    if (value.equals("iap-not-available")) {
                        return ErrorCode.IapNotAvailable;
                    }
                    break;
                case -1495183803:
                    if (value.equals("developer-error")) {
                        return ErrorCode.DeveloperError;
                    }
                    break;
                case -1491273661:
                    if (value.equals("billing-response-json-parse-error")) {
                        return ErrorCode.BillingResponseJsonParseError;
                    }
                    break;
                case -1461219394:
                    if (value.equals("ALREADY_OWNED")) {
                        return ErrorCode.AlreadyOwned;
                    }
                    break;
                case -1436117703:
                    if (value.equals("PurchaseVerificationFailed")) {
                        return ErrorCode.PurchaseVerificationFailed;
                    }
                    break;
                case -1338875006:
                    if (value.equals("TRANSACTION_VALIDATION_FAILED")) {
                        return ErrorCode.TransactionValidationFailed;
                    }
                    break;
                case -1145826879:
                    if (value.equals("remote-error")) {
                        return ErrorCode.RemoteError;
                    }
                    break;
                case -1055415898:
                    if (value.equals("UserCancelled")) {
                        return ErrorCode.UserCancelled;
                    }
                    break;
                case -1032032873:
                    if (value.equals("SERVICE_TIMEOUT")) {
                        return ErrorCode.ServiceTimeout;
                    }
                    break;
                case -1024143848:
                    if (value.equals("deferred-payment")) {
                        return ErrorCode.DeferredPayment;
                    }
                    break;
                case -1015548465:
                    if (value.equals("user-cancelled")) {
                        return ErrorCode.UserCancelled;
                    }
                    break;
                case -971907980:
                    if (value.equals("USER_ERROR")) {
                        return ErrorCode.UserError;
                    }
                    break;
                case -965177600:
                    if (value.equals("ACTIVITY_UNAVAILABLE")) {
                        return ErrorCode.ActivityUnavailable;
                    }
                    break;
                case -961758557:
                    if (value.equals("PURCHASE_VERIFICATION_FAILED")) {
                        return ErrorCode.PurchaseVerificationFailed;
                    }
                    break;
                case -934033332:
                    if (value.equals("BILLING_UNAVAILABLE")) {
                        return ErrorCode.BillingUnavailable;
                    }
                    break;
                case -879828873:
                    if (value.equals("NETWORK_ERROR")) {
                        return ErrorCode.NetworkError;
                    }
                    break;
                case -866763079:
                    if (value.equals("RECEIPT_FINISHED")) {
                        return ErrorCode.ReceiptFinished;
                    }
                    break;
                case -861964242:
                    if (value.equals("InitConnection")) {
                        return ErrorCode.InitConnection;
                    }
                    break;
                case -775922513:
                    if (value.equals("REMOTE_ERROR")) {
                        return ErrorCode.RemoteError;
                    }
                    break;
                case -750578562:
                    if (value.equals("DeveloperError")) {
                        return ErrorCode.DeveloperError;
                    }
                    break;
                case -682587753:
                    if (value.equals("pending")) {
                        return ErrorCode.Pending;
                    }
                    break;
                case -568871847:
                    if (value.equals("FEATURE_NOT_SUPPORTED")) {
                        return ErrorCode.FeatureNotSupported;
                    }
                    break;
                case -548928153:
                    if (value.equals("PurchaseError")) {
                        return ErrorCode.PurchaseError;
                    }
                    break;
                case -460935356:
                    if (value.equals("SYNC_ERROR")) {
                        return ErrorCode.SyncError;
                    }
                    break;
                case -451978669:
                    if (value.equals("service-disconnected")) {
                        return ErrorCode.ServiceDisconnected;
                    }
                    break;
                case -443081395:
                    if (value.equals("AlreadyOwned")) {
                        return ErrorCode.AlreadyOwned;
                    }
                    break;
                case -439062006:
                    if (value.equals("ConnectionClosed")) {
                        return ErrorCode.ConnectionClosed;
                    }
                    break;
                case -424751806:
                    if (value.equals("RemoteError")) {
                        return ErrorCode.RemoteError;
                    }
                    break;
                case -374013420:
                    if (value.equals("SKU_NOT_FOUND")) {
                        return ErrorCode.SkuNotFound;
                    }
                    break;
                case -340674460:
                    if (value.equals("ALREADY_PREPARED")) {
                        return ErrorCode.AlreadyPrepared;
                    }
                    break;
                case -307050509:
                    if (value.equals("SKU_OFFER_MISMATCH")) {
                        return ErrorCode.SkuOfferMismatch;
                    }
                    break;
                case -284840886:
                    if (value.equals("unknown")) {
                        return ErrorCode.Unknown;
                    }
                    break;
                case -279783902:
                    if (value.equals("Interrupted")) {
                        return ErrorCode.Interrupted;
                    }
                    break;
                case -226772212:
                    if (value.equals("DuplicatePurchase")) {
                        return ErrorCode.DuplicatePurchase;
                    }
                    break;
                case -129106876:
                    if (value.equals("RECEIPT_FAILED")) {
                        return ErrorCode.ReceiptFailed;
                    }
                    break;
                case -59448052:
                    if (value.equals("ServiceTimeout")) {
                        return ErrorCode.ServiceTimeout;
                    }
                    break;
                case -50558827:
                    if (value.equals("AlreadyPrepared")) {
                        return ErrorCode.AlreadyPrepared;
                    }
                    break;
                case 35394935:
                    if (value.equals("PENDING")) {
                        return ErrorCode.Pending;
                    }
                    break;
                case 120785050:
                    if (value.equals(NativeProtocol.ERROR_NETWORK_ERROR)) {
                        return ErrorCode.NetworkError;
                    }
                    break;
                case 167202751:
                    if (value.equals("BILLING_RESPONSE_JSON_PARSE_ERROR")) {
                        return ErrorCode.BillingResponseJsonParseError;
                    }
                    break;
                case 174344101:
                    if (value.equals("SERVICE_DISCONNECTED")) {
                        return ErrorCode.ServiceDisconnected;
                    }
                    break;
                case 183099200:
                    if (value.equals("not-ended")) {
                        return ErrorCode.NotEnded;
                    }
                    break;
                case 205308450:
                    if (value.equals("INTERRUPTED")) {
                        return ErrorCode.Interrupted;
                    }
                    break;
                case 213557837:
                    if (value.equals("SkuOfferMismatch")) {
                        return ErrorCode.SkuOfferMismatch;
                    }
                    break;
                case 289730439:
                    if (value.equals("ReceiptFinishedFailed")) {
                        return ErrorCode.ReceiptFinishedFailed;
                    }
                    break;
                case 325864803:
                    if (value.equals("purchase-verification-failed")) {
                        return ErrorCode.PurchaseVerificationFailed;
                    }
                    break;
                case 421159062:
                    if (value.equals("item-unavailable")) {
                        return ErrorCode.ItemUnavailable;
                    }
                    break;
                case 424197021:
                    if (value.equals("feature-not-supported")) {
                        return ErrorCode.FeatureNotSupported;
                    }
                    break;
                case 426839430:
                    if (value.equals("DEFERRED_PAYMENT")) {
                        return ErrorCode.DeferredPayment;
                    }
                    break;
                case 433141802:
                    if (value.equals("UNKNOWN")) {
                        return ErrorCode.Unknown;
                    }
                    break;
                case 465987132:
                    if (value.equals("purchase-error")) {
                        return ErrorCode.PurchaseError;
                    }
                    break;
                case 475830389:
                    if (value.equals("ReceiptFailed")) {
                        return ErrorCode.ReceiptFailed;
                    }
                    break;
                case 490376582:
                    if (value.equals("user-error")) {
                        return ErrorCode.UserError;
                    }
                    break;
                case 500324467:
                    if (value.equals("ServiceError")) {
                        return ErrorCode.ServiceError;
                    }
                    break;
                case 573630705:
                    if (value.equals("item-not-owned")) {
                        return ErrorCode.ItemNotOwned;
                    }
                    break;
                case 630663536:
                    if (value.equals("ServiceDisconnected")) {
                        return ErrorCode.ServiceDisconnected;
                    }
                    break;
                case 632859946:
                    if (value.equals("PURCHASE_ERROR")) {
                        return ErrorCode.PurchaseError;
                    }
                    break;
                case 657364650:
                    if (value.equals("ReceiptFinished")) {
                        return ErrorCode.ReceiptFinished;
                    }
                    break;
                case 710449517:
                    if (value.equals("INIT_CONNECTION")) {
                        return ErrorCode.InitConnection;
                    }
                    break;
                case 807323664:
                    if (value.equals("NotPrepared")) {
                        return ErrorCode.NotPrepared;
                    }
                    break;
                case 884730454:
                    if (value.equals("IAP_NOT_AVAILABLE")) {
                        return ErrorCode.IapNotAvailable;
                    }
                    break;
                case 911162467:
                    if (value.equals("receipt-finished-failed")) {
                        return ErrorCode.ReceiptFinishedFailed;
                    }
                    break;
                case 914340795:
                    if (value.equals("init-connection")) {
                        return ErrorCode.InitConnection;
                    }
                    break;
                case 969175625:
                    if (value.equals("service-timeout")) {
                        return ErrorCode.ServiceTimeout;
                    }
                    break;
                case 982065527:
                    if (value.equals("Pending")) {
                        return ErrorCode.Pending;
                    }
                    break;
                case 998511085:
                    if (value.equals("CONNECTION_CLOSED")) {
                        return ErrorCode.ConnectionClosed;
                    }
                    break;
                case 1001349206:
                    if (value.equals("sync-error")) {
                        return ErrorCode.SyncError;
                    }
                    break;
                case 1012033196:
                    if (value.equals("PurchaseVerificationFinishFailed")) {
                        return ErrorCode.PurchaseVerificationFinishFailed;
                    }
                    break;
                case 1022317070:
                    if (value.equals("NOT_ENDED")) {
                        return ErrorCode.NotEnded;
                    }
                    break;
                case 1041158247:
                    if (value.equals("receipt-finished")) {
                        return ErrorCode.ReceiptFinished;
                    }
                    break;
                case 1050367183:
                    if (value.equals(OpenIapError.SkuOfferMismatch.CODE)) {
                        return ErrorCode.SkuOfferMismatch;
                    }
                    break;
                case 1095639509:
                    if (value.equals("DUPLICATE_PURCHASE")) {
                        return ErrorCode.DuplicatePurchase;
                    }
                    break;
                case 1127092464:
                    if (value.equals("service-error")) {
                        return ErrorCode.ServiceError;
                    }
                    break;
                case 1239437045:
                    if (value.equals("BillingUnavailable")) {
                        return ErrorCode.BillingUnavailable;
                    }
                    break;
                case 1298312999:
                    if (value.equals("QueryProduct")) {
                        return ErrorCode.QueryProduct;
                    }
                    break;
                case 1319434043:
                    if (value.equals("connection-closed")) {
                        return ErrorCode.ConnectionClosed;
                    }
                    break;
                case 1336550817:
                    if (value.equals("ActivityUnavailable")) {
                        return ErrorCode.ActivityUnavailable;
                    }
                    break;
                case 1379812394:
                    if (value.equals(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN)) {
                        return ErrorCode.Unknown;
                    }
                    break;
                case 1384704503:
                    if (value.equals(OpenIapError.NotPrepared.CODE)) {
                        return ErrorCode.NotPrepared;
                    }
                    break;
                case 1518253955:
                    if (value.equals("duplicate-purchase")) {
                        return ErrorCode.DuplicatePurchase;
                    }
                    break;
                case 1519607881:
                    if (value.equals("NOT_PREPARED")) {
                        return ErrorCode.NotPrepared;
                    }
                    break;
                case 1521250926:
                    if (value.equals("PurchaseVerificationFinished")) {
                        return ErrorCode.PurchaseVerificationFinished;
                    }
                    break;
                case 1567246866:
                    if (value.equals("already-prepared")) {
                        return ErrorCode.AlreadyPrepared;
                    }
                    break;
                case 1596759313:
                    if (value.equals("FeatureNotSupported")) {
                        return ErrorCode.FeatureNotSupported;
                    }
                    break;
                case 1616994247:
                    if (value.equals("NotEnded")) {
                        return ErrorCode.NotEnded;
                    }
                    break;
                case 1644872418:
                    if (value.equals("transaction-validation-failed")) {
                        return ErrorCode.TransactionValidationFailed;
                    }
                    break;
                case 1664881904:
                    if (value.equals("already-owned")) {
                        return ErrorCode.AlreadyOwned;
                    }
                    break;
                case 1686326104:
                    if (value.equals("sku-not-found")) {
                        return ErrorCode.SkuNotFound;
                    }
                    break;
                case 1713473233:
                    if (value.equals("purchase-verification-finish-failed")) {
                        return ErrorCode.PurchaseVerificationFinishFailed;
                    }
                    break;
                case 1776922887:
                    if (value.equals("DeferredPayment")) {
                        return ErrorCode.DeferredPayment;
                    }
                    break;
                case 1806265293:
                    if (value.equals("ITEM_NOT_OWNED")) {
                        return ErrorCode.ItemNotOwned;
                    }
                    break;
                case 1915902862:
                    if (value.equals("IapNotAvailable")) {
                        return ErrorCode.IapNotAvailable;
                    }
                    break;
                case 1969638675:
                    if (value.equals("DEVELOPER_ERROR")) {
                        return ErrorCode.DeveloperError;
                    }
                    break;
                case 2057076985:
                    if (value.equals("BillingResponseJsonParseError")) {
                        return ErrorCode.BillingResponseJsonParseError;
                    }
                    break;
                case 2113855832:
                    if (value.equals("PURCHASE_VERIFICATION_FINISHED")) {
                        return ErrorCode.PurchaseVerificationFinished;
                    }
                    break;
                case 2115695747:
                    if (value.equals("RECEIPT_FINISHED_FAILED")) {
                        return ErrorCode.ReceiptFinishedFailed;
                    }
                    break;
                case 2144483395:
                    if (value.equals("PURCHASE_VERIFICATION_FINISH_FAILED")) {
                        return ErrorCode.PurchaseVerificationFinishFailed;
                    }
                    break;
            }
            throw new IllegalArgumentException("Unknown ErrorCode value: " + value);
        }
    }

    public final String toJson() {
        return this.rawValue;
    }
}
