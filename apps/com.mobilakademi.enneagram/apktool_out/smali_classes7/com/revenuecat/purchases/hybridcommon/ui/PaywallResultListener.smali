.class public interface abstract Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;
.super Ljava/lang/Object;
.source "PaywallResultListener.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0008f\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;",
        "",
        "onPaywallResult",
        "",
        "paywallResult",
        "Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;",
        "",
        "hybridcommon-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract onPaywallResult(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)V
    .annotation runtime Lkotlin/Deprecated;
        message = "Use onPaywallResult(paywallResult: String) instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "onPaywallResult(paywallResult: String)"
            imports = {}
        .end subannotation
    .end annotation
.end method

.method public abstract onPaywallResult(Ljava/lang/String;)V
.end method
