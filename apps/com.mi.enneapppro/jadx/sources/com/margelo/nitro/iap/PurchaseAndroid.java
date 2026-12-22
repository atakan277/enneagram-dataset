package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PurchaseAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 ]2\u00020\u0001:\u0001]BÓ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020\u001c\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\"\u0010#J\u0013\u0010A\u001a\u00020\u000e2\b\u0010B\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010C\u001a\u00020DH\u0016J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u000eHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010R\u001a\u00020\u0016HÆ\u0003J\t\u0010S\u001a\u00020\tHÆ\u0003J\t\u0010T\u001a\u00020\u0019HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u001cHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u001fHÆ\u0003J\t\u0010Y\u001a\u00020\u001cHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0081\u0002\u0010[\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001c2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\\\u001a\u00020\tHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010%R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010.R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010%R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\u0015\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\u0017\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010+R\u0016\u0010\u0018\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0016\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'R\u0016\u0010\u001e\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0016\u0010 \u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010;R\u0018\u0010!\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010'¨\u0006^"}, d2 = {"Lcom/margelo/nitro/iap/PurchaseAndroid;", "", "autoRenewingAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "currentPlanId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "dataAndroid", "developerPayloadAndroid", "id", "", "ids", "Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "isAcknowledgedAndroid", "isAutoRenewing", "", "isSuspendedAndroid", "obfuscatedAccountIdAndroid", "obfuscatedProfileIdAndroid", "packageNameAndroid", "pendingPurchaseUpdateAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_PendingPurchaseUpdateAndroid;", "platform", "Lcom/margelo/nitro/iap/IapPlatform;", "productId", InAppPurchaseConstants.PURCHASE_STATE, "Lcom/margelo/nitro/iap/PurchaseState;", "purchaseToken", FirebaseAnalytics.Param.QUANTITY, "", "signatureAndroid", "store", "Lcom/margelo/nitro/iap/IapStore;", "transactionDate", "transactionId", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;ZLcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_PendingPurchaseUpdateAndroid;Lcom/margelo/nitro/iap/IapPlatform;Ljava/lang/String;Lcom/margelo/nitro/iap/PurchaseState;Lcom/margelo/nitro/iap/Variant_NullType_String;DLcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/IapStore;DLcom/margelo/nitro/iap/Variant_NullType_String;)V", "getAutoRenewingAndroid", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "getCurrentPlanId", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getDataAndroid", "getDeveloperPayloadAndroid", "getId", "()Ljava/lang/String;", "getIds", "()Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "()Z", "getObfuscatedAccountIdAndroid", "getObfuscatedProfileIdAndroid", "getPackageNameAndroid", "getPendingPurchaseUpdateAndroid", "()Lcom/margelo/nitro/iap/Variant_NullType_PendingPurchaseUpdateAndroid;", "getPlatform", "()Lcom/margelo/nitro/iap/IapPlatform;", "getProductId", "getPurchaseState", "()Lcom/margelo/nitro/iap/PurchaseState;", "getPurchaseToken", "getQuantity", "()D", "getSignatureAndroid", "getStore", "()Lcom/margelo/nitro/iap/IapStore;", "getTransactionDate", "getTransactionId", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PurchaseAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_Boolean autoRenewingAndroid;
    private final Variant_NullType_String currentPlanId;
    private final Variant_NullType_String dataAndroid;
    private final Variant_NullType_String developerPayloadAndroid;
    private final String id;
    private final Variant_NullType_Array_String_ ids;
    private final Variant_NullType_Boolean isAcknowledgedAndroid;
    private final boolean isAutoRenewing;
    private final Variant_NullType_Boolean isSuspendedAndroid;
    private final Variant_NullType_String obfuscatedAccountIdAndroid;
    private final Variant_NullType_String obfuscatedProfileIdAndroid;
    private final Variant_NullType_String packageNameAndroid;
    private final Variant_NullType_PendingPurchaseUpdateAndroid pendingPurchaseUpdateAndroid;
    private final IapPlatform platform;
    private final String productId;
    private final PurchaseState purchaseState;
    private final Variant_NullType_String purchaseToken;
    private final double quantity;
    private final Variant_NullType_String signatureAndroid;
    private final IapStore store;
    private final double transactionDate;
    private final Variant_NullType_String transactionId;

    public static /* synthetic */ PurchaseAndroid copy$default(PurchaseAndroid purchaseAndroid, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, String str, Variant_NullType_Array_String_ variant_NullType_Array_String_, Variant_NullType_Boolean variant_NullType_Boolean2, boolean z, Variant_NullType_Boolean variant_NullType_Boolean3, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_PendingPurchaseUpdateAndroid variant_NullType_PendingPurchaseUpdateAndroid, IapPlatform iapPlatform, String str2, PurchaseState purchaseState, Variant_NullType_String variant_NullType_String7, double d, Variant_NullType_String variant_NullType_String8, IapStore iapStore, double d2, Variant_NullType_String variant_NullType_String9, int i, Object obj) {
        Variant_NullType_Boolean variant_NullType_Boolean4 = (i & 1) != 0 ? purchaseAndroid.autoRenewingAndroid : variant_NullType_Boolean;
        Variant_NullType_String variant_NullType_String10 = (i & 2) != 0 ? purchaseAndroid.currentPlanId : variant_NullType_String;
        Variant_NullType_String variant_NullType_String11 = (i & 4) != 0 ? purchaseAndroid.dataAndroid : variant_NullType_String2;
        Variant_NullType_String variant_NullType_String12 = (i & 8) != 0 ? purchaseAndroid.developerPayloadAndroid : variant_NullType_String3;
        String str3 = (i & 16) != 0 ? purchaseAndroid.id : str;
        Variant_NullType_Array_String_ variant_NullType_Array_String_2 = (i & 32) != 0 ? purchaseAndroid.ids : variant_NullType_Array_String_;
        Variant_NullType_Boolean variant_NullType_Boolean5 = (i & 64) != 0 ? purchaseAndroid.isAcknowledgedAndroid : variant_NullType_Boolean2;
        boolean z2 = (i & 128) != 0 ? purchaseAndroid.isAutoRenewing : z;
        Variant_NullType_Boolean variant_NullType_Boolean6 = (i & 256) != 0 ? purchaseAndroid.isSuspendedAndroid : variant_NullType_Boolean3;
        Variant_NullType_String variant_NullType_String13 = (i & 512) != 0 ? purchaseAndroid.obfuscatedAccountIdAndroid : variant_NullType_String4;
        Variant_NullType_String variant_NullType_String14 = (i & 1024) != 0 ? purchaseAndroid.obfuscatedProfileIdAndroid : variant_NullType_String5;
        Variant_NullType_String variant_NullType_String15 = (i & 2048) != 0 ? purchaseAndroid.packageNameAndroid : variant_NullType_String6;
        Variant_NullType_PendingPurchaseUpdateAndroid variant_NullType_PendingPurchaseUpdateAndroid2 = (i & 4096) != 0 ? purchaseAndroid.pendingPurchaseUpdateAndroid : variant_NullType_PendingPurchaseUpdateAndroid;
        return purchaseAndroid.copy(variant_NullType_Boolean4, variant_NullType_String10, variant_NullType_String11, variant_NullType_String12, str3, variant_NullType_Array_String_2, variant_NullType_Boolean5, z2, variant_NullType_Boolean6, variant_NullType_String13, variant_NullType_String14, variant_NullType_String15, variant_NullType_PendingPurchaseUpdateAndroid2, (i & 8192) != 0 ? purchaseAndroid.platform : iapPlatform, (i & 16384) != 0 ? purchaseAndroid.productId : str2, (i & 32768) != 0 ? purchaseAndroid.purchaseState : purchaseState, (i & 65536) != 0 ? purchaseAndroid.purchaseToken : variant_NullType_String7, (i & 131072) != 0 ? purchaseAndroid.quantity : d, (i & 262144) != 0 ? purchaseAndroid.signatureAndroid : variant_NullType_String8, (524288 & i) != 0 ? purchaseAndroid.store : iapStore, (i & 1048576) != 0 ? purchaseAndroid.transactionDate : d2, (i & 2097152) != 0 ? purchaseAndroid.transactionId : variant_NullType_String9);
    }

    @JvmStatic
    private static final PurchaseAndroid fromCpp(Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, String str, Variant_NullType_Array_String_ variant_NullType_Array_String_, Variant_NullType_Boolean variant_NullType_Boolean2, boolean z, Variant_NullType_Boolean variant_NullType_Boolean3, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_PendingPurchaseUpdateAndroid variant_NullType_PendingPurchaseUpdateAndroid, IapPlatform iapPlatform, String str2, PurchaseState purchaseState, Variant_NullType_String variant_NullType_String7, double d, Variant_NullType_String variant_NullType_String8, IapStore iapStore, double d2, Variant_NullType_String variant_NullType_String9) {
        return INSTANCE.fromCpp(variant_NullType_Boolean, variant_NullType_String, variant_NullType_String2, variant_NullType_String3, str, variant_NullType_Array_String_, variant_NullType_Boolean2, z, variant_NullType_Boolean3, variant_NullType_String4, variant_NullType_String5, variant_NullType_String6, variant_NullType_PendingPurchaseUpdateAndroid, iapPlatform, str2, purchaseState, variant_NullType_String7, d, variant_NullType_String8, iapStore, d2, variant_NullType_String9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_Boolean getAutoRenewingAndroid() {
        return this.autoRenewingAndroid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Variant_NullType_String getObfuscatedAccountIdAndroid() {
        return this.obfuscatedAccountIdAndroid;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Variant_NullType_String getObfuscatedProfileIdAndroid() {
        return this.obfuscatedProfileIdAndroid;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Variant_NullType_String getPackageNameAndroid() {
        return this.packageNameAndroid;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Variant_NullType_PendingPurchaseUpdateAndroid getPendingPurchaseUpdateAndroid() {
        return this.pendingPurchaseUpdateAndroid;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final IapPlatform getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final PurchaseState getPurchaseState() {
        return this.purchaseState;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Variant_NullType_String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final double getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Variant_NullType_String getSignatureAndroid() {
        return this.signatureAndroid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getCurrentPlanId() {
        return this.currentPlanId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final IapStore getStore() {
        return this.store;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final double getTransactionDate() {
        return this.transactionDate;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Variant_NullType_String getTransactionId() {
        return this.transactionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getDataAndroid() {
        return this.dataAndroid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Variant_NullType_String getDeveloperPayloadAndroid() {
        return this.developerPayloadAndroid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Variant_NullType_Array_String_ getIds() {
        return this.ids;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Variant_NullType_Boolean getIsAcknowledgedAndroid() {
        return this.isAcknowledgedAndroid;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsAutoRenewing() {
        return this.isAutoRenewing;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Variant_NullType_Boolean getIsSuspendedAndroid() {
        return this.isSuspendedAndroid;
    }

    public final PurchaseAndroid copy(Variant_NullType_Boolean autoRenewingAndroid, Variant_NullType_String currentPlanId, Variant_NullType_String dataAndroid, Variant_NullType_String developerPayloadAndroid, String id, Variant_NullType_Array_String_ ids, Variant_NullType_Boolean isAcknowledgedAndroid, boolean isAutoRenewing, Variant_NullType_Boolean isSuspendedAndroid, Variant_NullType_String obfuscatedAccountIdAndroid, Variant_NullType_String obfuscatedProfileIdAndroid, Variant_NullType_String packageNameAndroid, Variant_NullType_PendingPurchaseUpdateAndroid pendingPurchaseUpdateAndroid, IapPlatform platform, String productId, PurchaseState purchaseState, Variant_NullType_String purchaseToken, double quantity, Variant_NullType_String signatureAndroid, IapStore store, double transactionDate, Variant_NullType_String transactionId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseState, "purchaseState");
        Intrinsics.checkNotNullParameter(store, "store");
        return new PurchaseAndroid(autoRenewingAndroid, currentPlanId, dataAndroid, developerPayloadAndroid, id, ids, isAcknowledgedAndroid, isAutoRenewing, isSuspendedAndroid, obfuscatedAccountIdAndroid, obfuscatedProfileIdAndroid, packageNameAndroid, pendingPurchaseUpdateAndroid, platform, productId, purchaseState, purchaseToken, quantity, signatureAndroid, store, transactionDate, transactionId);
    }

    public String toString() {
        return "PurchaseAndroid(autoRenewingAndroid=" + this.autoRenewingAndroid + ", currentPlanId=" + this.currentPlanId + ", dataAndroid=" + this.dataAndroid + ", developerPayloadAndroid=" + this.developerPayloadAndroid + ", id=" + this.id + ", ids=" + this.ids + ", isAcknowledgedAndroid=" + this.isAcknowledgedAndroid + ", isAutoRenewing=" + this.isAutoRenewing + ", isSuspendedAndroid=" + this.isSuspendedAndroid + ", obfuscatedAccountIdAndroid=" + this.obfuscatedAccountIdAndroid + ", obfuscatedProfileIdAndroid=" + this.obfuscatedProfileIdAndroid + ", packageNameAndroid=" + this.packageNameAndroid + ", pendingPurchaseUpdateAndroid=" + this.pendingPurchaseUpdateAndroid + ", platform=" + this.platform + ", productId=" + this.productId + ", purchaseState=" + this.purchaseState + ", purchaseToken=" + this.purchaseToken + ", quantity=" + this.quantity + ", signatureAndroid=" + this.signatureAndroid + ", store=" + this.store + ", transactionDate=" + this.transactionDate + ", transactionId=" + this.transactionId + ")";
    }

    public PurchaseAndroid(Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, String id, Variant_NullType_Array_String_ variant_NullType_Array_String_, Variant_NullType_Boolean variant_NullType_Boolean2, boolean z, Variant_NullType_Boolean variant_NullType_Boolean3, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_PendingPurchaseUpdateAndroid variant_NullType_PendingPurchaseUpdateAndroid, IapPlatform platform, String productId, PurchaseState purchaseState, Variant_NullType_String variant_NullType_String7, double d, Variant_NullType_String variant_NullType_String8, IapStore store, double d2, Variant_NullType_String variant_NullType_String9) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseState, "purchaseState");
        Intrinsics.checkNotNullParameter(store, "store");
        this.autoRenewingAndroid = variant_NullType_Boolean;
        this.currentPlanId = variant_NullType_String;
        this.dataAndroid = variant_NullType_String2;
        this.developerPayloadAndroid = variant_NullType_String3;
        this.id = id;
        this.ids = variant_NullType_Array_String_;
        this.isAcknowledgedAndroid = variant_NullType_Boolean2;
        this.isAutoRenewing = z;
        this.isSuspendedAndroid = variant_NullType_Boolean3;
        this.obfuscatedAccountIdAndroid = variant_NullType_String4;
        this.obfuscatedProfileIdAndroid = variant_NullType_String5;
        this.packageNameAndroid = variant_NullType_String6;
        this.pendingPurchaseUpdateAndroid = variant_NullType_PendingPurchaseUpdateAndroid;
        this.platform = platform;
        this.productId = productId;
        this.purchaseState = purchaseState;
        this.purchaseToken = variant_NullType_String7;
        this.quantity = d;
        this.signatureAndroid = variant_NullType_String8;
        this.store = store;
        this.transactionDate = d2;
        this.transactionId = variant_NullType_String9;
    }

    public final Variant_NullType_Boolean getAutoRenewingAndroid() {
        return this.autoRenewingAndroid;
    }

    public final Variant_NullType_String getCurrentPlanId() {
        return this.currentPlanId;
    }

    public final Variant_NullType_String getDataAndroid() {
        return this.dataAndroid;
    }

    public final Variant_NullType_String getDeveloperPayloadAndroid() {
        return this.developerPayloadAndroid;
    }

    public final String getId() {
        return this.id;
    }

    public final Variant_NullType_Array_String_ getIds() {
        return this.ids;
    }

    public final Variant_NullType_Boolean isAcknowledgedAndroid() {
        return this.isAcknowledgedAndroid;
    }

    public final boolean isAutoRenewing() {
        return this.isAutoRenewing;
    }

    public final Variant_NullType_Boolean isSuspendedAndroid() {
        return this.isSuspendedAndroid;
    }

    public final Variant_NullType_String getObfuscatedAccountIdAndroid() {
        return this.obfuscatedAccountIdAndroid;
    }

    public final Variant_NullType_String getObfuscatedProfileIdAndroid() {
        return this.obfuscatedProfileIdAndroid;
    }

    public final Variant_NullType_String getPackageNameAndroid() {
        return this.packageNameAndroid;
    }

    public final Variant_NullType_PendingPurchaseUpdateAndroid getPendingPurchaseUpdateAndroid() {
        return this.pendingPurchaseUpdateAndroid;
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

    public final Variant_NullType_String getSignatureAndroid() {
        return this.signatureAndroid;
    }

    public final IapStore getStore() {
        return this.store;
    }

    public final double getTransactionDate() {
        return this.transactionDate;
    }

    public final Variant_NullType_String getTransactionId() {
        return this.transactionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseAndroid)) {
            return false;
        }
        PurchaseAndroid purchaseAndroid = (PurchaseAndroid) other;
        return Objects.deepEquals(this.autoRenewingAndroid, purchaseAndroid.autoRenewingAndroid) && Objects.deepEquals(this.currentPlanId, purchaseAndroid.currentPlanId) && Objects.deepEquals(this.dataAndroid, purchaseAndroid.dataAndroid) && Objects.deepEquals(this.developerPayloadAndroid, purchaseAndroid.developerPayloadAndroid) && Objects.deepEquals(this.id, purchaseAndroid.id) && Objects.deepEquals(this.ids, purchaseAndroid.ids) && Objects.deepEquals(this.isAcknowledgedAndroid, purchaseAndroid.isAcknowledgedAndroid) && Objects.deepEquals(Boolean.valueOf(this.isAutoRenewing), Boolean.valueOf(purchaseAndroid.isAutoRenewing)) && Objects.deepEquals(this.isSuspendedAndroid, purchaseAndroid.isSuspendedAndroid) && Objects.deepEquals(this.obfuscatedAccountIdAndroid, purchaseAndroid.obfuscatedAccountIdAndroid) && Objects.deepEquals(this.obfuscatedProfileIdAndroid, purchaseAndroid.obfuscatedProfileIdAndroid) && Objects.deepEquals(this.packageNameAndroid, purchaseAndroid.packageNameAndroid) && Objects.deepEquals(this.pendingPurchaseUpdateAndroid, purchaseAndroid.pendingPurchaseUpdateAndroid) && Objects.deepEquals(this.platform, purchaseAndroid.platform) && Objects.deepEquals(this.productId, purchaseAndroid.productId) && Objects.deepEquals(this.purchaseState, purchaseAndroid.purchaseState) && Objects.deepEquals(this.purchaseToken, purchaseAndroid.purchaseToken) && Objects.deepEquals(Double.valueOf(this.quantity), Double.valueOf(purchaseAndroid.quantity)) && Objects.deepEquals(this.signatureAndroid, purchaseAndroid.signatureAndroid) && Objects.deepEquals(this.store, purchaseAndroid.store) && Objects.deepEquals(Double.valueOf(this.transactionDate), Double.valueOf(purchaseAndroid.transactionDate)) && Objects.deepEquals(this.transactionId, purchaseAndroid.transactionId);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.autoRenewingAndroid, this.currentPlanId, this.dataAndroid, this.developerPayloadAndroid, this.id, this.ids, this.isAcknowledgedAndroid, Boolean.valueOf(this.isAutoRenewing), this.isSuspendedAndroid, this.obfuscatedAccountIdAndroid, this.obfuscatedProfileIdAndroid, this.packageNameAndroid, this.pendingPurchaseUpdateAndroid, this.platform, this.productId, this.purchaseState, this.purchaseToken, Double.valueOf(this.quantity), this.signatureAndroid, this.store, Double.valueOf(this.transactionDate), this.transactionId});
    }

    /* JADX INFO: compiled from: PurchaseAndroid.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JÔ\u0001\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010\tH\u0003¨\u0006&"}, d2 = {"Lcom/margelo/nitro/iap/PurchaseAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/PurchaseAndroid;", "autoRenewingAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "currentPlanId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "dataAndroid", "developerPayloadAndroid", "id", "", "ids", "Lcom/margelo/nitro/iap/Variant_NullType_Array_String_;", "isAcknowledgedAndroid", "isAutoRenewing", "", "isSuspendedAndroid", "obfuscatedAccountIdAndroid", "obfuscatedProfileIdAndroid", "packageNameAndroid", "pendingPurchaseUpdateAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_PendingPurchaseUpdateAndroid;", "platform", "Lcom/margelo/nitro/iap/IapPlatform;", "productId", InAppPurchaseConstants.PURCHASE_STATE, "Lcom/margelo/nitro/iap/PurchaseState;", "purchaseToken", FirebaseAnalytics.Param.QUANTITY, "", "signatureAndroid", "store", "Lcom/margelo/nitro/iap/IapStore;", "transactionDate", "transactionId", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final PurchaseAndroid fromCpp(Variant_NullType_Boolean autoRenewingAndroid, Variant_NullType_String currentPlanId, Variant_NullType_String dataAndroid, Variant_NullType_String developerPayloadAndroid, String id, Variant_NullType_Array_String_ ids, Variant_NullType_Boolean isAcknowledgedAndroid, boolean isAutoRenewing, Variant_NullType_Boolean isSuspendedAndroid, Variant_NullType_String obfuscatedAccountIdAndroid, Variant_NullType_String obfuscatedProfileIdAndroid, Variant_NullType_String packageNameAndroid, Variant_NullType_PendingPurchaseUpdateAndroid pendingPurchaseUpdateAndroid, IapPlatform platform, String productId, PurchaseState purchaseState, Variant_NullType_String purchaseToken, double quantity, Variant_NullType_String signatureAndroid, IapStore store, double transactionDate, Variant_NullType_String transactionId) {
            return new PurchaseAndroid(autoRenewingAndroid, currentPlanId, dataAndroid, developerPayloadAndroid, id, ids, isAcknowledgedAndroid, isAutoRenewing, isSuspendedAndroid, obfuscatedAccountIdAndroid, obfuscatedProfileIdAndroid, packageNameAndroid, pendingPurchaseUpdateAndroid, platform, productId, purchaseState, purchaseToken, quantity, signatureAndroid, store, transactionDate, transactionId);
        }
    }
}
