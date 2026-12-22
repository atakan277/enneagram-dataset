.class public final Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener$DefaultImpls;
.super Ljava/lang/Object;
.source "PaywallResultListener.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DefaultImpls"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static onPaywallResult(Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Use onPaywallResult(paywallResult: String) instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "onPaywallResult(paywallResult: String)"
            imports = {}
        .end subannotation
    .end annotation

    const-string p0, "paywallResult"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
