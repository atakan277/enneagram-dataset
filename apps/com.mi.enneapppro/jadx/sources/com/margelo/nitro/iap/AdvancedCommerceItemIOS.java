package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AdvancedCommerceItemIOS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS;", "", "details", "Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceItemDetailsIOS;", "refunds", "Lcom/margelo/nitro/iap/Variant_NullType_Array_AdvancedCommerceRefundIOS_;", "revocationDate", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceItemDetailsIOS;Lcom/margelo/nitro/iap/Variant_NullType_Array_AdvancedCommerceRefundIOS_;Lcom/margelo/nitro/iap/Variant_NullType_Double;)V", "getDetails", "()Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceItemDetailsIOS;", "getRefunds", "()Lcom/margelo/nitro/iap/Variant_NullType_Array_AdvancedCommerceRefundIOS_;", "getRevocationDate", "()Lcom/margelo/nitro/iap/Variant_NullType_Double;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AdvancedCommerceItemIOS {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_AdvancedCommerceItemDetailsIOS details;
    private final Variant_NullType_Array_AdvancedCommerceRefundIOS_ refunds;
    private final Variant_NullType_Double revocationDate;

    public static /* synthetic */ AdvancedCommerceItemIOS copy$default(AdvancedCommerceItemIOS advancedCommerceItemIOS, Variant_NullType_AdvancedCommerceItemDetailsIOS variant_NullType_AdvancedCommerceItemDetailsIOS, Variant_NullType_Array_AdvancedCommerceRefundIOS_ variant_NullType_Array_AdvancedCommerceRefundIOS_, Variant_NullType_Double variant_NullType_Double, int i, Object obj) {
        if ((i & 1) != 0) {
            variant_NullType_AdvancedCommerceItemDetailsIOS = advancedCommerceItemIOS.details;
        }
        if ((i & 2) != 0) {
            variant_NullType_Array_AdvancedCommerceRefundIOS_ = advancedCommerceItemIOS.refunds;
        }
        if ((i & 4) != 0) {
            variant_NullType_Double = advancedCommerceItemIOS.revocationDate;
        }
        return advancedCommerceItemIOS.copy(variant_NullType_AdvancedCommerceItemDetailsIOS, variant_NullType_Array_AdvancedCommerceRefundIOS_, variant_NullType_Double);
    }

    @JvmStatic
    private static final AdvancedCommerceItemIOS fromCpp(Variant_NullType_AdvancedCommerceItemDetailsIOS variant_NullType_AdvancedCommerceItemDetailsIOS, Variant_NullType_Array_AdvancedCommerceRefundIOS_ variant_NullType_Array_AdvancedCommerceRefundIOS_, Variant_NullType_Double variant_NullType_Double) {
        return INSTANCE.fromCpp(variant_NullType_AdvancedCommerceItemDetailsIOS, variant_NullType_Array_AdvancedCommerceRefundIOS_, variant_NullType_Double);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_AdvancedCommerceItemDetailsIOS getDetails() {
        return this.details;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_Array_AdvancedCommerceRefundIOS_ getRefunds() {
        return this.refunds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_Double getRevocationDate() {
        return this.revocationDate;
    }

    public final AdvancedCommerceItemIOS copy(Variant_NullType_AdvancedCommerceItemDetailsIOS details, Variant_NullType_Array_AdvancedCommerceRefundIOS_ refunds, Variant_NullType_Double revocationDate) {
        return new AdvancedCommerceItemIOS(details, refunds, revocationDate);
    }

    public String toString() {
        return "AdvancedCommerceItemIOS(details=" + this.details + ", refunds=" + this.refunds + ", revocationDate=" + this.revocationDate + ")";
    }

    public AdvancedCommerceItemIOS(Variant_NullType_AdvancedCommerceItemDetailsIOS variant_NullType_AdvancedCommerceItemDetailsIOS, Variant_NullType_Array_AdvancedCommerceRefundIOS_ variant_NullType_Array_AdvancedCommerceRefundIOS_, Variant_NullType_Double variant_NullType_Double) {
        this.details = variant_NullType_AdvancedCommerceItemDetailsIOS;
        this.refunds = variant_NullType_Array_AdvancedCommerceRefundIOS_;
        this.revocationDate = variant_NullType_Double;
    }

    public final Variant_NullType_AdvancedCommerceItemDetailsIOS getDetails() {
        return this.details;
    }

    public final Variant_NullType_Array_AdvancedCommerceRefundIOS_ getRefunds() {
        return this.refunds;
    }

    public final Variant_NullType_Double getRevocationDate() {
        return this.revocationDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvancedCommerceItemIOS)) {
            return false;
        }
        AdvancedCommerceItemIOS advancedCommerceItemIOS = (AdvancedCommerceItemIOS) other;
        return Objects.deepEquals(this.details, advancedCommerceItemIOS.details) && Objects.deepEquals(this.refunds, advancedCommerceItemIOS.refunds) && Objects.deepEquals(this.revocationDate, advancedCommerceItemIOS.revocationDate);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.details, this.refunds, this.revocationDate});
    }

    /* JADX INFO: compiled from: AdvancedCommerceItemIOS.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0003¨\u0006\f"}, d2 = {"Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/AdvancedCommerceItemIOS;", "details", "Lcom/margelo/nitro/iap/Variant_NullType_AdvancedCommerceItemDetailsIOS;", "refunds", "Lcom/margelo/nitro/iap/Variant_NullType_Array_AdvancedCommerceRefundIOS_;", "revocationDate", "Lcom/margelo/nitro/iap/Variant_NullType_Double;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final AdvancedCommerceItemIOS fromCpp(Variant_NullType_AdvancedCommerceItemDetailsIOS details, Variant_NullType_Array_AdvancedCommerceRefundIOS_ refunds, Variant_NullType_Double revocationDate) {
            return new AdvancedCommerceItemIOS(details, refunds, revocationDate);
        }
    }
}
