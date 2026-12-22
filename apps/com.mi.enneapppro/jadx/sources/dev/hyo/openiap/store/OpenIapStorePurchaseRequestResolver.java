package dev.hyo.openiap.store;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import dev.hyo.openiap.OpenIapLog;
import dev.hyo.openiap.RequestPurchaseAndroidProps;
import dev.hyo.openiap.RequestPurchaseProps;
import dev.hyo.openiap.RequestPurchasePropsByPlatforms;
import dev.hyo.openiap.RequestSubscriptionAndroidProps;
import dev.hyo.openiap.RequestSubscriptionPropsByPlatforms;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenIapStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rJ$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Ldev/hyo/openiap/store/OpenIapStorePurchaseRequestResolver;", "", "<init>", "()V", "LEGACY_ANDROID_WARNING_KEY", "", "emittedLegacyWarnings", "", "sku", "props", "Ldev/hyo/openiap/RequestPurchaseProps;", "legacyWarningKey", "warnLegacy", "Lkotlin/Function1;", "", "warnAboutLegacyAndroid", SDKConstants.PARAM_KEY, "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpenIapStorePurchaseRequestResolver {
    public static final int $stable;
    public static final OpenIapStorePurchaseRequestResolver INSTANCE = new OpenIapStorePurchaseRequestResolver();
    private static final String LEGACY_ANDROID_WARNING_KEY = "OpenIapStore.requestPurchase.android";
    private static final Set<String> emittedLegacyWarnings;

    private OpenIapStorePurchaseRequestResolver() {
    }

    static {
        Set<String> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        emittedLegacyWarnings = setNewSetFromMap;
        $stable = 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String sku$default(OpenIapStorePurchaseRequestResolver openIapStorePurchaseRequestResolver, RequestPurchaseProps requestPurchaseProps, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str = LEGACY_ANDROID_WARNING_KEY;
        }
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: dev.hyo.openiap.store.OpenIapStorePurchaseRequestResolver$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OpenIapStorePurchaseRequestResolver.sku$lambda$0((String) obj2);
                }
            };
        }
        return openIapStorePurchaseRequestResolver.sku(requestPurchaseProps, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sku$lambda$0(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        OpenIapLog.INSTANCE.warn(message, "OpenIapStore");
        return Unit.INSTANCE;
    }

    public final String sku(RequestPurchaseProps props, String legacyWarningKey, Function1<? super String, Unit> warnLegacy) {
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(legacyWarningKey, "legacyWarningKey");
        Intrinsics.checkNotNullParameter(warnLegacy, "warnLegacy");
        RequestPurchaseProps.Request request = props.getRequest();
        if (request instanceof RequestPurchaseProps.Request.Purchase) {
            RequestPurchasePropsByPlatforms value = ((RequestPurchaseProps.Request.Purchase) request).getValue();
            if (value.getGoogle() != null) {
                return (String) CollectionsKt.firstOrNull((List) value.getGoogle().getSkus());
            }
            RequestPurchaseAndroidProps android2 = value.getAndroid();
            if (android2 == null) {
                return null;
            }
            INSTANCE.warnAboutLegacyAndroid(legacyWarningKey, warnLegacy);
            return (String) CollectionsKt.firstOrNull((List) android2.getSkus());
        }
        if (!(request instanceof RequestPurchaseProps.Request.Subscription)) {
            throw new NoWhenBranchMatchedException();
        }
        RequestSubscriptionPropsByPlatforms value2 = ((RequestPurchaseProps.Request.Subscription) request).getValue();
        if (value2.getGoogle() != null) {
            return (String) CollectionsKt.firstOrNull((List) value2.getGoogle().getSkus());
        }
        RequestSubscriptionAndroidProps android3 = value2.getAndroid();
        if (android3 == null) {
            return null;
        }
        INSTANCE.warnAboutLegacyAndroid(legacyWarningKey, warnLegacy);
        return (String) CollectionsKt.firstOrNull((List) android3.getSkus());
    }

    private final void warnAboutLegacyAndroid(String key, Function1<? super String, Unit> warnLegacy) {
        if (emittedLegacyWarnings.add(key)) {
            warnLegacy.invoke("OpenIapStore request field `android` is deprecated; use `google` instead. Legacy `android` compatibility is scheduled for removal in OpenIAP 3.0.");
        }
    }
}
