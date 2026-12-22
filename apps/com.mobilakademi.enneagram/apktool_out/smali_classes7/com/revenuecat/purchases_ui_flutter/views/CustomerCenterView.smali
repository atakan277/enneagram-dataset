.class public final Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;
.super Ljava/lang/Object;
.source "CustomerCenterView.kt"

# interfaces
.implements Lio/flutter/plugin/platform/PlatformView;
.implements Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0000\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0016\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0008\u0010\u0013\u001a\u00020\u0014H\u0016J\u0008\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0008\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;",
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
        "nativeCustomerCenterView",
        "Lcom/revenuecat/purchases/ui/revenuecatui/views/CustomerCenterView;",
        "getView",
        "Landroid/view/View;",
        "dispose",
        "",
        "onMethodCall",
        "methodCall",
        "Lio/flutter/plugin/common/MethodCall;",
        "result",
        "Lio/flutter/plugin/common/MethodChannel$Result;",
        "createCustomerCenterListener",
        "Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;",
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

.field private final nativeCustomerCenterView:Lcom/revenuecat/purchases/ui/revenuecatui/views/CustomerCenterView;


# direct methods
.method public static synthetic $r8$lambda$EOfivE2uliBakBRZImc5QaXgqS0(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lkotlin/Unit;
    .locals 0

    invoke-static {p0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->_init_$lambda$0(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public constructor <init>(Landroid/content/Context;ILio/flutter/plugin/common/BinaryMessenger;Ljava/util/Map;)V
    .locals 2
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

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    new-instance p4, Lio/flutter/plugin/common/MethodChannel;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "com.revenuecat.purchasesui/CustomerCenterView/"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p4, p3, p2}, Lio/flutter/plugin/common/MethodChannel;-><init>(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V

    iput-object p4, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    .line 25
    move-object p2, p0

    check-cast p2, Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;

    invoke-virtual {p4, p2}, Lio/flutter/plugin/common/MethodChannel;->setMethodCallHandler(Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;)V

    .line 27
    new-instance p2, Lcom/revenuecat/purchases/ui/revenuecatui/views/CustomerCenterView;

    new-instance p3, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$$ExternalSyntheticLambda0;

    invoke-direct {p3, p0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$$ExternalSyntheticLambda0;-><init>(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)V

    invoke-direct {p2, p1, p3}, Lcom/revenuecat/purchases/ui/revenuecatui/views/CustomerCenterView;-><init>(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V

    iput-object p2, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->nativeCustomerCenterView:Lcom/revenuecat/purchases/ui/revenuecatui/views/CustomerCenterView;

    .line 32
    invoke-direct {p0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->createCustomerCenterListener()Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;

    move-result-object p1

    check-cast p1, Lcom/revenuecat/purchases/customercenter/CustomerCenterListener;

    invoke-virtual {p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/views/CustomerCenterView;->setCustomerCenterListener(Lcom/revenuecat/purchases/customercenter/CustomerCenterListener;)V

    return-void
.end method

.method private static final _init_$lambda$0(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lkotlin/Unit;
    .locals 2

    .line 28
    iget-object p0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    const-string v0, "onDismiss"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    .line 29
    sget-object p0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p0
.end method

.method public static final synthetic access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lio/flutter/plugin/common/MethodChannel;
    .locals 0

    .line 13
    iget-object p0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    return-object p0
.end method

.method private final createCustomerCenterListener()Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;
    .locals 1

    .line 46
    new-instance v0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;

    invoke-direct {v0, p0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;-><init>(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)V

    check-cast v0, Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;

    return-object v0
.end method


# virtual methods
.method public dispose()V
    .locals 2

    .line 38
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->methodChannel:Lio/flutter/plugin/common/MethodChannel;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lio/flutter/plugin/common/MethodChannel;->setMethodCallHandler(Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;)V

    return-void
.end method

.method public getView()Landroid/view/View;
    .locals 1

    .line 35
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->nativeCustomerCenterView:Lcom/revenuecat/purchases/ui/revenuecatui/views/CustomerCenterView;

    check-cast v0, Landroid/view/View;

    return-object v0
.end method

.method public onMethodCall(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V
    .locals 1

    const-string v0, "methodCall"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "result"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    invoke-interface {p2}, Lio/flutter/plugin/common/MethodChannel$Result;->notImplemented()V

    return-void
.end method
