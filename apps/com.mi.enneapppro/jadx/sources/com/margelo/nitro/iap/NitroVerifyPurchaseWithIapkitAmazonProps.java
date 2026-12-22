package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NitroVerifyPurchaseWithIapkitAmazonProps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithIapkitAmazonProps;", "", "receiptId", "", "sandbox", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "userId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "<init>", "(Ljava/lang/String;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;Lcom/margelo/nitro/iap/Variant_NullType_String;)V", "getReceiptId", "()Ljava/lang/String;", "getSandbox", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "getUserId", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroVerifyPurchaseWithIapkitAmazonProps {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String receiptId;
    private final Variant_NullType_Boolean sandbox;
    private final Variant_NullType_String userId;

    public static /* synthetic */ NitroVerifyPurchaseWithIapkitAmazonProps copy$default(NitroVerifyPurchaseWithIapkitAmazonProps nitroVerifyPurchaseWithIapkitAmazonProps, String str, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nitroVerifyPurchaseWithIapkitAmazonProps.receiptId;
        }
        if ((i & 2) != 0) {
            variant_NullType_Boolean = nitroVerifyPurchaseWithIapkitAmazonProps.sandbox;
        }
        if ((i & 4) != 0) {
            variant_NullType_String = nitroVerifyPurchaseWithIapkitAmazonProps.userId;
        }
        return nitroVerifyPurchaseWithIapkitAmazonProps.copy(str, variant_NullType_Boolean, variant_NullType_String);
    }

    @JvmStatic
    private static final NitroVerifyPurchaseWithIapkitAmazonProps fromCpp(String str, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String) {
        return INSTANCE.fromCpp(str, variant_NullType_Boolean, variant_NullType_String);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReceiptId() {
        return this.receiptId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_Boolean getSandbox() {
        return this.sandbox;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_String getUserId() {
        return this.userId;
    }

    public final NitroVerifyPurchaseWithIapkitAmazonProps copy(String receiptId, Variant_NullType_Boolean sandbox, Variant_NullType_String userId) {
        Intrinsics.checkNotNullParameter(receiptId, "receiptId");
        return new NitroVerifyPurchaseWithIapkitAmazonProps(receiptId, sandbox, userId);
    }

    public String toString() {
        return "NitroVerifyPurchaseWithIapkitAmazonProps(receiptId=" + this.receiptId + ", sandbox=" + this.sandbox + ", userId=" + this.userId + ")";
    }

    public NitroVerifyPurchaseWithIapkitAmazonProps(String receiptId, Variant_NullType_Boolean variant_NullType_Boolean, Variant_NullType_String variant_NullType_String) {
        Intrinsics.checkNotNullParameter(receiptId, "receiptId");
        this.receiptId = receiptId;
        this.sandbox = variant_NullType_Boolean;
        this.userId = variant_NullType_String;
    }

    public final String getReceiptId() {
        return this.receiptId;
    }

    public final Variant_NullType_Boolean getSandbox() {
        return this.sandbox;
    }

    public final Variant_NullType_String getUserId() {
        return this.userId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroVerifyPurchaseWithIapkitAmazonProps)) {
            return false;
        }
        NitroVerifyPurchaseWithIapkitAmazonProps nitroVerifyPurchaseWithIapkitAmazonProps = (NitroVerifyPurchaseWithIapkitAmazonProps) other;
        return Objects.deepEquals(this.receiptId, nitroVerifyPurchaseWithIapkitAmazonProps.receiptId) && Objects.deepEquals(this.sandbox, nitroVerifyPurchaseWithIapkitAmazonProps.sandbox) && Objects.deepEquals(this.userId, nitroVerifyPurchaseWithIapkitAmazonProps.userId);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.receiptId, this.sandbox, this.userId});
    }

    /* JADX INFO: compiled from: NitroVerifyPurchaseWithIapkitAmazonProps.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0003¨\u0006\f"}, d2 = {"Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithIapkitAmazonProps$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithIapkitAmazonProps;", "receiptId", "", "sandbox", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "userId", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroVerifyPurchaseWithIapkitAmazonProps fromCpp(String receiptId, Variant_NullType_Boolean sandbox, Variant_NullType_String userId) {
            return new NitroVerifyPurchaseWithIapkitAmazonProps(receiptId, sandbox, userId);
        }
    }
}
