package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NitroDeepLinkOptionsAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/margelo/nitro/iap/NitroDeepLinkOptionsAndroid;", "", "skuAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "packageNameAndroid", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_String;)V", "getSkuAndroid", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getPackageNameAndroid", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroDeepLinkOptionsAndroid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_String packageNameAndroid;
    private final Variant_NullType_String skuAndroid;

    public static /* synthetic */ NitroDeepLinkOptionsAndroid copy$default(NitroDeepLinkOptionsAndroid nitroDeepLinkOptionsAndroid, Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2, int i, Object obj) {
        if ((i & 1) != 0) {
            variant_NullType_String = nitroDeepLinkOptionsAndroid.skuAndroid;
        }
        if ((i & 2) != 0) {
            variant_NullType_String2 = nitroDeepLinkOptionsAndroid.packageNameAndroid;
        }
        return nitroDeepLinkOptionsAndroid.copy(variant_NullType_String, variant_NullType_String2);
    }

    @JvmStatic
    private static final NitroDeepLinkOptionsAndroid fromCpp(Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2) {
        return INSTANCE.fromCpp(variant_NullType_String, variant_NullType_String2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_String getSkuAndroid() {
        return this.skuAndroid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_String getPackageNameAndroid() {
        return this.packageNameAndroid;
    }

    public final NitroDeepLinkOptionsAndroid copy(Variant_NullType_String skuAndroid, Variant_NullType_String packageNameAndroid) {
        return new NitroDeepLinkOptionsAndroid(skuAndroid, packageNameAndroid);
    }

    public String toString() {
        return "NitroDeepLinkOptionsAndroid(skuAndroid=" + this.skuAndroid + ", packageNameAndroid=" + this.packageNameAndroid + ")";
    }

    public NitroDeepLinkOptionsAndroid(Variant_NullType_String variant_NullType_String, Variant_NullType_String variant_NullType_String2) {
        this.skuAndroid = variant_NullType_String;
        this.packageNameAndroid = variant_NullType_String2;
    }

    public final Variant_NullType_String getSkuAndroid() {
        return this.skuAndroid;
    }

    public final Variant_NullType_String getPackageNameAndroid() {
        return this.packageNameAndroid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroDeepLinkOptionsAndroid)) {
            return false;
        }
        NitroDeepLinkOptionsAndroid nitroDeepLinkOptionsAndroid = (NitroDeepLinkOptionsAndroid) other;
        return Objects.deepEquals(this.skuAndroid, nitroDeepLinkOptionsAndroid.skuAndroid) && Objects.deepEquals(this.packageNameAndroid, nitroDeepLinkOptionsAndroid.packageNameAndroid);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.skuAndroid, this.packageNameAndroid});
    }

    /* JADX INFO: compiled from: NitroDeepLinkOptionsAndroid.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0003¨\u0006\t"}, d2 = {"Lcom/margelo/nitro/iap/NitroDeepLinkOptionsAndroid$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroDeepLinkOptionsAndroid;", "skuAndroid", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "packageNameAndroid", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroDeepLinkOptionsAndroid fromCpp(Variant_NullType_String skuAndroid, Variant_NullType_String packageNameAndroid) {
            return new NitroDeepLinkOptionsAndroid(skuAndroid, packageNameAndroid);
        }
    }
}
