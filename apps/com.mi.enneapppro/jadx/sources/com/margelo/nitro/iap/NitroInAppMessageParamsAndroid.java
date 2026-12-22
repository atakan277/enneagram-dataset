package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NitroInAppMessageParamsAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/margelo/nitro/iap/NitroInAppMessageParamsAndroid;", "", "categories", "Lcom/margelo/nitro/iap/Variant_NullType_Array_InAppMessageCategoryAndroid_;", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_Array_InAppMessageCategoryAndroid_;)V", "getCategories", "()Lcom/margelo/nitro/iap/Variant_NullType_Array_InAppMessageCategoryAndroid_;", "equals", "", "other", "hashCode", "", "component1", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroInAppMessageParamsAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_Array_InAppMessageCategoryAndroid_ categories;

    public static /* synthetic */ NitroInAppMessageParamsAndroid copy$default(NitroInAppMessageParamsAndroid nitroInAppMessageParamsAndroid, Variant_NullType_Array_InAppMessageCategoryAndroid_ variant_NullType_Array_InAppMessageCategoryAndroid_, int i, Object obj) {
        if ((i & 1) != 0) {
            variant_NullType_Array_InAppMessageCategoryAndroid_ = nitroInAppMessageParamsAndroid.categories;
        }
        return nitroInAppMessageParamsAndroid.copy(variant_NullType_Array_InAppMessageCategoryAndroid_);
    }

    @JvmStatic
    private static final NitroInAppMessageParamsAndroid fromCpp(Variant_NullType_Array_InAppMessageCategoryAndroid_ variant_NullType_Array_InAppMessageCategoryAndroid_) {
        return INSTANCE.fromCpp(variant_NullType_Array_InAppMessageCategoryAndroid_);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_Array_InAppMessageCategoryAndroid_ getCategories() {
        return this.categories;
    }

    public final NitroInAppMessageParamsAndroid copy(Variant_NullType_Array_InAppMessageCategoryAndroid_ categories) {
        return new NitroInAppMessageParamsAndroid(categories);
    }

    public String toString() {
        return "NitroInAppMessageParamsAndroid(categories=" + this.categories + ")";
    }

    public NitroInAppMessageParamsAndroid(Variant_NullType_Array_InAppMessageCategoryAndroid_ variant_NullType_Array_InAppMessageCategoryAndroid_) {
        this.categories = variant_NullType_Array_InAppMessageCategoryAndroid_;
    }

    public final Variant_NullType_Array_InAppMessageCategoryAndroid_ getCategories() {
        return this.categories;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof NitroInAppMessageParamsAndroid) {
            return Objects.deepEquals(this.categories, ((NitroInAppMessageParamsAndroid) other).categories);
        }
        return false;
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.categories});
    }

    /* JADX INFO: compiled from: NitroInAppMessageParamsAndroid.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0003¨\u0006\b"}, d2 = {"Lcom/margelo/nitro/iap/NitroInAppMessageParamsAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroInAppMessageParamsAndroid;", "categories", "Lcom/margelo/nitro/iap/Variant_NullType_Array_InAppMessageCategoryAndroid_;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroInAppMessageParamsAndroid fromCpp(Variant_NullType_Array_InAppMessageCategoryAndroid_ categories) {
            return new NitroInAppMessageParamsAndroid(categories);
        }
    }
}
