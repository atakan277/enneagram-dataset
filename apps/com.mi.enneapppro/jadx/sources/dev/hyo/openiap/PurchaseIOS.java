package dev.hyo.openiap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b-\b\u0087\b\u0018\u0000 \u009d\u00012\u00020\u00012\u00020\u0002:\u0002\u009d\u0001B¥\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020\u0006\u0012\u0006\u0010!\u001a\u00020\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010$\u001a\u00020%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010-\u001a\u00020.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u00101\u001a\u00020\u0012\u0012\u0006\u00102\u001a\u00020\u0006\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b5\u00106J\u0016\u0010o\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010q0pH\u0016J\u000b\u0010r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010|\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010FJ\t\u0010}\u001a\u00020\u0006HÆ\u0003J\u0011\u0010~\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0017HÆ\u0003J\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010LJ\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0011\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010\u0086\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\"HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020%HÆ\u0003J\u0011\u0010\u008a\u0001\u001a\u0004\u0018\u00010%HÆ\u0003¢\u0006\u0002\u0010^J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\u0011\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010FJ\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020.HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010\u0093\u0001\u001a\u00020\u0012HÆ\u0003J\n\u0010\u0094\u0001\u001a\u00020\u0006HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003JÀ\u0003\u0010\u0097\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00062\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010$\u001a\u00020%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010-\u001a\u00020.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00101\u001a\u00020\u00122\b\b\u0002\u00102\u001a\u00020\u00062\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0003\u0010\u0098\u0001J\u0015\u0010\u0099\u0001\u001a\u00020\u00172\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010qHÖ\u0003J\n\u0010\u009b\u0001\u001a\u00020%HÖ\u0001J\n\u0010\u009c\u0001\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b;\u0010:R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b@\u0010:R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bA\u0010:R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bB\u0010:R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010:R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bD\u0010:R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR\u0014\u0010\u0013\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010:R\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010KR\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010M\u001a\u0004\b\u0018\u0010LR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010G\u001a\u0004\bP\u0010FR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010:R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bR\u0010:R\u001c\u0010\u001e\u001a\u00020\u001f8\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0014\u0010 \u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010:R\u0014\u0010!\u001a\u00020\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0016\u0010#\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010:R\u0014\u0010$\u001a\u00020%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0015\u0010&\u001a\u0004\u0018\u00010%¢\u0006\n\n\u0002\u0010_\u001a\u0004\b]\u0010^R\u0013\u0010'\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b`\u0010:R\u0013\u0010(\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\ba\u0010:R\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0015\u0010+\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010G\u001a\u0004\bd\u0010FR\u0013\u0010,\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\be\u0010:R\u0014\u0010-\u001a\u00020.X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u0013\u0010/\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bh\u0010:R\u0013\u00100\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bi\u0010:R\u0014\u00101\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u0010kR\u0011\u00102\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bl\u0010:R\u0013\u00103\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bm\u0010:R\u0013\u00104\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bn\u0010:¨\u0006\u009e\u0001"}, d2 = {"Ldev/hyo/openiap/PurchaseIOS;", "Ldev/hyo/openiap/PurchaseCommon;", "Ldev/hyo/openiap/Purchase;", "advancedCommerceInfoIOS", "Ldev/hyo/openiap/AdvancedCommerceInfoIOS;", "appAccountToken", "", "appBundleIdIOS", "billingPlanTypeIOS", "Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "commitmentInfoIOS", "Ldev/hyo/openiap/TransactionCommitmentInfoIOS;", "countryCodeIOS", "currencyCodeIOS", "currencySymbolIOS", "currentPlanId", "environmentIOS", "expirationDateIOS", "", "id", "ids", "", "isAutoRenewing", "", "isUpgradedIOS", "offerIOS", "Ldev/hyo/openiap/PurchaseOfferIOS;", "originalTransactionDateIOS", "originalTransactionIdentifierIOS", "ownershipTypeIOS", "platform", "Ldev/hyo/openiap/IapPlatform;", "productId", InAppPurchaseConstants.PURCHASE_STATE, "Ldev/hyo/openiap/PurchaseState;", "purchaseToken", FirebaseAnalytics.Param.QUANTITY, "", "quantityIOS", "reasonIOS", "reasonStringRepresentationIOS", "renewalInfoIOS", "Ldev/hyo/openiap/RenewalInfoIOS;", "revocationDateIOS", "revocationReasonIOS", "store", "Ldev/hyo/openiap/IapStore;", "storefrontCountryCodeIOS", "subscriptionGroupIdIOS", "transactionDate", "transactionId", "transactionReasonIOS", "webOrderLineItemIdIOS", "<init>", "(Ldev/hyo/openiap/AdvancedCommerceInfoIOS;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;Ldev/hyo/openiap/TransactionCommitmentInfoIOS;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;ZLjava/lang/Boolean;Ldev/hyo/openiap/PurchaseOfferIOS;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/IapPlatform;Ljava/lang/String;Ldev/hyo/openiap/PurchaseState;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/RenewalInfoIOS;Ljava/lang/Double;Ljava/lang/String;Ldev/hyo/openiap/IapStore;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdvancedCommerceInfoIOS", "()Ldev/hyo/openiap/AdvancedCommerceInfoIOS;", "getAppAccountToken", "()Ljava/lang/String;", "getAppBundleIdIOS", "getBillingPlanTypeIOS", "()Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;", "getCommitmentInfoIOS", "()Ldev/hyo/openiap/TransactionCommitmentInfoIOS;", "getCountryCodeIOS", "getCurrencyCodeIOS", "getCurrencySymbolIOS", "getCurrentPlanId", "getEnvironmentIOS", "getExpirationDateIOS", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getId", "getIds", "()Ljava/util/List;", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOfferIOS", "()Ldev/hyo/openiap/PurchaseOfferIOS;", "getOriginalTransactionDateIOS", "getOriginalTransactionIdentifierIOS", "getOwnershipTypeIOS", "getPlatform$annotations", "()V", "getPlatform", "()Ldev/hyo/openiap/IapPlatform;", "getProductId", "getPurchaseState", "()Ldev/hyo/openiap/PurchaseState;", "getPurchaseToken", "getQuantity", "()I", "getQuantityIOS", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReasonIOS", "getReasonStringRepresentationIOS", "getRenewalInfoIOS", "()Ldev/hyo/openiap/RenewalInfoIOS;", "getRevocationDateIOS", "getRevocationReasonIOS", "getStore", "()Ldev/hyo/openiap/IapStore;", "getStorefrontCountryCodeIOS", "getSubscriptionGroupIdIOS", "getTransactionDate", "()D", "getTransactionId", "getTransactionReasonIOS", "getWebOrderLineItemIdIOS", "toJson", "", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "copy", "(Ldev/hyo/openiap/AdvancedCommerceInfoIOS;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/SubscriptionBillingPlanTypeIOS;Ldev/hyo/openiap/TransactionCommitmentInfoIOS;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;ZLjava/lang/Boolean;Ldev/hyo/openiap/PurchaseOfferIOS;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/IapPlatform;Ljava/lang/String;Ldev/hyo/openiap/PurchaseState;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ldev/hyo/openiap/RenewalInfoIOS;Ljava/lang/Double;Ljava/lang/String;Ldev/hyo/openiap/IapStore;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ldev/hyo/openiap/PurchaseIOS;", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PurchaseIOS implements PurchaseCommon, Purchase {
    private final AdvancedCommerceInfoIOS advancedCommerceInfoIOS;
    private final String appAccountToken;
    private final String appBundleIdIOS;
    private final SubscriptionBillingPlanTypeIOS billingPlanTypeIOS;
    private final TransactionCommitmentInfoIOS commitmentInfoIOS;
    private final String countryCodeIOS;
    private final String currencyCodeIOS;
    private final String currencySymbolIOS;
    private final String currentPlanId;
    private final String environmentIOS;
    private final Double expirationDateIOS;
    private final String id;
    private final List<String> ids;
    private final boolean isAutoRenewing;
    private final Boolean isUpgradedIOS;
    private final PurchaseOfferIOS offerIOS;
    private final Double originalTransactionDateIOS;
    private final String originalTransactionIdentifierIOS;
    private final String ownershipTypeIOS;
    private final IapPlatform platform;
    private final String productId;
    private final PurchaseState purchaseState;
    private final String purchaseToken;
    private final int quantity;
    private final Integer quantityIOS;
    private final String reasonIOS;
    private final String reasonStringRepresentationIOS;
    private final RenewalInfoIOS renewalInfoIOS;
    private final Double revocationDateIOS;
    private final String revocationReasonIOS;
    private final IapStore store;
    private final String storefrontCountryCodeIOS;
    private final String subscriptionGroupIdIOS;
    private final double transactionDate;
    private final String transactionId;
    private final String transactionReasonIOS;
    private final String webOrderLineItemIdIOS;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Deprecated(message = "Use store instead. Scheduled for removal in OpenIAP 3.0.", replaceWith = @ReplaceWith(expression = "store", imports = {}))
    public static /* synthetic */ void getPlatform$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdvancedCommerceInfoIOS getAdvancedCommerceInfoIOS() {
        return this.advancedCommerceInfoIOS;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getEnvironmentIOS() {
        return this.environmentIOS;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getExpirationDateIOS() {
        return this.expirationDateIOS;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<String> component13() {
        return this.ids;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsAutoRenewing() {
        return this.isAutoRenewing;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getIsUpgradedIOS() {
        return this.isUpgradedIOS;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final PurchaseOfferIOS getOfferIOS() {
        return this.offerIOS;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Double getOriginalTransactionDateIOS() {
        return this.originalTransactionDateIOS;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getOriginalTransactionIdentifierIOS() {
        return this.originalTransactionIdentifierIOS;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getOwnershipTypeIOS() {
        return this.ownershipTypeIOS;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppAccountToken() {
        return this.appAccountToken;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final IapPlatform getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final PurchaseState getPurchaseState() {
        return this.purchaseState;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Integer getQuantityIOS() {
        return this.quantityIOS;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getReasonIOS() {
        return this.reasonIOS;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getReasonStringRepresentationIOS() {
        return this.reasonStringRepresentationIOS;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final RenewalInfoIOS getRenewalInfoIOS() {
        return this.renewalInfoIOS;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Double getRevocationDateIOS() {
        return this.revocationDateIOS;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppBundleIdIOS() {
        return this.appBundleIdIOS;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getRevocationReasonIOS() {
        return this.revocationReasonIOS;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final IapStore getStore() {
        return this.store;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getStorefrontCountryCodeIOS() {
        return this.storefrontCountryCodeIOS;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getSubscriptionGroupIdIOS() {
        return this.subscriptionGroupIdIOS;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final double getTransactionDate() {
        return this.transactionDate;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getTransactionReasonIOS() {
        return this.transactionReasonIOS;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getWebOrderLineItemIdIOS() {
        return this.webOrderLineItemIdIOS;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SubscriptionBillingPlanTypeIOS getBillingPlanTypeIOS() {
        return this.billingPlanTypeIOS;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TransactionCommitmentInfoIOS getCommitmentInfoIOS() {
        return this.commitmentInfoIOS;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryCodeIOS() {
        return this.countryCodeIOS;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCurrencyCodeIOS() {
        return this.currencyCodeIOS;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCurrencySymbolIOS() {
        return this.currencySymbolIOS;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCurrentPlanId() {
        return this.currentPlanId;
    }

    public final PurchaseIOS copy(AdvancedCommerceInfoIOS advancedCommerceInfoIOS, String appAccountToken, String appBundleIdIOS, SubscriptionBillingPlanTypeIOS billingPlanTypeIOS, TransactionCommitmentInfoIOS commitmentInfoIOS, String countryCodeIOS, String currencyCodeIOS, String currencySymbolIOS, String currentPlanId, String environmentIOS, Double expirationDateIOS, String id, List<String> ids, boolean isAutoRenewing, Boolean isUpgradedIOS, PurchaseOfferIOS offerIOS, Double originalTransactionDateIOS, String originalTransactionIdentifierIOS, String ownershipTypeIOS, IapPlatform platform, String productId, PurchaseState purchaseState, String purchaseToken, int quantity, Integer quantityIOS, String reasonIOS, String reasonStringRepresentationIOS, RenewalInfoIOS renewalInfoIOS, Double revocationDateIOS, String revocationReasonIOS, IapStore store, String storefrontCountryCodeIOS, String subscriptionGroupIdIOS, double transactionDate, String transactionId, String transactionReasonIOS, String webOrderLineItemIdIOS) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseState, "purchaseState");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        return new PurchaseIOS(advancedCommerceInfoIOS, appAccountToken, appBundleIdIOS, billingPlanTypeIOS, commitmentInfoIOS, countryCodeIOS, currencyCodeIOS, currencySymbolIOS, currentPlanId, environmentIOS, expirationDateIOS, id, ids, isAutoRenewing, isUpgradedIOS, offerIOS, originalTransactionDateIOS, originalTransactionIdentifierIOS, ownershipTypeIOS, platform, productId, purchaseState, purchaseToken, quantity, quantityIOS, reasonIOS, reasonStringRepresentationIOS, renewalInfoIOS, revocationDateIOS, revocationReasonIOS, store, storefrontCountryCodeIOS, subscriptionGroupIdIOS, transactionDate, transactionId, transactionReasonIOS, webOrderLineItemIdIOS);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseIOS)) {
            return false;
        }
        PurchaseIOS purchaseIOS = (PurchaseIOS) other;
        return Intrinsics.areEqual(this.advancedCommerceInfoIOS, purchaseIOS.advancedCommerceInfoIOS) && Intrinsics.areEqual(this.appAccountToken, purchaseIOS.appAccountToken) && Intrinsics.areEqual(this.appBundleIdIOS, purchaseIOS.appBundleIdIOS) && this.billingPlanTypeIOS == purchaseIOS.billingPlanTypeIOS && Intrinsics.areEqual(this.commitmentInfoIOS, purchaseIOS.commitmentInfoIOS) && Intrinsics.areEqual(this.countryCodeIOS, purchaseIOS.countryCodeIOS) && Intrinsics.areEqual(this.currencyCodeIOS, purchaseIOS.currencyCodeIOS) && Intrinsics.areEqual(this.currencySymbolIOS, purchaseIOS.currencySymbolIOS) && Intrinsics.areEqual(this.currentPlanId, purchaseIOS.currentPlanId) && Intrinsics.areEqual(this.environmentIOS, purchaseIOS.environmentIOS) && Intrinsics.areEqual((Object) this.expirationDateIOS, (Object) purchaseIOS.expirationDateIOS) && Intrinsics.areEqual(this.id, purchaseIOS.id) && Intrinsics.areEqual(this.ids, purchaseIOS.ids) && this.isAutoRenewing == purchaseIOS.isAutoRenewing && Intrinsics.areEqual(this.isUpgradedIOS, purchaseIOS.isUpgradedIOS) && Intrinsics.areEqual(this.offerIOS, purchaseIOS.offerIOS) && Intrinsics.areEqual((Object) this.originalTransactionDateIOS, (Object) purchaseIOS.originalTransactionDateIOS) && Intrinsics.areEqual(this.originalTransactionIdentifierIOS, purchaseIOS.originalTransactionIdentifierIOS) && Intrinsics.areEqual(this.ownershipTypeIOS, purchaseIOS.ownershipTypeIOS) && this.platform == purchaseIOS.platform && Intrinsics.areEqual(this.productId, purchaseIOS.productId) && this.purchaseState == purchaseIOS.purchaseState && Intrinsics.areEqual(this.purchaseToken, purchaseIOS.purchaseToken) && this.quantity == purchaseIOS.quantity && Intrinsics.areEqual(this.quantityIOS, purchaseIOS.quantityIOS) && Intrinsics.areEqual(this.reasonIOS, purchaseIOS.reasonIOS) && Intrinsics.areEqual(this.reasonStringRepresentationIOS, purchaseIOS.reasonStringRepresentationIOS) && Intrinsics.areEqual(this.renewalInfoIOS, purchaseIOS.renewalInfoIOS) && Intrinsics.areEqual((Object) this.revocationDateIOS, (Object) purchaseIOS.revocationDateIOS) && Intrinsics.areEqual(this.revocationReasonIOS, purchaseIOS.revocationReasonIOS) && this.store == purchaseIOS.store && Intrinsics.areEqual(this.storefrontCountryCodeIOS, purchaseIOS.storefrontCountryCodeIOS) && Intrinsics.areEqual(this.subscriptionGroupIdIOS, purchaseIOS.subscriptionGroupIdIOS) && Double.compare(this.transactionDate, purchaseIOS.transactionDate) == 0 && Intrinsics.areEqual(this.transactionId, purchaseIOS.transactionId) && Intrinsics.areEqual(this.transactionReasonIOS, purchaseIOS.transactionReasonIOS) && Intrinsics.areEqual(this.webOrderLineItemIdIOS, purchaseIOS.webOrderLineItemIdIOS);
    }

    public int hashCode() {
        AdvancedCommerceInfoIOS advancedCommerceInfoIOS = this.advancedCommerceInfoIOS;
        int iHashCode = (advancedCommerceInfoIOS == null ? 0 : advancedCommerceInfoIOS.hashCode()) * 31;
        String str = this.appAccountToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.appBundleIdIOS;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS = this.billingPlanTypeIOS;
        int iHashCode4 = (iHashCode3 + (subscriptionBillingPlanTypeIOS == null ? 0 : subscriptionBillingPlanTypeIOS.hashCode())) * 31;
        TransactionCommitmentInfoIOS transactionCommitmentInfoIOS = this.commitmentInfoIOS;
        int iHashCode5 = (iHashCode4 + (transactionCommitmentInfoIOS == null ? 0 : transactionCommitmentInfoIOS.hashCode())) * 31;
        String str3 = this.countryCodeIOS;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.currencyCodeIOS;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.currencySymbolIOS;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.currentPlanId;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.environmentIOS;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d = this.expirationDateIOS;
        int iHashCode11 = (((iHashCode10 + (d == null ? 0 : d.hashCode())) * 31) + this.id.hashCode()) * 31;
        List<String> list = this.ids;
        int iHashCode12 = (((iHashCode11 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.isAutoRenewing)) * 31;
        Boolean bool = this.isUpgradedIOS;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        PurchaseOfferIOS purchaseOfferIOS = this.offerIOS;
        int iHashCode14 = (iHashCode13 + (purchaseOfferIOS == null ? 0 : purchaseOfferIOS.hashCode())) * 31;
        Double d2 = this.originalTransactionDateIOS;
        int iHashCode15 = (iHashCode14 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str8 = this.originalTransactionIdentifierIOS;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.ownershipTypeIOS;
        int iHashCode17 = (((((((iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.platform.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.purchaseState.hashCode()) * 31;
        String str10 = this.purchaseToken;
        int iHashCode18 = (((iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31;
        Integer num = this.quantityIOS;
        int iHashCode19 = (iHashCode18 + (num == null ? 0 : num.hashCode())) * 31;
        String str11 = this.reasonIOS;
        int iHashCode20 = (iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.reasonStringRepresentationIOS;
        int iHashCode21 = (iHashCode20 + (str12 == null ? 0 : str12.hashCode())) * 31;
        RenewalInfoIOS renewalInfoIOS = this.renewalInfoIOS;
        int iHashCode22 = (iHashCode21 + (renewalInfoIOS == null ? 0 : renewalInfoIOS.hashCode())) * 31;
        Double d3 = this.revocationDateIOS;
        int iHashCode23 = (iHashCode22 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str13 = this.revocationReasonIOS;
        int iHashCode24 = (((iHashCode23 + (str13 == null ? 0 : str13.hashCode())) * 31) + this.store.hashCode()) * 31;
        String str14 = this.storefrontCountryCodeIOS;
        int iHashCode25 = (iHashCode24 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.subscriptionGroupIdIOS;
        int iHashCode26 = (((((iHashCode25 + (str15 == null ? 0 : str15.hashCode())) * 31) + Double.hashCode(this.transactionDate)) * 31) + this.transactionId.hashCode()) * 31;
        String str16 = this.transactionReasonIOS;
        int iHashCode27 = (iHashCode26 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.webOrderLineItemIdIOS;
        return iHashCode27 + (str17 != null ? str17.hashCode() : 0);
    }

    public String toString() {
        return "PurchaseIOS(advancedCommerceInfoIOS=" + this.advancedCommerceInfoIOS + ", appAccountToken=" + this.appAccountToken + ", appBundleIdIOS=" + this.appBundleIdIOS + ", billingPlanTypeIOS=" + this.billingPlanTypeIOS + ", commitmentInfoIOS=" + this.commitmentInfoIOS + ", countryCodeIOS=" + this.countryCodeIOS + ", currencyCodeIOS=" + this.currencyCodeIOS + ", currencySymbolIOS=" + this.currencySymbolIOS + ", currentPlanId=" + this.currentPlanId + ", environmentIOS=" + this.environmentIOS + ", expirationDateIOS=" + this.expirationDateIOS + ", id=" + this.id + ", ids=" + this.ids + ", isAutoRenewing=" + this.isAutoRenewing + ", isUpgradedIOS=" + this.isUpgradedIOS + ", offerIOS=" + this.offerIOS + ", originalTransactionDateIOS=" + this.originalTransactionDateIOS + ", originalTransactionIdentifierIOS=" + this.originalTransactionIdentifierIOS + ", ownershipTypeIOS=" + this.ownershipTypeIOS + ", platform=" + this.platform + ", productId=" + this.productId + ", purchaseState=" + this.purchaseState + ", purchaseToken=" + this.purchaseToken + ", quantity=" + this.quantity + ", quantityIOS=" + this.quantityIOS + ", reasonIOS=" + this.reasonIOS + ", reasonStringRepresentationIOS=" + this.reasonStringRepresentationIOS + ", renewalInfoIOS=" + this.renewalInfoIOS + ", revocationDateIOS=" + this.revocationDateIOS + ", revocationReasonIOS=" + this.revocationReasonIOS + ", store=" + this.store + ", storefrontCountryCodeIOS=" + this.storefrontCountryCodeIOS + ", subscriptionGroupIdIOS=" + this.subscriptionGroupIdIOS + ", transactionDate=" + this.transactionDate + ", transactionId=" + this.transactionId + ", transactionReasonIOS=" + this.transactionReasonIOS + ", webOrderLineItemIdIOS=" + this.webOrderLineItemIdIOS + ")";
    }

    public PurchaseIOS(AdvancedCommerceInfoIOS advancedCommerceInfoIOS, String str, String str2, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, TransactionCommitmentInfoIOS transactionCommitmentInfoIOS, String str3, String str4, String str5, String str6, String str7, Double d, String id, List<String> list, boolean z, Boolean bool, PurchaseOfferIOS purchaseOfferIOS, Double d2, String str8, String str9, IapPlatform platform, String productId, PurchaseState purchaseState, String str10, int i, Integer num, String str11, String str12, RenewalInfoIOS renewalInfoIOS, Double d3, String str13, IapStore store, String str14, String str15, double d4, String transactionId, String str16, String str17) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseState, "purchaseState");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        this.advancedCommerceInfoIOS = advancedCommerceInfoIOS;
        this.appAccountToken = str;
        this.appBundleIdIOS = str2;
        this.billingPlanTypeIOS = subscriptionBillingPlanTypeIOS;
        this.commitmentInfoIOS = transactionCommitmentInfoIOS;
        this.countryCodeIOS = str3;
        this.currencyCodeIOS = str4;
        this.currencySymbolIOS = str5;
        this.currentPlanId = str6;
        this.environmentIOS = str7;
        this.expirationDateIOS = d;
        this.id = id;
        this.ids = list;
        this.isAutoRenewing = z;
        this.isUpgradedIOS = bool;
        this.offerIOS = purchaseOfferIOS;
        this.originalTransactionDateIOS = d2;
        this.originalTransactionIdentifierIOS = str8;
        this.ownershipTypeIOS = str9;
        this.platform = platform;
        this.productId = productId;
        this.purchaseState = purchaseState;
        this.purchaseToken = str10;
        this.quantity = i;
        this.quantityIOS = num;
        this.reasonIOS = str11;
        this.reasonStringRepresentationIOS = str12;
        this.renewalInfoIOS = renewalInfoIOS;
        this.revocationDateIOS = d3;
        this.revocationReasonIOS = str13;
        this.store = store;
        this.storefrontCountryCodeIOS = str14;
        this.subscriptionGroupIdIOS = str15;
        this.transactionDate = d4;
        this.transactionId = transactionId;
        this.transactionReasonIOS = str16;
        this.webOrderLineItemIdIOS = str17;
    }

    public /* synthetic */ PurchaseIOS(AdvancedCommerceInfoIOS advancedCommerceInfoIOS, String str, String str2, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, TransactionCommitmentInfoIOS transactionCommitmentInfoIOS, String str3, String str4, String str5, String str6, String str7, Double d, String str8, List list, boolean z, Boolean bool, PurchaseOfferIOS purchaseOfferIOS, Double d2, String str9, String str10, IapPlatform iapPlatform, String str11, PurchaseState purchaseState, String str12, int i, Integer num, String str13, String str14, RenewalInfoIOS renewalInfoIOS, Double d3, String str15, IapStore iapStore, String str16, String str17, double d4, String str18, String str19, String str20, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : advancedCommerceInfoIOS, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : subscriptionBillingPlanTypeIOS, (i2 & 16) != 0 ? null : transactionCommitmentInfoIOS, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? null : d, str8, (i2 & 4096) != 0 ? null : list, z, (i2 & 16384) != 0 ? null : bool, (32768 & i2) != 0 ? null : purchaseOfferIOS, (65536 & i2) != 0 ? null : d2, (131072 & i2) != 0 ? null : str9, (262144 & i2) != 0 ? null : str10, iapPlatform, str11, purchaseState, (4194304 & i2) != 0 ? null : str12, i, (16777216 & i2) != 0 ? null : num, (33554432 & i2) != 0 ? null : str13, (67108864 & i2) != 0 ? null : str14, (134217728 & i2) != 0 ? null : renewalInfoIOS, (268435456 & i2) != 0 ? null : d3, (536870912 & i2) != 0 ? null : str15, iapStore, (i2 & Integer.MIN_VALUE) != 0 ? null : str16, (i3 & 1) != 0 ? null : str17, d4, str18, (i3 & 8) != 0 ? null : str19, (i3 & 16) != 0 ? null : str20);
    }

    public final AdvancedCommerceInfoIOS getAdvancedCommerceInfoIOS() {
        return this.advancedCommerceInfoIOS;
    }

    public final String getAppAccountToken() {
        return this.appAccountToken;
    }

    public final String getAppBundleIdIOS() {
        return this.appBundleIdIOS;
    }

    public final SubscriptionBillingPlanTypeIOS getBillingPlanTypeIOS() {
        return this.billingPlanTypeIOS;
    }

    public final TransactionCommitmentInfoIOS getCommitmentInfoIOS() {
        return this.commitmentInfoIOS;
    }

    public final String getCountryCodeIOS() {
        return this.countryCodeIOS;
    }

    public final String getCurrencyCodeIOS() {
        return this.currencyCodeIOS;
    }

    public final String getCurrencySymbolIOS() {
        return this.currencySymbolIOS;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public String getCurrentPlanId() {
        return this.currentPlanId;
    }

    public final String getEnvironmentIOS() {
        return this.environmentIOS;
    }

    public final Double getExpirationDateIOS() {
        return this.expirationDateIOS;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public String getId() {
        return this.id;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public List<String> getIds() {
        return this.ids;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public boolean isAutoRenewing() {
        return this.isAutoRenewing;
    }

    public final Boolean isUpgradedIOS() {
        return this.isUpgradedIOS;
    }

    public final PurchaseOfferIOS getOfferIOS() {
        return this.offerIOS;
    }

    public final Double getOriginalTransactionDateIOS() {
        return this.originalTransactionDateIOS;
    }

    public final String getOriginalTransactionIdentifierIOS() {
        return this.originalTransactionIdentifierIOS;
    }

    public final String getOwnershipTypeIOS() {
        return this.ownershipTypeIOS;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public IapPlatform getPlatform() {
        return this.platform;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public String getProductId() {
        return this.productId;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public PurchaseState getPurchaseState() {
        return this.purchaseState;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public String getPurchaseToken() {
        return this.purchaseToken;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public int getQuantity() {
        return this.quantity;
    }

    public final Integer getQuantityIOS() {
        return this.quantityIOS;
    }

    public final String getReasonIOS() {
        return this.reasonIOS;
    }

    public final String getReasonStringRepresentationIOS() {
        return this.reasonStringRepresentationIOS;
    }

    public final RenewalInfoIOS getRenewalInfoIOS() {
        return this.renewalInfoIOS;
    }

    public final Double getRevocationDateIOS() {
        return this.revocationDateIOS;
    }

    public final String getRevocationReasonIOS() {
        return this.revocationReasonIOS;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public IapStore getStore() {
        return this.store;
    }

    public final String getStorefrontCountryCodeIOS() {
        return this.storefrontCountryCodeIOS;
    }

    public final String getSubscriptionGroupIdIOS() {
        return this.subscriptionGroupIdIOS;
    }

    @Override // dev.hyo.openiap.PurchaseCommon
    public double getTransactionDate() {
        return this.transactionDate;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public final String getTransactionReasonIOS() {
        return this.transactionReasonIOS;
    }

    public final String getWebOrderLineItemIdIOS() {
        return this.webOrderLineItemIdIOS;
    }

    /* JADX INFO: compiled from: Types.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Ldev/hyo/openiap/PurchaseIOS$Companion;", "", "<init>", "()V", "fromJson", "Ldev/hyo/openiap/PurchaseIOS;", "json", "", "", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PurchaseIOS fromJson(Map<String, ? extends Object> json) {
            SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS;
            ArrayList arrayList;
            IapPlatform iapPlatformFromJson;
            Object objM4249constructorimpl;
            Object objM4249constructorimpl2;
            Object objM4249constructorimpl3;
            Intrinsics.checkNotNullParameter(json, "json");
            Object obj = json.get("advancedCommerceInfoIOS");
            Map<String, ? extends Object> map = obj instanceof Map ? (Map) obj : null;
            AdvancedCommerceInfoIOS advancedCommerceInfoIOSFromJson = map != null ? AdvancedCommerceInfoIOS.INSTANCE.fromJson(map) : null;
            Object obj2 = json.get("appAccountToken");
            String str = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = json.get("appBundleIdIOS");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = json.get("billingPlanTypeIOS");
            String str3 = obj4 instanceof String ? (String) obj4 : null;
            if (str3 != null) {
                Companion companion = PurchaseIOS.INSTANCE;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4249constructorimpl3 = Result.m4249constructorimpl(SubscriptionBillingPlanTypeIOS.INSTANCE.fromJson(str3));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4249constructorimpl3 = Result.m4249constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4255isFailureimpl(objM4249constructorimpl3)) {
                    objM4249constructorimpl3 = null;
                }
                SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS2 = (SubscriptionBillingPlanTypeIOS) objM4249constructorimpl3;
                if (subscriptionBillingPlanTypeIOS2 == null) {
                    subscriptionBillingPlanTypeIOS2 = SubscriptionBillingPlanTypeIOS.Unknown;
                }
                subscriptionBillingPlanTypeIOS = subscriptionBillingPlanTypeIOS2;
            } else {
                subscriptionBillingPlanTypeIOS = null;
            }
            Object obj5 = json.get("commitmentInfoIOS");
            Map<String, ? extends Object> map2 = obj5 instanceof Map ? (Map) obj5 : null;
            TransactionCommitmentInfoIOS transactionCommitmentInfoIOSFromJson = map2 != null ? TransactionCommitmentInfoIOS.INSTANCE.fromJson(map2) : null;
            Object obj6 = json.get("countryCodeIOS");
            String str4 = obj6 instanceof String ? (String) obj6 : null;
            Object obj7 = json.get("currencyCodeIOS");
            String str5 = obj7 instanceof String ? (String) obj7 : null;
            Object obj8 = json.get("currencySymbolIOS");
            String str6 = obj8 instanceof String ? (String) obj8 : null;
            Object obj9 = json.get("currentPlanId");
            String str7 = obj9 instanceof String ? (String) obj9 : null;
            Object obj10 = json.get("environmentIOS");
            String str8 = obj10 instanceof String ? (String) obj10 : null;
            Object obj11 = json.get("expirationDateIOS");
            Number number = obj11 instanceof Number ? (Number) obj11 : null;
            Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
            Object obj12 = json.get("id");
            String str9 = obj12 instanceof String ? (String) obj12 : null;
            String str10 = str9 == null ? "" : str9;
            Object obj13 = json.get("ids");
            List list = obj13 instanceof List ? (List) obj13 : null;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Iterator it2 = it;
                    String str11 = next instanceof String ? (String) next : null;
                    if (str11 != null) {
                        arrayList2.add(str11);
                    }
                    it = it2;
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            Object obj14 = json.get("isAutoRenewing");
            Boolean bool = obj14 instanceof Boolean ? (Boolean) obj14 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Object obj15 = json.get("isUpgradedIOS");
            Boolean bool2 = obj15 instanceof Boolean ? (Boolean) obj15 : null;
            Object obj16 = json.get("offerIOS");
            Map<String, ? extends Object> map3 = obj16 instanceof Map ? (Map) obj16 : null;
            PurchaseOfferIOS purchaseOfferIOSFromJson = map3 != null ? PurchaseOfferIOS.INSTANCE.fromJson(map3) : null;
            Object obj17 = json.get("originalTransactionDateIOS");
            Number number2 = obj17 instanceof Number ? (Number) obj17 : null;
            Double dValueOf2 = number2 != null ? Double.valueOf(number2.doubleValue()) : null;
            Object obj18 = json.get("originalTransactionIdentifierIOS");
            String str12 = obj18 instanceof String ? (String) obj18 : null;
            Object obj19 = json.get("ownershipTypeIOS");
            String str13 = obj19 instanceof String ? (String) obj19 : null;
            Object obj20 = json.get("platform");
            String str14 = obj20 instanceof String ? (String) obj20 : null;
            if (str14 == null || (iapPlatformFromJson = IapPlatform.INSTANCE.fromJson(str14)) == null) {
                iapPlatformFromJson = IapPlatform.Ios;
            }
            IapPlatform iapPlatform = iapPlatformFromJson;
            Object obj21 = json.get("productId");
            String str15 = obj21 instanceof String ? (String) obj21 : null;
            String str16 = str15 == null ? "" : str15;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                Object obj22 = json.get(InAppPurchaseConstants.PURCHASE_STATE);
                String str17 = obj22 instanceof String ? (String) obj22 : null;
                objM4249constructorimpl = Result.m4249constructorimpl(str17 != null ? PurchaseState.INSTANCE.fromJson(str17) : null);
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                objM4249constructorimpl = Result.m4249constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl)) {
                objM4249constructorimpl = null;
            }
            PurchaseState purchaseState = (PurchaseState) objM4249constructorimpl;
            if (purchaseState == null) {
                purchaseState = PurchaseState.Unknown;
            }
            PurchaseState purchaseState2 = purchaseState;
            Object obj23 = json.get("purchaseToken");
            String str18 = obj23 instanceof String ? (String) obj23 : null;
            Object obj24 = json.get(FirebaseAnalytics.Param.QUANTITY);
            Number number3 = obj24 instanceof Number ? (Number) obj24 : null;
            int iIntValue = number3 != null ? number3.intValue() : 0;
            Object obj25 = json.get("quantityIOS");
            Number number4 = obj25 instanceof Number ? (Number) obj25 : null;
            Integer numValueOf = number4 != null ? Integer.valueOf(number4.intValue()) : null;
            Object obj26 = json.get("reasonIOS");
            String str19 = obj26 instanceof String ? (String) obj26 : null;
            Object obj27 = json.get("reasonStringRepresentationIOS");
            String str20 = obj27 instanceof String ? (String) obj27 : null;
            Object obj28 = json.get("renewalInfoIOS");
            Map<String, ? extends Object> map4 = obj28 instanceof Map ? (Map) obj28 : null;
            RenewalInfoIOS renewalInfoIOSFromJson = map4 != null ? RenewalInfoIOS.INSTANCE.fromJson(map4) : null;
            Object obj29 = json.get("revocationDateIOS");
            Number number5 = obj29 instanceof Number ? (Number) obj29 : null;
            Double dValueOf3 = number5 != null ? Double.valueOf(number5.doubleValue()) : null;
            Object obj30 = json.get("revocationReasonIOS");
            String str21 = obj30 instanceof String ? (String) obj30 : null;
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Companion companion8 = this;
                Object obj31 = json.get("store");
                String str22 = obj31 instanceof String ? (String) obj31 : null;
                objM4249constructorimpl2 = Result.m4249constructorimpl(str22 != null ? IapStore.INSTANCE.fromJson(str22) : null);
            } catch (Throwable th3) {
                Result.Companion companion9 = Result.INSTANCE;
                objM4249constructorimpl2 = Result.m4249constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m4255isFailureimpl(objM4249constructorimpl2)) {
                objM4249constructorimpl2 = null;
            }
            IapStore iapStore = (IapStore) objM4249constructorimpl2;
            if (iapStore == null) {
                iapStore = IapStore.Unknown;
            }
            Object obj32 = json.get("storefrontCountryCodeIOS");
            String str23 = obj32 instanceof String ? (String) obj32 : null;
            Object obj33 = json.get("subscriptionGroupIdIOS");
            String str24 = obj33 instanceof String ? (String) obj33 : null;
            Object obj34 = json.get("transactionDate");
            Number number6 = obj34 instanceof Number ? (Number) obj34 : null;
            double dDoubleValue = number6 != null ? number6.doubleValue() : 0.0d;
            Object obj35 = json.get("transactionId");
            String str25 = obj35 instanceof String ? (String) obj35 : null;
            String str26 = str25 == null ? "" : str25;
            Object obj36 = json.get("transactionReasonIOS");
            String str27 = obj36 instanceof String ? (String) obj36 : null;
            Object obj37 = json.get("webOrderLineItemIdIOS");
            return new PurchaseIOS(advancedCommerceInfoIOSFromJson, str, str2, subscriptionBillingPlanTypeIOS, transactionCommitmentInfoIOSFromJson, str4, str5, str6, str7, str8, dValueOf, str10, arrayList, zBooleanValue, bool2, purchaseOfferIOSFromJson, dValueOf2, str12, str13, iapPlatform, str16, purchaseState2, str18, iIntValue, numValueOf, str19, str20, renewalInfoIOSFromJson, dValueOf3, str21, iapStore, str23, str24, dDoubleValue, str26, str27, obj37 instanceof String ? (String) obj37 : null);
        }
    }

    @Override // dev.hyo.openiap.Purchase
    public Map<String, Object> toJson() {
        Pair[] pairArr = new Pair[38];
        pairArr[0] = TuplesKt.to("__typename", "PurchaseIOS");
        AdvancedCommerceInfoIOS advancedCommerceInfoIOS = this.advancedCommerceInfoIOS;
        pairArr[1] = TuplesKt.to("advancedCommerceInfoIOS", advancedCommerceInfoIOS != null ? advancedCommerceInfoIOS.toJson() : null);
        pairArr[2] = TuplesKt.to("appAccountToken", this.appAccountToken);
        pairArr[3] = TuplesKt.to("appBundleIdIOS", this.appBundleIdIOS);
        SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS = this.billingPlanTypeIOS;
        pairArr[4] = TuplesKt.to("billingPlanTypeIOS", subscriptionBillingPlanTypeIOS != null ? subscriptionBillingPlanTypeIOS.toJson() : null);
        TransactionCommitmentInfoIOS transactionCommitmentInfoIOS = this.commitmentInfoIOS;
        pairArr[5] = TuplesKt.to("commitmentInfoIOS", transactionCommitmentInfoIOS != null ? transactionCommitmentInfoIOS.toJson() : null);
        pairArr[6] = TuplesKt.to("countryCodeIOS", this.countryCodeIOS);
        pairArr[7] = TuplesKt.to("currencyCodeIOS", this.currencyCodeIOS);
        pairArr[8] = TuplesKt.to("currencySymbolIOS", this.currencySymbolIOS);
        pairArr[9] = TuplesKt.to("currentPlanId", getCurrentPlanId());
        pairArr[10] = TuplesKt.to("environmentIOS", this.environmentIOS);
        pairArr[11] = TuplesKt.to("expirationDateIOS", this.expirationDateIOS);
        pairArr[12] = TuplesKt.to("id", getId());
        pairArr[13] = TuplesKt.to("ids", getIds());
        pairArr[14] = TuplesKt.to("isAutoRenewing", Boolean.valueOf(isAutoRenewing()));
        pairArr[15] = TuplesKt.to("isUpgradedIOS", this.isUpgradedIOS);
        PurchaseOfferIOS purchaseOfferIOS = this.offerIOS;
        pairArr[16] = TuplesKt.to("offerIOS", purchaseOfferIOS != null ? purchaseOfferIOS.toJson() : null);
        pairArr[17] = TuplesKt.to("originalTransactionDateIOS", this.originalTransactionDateIOS);
        pairArr[18] = TuplesKt.to("originalTransactionIdentifierIOS", this.originalTransactionIdentifierIOS);
        pairArr[19] = TuplesKt.to("ownershipTypeIOS", this.ownershipTypeIOS);
        pairArr[20] = TuplesKt.to("platform", getPlatform().toJson());
        pairArr[21] = TuplesKt.to("productId", getProductId());
        pairArr[22] = TuplesKt.to(InAppPurchaseConstants.PURCHASE_STATE, getPurchaseState().toJson());
        pairArr[23] = TuplesKt.to("purchaseToken", getPurchaseToken());
        pairArr[24] = TuplesKt.to(FirebaseAnalytics.Param.QUANTITY, Integer.valueOf(getQuantity()));
        pairArr[25] = TuplesKt.to("quantityIOS", this.quantityIOS);
        pairArr[26] = TuplesKt.to("reasonIOS", this.reasonIOS);
        pairArr[27] = TuplesKt.to("reasonStringRepresentationIOS", this.reasonStringRepresentationIOS);
        RenewalInfoIOS renewalInfoIOS = this.renewalInfoIOS;
        pairArr[28] = TuplesKt.to("renewalInfoIOS", renewalInfoIOS != null ? renewalInfoIOS.toJson() : null);
        pairArr[29] = TuplesKt.to("revocationDateIOS", this.revocationDateIOS);
        pairArr[30] = TuplesKt.to("revocationReasonIOS", this.revocationReasonIOS);
        pairArr[31] = TuplesKt.to("store", getStore().toJson());
        pairArr[32] = TuplesKt.to("storefrontCountryCodeIOS", this.storefrontCountryCodeIOS);
        pairArr[33] = TuplesKt.to("subscriptionGroupIdIOS", this.subscriptionGroupIdIOS);
        pairArr[34] = TuplesKt.to("transactionDate", Double.valueOf(getTransactionDate()));
        pairArr[35] = TuplesKt.to("transactionId", this.transactionId);
        pairArr[36] = TuplesKt.to("transactionReasonIOS", this.transactionReasonIOS);
        pairArr[37] = TuplesKt.to("webOrderLineItemIdIOS", this.webOrderLineItemIdIOS);
        return MapsKt.mapOf(pairArr);
    }
}
