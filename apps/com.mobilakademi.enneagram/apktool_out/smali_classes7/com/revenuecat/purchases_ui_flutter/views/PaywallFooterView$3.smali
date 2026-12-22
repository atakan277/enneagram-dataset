.class public final Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;
.super Lcom/revenuecat/purchases/hybridcommon/ui/PaywallListenerWrapper;
.source "PaywallFooterView.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;-><init>(Landroid/content/Context;ILio/flutter/plugin/common/BinaryMessenger;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\t*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0016J4\u0010\u0008\u001a\u00020\u00032\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0016J\u0008\u0010\u000b\u001a\u00020\u0003H\u0016J\u001e\u0010\u000c\u001a\u00020\u00032\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0016J\u001e\u0010\u000e\u001a\u00020\u00032\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0016J\u001e\u0010\u000f\u001a\u00020\u00032\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0016\u00a8\u0006\u0010"
    }
    d2 = {
        "com/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3",
        "Lcom/revenuecat/purchases/hybridcommon/ui/PaywallListenerWrapper;",
        "onPurchaseStarted",
        "",
        "rcPackage",
        "",
        "",
        "",
        "onPurchaseCompleted",
        "customerInfo",
        "storeTransaction",
        "onPurchaseCancelled",
        "onPurchaseError",
        "error",
        "onRestoreCompleted",
        "onRestoreError",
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
.field final synthetic this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;


# direct methods
.method constructor <init>(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)V
    .locals 0

    iput-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;

    .line 61
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallListenerWrapper;-><init>()V

    return-void
.end method


# virtual methods
.method public onPurchaseCancelled()V
    .locals 3

    .line 74
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const-string v1, "onPurchaseCancelled"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onPurchaseCompleted(Ljava/util/Map;Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "customerInfo"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v1, "storeTransaction"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    iget-object v2, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;

    invoke-static {v2}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v2

    const/4 v3, 0x2

    .line 69
    new-array v3, v3, [Lkotlin/Pair;

    const/4 v4, 0x0

    invoke-static {v0, p1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p1

    aput-object p1, v3, v4

    const/4 p1, 0x1

    invoke-static {v1, p2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p2

    aput-object p2, v3, p1

    invoke-static {v3}, Lkotlin/collections/MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    .line 67
    const-string p2, "onPurchaseCompleted"

    invoke-virtual {v2, p2, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onPurchaseError(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const-string v1, "onPurchaseError"

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onPurchaseStarted(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "rcPackage"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const-string v1, "onPurchaseStarted"

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onRestoreCompleted(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "customerInfo"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const-string v1, "onRestoreCompleted"

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onRestoreError(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const-string v1, "onRestoreError"

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method
