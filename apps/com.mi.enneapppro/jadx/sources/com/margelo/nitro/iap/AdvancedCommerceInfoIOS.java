package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdvancedCommerceInfoIOS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001+B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jr\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010(J\t\u0010)\u001a\u00020*HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006,"}, d2 = {"Lcom/margelo/nitro/iap/AdvancedCommerceInfoIOS;", "", "description", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "displayName", "estimatedTax", FirebaseAnalytics.Param.ITEMS, "", "Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS;", "requestReferenceId", "taxCode", "taxExclusivePrice", "taxRate", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;[Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;)V", "getDescription", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getDisplayName", "getEstimatedTax", "getItems", "()[Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS;", "[Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS;", "getRequestReferenceId", "getTaxCode", "getTaxExclusivePrice", "getTaxRate", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;[Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;)Lcom/margelo/nitro/iap/AdvancedCommerceInfoIOS;", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AdvancedCommerceInfoIOS {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_String description;
    private final Variant_NullType_String displayName;
    private final Variant_NullType_String estimatedTax;
    private final AdvancedCommerceItemIOS[] items;
    private final Variant_NullType_String requestReferenceId;
    private final Variant_NullType_String taxCode;
    private final Variant_NullType_String taxExclusivePrice;
    private final Variant_NullType_String taxRate;

    @JvmStatic
    private static final AdvancedCommerceInfoIOS fromCpp(Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, AdvancedCommerceItemIOS[] advancedCommerceItemIOSArr, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7) {
        return INSTANCE.fromCpp(variant_NullType_String, variant_NullType_String2, variant_NullType_String3, advancedCommerceItemIOSArr, variant_NullType_String4, variant_NullType_String5, variant_NullType_String6, variant_NullType_String7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getEstimatedTax() {
        return this.estimatedTax;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AdvancedCommerceItemIOS[] getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Variant_NullType_String getRequestReferenceId() {
        return this.requestReferenceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Variant_NullType_String getTaxCode() {
        return this.taxCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Variant_NullType_String getTaxExclusivePrice() {
        return this.taxExclusivePrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Variant_NullType_String getTaxRate() {
        return this.taxRate;
    }

    public final AdvancedCommerceInfoIOS copy(Variant_NullType_String description, Variant_NullType_String displayName, Variant_NullType_String estimatedTax, AdvancedCommerceItemIOS[] items, Variant_NullType_String requestReferenceId, Variant_NullType_String taxCode, Variant_NullType_String taxExclusivePrice, Variant_NullType_String taxRate) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new AdvancedCommerceInfoIOS(description, displayName, estimatedTax, items, requestReferenceId, taxCode, taxExclusivePrice, taxRate);
    }

    public String toString() {
        return "AdvancedCommerceInfoIOS(description=" + this.description + ", displayName=" + this.displayName + ", estimatedTax=" + this.estimatedTax + ", items=" + Arrays.toString(this.items) + ", requestReferenceId=" + this.requestReferenceId + ", taxCode=" + this.taxCode + ", taxExclusivePrice=" + this.taxExclusivePrice + ", taxRate=" + this.taxRate + ")";
    }

    public AdvancedCommerceInfoIOS(Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, Variant_NullType_String variant_NullType_String3, AdvancedCommerceItemIOS[] items, Variant_NullType_String variant_NullType_String4, Variant_NullType_String variant_NullType_String5, Variant_NullType_String variant_NullType_String6, Variant_NullType_String variant_NullType_String7) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.description = variant_NullType_String;
        this.displayName = variant_NullType_String2;
        this.estimatedTax = variant_NullType_String3;
        this.items = items;
        this.requestReferenceId = variant_NullType_String4;
        this.taxCode = variant_NullType_String5;
        this.taxExclusivePrice = variant_NullType_String6;
        this.taxRate = variant_NullType_String7;
    }

    public final Variant_NullType_String getDescription() {
        return this.description;
    }

    public final Variant_NullType_String getDisplayName() {
        return this.displayName;
    }

    public final Variant_NullType_String getEstimatedTax() {
        return this.estimatedTax;
    }

    public final AdvancedCommerceItemIOS[] getItems() {
        return this.items;
    }

    public final Variant_NullType_String getRequestReferenceId() {
        return this.requestReferenceId;
    }

    public final Variant_NullType_String getTaxCode() {
        return this.taxCode;
    }

    public final Variant_NullType_String getTaxExclusivePrice() {
        return this.taxExclusivePrice;
    }

    public final Variant_NullType_String getTaxRate() {
        return this.taxRate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvancedCommerceInfoIOS)) {
            return false;
        }
        AdvancedCommerceInfoIOS advancedCommerceInfoIOS = (AdvancedCommerceInfoIOS) other;
        return Objects.deepEquals(this.description, advancedCommerceInfoIOS.description) && Objects.deepEquals(this.displayName, advancedCommerceInfoIOS.displayName) && Objects.deepEquals(this.estimatedTax, advancedCommerceInfoIOS.estimatedTax) && Objects.deepEquals(this.items, advancedCommerceInfoIOS.items) && Objects.deepEquals(this.requestReferenceId, advancedCommerceInfoIOS.requestReferenceId) && Objects.deepEquals(this.taxCode, advancedCommerceInfoIOS.taxCode) && Objects.deepEquals(this.taxExclusivePrice, advancedCommerceInfoIOS.taxExclusivePrice) && Objects.deepEquals(this.taxRate, advancedCommerceInfoIOS.taxRate);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.description, this.displayName, this.estimatedTax, this.items, this.requestReferenceId, this.taxCode, this.taxExclusivePrice, this.taxRate});
    }

    /* JADX INFO: compiled from: AdvancedCommerceInfoIOS.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/margelo/nitro/iap/AdvancedCommerceInfoIOS$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/AdvancedCommerceInfoIOS;", "description", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "displayName", "estimatedTax", FirebaseAnalytics.Param.ITEMS, "", "Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS;", "requestReferenceId", "taxCode", "taxExclusivePrice", "taxRate", "(Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;[Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;)Lcom/margelo/nitro/iap/AdvancedCommerceInfoIOS;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final AdvancedCommerceInfoIOS fromCpp(Variant_NullType_String description, Variant_NullType_String displayName, Variant_NullType_String estimatedTax, AdvancedCommerceItemIOS[] items, Variant_NullType_String requestReferenceId, Variant_NullType_String taxCode, Variant_NullType_String taxExclusivePrice, Variant_NullType_String taxRate) {
            return new AdvancedCommerceInfoIOS(description, displayName, estimatedTax, items, requestReferenceId, taxCode, taxExclusivePrice, taxRate);
        }
    }
}
