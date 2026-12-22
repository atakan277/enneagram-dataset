.class public final Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;
.super Ljava/lang/Object;
.source "PaywallView.kt"

# interfaces
.implements Lio/flutter/plugin/platform/PlatformView;
.implements Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0000\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0016\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0008\u0010\u0013\u001a\u00020\u0014H\u0016J\u0008\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;",
        "Lio/flutter/plugin/platform/PlatformView;",
        "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;",
        "context",
        "Landroid/content/Context;",
        "id",
        "",
        "messenger",
        "Lio/flutter/plugin/common/BinaryMessenger;",
        "creationParams",
        "",
        "",
        "",
        "<init>",
        "(Landroid/content/Context;ILio/flutter/plugin/common/BinaryMessenger;Ljava/util/Map;)V",
        "methodChannel",
        "Lio/flutter/plugin/common/MethodChannel;",
        "nativePaywallView",
        "Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallView;",
        "getView",
        "Landroid/view/View;",
        "dispose",
        "",
        "onMethodCall",
        "methodCall",
        "Lio/flutter/plugin/common/MethodCall;",
        "result",
        "Lio/flutter/plugin/common/MethodChannel$Result;",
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
.field private final methodChannel:Lio/flutter/plugin/common/MethodChannel;

.field private final nativePaywallView:Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallView;


# direct methods
.method public static synthetic $r8$lambda$RVpISaNf_xAJnNkSYUzMjydkUEs(Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;)Lkotlin/Unit;
    .locals 0

    invoke-static {p0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;->_init_$lambda$1(Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public constructor <init>(Landroid/content/Context;ILio/flutter/plugin/common/BinaryMessenger;Ljava/util/Map;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Lio/flutter/plugin/common/BinaryMessenger;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "messenger"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "creationParams"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    new-instance v0, Lio/flutter/plugin/common/MethodChannel;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "com.revenuecat.purchasesui/PaywallView/"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p3, p2}, Lio/flutter/plugin/common/MethodChannel;-><init>(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    .line 32
    move-object p2, p0

    check-cast p2, Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;

    invoke-virtual {v0, p2}, Lio/flutter/plugin/common/MethodChannel;->setMethodCallHandler(Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;)V

    .line 33
    const-string p2, "offeringIdentifier"

    invoke-interface {p4, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    .line 34
    const-string p3, "presentedOfferingContext"

    invoke-interface {p4, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    instance-of v0, p3, Ljava/util/Map;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p3, Ljava/util/Map;

    goto :goto_0

    :cond_0
    move-object p3, v1

    :goto_0
    if-eqz p3, :cond_1

    .line 35
    sget-object v0, Lcom/revenuecat/purchases_ui_flutter/MapHelper;->INSTANCE:Lcom/revenuecat/purchases_ui_flutter/MapHelper;

    invoke-virtual {v0, p3}, Lcom/revenuecat/purchases_ui_flutter/MapHelper;->mapPresentedOfferingContext(Ljava/util/Map;)Lcom/revenuecat/purchases/PresentedOfferingContext;

    move-result-object v1

    .line 37
    :cond_1
    const-string p3, "displayCloseButton"

    invoke-interface {p4, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    move-object v7, p3

    check-cast v7, Ljava/lang/Boolean;

    .line 38
    new-instance v2, Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallView;

    .line 41
    new-instance v8, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView$$ExternalSyntheticLambda0;

    invoke-direct {v8, p0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView$$ExternalSyntheticLambda0;-><init>(Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;)V

    const/16 v9, 0xe

    const/4 v10, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v3, p1

    .line 38
    invoke-direct/range {v2 .. v10}, Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallView;-><init>(Landroid/content/Context;Lcom/revenuecat/purchases/Offering;Lcom/revenuecat/purchases/ui/revenuecatui/PaywallListener;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/FontProvider;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v2, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;->nativePaywallView:Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallView;

    .line 43
    new-instance p1, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView$2;

    invoke-direct {p1, p0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView$2;-><init>(Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;)V

    check-cast p1, Lcom/revenuecat/purchases/ui/revenuecatui/PaywallListener;

    invoke-virtual {v2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallView;->setPaywallListener(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallListener;)V

    .line 71
    invoke-virtual {v2, p2, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallView;->setOfferingId(Ljava/lang/String;Lcom/revenuecat/purchases/PresentedOfferingContext;)V

    return-void
.end method

.method private static final _init_$lambda$1(Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;)Lkotlin/Unit;
    .locals 2

    .line 41
    iget-object p0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    const-string v0, "onDismiss"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public static final synthetic access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;)Lio/flutter/plugin/common/MethodChannel;
    .locals 0

    .line 14
    iget-object p0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    return-object p0
.end method


# virtual methods
.method public dispose()V
    .locals 0

    return-void
.end method

.method public getView()Landroid/view/View;
    .locals 1

    .line 25
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallView;->nativePaywallView:Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallView;

    check-cast v0, Landroid/view/View;

    return-object v0
.end method

.method public onMethodCall(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V
    .locals 1

    const-string v0, "methodCall"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    iget-object p1, p1, Lio/flutter/plugin/common/MethodCall;->method:Ljava/lang/String;

    .line 77
    invoke-interface {p2}, Lio/flutter/plugin/common/MethodChannel$Result;->notImplemented()V

    return-void
.end method
