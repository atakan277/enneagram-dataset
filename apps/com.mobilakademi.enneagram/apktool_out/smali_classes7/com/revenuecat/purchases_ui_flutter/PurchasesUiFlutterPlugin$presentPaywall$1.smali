.class public final Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$presentPaywall$1;
.super Ljava/lang/Object;
.source "PurchasesUiFlutterPlugin.kt"

# interfaces
.implements Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->presentPaywall(Lio/flutter/plugin/common/MethodChannel$Result;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "com/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$presentPaywall$1",
        "Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;",
        "onPaywallResult",
        "",
        "paywallResult",
        "",
        "purchases_ui_flutter_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $result:Lio/flutter/plugin/common/MethodChannel$Result;


# direct methods
.method constructor <init>(Lio/flutter/plugin/common/MethodChannel$Result;)V
    .locals 0

    iput-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$presentPaywall$1;->$result:Lio/flutter/plugin/common/MethodChannel$Result;

    .line 138
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPaywallResult(Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Use onPaywallResult(paywallResult: String) instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "onPaywallResult(paywallResult: String)"
            imports = {}
        .end subannotation
    .end annotation

    .line 138
    invoke-static {p0, p1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener$DefaultImpls;->onPaywallResult(Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;Lcom/revenuecat/purchases/ui/revenuecatui/activity/PaywallResult;)V

    return-void
.end method

.method public onPaywallResult(Ljava/lang/String;)V
    .locals 1

    const-string v0, "paywallResult"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$presentPaywall$1;->$result:Lio/flutter/plugin/common/MethodChannel$Result;

    invoke-interface {v0, p1}, Lio/flutter/plugin/common/MethodChannel$Result;->success(Ljava/lang/Object;)V

    return-void
.end method
