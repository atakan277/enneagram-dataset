package com.margelo.nitro.iap;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NitroVerifyPurchaseWithIapkitProps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001(BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithIapkitProps;", "", "apiKey", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "amazon", "Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps;", "apple", "Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps;", "baseUrl", "google", "Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps;", "includeClientPayload", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "<init>", "(Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps;Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps;Lcom/margelo/nitro/iap/Variant_NullType_String;Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps;Lcom/margelo/nitro/iap/Variant_NullType_Boolean;)V", "getApiKey", "()Lcom/margelo/nitro/iap/Variant_NullType_String;", "getAmazon", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps;", "getApple", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps;", "getBaseUrl", "getGoogle", "()Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps;", "getIncludeClientPayload", "()Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NitroVerifyPurchaseWithIapkitProps {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps amazon;
    private final Variant_NullType_String apiKey;
    private final Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps apple;
    private final Variant_NullType_String baseUrl;
    private final Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps google;
    private final Variant_NullType_Boolean includeClientPayload;

    public static /* synthetic */ NitroVerifyPurchaseWithIapkitProps copy$default(NitroVerifyPurchaseWithIapkitProps nitroVerifyPurchaseWithIapkitProps, Variant_NullType_String variant_NullType_String, Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps, Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps, Variant_NullType_String variant_NullType_String2, Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps, Variant_NullType_Boolean variant_NullType_Boolean, int i, Object obj) {
        if ((i & 1) != 0) {
            variant_NullType_String = nitroVerifyPurchaseWithIapkitProps.apiKey;
        }
        if ((i & 2) != 0) {
            variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps = nitroVerifyPurchaseWithIapkitProps.amazon;
        }
        Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps2 = variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps;
        if ((i & 4) != 0) {
            variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps = nitroVerifyPurchaseWithIapkitProps.apple;
        }
        Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps2 = variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps;
        if ((i & 8) != 0) {
            variant_NullType_String2 = nitroVerifyPurchaseWithIapkitProps.baseUrl;
        }
        Variant_NullType_String variant_NullType_String3 = variant_NullType_String2;
        if ((i & 16) != 0) {
            variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps = nitroVerifyPurchaseWithIapkitProps.google;
        }
        Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps2 = variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps;
        if ((i & 32) != 0) {
            variant_NullType_Boolean = nitroVerifyPurchaseWithIapkitProps.includeClientPayload;
        }
        return nitroVerifyPurchaseWithIapkitProps.copy(variant_NullType_String, variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps2, variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps2, variant_NullType_String3, variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps2, variant_NullType_Boolean);
    }

    @JvmStatic
    private static final NitroVerifyPurchaseWithIapkitProps fromCpp(Variant_NullType_String variant_NullType_String, Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps, Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps, Variant_NullType_String variant_NullType_String2, Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps, Variant_NullType_Boolean variant_NullType_Boolean) {
        return INSTANCE.fromCpp(variant_NullType_String, variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps, variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps, variant_NullType_String2, variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps, variant_NullType_Boolean);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variant_NullType_String getApiKey() {
        return this.apiKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps getAmazon() {
        return this.amazon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps getApple() {
        return this.apple;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Variant_NullType_String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps getGoogle() {
        return this.google;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Variant_NullType_Boolean getIncludeClientPayload() {
        return this.includeClientPayload;
    }

    public final NitroVerifyPurchaseWithIapkitProps copy(Variant_NullType_String apiKey, Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps amazon, Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps apple, Variant_NullType_String baseUrl, Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps google, Variant_NullType_Boolean includeClientPayload) {
        return new NitroVerifyPurchaseWithIapkitProps(apiKey, amazon, apple, baseUrl, google, includeClientPayload);
    }

    public String toString() {
        return "NitroVerifyPurchaseWithIapkitProps(apiKey=" + this.apiKey + ", amazon=" + this.amazon + ", apple=" + this.apple + ", baseUrl=" + this.baseUrl + ", google=" + this.google + ", includeClientPayload=" + this.includeClientPayload + ")";
    }

    public NitroVerifyPurchaseWithIapkitProps(Variant_NullType_String variant_NullType_String, Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps, Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps, Variant_NullType_String variant_NullType_String2, Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps, Variant_NullType_Boolean variant_NullType_Boolean) {
        this.apiKey = variant_NullType_String;
        this.amazon = variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps;
        this.apple = variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps;
        this.baseUrl = variant_NullType_String2;
        this.google = variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps;
        this.includeClientPayload = variant_NullType_Boolean;
    }

    public final Variant_NullType_String getApiKey() {
        return this.apiKey;
    }

    public final Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps getAmazon() {
        return this.amazon;
    }

    public final Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps getApple() {
        return this.apple;
    }

    public final Variant_NullType_String getBaseUrl() {
        return this.baseUrl;
    }

    public final Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps getGoogle() {
        return this.google;
    }

    public final Variant_NullType_Boolean getIncludeClientPayload() {
        return this.includeClientPayload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NitroVerifyPurchaseWithIapkitProps)) {
            return false;
        }
        NitroVerifyPurchaseWithIapkitProps nitroVerifyPurchaseWithIapkitProps = (NitroVerifyPurchaseWithIapkitProps) other;
        return Objects.deepEquals(this.apiKey, nitroVerifyPurchaseWithIapkitProps.apiKey) && Objects.deepEquals(this.amazon, nitroVerifyPurchaseWithIapkitProps.amazon) && Objects.deepEquals(this.apple, nitroVerifyPurchaseWithIapkitProps.apple) && Objects.deepEquals(this.baseUrl, nitroVerifyPurchaseWithIapkitProps.baseUrl) && Objects.deepEquals(this.google, nitroVerifyPurchaseWithIapkitProps.google) && Objects.deepEquals(this.includeClientPayload, nitroVerifyPurchaseWithIapkitProps.includeClientPayload);
    }

    public int hashCode() {
        return ArraysKt.contentDeepHashCode(new Object[]{this.apiKey, this.amazon, this.apple, this.baseUrl, this.google, this.includeClientPayload});
    }

    /* JADX INFO: compiled from: NitroVerifyPurchaseWithIapkitProps.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0003¨\u0006\u0011"}, d2 = {"Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithIapkitProps$Companion;", "", "<init>", "()V", "fromCpp", "Lcom/margelo/nitro/iap/NitroVerifyPurchaseWithIapkitProps;", "apiKey", "Lcom/margelo/nitro/iap/Variant_NullType_String;", "amazon", "Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps;", "apple", "Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps;", "baseUrl", "google", "Lcom/margelo/nitro/iap/Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps;", "includeClientPayload", "Lcom/margelo/nitro/iap/Variant_NullType_Boolean;", "react-native-iap_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final NitroVerifyPurchaseWithIapkitProps fromCpp(Variant_NullType_String apiKey, Variant_NullType_NitroVerifyPurchaseWithIapkitAmazonProps amazon, Variant_NullType_NitroVerifyPurchaseWithIapkitAppleProps apple, Variant_NullType_String baseUrl, Variant_NullType_NitroVerifyPurchaseWithIapkitGoogleProps google, Variant_NullType_Boolean includeClientPayload) {
            return new NitroVerifyPurchaseWithIapkitProps(apiKey, amazon, apple, baseUrl, google, includeClientPayload);
        }
    }
}
