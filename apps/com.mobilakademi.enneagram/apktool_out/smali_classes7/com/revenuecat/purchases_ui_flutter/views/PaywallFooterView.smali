.class public final Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;
.super Ljava/lang/Object;
.source "PaywallFooterView.kt"

# interfaces
.implements Lio/flutter/plugin/platform/PlatformView;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPaywallFooterView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaywallFooterView.kt\ncom/revenuecat/purchases_ui_flutter/views/PaywallFooterView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0000\u0008\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\u0010\u0008\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0008\u0010\u0012\u001a\u00020\u0013H\u0016J\u0008\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;",
        "Lio/flutter/plugin/platform/PlatformView;",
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
        "nativePaywallFooterView",
        "Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;",
        "getView",
        "Landroid/view/View;",
        "dispose",
        "",
        "updateHeight",
        "newHeight",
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
.field private final methodChannel:Lio/flutter/plugin/common/MethodChannel;

.field private final nativePaywallFooterView:Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;


# direct methods
.method public static synthetic $r8$lambda$SlLvpdA0WuWZV8gn6zFoBHXNx08(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lkotlin/Unit;
    .locals 0

    invoke-static {p0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->_init_$lambda$2(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public constructor <init>(Landroid/content/Context;ILio/flutter/plugin/common/BinaryMessenger;Ljava/util/Map;)V
    .locals 3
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

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 36
    new-instance v0, Lio/flutter/plugin/common/MethodChannel;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "com.revenuecat.purchasesui/PaywallFooterView/"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p3, p2}, Lio/flutter/plugin/common/MethodChannel;-><init>(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    .line 37
    const-string p2, "offeringIdentifier"

    invoke-interface {p4, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    .line 38
    const-string p3, "presentedOfferingContext"

    invoke-interface {p4, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    instance-of p4, p3, Ljava/util/Map;

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    check-cast p3, Ljava/util/Map;

    goto :goto_0

    :cond_0
    move-object p3, v0

    :goto_0
    if-eqz p3, :cond_2

    .line 39
    sget-object p4, Lcom/revenuecat/purchases_ui_flutter/MapHelper;->INSTANCE:Lcom/revenuecat/purchases_ui_flutter/MapHelper;

    invoke-virtual {p4, p3}, Lcom/revenuecat/purchases_ui_flutter/MapHelper;->mapPresentedOfferingContext(Ljava/util/Map;)Lcom/revenuecat/purchases/PresentedOfferingContext;

    move-result-object p3

    if-nez p3, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, p3

    goto :goto_2

    :cond_2
    :goto_1
    if-eqz p2, :cond_3

    .line 40
    new-instance v0, Lcom/revenuecat/purchases/PresentedOfferingContext;

    invoke-direct {v0, p2}, Lcom/revenuecat/purchases/PresentedOfferingContext;-><init>(Ljava/lang/String;)V

    .line 43
    :cond_3
    :goto_2
    new-instance p3, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$$ExternalSyntheticLambda0;

    invoke-direct {p3, p0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$$ExternalSyntheticLambda0;-><init>(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)V

    .line 41
    new-instance p4, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;

    invoke-direct {p4, p1, p0, p3}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;-><init>(Landroid/content/Context;Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;Lkotlin/jvm/functions/Function0;)V

    check-cast p4, Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;

    iput-object p4, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->nativePaywallFooterView:Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;

    .line 61
    new-instance p1, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;

    invoke-direct {p1, p0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$3;-><init>(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)V

    check-cast p1, Lcom/revenuecat/purchases/ui/revenuecatui/PaywallListener;

    invoke-virtual {p4, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;->setPaywallListener(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallListener;)V

    .line 89
    move-object p1, p4

    check-cast p1, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;

    new-instance p3, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v1, 0x50

    const/4 v2, -0x1

    invoke-direct {p3, v2, v2, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    check-cast p3, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {p1, p3}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz p2, :cond_4

    if-eqz v0, :cond_4

    .line 95
    invoke-virtual {p4, p2, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;->setOfferingIdAndPresentedOfferingContext(Ljava/lang/String;Lcom/revenuecat/purchases/PresentedOfferingContext;)V

    :cond_4
    return-void
.end method

.method private static final _init_$lambda$2(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lkotlin/Unit;
    .locals 2

    .line 43
    iget-object p0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    const-string v0, "onDismiss"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public static final synthetic access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;)Lio/flutter/plugin/common/MethodChannel;
    .locals 0

    .line 17
    iget-object p0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    return-object p0
.end method

.method public static final synthetic access$updateHeight(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;D)V
    .locals 0

    .line 17
    invoke-direct {p0, p1, p2}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->updateHeight(D)V

    return-void
.end method

.method private final updateHeight(D)V
    .locals 2

    .line 103
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    const-string v1, "onHeightChanged"

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 0

    return-void
.end method

.method public getView()Landroid/view/View;
    .locals 1

    .line 30
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->nativePaywallFooterView:Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;

    check-cast v0, Landroid/view/View;

    return-object v0
.end method
