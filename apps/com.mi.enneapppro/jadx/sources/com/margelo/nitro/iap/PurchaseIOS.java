package com.margelo.nitro.iap;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PurchaseIOS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010\b\n\u0002\b)\b\u0087\b\u0018\u0000 \u0095\u00012\u00020\u0001:\u0002\u0095\u0001Bç\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\u0013\u0012\u0006\u0010\"\u001a\u00020#\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010%\u001a\u00020&\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010*\u001a\u0004\u0018\u00010+\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010.\u001a\u00020/\u0012\b\u00100\u001a\u0004\u0018\u00010\u0005\u0012\b\u00101\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u00102\u001a\u00020&\u0012\u0006\u00103\u001a\u00020\u0013\u0012\b\u00104\u001a\u0004\u0018\u00010\u0005\u0012\b\u00105\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b6\u00107J\u0013\u0010j\u001a\u00020\u00172\b\u0010k\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010l\u001a\u00020mH\u0016J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010y\u001a\u00020\u0013HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010{\u001a\u00020\u0017HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020 HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0013HÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020#HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020&HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020/HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u008f\u0001\u001a\u00020&HÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020\u0013HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J´\u0003\u0010\u0093\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u00132\b\b\u0002\u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010%\u001a\u00020&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010.\u001a\u00020/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u00102\u001a\u00020&2\b\b\u0002\u00103\u001a\u00020\u00132\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\n\u0010\u0094\u0001\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010;R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010;R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010;R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010;R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010;R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0016\u0010\u0016\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010LR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010MR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010GR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010;R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010;R\u0016\u0010\u001f\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0016\u0010!\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010IR\u0016\u0010\"\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010;R\u0016\u0010%\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0018\u0010'\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010GR\u0018\u0010(\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010;R\u0018\u0010)\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010;R\u0018\u0010*\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u0018\u0010,\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u0010GR\u0018\u0010-\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010;R\u0016\u0010.\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0018\u00100\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u0010;R\u0018\u00101\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010;R\u0016\u00102\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010ZR\u0016\u00103\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u0010IR\u0018\u00104\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bh\u0010;R\u0018\u00105\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u0010;¨\u0006\u0096\u0001"}, d2 = {"Lcom/margelo/nitro/iap/PurchaseIOS;", "", "advancedCommerceInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceInfoIOS;", "appAccountToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "appBundleIdIOS", "billingPlanTypeIOS", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "commitmentInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_TransactionCommitmentInfoIOS;", "countryCodeIOS", "currencyCodeIOS", "currencySymbolIOS", "currentPlanId", "environmentIOS", "expirationDateIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "id", "", "ids", "Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "isAutoRenewing", "", "isUpgradedIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "offerIOS", "Lcom/margelo/nitro/iap/Variant_NullType_PurchaseOfferIOS;", "originalTransactionDateIOS", "originalTransactionIdentifierIOS", "ownershipTypeIOS", "platform", "Lcom/margelo/nitro/iap/IapPlatform;", "productId", InAppPurchaseConstants.PURCHASE_STATE, "Lcom/margelo/nitro/iap/PurchaseState;", "purchaseToken", FirebaseAnalytics.Param.QUANTITY, "", "quantityIOS", "reasonIOS", "reasonStringRepresentationIOS", "renewalInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_RenewalInfoIOS;", "revocationDateIOS", "revocationReasonIOS", "store", "Lcom/margelo/nitro/iap/IapStore;", "storefrontCountryCodeIOS", "subscriptionGroupIdIOS", "transactionDate", "transactionId", "transactionReasonIOS", "webOrderLineItemIdIOS", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceInfoIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;Lcom/margelo/nitro/iap/Variant_NullType_TransactionCommitmentInfoIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_Double;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;ZLcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_PurchaseOfferIOS;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/IapPlatform;Ljava/lang/String;Lcom/margelo/nitro/iap/PurchaseState;Lcom/margelo/nitro/iap/Variant_NullType_String;DLcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_RenewalInfoIOS;Lcom/margelo/nitro/iap/Variant_NullType_Double;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/IapStore;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;DLjava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;)V", "getAdvancedCommerceInfoIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceInfoIOS;", "getAppAccountToken", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getAppBundleIdIOS", "getBillingPlanTypeIOS", "()Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "getCommitmentInfoIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_TransactionCommitmentInfoIOS;", "getCountryCodeIOS", "getCurrencyCodeIOS", "getCurrencySymbolIOS", "getCurrentPlanId", "getEnvironmentIOS", "getExpirationDateIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_Double;", "getId", "()Ljava/lang/String;", "getIds", "()Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "()Z", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "getOfferIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_PurchaseOfferIOS;", "getOriginalTransactionDateIOS", "getOriginalTransactionIdentifierIOS", "getOwnershipTypeIOS", "getPlatform", "()Lcom/margelo/nitro/iap/IapPlatform;", "getProductId", "getPurchaseState", "()Lcom/margelo/nitro/iap/PurchaseState;", "getPurchaseToken", "getQuantity", "()D", "getQuantityIOS", "getReasonIOS", "getReasonStringRepresentationIOS", "getRenewalInfoIOS", "()Lcom/margelo/nitro/iap/Variant_NullType_RenewalInfoIOS;", "getRevocationDateIOS", "getRevocationReasonIOS", "getStore", "()Lcom/margelo/nitro/iap/IapStore;", "getStorefrontCountryCodeIOS", "getSubscriptionGroupIdIOS", "getTransactionDate", "getTransactionId", "getTransactionReasonIOS", "getWebOrderLineItemIdIOS", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PurchaseIOS {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_AdvancedCommerceInfoIOS advancedCommerceInfoIOS;
    private final Variant_NullType_String appAccountToken;
    private final Variant_NullType_String appBundleIdIOS;
    private final SubscriptionBillingPlanTypeIOS billingPlanTypeIOS;
    private final Variant_NullType_TransactionCommitmentInfoIOS commitmentInfoIOS;
    private final Variant_NullType_String countryCodeIOS;
    private final Variant_NullType_String currencyCodeIOS;
    private final Variant_NullType_String currencySymbolIOS;
    private final Variant_NullType_String currentPlanId;
    private final Variant_NullType_String environmentIOS;
    private final Variant_NullType_Double expirationDateIOS;
    private final String id;
    private final Variant_NullType_Array_String_ ids;
    private final boolean isAutoRenewing;
    private final Variant_NullType_Boolean isUpgradedIOS;
    private final Variant_NullType_PurchaseOfferIOS offerIOS;
    private final Variant_NullType_Double originalTransactionDateIOS;
    private final Variant_NullType_String originalTransactionIdentifierIOS;
    private final Variant_NullType_String ownershipTypeIOS;
    private final IapPlatform platform;
    private final String productId;
    private final PurchaseState purchaseState;
    private final Variant_NullType_String purchaseToken;
    private final double quantity;
    private final Variant_NullType_Double quantityIOS;
    private final Variant_NullType_String reasonIOS;
    private final Variant_NullType_String reasonStringRepresentationIOS;
    private final Variant_NullType_RenewalInfoIOS renewalInfoIOS;
    private final Variant_NullType_Double revocationDateIOS;
    private final Variant_NullType_String revocationReasonIOS;
    private final IapStore store;
    private final Variant_NullType_String storefrontCountryCodeIOS;
    private final Variant_NullType_String subscriptionGroupIdIOS;
    private final double transactionDate;
    private final String transactionId;
    private final Variant_NullType_String transactionReasonIOS;
    private final Variant_NullType_String webOrderLineItemIdIOS;

    public static /* synthetic */ PurchaseIOS copy$default(PurchaseIOS purchaseIOS, Variant_NullType_AdvancedCommerceInfoIOS variant_NullType_AdvancedCommerceInfoIOS, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Variant_NullType_TransactionCommitmentInfoIOS variant_NullType_TransactionCommitmentInfoIOS, Variant_NullType_String variant_NullType_String3, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7, Variant_NullType_Double variant_NullType_Double, String str, Variant_NullType_Array_String_ variant_NullType_Array_String_, boolean z, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_PurchaseOfferIOS variant_NullType_PurchaseOfferIOS, Variant_NullType_Double variant_NullType_Double2, Variant_NullType_String variant_NullType_String8, Variant_NullType_String variant_NullType_String9, IapPlatform iapPlatform, String str2, PurchaseState purchaseState, Variant_NullType_String variant_NullType_String10, double d, Variant_NullType_Double variant_NullType_Double3, Variant_NullType_String variant_NullType_String11, Variant_NullType_String variant_NullType_String12, Variant_NullType_RenewalInfoIOS variant_NullType_RenewalInfoIOS, Variant_NullType_Double variant_NullType_Double4, Variant_NullType_String variant_NullType_String13, IapStore iapStore, Variant_NullType_String variant_NullType_String14, Variant_NullType_String variant_NullType_String15, double d2, String str3, Variant_NullType_String variant_NullType_String16, Variant_NullType_String variant_NullType_String17, int i, int i2, Object obj) {
        Variant_NullType_AdvancedCommerceInfoIOS variant_NullType_AdvancedCommerceInfoIOS2 = (i & 1) != 0 ? purchaseIOS.advancedCommerceInfoIOS : variant_NullType_AdvancedCommerceInfoIOS;
        Variant_NullType_String variant_NullType_String18 = (i & 2) != 0 ? purchaseIOS.appAccountToken : variant_NullType_String;
        Variant_NullType_String variant_NullType_String19 = (i & 4) != 0 ? purchaseIOS.appBundleIdIOS : variant_NullType_String2;
        SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS2 = (i & 8) != 0 ? purchaseIOS.billingPlanTypeIOS : subscriptionBillingPlanTypeIOS;
        Variant_NullType_TransactionCommitmentInfoIOS variant_NullType_TransactionCommitmentInfoIOS2 = (i & 16) != 0 ? purchaseIOS.commitmentInfoIOS : variant_NullType_TransactionCommitmentInfoIOS;
        Variant_NullType_String variant_NullType_String20 = (i & 32) != 0 ? purchaseIOS.countryCodeIOS : variant_NullType_String3;
        Variant_NullType_String variant_NullType_String21 = (i & 64) != 0 ? purchaseIOS.currencyCodeIOS : variant_NullType_String4;
        Variant_NullType_String variant_NullType_String22 = (i & 128) != 0 ? purchaseIOS.currencySymbolIOS : variant_NullType_String5;
        Variant_NullType_String variant_NullType_String23 = (i & 256) != 0 ? purchaseIOS.currentPlanId : variant_NullType_String6;
        Variant_NullType_String variant_NullType_String24 = (i & 512) != 0 ? purchaseIOS.environmentIOS : variant_NullType_String7;
        Variant_NullType_Double variant_NullType_Double5 = (i & 1024) != 0 ? purchaseIOS.expirationDateIOS : variant_NullType_Double;
        String str4 = (i & 2048) != 0 ? purchaseIOS.id : str;
        Variant_NullType_Array_String_ variant_NullType_Array_String_2 = (i & 4096) != 0 ? purchaseIOS.ids : variant_NullType_Array_String_;
        return purchaseIOS.copy(variant_NullType_AdvancedCommerceInfoIOS2, variant_NullType_String18, variant_NullType_String19, subscriptionBillingPlanTypeIOS2, variant_NullType_TransactionCommitmentInfoIOS2, variant_NullType_String20, variant_NullType_String21, variant_NullType_String22, variant_NullType_String23, variant_NullType_String24, variant_NullType_Double5, str4, variant_NullType_Array_String_2, (i & 8192) != 0 ? purchaseIOS.isAutoRenewing : z, (i & 16384) != 0 ? purchaseIOS.isUpgradedIOS : variant_NullType_Boolean, (i & 32768) != 0 ? purchaseIOS.offerIOS : variant_NullType_PurchaseOfferIOS, (i & 65536) != 0 ? purchaseIOS.originalTransactionDateIOS : variant_NullType_Double2, (i & 131072) != 0 ? purchaseIOS.originalTransactionIdentifierIOS : variant_NullType_String8, (i & 262144) != 0 ? purchaseIOS.ownershipTypeIOS : variant_NullType_String9, (i & 524288) != 0 ? purchaseIOS.platform : iapPlatform, (i & 1048576) != 0 ? purchaseIOS.productId : str2, (i & 2097152) != 0 ? purchaseIOS.purchaseState : purchaseState, (i & 4194304) != 0 ? purchaseIOS.purchaseToken : variant_NullType_String10, (i & 8388608) != 0 ? purchaseIOS.quantity : d, (i & 16777216) != 0 ? purchaseIOS.quantityIOS : variant_NullType_Double3, (33554432 & i) != 0 ? purchaseIOS.reasonIOS : variant_NullType_String11, (i & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? purchaseIOS.reasonStringRepresentationIOS : variant_NullType_String12, (i & 134217728) != 0 ? purchaseIOS.renewalInfoIOS : variant_NullType_RenewalInfoIOS, (i & 268435456) != 0 ? purchaseIOS.revocationDateIOS : variant_NullType_Double4, (i & 536870912) != 0 ? purchaseIOS.revocationReasonIOS : variant_NullType_String13, (i & 1073741824) != 0 ? purchaseIOS.store : iapStore, (i & Integer.MIN_VALUE) != 0 ? purchaseIOS.storefrontCountryCodeIOS : variant_NullType_String14, (i2 & 1) != 0 ? purchaseIOS.subscriptionGroupIdIOS : variant_NullType_String15, (i2 & 2) != 0 ? purchaseIOS.transactionDate : d2, (i2 & 4) != 0 ? purchaseIOS.transactionId : str3, (i2 & 8) != 0 ? purchaseIOS.transactionReasonIOS : variant_NullType_String16, (i2 & 16) != 0 ? purchaseIOS.webOrderLineItemIdIOS : variant_NullType_String17);
    }

    @JvmStatic
    private static final PurchaseIOS fromCpp(Variant_NullType_AdvancedCommerceInfoIOS variant_NullType_AdvancedCommerceInfoIOS, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Variant_NullType_TransactionCommitmentInfoIOS variant_NullType_TransactionCommitmentInfoIOS, Variant_NullType_String variant_NullType_String3, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7, Variant_NullType_Double variant_NullType_Double, String str, Variant_NullType_Array_String_ variant_NullType_Array_String_, boolean z, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_PurchaseOfferIOS variant_NullType_PurchaseOfferIOS, Variant_NullType_Double variant_NullType_Double2, Variant_NullType_String variant_NullType_String8, Variant_NullType_String variant_NullType_String9, IapPlatform iapPlatform, String str2, PurchaseState purchaseState, Variant_NullType_String variant_NullType_String10, double d, Variant_NullType_Double variant_NullType_Double3, Variant_NullType_String variant_NullType_String11, Variant_NullType_String variant_NullType_String12, Variant_NullType_RenewalInfoIOS variant_NullType_RenewalInfoIOS, Variant_NullType_Double variant_NullType_Double4, Variant_NullType_String variant_NullType_String13, IapStore iapStore, Variant_NullType_String variant_NullType_String14, Variant_NullType_String variant_NullType_String15, double d2, String str3, Variant_NullType_String variant_NullType_String16, Variant_NullType_String variant_NullType_String17) {
        return INSTANCE.fromCpp(variant_NullType_AdvancedCommerceInfoIOS, variant_NullType_String, variant_NullType_String2, subscriptionBillingPlanTypeIOS, variant_NullType_TransactionCommitmentInfoIOS, variant_NullType_String3, variant_NullType_String4, variant_NullType_String5, variant_NullType_String6, variant_NullType_String7, variant_NullType_Double, str, variant_NullType_Array_String_, z, variant_NullType_Boolean, variant_NullType_PurchaseOfferIOS, variant_NullType_Double2, variant_NullType_String8, variant_NullType_String9, iapPlatform, str2, purchaseState, variant_NullType_String10, d, variant_NullType_Double3, variant_NullType_String11, variant_NullType_String12, variant_NullType_RenewalInfoIOS, variant_NullType_Double4, variant_NullType_String13, iapStore, variant_NullType_String14, variant_NullType_String15, d2, str3, variant_NullType_String16, variant_NullType_String17);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_AdvancedCommerceInfoIOS getAdvancedCommerceInfoIOS() {
        return this.advancedCommerceInfoIOS;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Variant_NullType_String getEnvironmentIOS() {
        return this.environmentIOS;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Variant_NullType_Double getExpirationDateIOS() {
        return this.expirationDateIOS;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Variant_NullType_Array_String_ getIds() {
        return this.ids;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsAutoRenewing() {
        return this.isAutoRenewing;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Variant_NullType_Boolean getIsUpgradedIOS() {
        return this.isUpgradedIOS;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Variant_NullType_PurchaseOfferIOS getOfferIOS() {
        return this.offerIOS;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Variant_NullType_Double getOriginalTransactionDateIOS() {
        return this.originalTransactionDateIOS;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Variant_NullType_String getOriginalTransactionIdentifierIOS() {
        return this.originalTransactionIdentifierIOS;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Variant_NullType_String getOwnershipTypeIOS() {
        return this.ownershipTypeIOS;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getAppAccountToken() {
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
    public final Variant_NullType_String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final double getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Variant_NullType_Double getQuantityIOS() {
        return this.quantityIOS;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Variant_NullType_String getReasonIOS() {
        return this.reasonIOS;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Variant_NullType_String getReasonStringRepresentationIOS() {
        return this.reasonStringRepresentationIOS;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Variant_NullType_RenewalInfoIOS getRenewalInfoIOS() {
        return this.renewalInfoIOS;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Variant_NullType_Double getRevocationDateIOS() {
        return this.revocationDateIOS;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getAppBundleIdIOS() {
        return this.appBundleIdIOS;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Variant_NullType_String getRevocationReasonIOS() {
        return this.revocationReasonIOS;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final IapStore getStore() {
        return this.store;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Variant_NullType_String getStorefrontCountryCodeIOS() {
        return this.storefrontCountryCodeIOS;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Variant_NullType_String getSubscriptionGroupIdIOS() {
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
    public final Variant_NullType_String getTransactionReasonIOS() {
        return this.transactionReasonIOS;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final Variant_NullType_String getWebOrderLineItemIdIOS() {
        return this.webOrderLineItemIdIOS;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SubscriptionBillingPlanTypeIOS getBillingPlanTypeIOS() {
        return this.billingPlanTypeIOS;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Variant_NullType_TransactionCommitmentInfoIOS getCommitmentInfoIOS() {
        return this.commitmentInfoIOS;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Variant_NullType_String getCountryCodeIOS() {
        return this.countryCodeIOS;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Variant_NullType_String getCurrencyCodeIOS() {
        return this.currencyCodeIOS;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Variant_NullType_String getCurrencySymbolIOS() {
        return this.currencySymbolIOS;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Variant_NullType_String getCurrentPlanId() {
        return this.currentPlanId;
    }

    public final PurchaseIOS copy(Variant_NullType_AdvancedCommerceInfoIOS advancedCommerceInfoIOS, Variant_NullType_String appAccountToken, Variant_NullType_String appBundleIdIOS, SubscriptionBillingPlanTypeIOS billingPlanTypeIOS, Variant_NullType_TransactionCommitmentInfoIOS commitmentInfoIOS, Variant_NullType_String countryCodeIOS, Variant_NullType_String currencyCodeIOS, Variant_NullType_String currencySymbolIOS, Variant_NullType_String currentPlanId, Variant_NullType_String environmentIOS, Variant_NullType_Double expirationDateIOS, String id, Variant_NullType_Array_String_ ids, boolean isAutoRenewing, Variant_NullType_Boolean isUpgradedIOS, Variant_NullType_PurchaseOfferIOS offerIOS, Variant_NullType_Double originalTransactionDateIOS, Variant_NullType_String originalTransactionIdentifierIOS, Variant_NullType_String ownershipTypeIOS, IapPlatform platform, String productId, PurchaseState purchaseState, Variant_NullType_String purchaseToken, double quantity, Variant_NullType_Double quantityIOS, Variant_NullType_String reasonIOS, Variant_NullType_String reasonStringRepresentationIOS, Variant_NullType_RenewalInfoIOS renewalInfoIOS, Variant_NullType_Double revocationDateIOS, Variant_NullType_String revocationReasonIOS, IapStore store, Variant_NullType_String storefrontCountryCodeIOS, Variant_NullType_String subscriptionGroupIdIOS, double transactionDate, String transactionId, Variant_NullType_String transactionReasonIOS, Variant_NullType_String webOrderLineItemIdIOS) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseState, "purchaseState");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        return new PurchaseIOS(advancedCommerceInfoIOS, appAccountToken, appBundleIdIOS, billingPlanTypeIOS, commitmentInfoIOS, countryCodeIOS, currencyCodeIOS, currencySymbolIOS, currentPlanId, environmentIOS, expirationDateIOS, id, ids, isAutoRenewing, isUpgradedIOS, offerIOS, originalTransactionDateIOS, originalTransactionIdentifierIOS, ownershipTypeIOS, platform, productId, purchaseState, purchaseToken, quantity, quantityIOS, reasonIOS, reasonStringRepresentationIOS, renewalInfoIOS, revocationDateIOS, revocationReasonIOS, store, storefrontCountryCodeIOS, subscriptionGroupIdIOS, transactionDate, transactionId, transactionReasonIOS, webOrderLineItemIdIOS);
    }

    public String toString() {
        return "PurchaseIOS(advancedCommerceInfoIOS=" + this.advancedCommerceInfoIOS + ", appAccountToken=" + this.appAccountToken + ", appBundleIdIOS=" + this.appBundleIdIOS + ", billingPlanTypeIOS=" + this.billingPlanTypeIOS + ", commitmentInfoIOS=" + this.commitmentInfoIOS + ", countryCodeIOS=" + this.countryCodeIOS + ", currencyCodeIOS=" + this.currencyCodeIOS + ", currencySymbolIOS=" + this.currencySymbolIOS + ", currentPlanId=" + this.currentPlanId + ", environmentIOS=" + this.environmentIOS + ", expirationDateIOS=" + this.expirationDateIOS + ", id=" + this.id + ", ids=" + this.ids + ", isAutoRenewing=" + this.isAutoRenewing + ", isUpgradedIOS=" + this.isUpgradedIOS + ", offerIOS=" + this.offerIOS + ", originalTransactionDateIOS=" + this.originalTransactionDateIOS + ", originalTransactionIdentifierIOS=" + this.originalTransactionIdentifierIOS + ", ownershipTypeIOS=" + this.ownershipTypeIOS + ", platform=" + this.platform + ", productId=" + this.productId + ", purchaseState=" + this.purchaseState + ", purchaseToken=" + this.purchaseToken + ", quantity=" + this.quantity + ", quantityIOS=" + this.quantityIOS + ", reasonIOS=" + this.reasonIOS + ", reasonStringRepresentationIOS=" + this.reasonStringRepresentationIOS + ", renewalInfoIOS=" + this.renewalInfoIOS + ", revocationDateIOS=" + this.revocationDateIOS + ", revocationReasonIOS=" + this.revocationReasonIOS + ", store=" + this.store + ", storefrontCountryCodeIOS=" + this.storefrontCountryCodeIOS + ", subscriptionGroupIdIOS=" + this.subscriptionGroupIdIOS + ", transactionDate=" + this.transactionDate + ", transactionId=" + this.transactionId + ", transactionReasonIOS=" + this.transactionReasonIOS + ", webOrderLineItemIdIOS=" + this.webOrderLineItemIdIOS + ")";
    }

    public PurchaseIOS(Variant_NullType_AdvancedCommerceInfoIOS variant_NullType_AdvancedCommerceInfoIOS, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, SubscriptionBillingPlanTypeIOS subscriptionBillingPlanTypeIOS, Variant_NullType_TransactionCommitmentInfoIOS variant_NullType_TransactionCommitmentInfoIOS, Variant_NullType_String variant_NullType_String3, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7, Variant_NullType_Double variant_NullType_Double, String id, Variant_NullType_Array_String_ variant_NullType_Array_String_, boolean z, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_PurchaseOfferIOS variant_NullType_PurchaseOfferIOS, Variant_NullType_Double variant_NullType_Double2, Variant_NullType_String variant_NullType_String8, Variant_NullType_String variant_NullType_String9, IapPlatform platform, String productId, PurchaseState purchaseState, Variant_NullType_String variant_NullType_String10, double d, Variant_NullType_Double variant_NullType_Double3, Variant_NullType_String variant_NullType_String11, Variant_NullType_String variant_NullType_String12, Variant_NullType_RenewalInfoIOS variant_NullType_RenewalInfoIOS, Variant_NullType_Double variant_NullType_Double4, Variant_NullType_String variant_NullType_String13, IapStore store, Variant_NullType_String variant_NullType_String14, Variant_NullType_String variant_NullType_String15, double d2, String transactionId, Variant_NullType_String variant_NullType_String16, Variant_NullType_String variant_NullType_String17) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseState, "purchaseState");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        this.advancedCommerceInfoIOS = variant_NullType_AdvancedCommerceInfoIOS;
        this.appAccountToken = variant_NullType_String;
        this.appBundleIdIOS = variant_NullType_String2;
        this.billingPlanTypeIOS = subscriptionBillingPlanTypeIOS;
        this.commitmentInfoIOS = variant_NullType_TransactionCommitmentInfoIOS;
        this.countryCodeIOS = variant_NullType_String3;
        this.currencyCodeIOS = variant_NullType_String4;
        this.currencySymbolIOS = variant_NullType_String5;
        this.currentPlanId = variant_NullType_String6;
        this.environmentIOS = variant_NullType_String7;
        this.expirationDateIOS = variant_NullType_Double;
        this.id = id;
        this.ids = variant_NullType_Array_String_;
        this.isAutoRenewing = z;
        this.isUpgradedIOS = variant_NullType_Boolean;
        this.offerIOS = variant_NullType_PurchaseOfferIOS;
        this.originalTransactionDateIOS = variant_NullType_Double2;
        this.originalTransactionIdentifierIOS = variant_NullType_String8;
        this.ownershipTypeIOS = variant_NullType_String9;
        this.platform = platform;
        this.productId = productId;
        this.purchaseState = purchaseState;
        this.purchaseToken = variant_NullType_String10;
        this.quantity = d;
        this.quantityIOS = variant_NullType_Double3;
        this.reasonIOS = variant_NullType_String11;
        this.reasonStringRepresentationIOS = variant_NullType_String12;
        this.renewalInfoIOS = variant_NullType_RenewalInfoIOS;
        this.revocationDateIOS = variant_NullType_Double4;
        this.revocationReasonIOS = variant_NullType_String13;
        this.store = store;
        this.storefrontCountryCodeIOS = variant_NullType_String14;
        this.subscriptionGroupIdIOS = variant_NullType_String15;
        this.transactionDate = d2;
        this.transactionId = transactionId;
        this.transactionReasonIOS = variant_NullType_String16;
        this.webOrderLineItemIdIOS = variant_NullType_String17;
    }

    public final Variant_NullType_AdvancedCommerceInfoIOS getAdvancedCommerceInfoIOS() {
        return this.advancedCommerceInfoIOS;
    }

    public final Variant_NullType_String getAppAccountToken() {
        return this.appAccountToken;
    }

    public final Variant_NullType_String getAppBundleIdIOS() {
        return this.appBundleIdIOS;
    }

    public final SubscriptionBillingPlanTypeIOS getBillingPlanTypeIOS() {
        return this.billingPlanTypeIOS;
    }

    public final Variant_NullType_TransactionCommitmentInfoIOS getCommitmentInfoIOS() {
        return this.commitmentInfoIOS;
    }

    public final Variant_NullType_String getCountryCodeIOS() {
        return this.countryCodeIOS;
    }

    public final Variant_NullType_String getCurrencyCodeIOS() {
        return this.currencyCodeIOS;
    }

    public final Variant_NullType_String getCurrencySymbolIOS() {
        return this.currencySymbolIOS;
    }

    public final Variant_NullType_String getCurrentPlanId() {
        return this.currentPlanId;
    }

    public final Variant_NullType_String getEnvironmentIOS() {
        return this.environmentIOS;
    }

    public final Variant_NullType_Double getExpirationDateIOS() {
        return this.expirationDateIOS;
    }

    public final String getId() {
        return this.id;
    }

    public final Variant_NullType_Array_String_ getIds() {
        return this.ids;
    }

    public final boolean isAutoRenewing() {
        return this.isAutoRenewing;
    }

    public final Variant_NullType_Boolean isUpgradedIOS() {
        return this.isUpgradedIOS;
    }

    public final Variant_NullType_PurchaseOfferIOS getOfferIOS() {
        return this.offerIOS;
    }

    public final Variant_NullType_Double getOriginalTransactionDateIOS() {
        return this.originalTransactionDateIOS;
    }

    public final Variant_NullType_String getOriginalTransactionIdentifierIOS() {
        return this.originalTransactionIdentifierIOS;
    }

    public final Variant_NullType_String getOwnershipTypeIOS() {
        return this.ownershipTypeIOS;
    }

    public final IapPlatform getPlatform() {
        return this.platform;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final PurchaseState getPurchaseState() {
        return this.purchaseState;
    }

    public final Variant_NullType_String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final double getQuantity() {
        return this.quantity;
    }

    public final Variant_NullType_Double getQuantityIOS() {
        return this.quantityIOS;
    }

    public final Variant_NullType_String getReasonIOS() {
        return this.reasonIOS;
    }

    public final Variant_NullType_String getReasonStringRepresentationIOS() {
        return this.reasonStringRepresentationIOS;
    }

    public final Variant_NullType_RenewalInfoIOS getRenewalInfoIOS() {
        return this.renewalInfoIOS;
    }

    public final Variant_NullType_Double getRevocationDateIOS() {
        return this.revocationDateIOS;
    }

    public final Variant_NullType_String getRevocationReasonIOS() {
        return this.revocationReasonIOS;
    }

    public final IapStore getStore() {
        return this.store;
    }

    public final Variant_NullType_String getStorefrontCountryCodeIOS() {
        return this.storefrontCountryCodeIOS;
    }

    public final Variant_NullType_String getSubscriptionGroupIdIOS() {
        return this.subscriptionGroupIdIOS;
    }

    public final double getTransactionDate() {
        return this.transactionDate;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public final Variant_NullType_String getTransactionReasonIOS() {
        return this.transactionReasonIOS;
    }

    public final Variant_NullType_String getWebOrderLineItemIdIOS() {
        return this.webOrderLineItemIdIOS;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseIOS)) {
            return false;
        }
        PurchaseIOS purchaseIOS = (PurchaseIOS) other;
        return Objects.deepEquals(this.advancedCommerceInfoIOS, purchaseIOS.advancedCommerceInfoIOS) && Objects.deepEquals(this.appAccountToken, purchaseIOS.appAccountToken) && Objects.deepEquals(this.appBundleIdIOS, purchaseIOS.appBundleIdIOS) && Objects.deepEquals(this.billingPlanTypeIOS, purchaseIOS.billingPlanTypeIOS) && Objects.deepEquals(this.commitmentInfoIOS, purchaseIOS.commitmentInfoIOS) && Objects.deepEquals(this.countryCodeIOS, purchaseIOS.countryCodeIOS) && Objects.deepEquals(this.currencyCodeIOS, purchaseIOS.currencyCodeIOS) && Objects.deepEquals(this.currencySymbolIOS, purchaseIOS.currencySymbolIOS) && Objects.deepEquals(this.currentPlanId, purchaseIOS.currentPlanId) && Objects.deepEquals(this.environmentIOS, purchaseIOS.environmentIOS) && Objects.deepEquals(this.expirationDateIOS, purchaseIOS.expirationDateIOS) && Objects.deepEquals(this.id, purchaseIOS.id) && Objects.deepEquals(this.ids, purchaseIOS.ids) && Objects.deepEquals(Boolean.valueOf(this.isAutoRenewing), Boolean.valueOf(purchaseIOS.isAutoRenewing)) && Objects.deepEquals(this.isUpgradedIOS, purchaseIOS.isUpgradedIOS) && Objects.deepEquals(this.offerIOS, purchaseIOS.offerIOS) && Objects.deepEquals(this.originalTransactionDateIOS, purchaseIOS.originalTransactionDateIOS) && Objects.deepEquals(this.originalTransactionIdentifierIOS, purchaseIOS.originalTransactionIdentifierIOS) && Objects.deepEquals(this.ownershipTypeIOS, purchaseIOS.ownershipTypeIOS) && Objects.deepEquals(this.platform, purchaseIOS.platform) && Objects.deepEquals(this.productId, purchaseIOS.productId) && Objects.deepEquals(this.purchaseState, purchaseIOS.purchaseState) && Objects.deepEquals(this.purchaseToken, purchaseIOS.purchaseToken) && Objects.deepEquals(Double.valueOf(this.quantity), Double.valueOf(purchaseIOS.quantity)) && Objects.deepEquals(this.quantityIOS, purchaseIOS.quantityIOS) && Objects.deepEquals(this.reasonIOS, purchaseIOS.reasonIOS) && Objects.deepEquals(this.reasonStringRepresentationIOS, purchaseIOS.reasonStringRepresentationIOS) && Objects.deepEquals(this.renewalInfoIOS, purchaseIOS.renewalInfoIOS) && Objects.deepEquals(this.revocationDateIOS, purchaseIOS.revocationDateIOS) && Objects.deepEquals(this.revocationReasonIOS, purchaseIOS.revocationReasonIOS) && Objects.deepEquals(this.store, purchaseIOS.store) && Objects.deepEquals(this.storefrontCountryCodeIOS, purchaseIOS.storefrontCountryCodeIOS) && Objects.deepEquals(this.subscriptionGroupIdIOS, purchaseIOS.subscriptionGroupIdIOS) && Objects.deepEquals(Double.valueOf(this.transactionDate), Double.valueOf(purchaseIOS.transactionDate)) && Objects.deepEquals(this.transactionId, purchaseIOS.transactionId) && Objects.deepEquals(this.transactionReasonIOS, purchaseIOS.transactionReasonIOS) && Objects.deepEquals(this.webOrderLineItemIdIOS, purchaseIOS.webOrderLineItemIdIOS);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.advancedCommerceInfoIOS, this.appAccountToken, this.appBundleIdIOS, this.billingPlanTypeIOS, this.commitmentInfoIOS, this.countryCodeIOS, this.currencyCodeIOS, this.currencySymbolIOS, this.currentPlanId, this.environmentIOS, this.expirationDateIOS, this.id, this.ids, Boolean.valueOf(this.isAutoRenewing), this.isUpgradedIOS, this.offerIOS, this.originalTransactionDateIOS, this.originalTransactionIdentifierIOS, this.ownershipTypeIOS, this.platform, this.productId, this.purchaseState, this.purchaseToken, Double.valueOf(this.quantity), this.quantityIOS, this.reasonIOS, this.reasonStringRepresentationIOS, this.renewalInfoIOS, this.revocationDateIOS, this.revocationReasonIOS, this.store, this.storefrontCountryCodeIOS, this.subscriptionGroupIdIOS, Double.valueOf(this.transactionDate), this.transactionId, this.transactionReasonIOS, this.webOrderLineItemIdIOS});
    }

    /* JADX INFO: compiled from: PurchaseIOS.kt */
    @Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jè\u0002\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010!\u001a\u0004\u0018\u00010\t2\b\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u00152\b\u0010,\u001a\u0004\u0018\u00010\t2\b\u0010-\u001a\u0004\u0018\u00010\t2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010\u00152\b\u00101\u001a\u0004\u0018\u00010\t2\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\t2\b\u00105\u001a\u0004\u0018\u00010\t2\u0006\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u00010\t2\b\u00109\u001a\u0004\u0018\u00010\tH\u0003¨\u0006:"}, d2 = {"Lcom/margelo/nitro/iap/PurchaseIOS$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/PurchaseIOS;", "advancedCommerceInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceInfoIOS;", "appAccountToken", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "appBundleIdIOS", "billingPlanTypeIOS", "Lcom/margelo/nitro/iap/SubscriptionBillingPlanTypeIOS;", "commitmentInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_TransactionCommitmentInfoIOS;", "countryCodeIOS", "currencyCodeIOS", "currencySymbolIOS", "currentPlanId", "environmentIOS", "expirationDateIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "id", "", "ids", "Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "isAutoRenewing", "", "isUpgradedIOS", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "offerIOS", "Lcom/margelo/nitro/iap/Variant_NullType_PurchaseOfferIOS;", "originalTransactionDateIOS", "originalTransactionIdentifierIOS", "ownershipTypeIOS", "platform", "Lcom/margelo/nitro/iap/IapPlatform;", "productId", InAppPurchaseConstants.PURCHASE_STATE, "Lcom/margelo/nitro/iap/PurchaseState;", "purchaseToken", FirebaseAnalytics.Param.QUANTITY, "", "quantityIOS", "reasonIOS", "reasonStringRepresentationIOS", "renewalInfoIOS", "Lcom/margelo/nitro/iap/Variant_NullType_RenewalInfoIOS;", "revocationDateIOS", "revocationReasonIOS", "store", "Lcom/margelo/nitro/iap/IapStore;", "storefrontCountryCodeIOS", "subscriptionGroupIdIOS", "transactionDate", "transactionId", "transactionReasonIOS", "webOrderLineItemIdIOS", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final PurchaseIOS fromCpp(Variant_NullType_AdvancedCommerceInfoIOS advancedCommerceInfoIOS, Variant_NullType_String appAccountToken, Variant_NullType_String appBundleIdIOS, SubscriptionBillingPlanTypeIOS billingPlanTypeIOS, Variant_NullType_TransactionCommitmentInfoIOS commitmentInfoIOS, Variant_NullType_String countryCodeIOS, Variant_NullType_String currencyCodeIOS, Variant_NullType_String currencySymbolIOS, Variant_NullType_String currentPlanId, Variant_NullType_String environmentIOS, Variant_NullType_Double expirationDateIOS, String id, Variant_NullType_Array_String_ ids, boolean isAutoRenewing, Variant_NullType_Boolean isUpgradedIOS, Variant_NullType_PurchaseOfferIOS offerIOS, Variant_NullType_Double originalTransactionDateIOS, Variant_NullType_String originalTransactionIdentifierIOS, Variant_NullType_String ownershipTypeIOS, IapPlatform platform, String productId, PurchaseState purchaseState, Variant_NullType_String purchaseToken, double quantity, Variant_NullType_Double quantityIOS, Variant_NullType_String reasonIOS, Variant_NullType_String reasonStringRepresentationIOS, Variant_NullType_RenewalInfoIOS renewalInfoIOS, Variant_NullType_Double revocationDateIOS, Variant_NullType_String revocationReasonIOS, IapStore store, Variant_NullType_String storefrontCountryCodeIOS, Variant_NullType_String subscriptionGroupIdIOS, double transactionDate, String transactionId, Variant_NullType_String transactionReasonIOS, Variant_NullType_String webOrderLineItemIdIOS) {
            return new PurchaseIOS(advancedCommerceInfoIOS, appAccountToken, appBundleIdIOS, billingPlanTypeIOS, commitmentInfoIOS, countryCodeIOS, currencyCodeIOS, currencySymbolIOS, currentPlanId, environmentIOS, expirationDateIOS, id, ids, isAutoRenewing, isUpgradedIOS, offerIOS, originalTransactionDateIOS, originalTransactionIdentifierIOS, ownershipTypeIOS, platform, productId, purchaseState, purchaseToken, quantity, quantityIOS, reasonIOS, reasonStringRepresentationIOS, renewalInfoIOS, revocationDateIOS, revocationReasonIOS, store, storefrontCountryCodeIOS, subscriptionGroupIdIOS, transactionDate, transactionId, transactionReasonIOS, webOrderLineItemIdIOS);
        }
    }
}
