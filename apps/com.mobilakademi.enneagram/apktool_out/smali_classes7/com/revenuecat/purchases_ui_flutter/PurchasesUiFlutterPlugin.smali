.class public final Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;
.super Ljava/lang/Object;
.source "PurchasesUiFlutterPlugin.kt"

# interfaces
.implements Lio/flutter/embedding/engine/plugins/FlutterPlugin;
.implements Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;
.implements Lio/flutter/embedding/engine/plugins/activity/ActivityAware;
.implements Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00018B\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0010H\u0016J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0014H\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001cH\u0016J\u0008\u0010\u001d\u001a\u00020\u0012H\u0016J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001cH\u0016J\u0008\u0010\u001f\u001a\u00020\u0012H\u0016JE\u0010 \u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00102\u0008\u0010!\u001a\u0004\u0018\u00010\u00082\u0008\u0010\"\u001a\u0004\u0018\u00010\u00082\u0010\u0010#\u001a\u000c\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u0003\u0018\u00010$2\u0008\u0010%\u001a\u0004\u0018\u00010&H\u0002\u00a2\u0006\u0002\u0010\'J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\u0010\u0010)\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nH\u0002J\n\u0010*\u001a\u0004\u0018\u00010+H\u0002J$\u0010,\u001a\u00020-2\u0008\u0010\"\u001a\u0004\u0018\u00010\u00082\u0010\u0010.\u001a\u000c\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u0003\u0018\u00010$H\u0002J\u0008\u0010/\u001a\u00020\u000cH\u0002J\u0008\u00100\u001a\u00020\u0012H\u0002J\u0008\u00101\u001a\u00020\u0012H\u0002J\"\u00102\u001a\u00020&2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\u0008\u00106\u001a\u0004\u0018\u000107H\u0016R\u000e\u0010\u0007\u001a\u00020\u0008X\u0082D\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u000cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00069"
    }
    d2 = {
        "Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;",
        "Lio/flutter/embedding/engine/plugins/FlutterPlugin;",
        "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;",
        "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;",
        "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;",
        "<init>",
        "()V",
        "TAG",
        "",
        "activity",
        "Landroid/app/Activity;",
        "customerCenterListener",
        "Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;",
        "channel",
        "Lio/flutter/plugin/common/MethodChannel;",
        "pendingResult",
        "Lio/flutter/plugin/common/MethodChannel$Result;",
        "onAttachedToEngine",
        "",
        "flutterPluginBinding",
        "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;",
        "onMethodCall",
        "call",
        "Lio/flutter/plugin/common/MethodCall;",
        "result",
        "onDetachedFromEngine",
        "binding",
        "onAttachedToActivity",
        "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;",
        "onDetachedFromActivityForConfigChanges",
        "onReattachedToActivityForConfigChanges",
        "onDetachedFromActivity",
        "presentPaywall",
        "requiredEntitlementIdentifier",
        "offeringIdentifier",
        "presentedOfferingContext",
        "",
        "displayCloseButton",
        "",
        "(Lio/flutter/plugin/common/MethodChannel$Result;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;)V",
        "presentCustomerCenter",
        "presentCustomerCenterFromActivity",
        "getActivityFragment",
        "Lio/flutter/embedding/android/FlutterFragmentActivity;",
        "getPaywallSource",
        "Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource;",
        "presentedOfferingContextMap",
        "createCustomerCenterListener",
        "ensureCustomerCenterListenerRegistered",
        "clearCustomerCenterListener",
        "onActivityResult",
        "requestCode",
        "",
        "resultCode",
        "data",
        "Landroid/content/Intent;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$Companion;

.field private static final REQUEST_CODE_CUSTOMER_CENTER:I = 0x3e9


# instance fields
.field private final TAG:Ljava/lang/String;

.field private activity:Landroid/app/Activity;

.field private channel:Lio/flutter/plugin/common/MethodChannel;

.field private customerCenterListener:Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;

.field private pendingResult:Lio/flutter/plugin/common/MethodChannel$Result;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->Companion:Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    const-string v0, "PurchasesUIFlutter"

    iput-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->TAG:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$getChannel$p(Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;)Lio/flutter/plugin/common/MethodChannel;
    .locals 0

    .line 28
    iget-object p0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->channel:Lio/flutter/plugin/common/MethodChannel;

    return-object p0
.end method

.method private final clearCustomerCenterListener()V
    .locals 2

    const/4 v0, 0x0

    .line 277
    iput-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->customerCenterListener:Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;

    .line 278
    :try_start_0
    sget-object v1, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    move-object v1, p0

    check-cast v1, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;

    .line 279
    sget-object v1, Lcom/revenuecat/purchases/Purchases;->Companion:Lcom/revenuecat/purchases/Purchases$Companion;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/Purchases$Companion;->getSharedInstance()Lcom/revenuecat/purchases/Purchases;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/revenuecat/purchases/Purchases;->setCustomerCenterListener(Lcom/revenuecat/purchases/customercenter/CustomerCenterListener;)V

    .line 280
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 278
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    sget-object v1, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private final createCustomerCenterListener()Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;
    .locals 1

    .line 209
    new-instance v0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$createCustomerCenterListener$1;

    invoke-direct {v0, p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$createCustomerCenterListener$1;-><init>(Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;)V

    check-cast v0, Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;

    return-object v0
.end method

.method private final ensureCustomerCenterListenerRegistered()V
    .locals 2

    .line 270
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->customerCenterListener:Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;

    if-nez v0, :cond_0

    invoke-direct {p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->createCustomerCenterListener()Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;

    move-result-object v0

    .line 271
    iput-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->customerCenterListener:Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;

    .line 273
    :cond_0
    sget-object v1, Lcom/revenuecat/purchases/Purchases;->Companion:Lcom/revenuecat/purchases/Purchases$Companion;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/Purchases$Companion;->getSharedInstance()Lcom/revenuecat/purchases/Purchases;

    move-result-object v1

    check-cast v0, Lcom/revenuecat/purchases/customercenter/CustomerCenterListener;

    invoke-virtual {v1, v0}, Lcom/revenuecat/purchases/Purchases;->setCustomerCenterListener(Lcom/revenuecat/purchases/customercenter/CustomerCenterListener;)V

    return-void
.end method

.method private final getActivityFragment()Lio/flutter/embedding/android/FlutterFragmentActivity;
    .locals 2

    .line 179
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->activity:Landroid/app/Activity;

    .line 180
    instance-of v1, v0, Lio/flutter/embedding/android/FlutterFragmentActivity;

    if-eqz v1, :cond_0

    .line 181
    check-cast v0, Lio/flutter/embedding/android/FlutterFragmentActivity;

    return-object v0

    .line 184
    :cond_0
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->TAG:Ljava/lang/String;

    .line 185
    const-string v1, "Paywalls require your activity to subclass FlutterFragmentActivity"

    .line 183
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x0

    return-object v0
.end method

.method private final getPaywallSource(Ljava/lang/String;Ljava/util/Map;)Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource;"
        }
    .end annotation

    if-eqz p1, :cond_1

    .line 196
    sget-object v0, Lcom/revenuecat/purchases_ui_flutter/MapHelper;->INSTANCE:Lcom/revenuecat/purchases_ui_flutter/MapHelper;

    invoke-virtual {v0, p2}, Lcom/revenuecat/purchases_ui_flutter/MapHelper;->mapPresentedOfferingContext(Ljava/util/Map;)Lcom/revenuecat/purchases/PresentedOfferingContext;

    move-result-object p2

    if-nez p2, :cond_0

    .line 198
    new-instance p2, Lcom/revenuecat/purchases/PresentedOfferingContext;

    invoke-direct {p2, p1}, Lcom/revenuecat/purchases/PresentedOfferingContext;-><init>(Ljava/lang/String;)V

    .line 200
    :cond_0
    new-instance v0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource$OfferingIdentifierWithPresentedOfferingContext;

    invoke-direct {v0, p1, p2}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource$OfferingIdentifierWithPresentedOfferingContext;-><init>(Ljava/lang/String;Lcom/revenuecat/purchases/PresentedOfferingContext;)V

    .line 195
    check-cast v0, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource;

    return-object v0

    .line 205
    :cond_1
    sget-object p1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource$DefaultOffering;->INSTANCE:Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource$DefaultOffering;

    check-cast p1, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource;

    return-object p1
.end method

.method private final presentCustomerCenter(Lio/flutter/plugin/common/MethodChannel$Result;)V
    .locals 3

    .line 157
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->activity:Landroid/app/Activity;

    if-eqz v0, :cond_0

    .line 158
    iput-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->pendingResult:Lio/flutter/plugin/common/MethodChannel$Result;

    .line 159
    invoke-direct {p0, v0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->presentCustomerCenterFromActivity(Landroid/app/Activity;)V

    return-void

    .line 160
    :cond_0
    move-object v0, p0

    check-cast v0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;

    .line 163
    const-string v0, "Could not present Customer Center. There\'s no activity"

    const/4 v1, 0x0

    .line 161
    const-string v2, "CUSTOMER_CENTER_MISSING_ACTIVITY"

    invoke-interface {p1, v2, v0, v1}, Lio/flutter/plugin/common/MethodChannel$Result;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private final presentCustomerCenterFromActivity(Landroid/app/Activity;)V
    .locals 3

    .line 171
    invoke-direct {p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->ensureCustomerCenterListenerRegistered()V

    .line 173
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/customercenter/ShowCustomerCenter;

    invoke-direct {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/customercenter/ShowCustomerCenter;-><init>()V

    .line 174
    move-object v1, p1

    check-cast v1, Landroid/content/Context;

    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {v0, v1, v2}, Lcom/revenuecat/purchases/ui/revenuecatui/customercenter/ShowCustomerCenter;->createIntent(Landroid/content/Context;Lkotlin/Unit;)Landroid/content/Intent;

    move-result-object v0

    const/16 v1, 0x3e9

    .line 175
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method private final presentPaywall(Lio/flutter/plugin/common/MethodChannel$Result;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/flutter/plugin/common/MethodChannel$Result;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 129
    invoke-direct {p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->getActivityFragment()Lio/flutter/embedding/android/FlutterFragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 133
    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    .line 135
    invoke-direct {p0, p3, p4}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->getPaywallSource(Ljava/lang/String;Ljava/util/Map;)Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource;

    move-result-object v3

    .line 138
    new-instance p3, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$presentPaywall$1;

    invoke-direct {p3, p1}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin$presentPaywall$1;-><init>(Lio/flutter/plugin/common/MethodChannel$Result;)V

    .line 134
    new-instance v1, Lcom/revenuecat/purchases/hybridcommon/ui/PresentPaywallOptions;

    .line 138
    move-object v2, p3

    check-cast v2, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;

    const/16 v7, 0x10

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object v4, p2

    move-object v5, p5

    .line 134
    invoke-direct/range {v1 .. v8}, Lcom/revenuecat/purchases/hybridcommon/ui/PresentPaywallOptions;-><init>(Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;Lcom/revenuecat/purchases/hybridcommon/ui/PaywallSource;Ljava/lang/String;Ljava/lang/Boolean;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/PaywallFontFamily;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 132
    invoke-static {v0, v1}, Lcom/revenuecat/purchases/hybridcommon/ui/PaywallHelpersKt;->presentPaywallFromFragment(Landroidx/fragment/app/FragmentActivity;Lcom/revenuecat/purchases/hybridcommon/ui/PresentPaywallOptions;)V

    return-void

    .line 148
    :cond_0
    const-string p2, "Make sure your MainActivity inherits from FlutterFragmentActivity"

    const/4 p3, 0x0

    .line 146
    const-string p4, "PAYWALLS_MISSING_WRONG_ACTIVITY"

    invoke-interface {p1, p4, p2, p3}, Lio/flutter/plugin/common/MethodChannel$Result;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)Z
    .locals 2

    const/16 p3, 0x3e9

    if-ne p1, p3, :cond_3

    const/4 p1, -0x1

    const/4 p3, 0x0

    if-ne p2, p1, :cond_1

    .line 286
    iget-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->TAG:Ljava/lang/String;

    const-string p2, "Customer Center closed successfully"

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 288
    iget-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->channel:Lio/flutter/plugin/common/MethodChannel;

    if-nez p1, :cond_0

    const-string p1, "channel"

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object p1, p3

    :cond_0
    const-string v0, "onDismiss"

    invoke-virtual {p1, v0, p3}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    .line 289
    iget-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->pendingResult:Lio/flutter/plugin/common/MethodChannel$Result;

    if-eqz p1, :cond_2

    invoke-interface {p1, p2}, Lio/flutter/plugin/common/MethodChannel$Result;->success(Ljava/lang/Object;)V

    goto :goto_0

    .line 291
    :cond_1
    iget-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->TAG:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Customer Center closed with result code: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 292
    iget-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->pendingResult:Lio/flutter/plugin/common/MethodChannel$Result;

    if-eqz p1, :cond_2

    .line 294
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 292
    const-string v0, "CUSTOMER_CENTER_ERROR"

    invoke-interface {p1, v0, p2, p3}, Lio/flutter/plugin/common/MethodChannel$Result;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 298
    :cond_2
    :goto_0
    iput-object p3, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->pendingResult:Lio/flutter/plugin/common/MethodChannel$Result;

    .line 300
    invoke-direct {p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->clearCustomerCenterListener()V

    const/4 p1, 0x1

    return p1

    :cond_3
    const/4 p1, 0x0

    return p1
.end method

.method public onAttachedToActivity(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    invoke-interface {p1}, Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;->getActivity()Landroid/app/Activity;

    move-result-object v0

    iput-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->activity:Landroid/app/Activity;

    .line 106
    move-object v0, p0

    check-cast v0, Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;

    invoke-interface {p1, v0}, Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;->addActivityResultListener(Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;)V

    return-void
.end method

.method public onAttachedToEngine(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V
    .locals 4

    const-string v0, "flutterPluginBinding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;->getPlatformViewRegistry()Lio/flutter/plugin/platform/PlatformViewRegistry;

    move-result-object v0

    .line 46
    new-instance v1, Lcom/revenuecat/purchases_ui_flutter/views/PaywallViewFactory;

    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;->getBinaryMessenger()Lio/flutter/plugin/common/BinaryMessenger;

    move-result-object v2

    const-string v3, "getBinaryMessenger(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallViewFactory;-><init>(Lio/flutter/plugin/common/BinaryMessenger;)V

    check-cast v1, Lio/flutter/plugin/platform/PlatformViewFactory;

    .line 44
    const-string v2, "com.revenuecat.purchasesui/PaywallView"

    invoke-interface {v0, v2, v1}, Lio/flutter/plugin/platform/PlatformViewRegistry;->registerViewFactory(Ljava/lang/String;Lio/flutter/plugin/platform/PlatformViewFactory;)Z

    .line 48
    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;->getPlatformViewRegistry()Lio/flutter/plugin/platform/PlatformViewRegistry;

    move-result-object v0

    .line 50
    new-instance v1, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterViewFactory;

    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;->getBinaryMessenger()Lio/flutter/plugin/common/BinaryMessenger;

    move-result-object v2

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterViewFactory;-><init>(Lio/flutter/plugin/common/BinaryMessenger;)V

    check-cast v1, Lio/flutter/plugin/platform/PlatformViewFactory;

    .line 48
    const-string v2, "com.revenuecat.purchasesui/PaywallFooterView"

    invoke-interface {v0, v2, v1}, Lio/flutter/plugin/platform/PlatformViewRegistry;->registerViewFactory(Ljava/lang/String;Lio/flutter/plugin/platform/PlatformViewFactory;)Z

    .line 52
    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;->getPlatformViewRegistry()Lio/flutter/plugin/platform/PlatformViewRegistry;

    move-result-object v0

    .line 54
    new-instance v1, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterViewFactory;

    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;->getBinaryMessenger()Lio/flutter/plugin/common/BinaryMessenger;

    move-result-object v2

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterViewFactory;-><init>(Lio/flutter/plugin/common/BinaryMessenger;)V

    check-cast v1, Lio/flutter/plugin/platform/PlatformViewFactory;

    .line 52
    const-string v2, "com.revenuecat.purchasesui/CustomerCenterView"

    invoke-interface {v0, v2, v1}, Lio/flutter/plugin/platform/PlatformViewRegistry;->registerViewFactory(Ljava/lang/String;Lio/flutter/plugin/platform/PlatformViewFactory;)Z

    .line 56
    new-instance v0, Lio/flutter/plugin/common/MethodChannel;

    invoke-virtual {p1}, Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;->getBinaryMessenger()Lio/flutter/plugin/common/BinaryMessenger;

    move-result-object p1

    const-string v1, "purchases_ui_flutter"

    invoke-direct {v0, p1, v1}, Lio/flutter/plugin/common/MethodChannel;-><init>(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->channel:Lio/flutter/plugin/common/MethodChannel;

    .line 57
    move-object p1, p0

    check-cast p1, Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;

    invoke-virtual {v0, p1}, Lio/flutter/plugin/common/MethodChannel;->setMethodCallHandler(Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;)V

    return-void
.end method

.method public onDetachedFromActivity()V
    .locals 1

    const/4 v0, 0x0

    .line 118
    iput-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->activity:Landroid/app/Activity;

    .line 119
    invoke-direct {p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->clearCustomerCenterListener()V

    return-void
.end method

.method public onDetachedFromActivityForConfigChanges()V
    .locals 0

    .line 110
    invoke-virtual {p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->onDetachedFromActivity()V

    return-void
.end method

.method public onDetachedFromEngine(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    iget-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->channel:Lio/flutter/plugin/common/MethodChannel;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const-string p1, "channel"

    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object p1, v0

    :cond_0
    invoke-virtual {p1, v0}, Lio/flutter/plugin/common/MethodChannel;->setMethodCallHandler(Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;)V

    .line 101
    invoke-direct {p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->clearCustomerCenterListener()V

    return-void
.end method

.method public onMethodCall(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V
    .locals 11

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    iget-object v0, p1, Lio/flutter/plugin/common/MethodCall;->method:Ljava/lang/String;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    const-string v3, "displayCloseButton"

    const-string v4, "presentedOfferingContext"

    const-string v5, "offeringIdentifier"

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string p1, "clearCustomerCenterCallbacks"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto/16 :goto_1

    .line 67
    :cond_0
    invoke-direct {p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->clearCustomerCenterListener()V

    .line 68
    invoke-interface {p2, v2}, Lio/flutter/plugin/common/MethodChannel$Result;->success(Ljava/lang/Object;)V

    return-void

    .line 61
    :sswitch_1
    const-string v1, "presentPaywall"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_1

    .line 73
    :cond_1
    invoke-virtual {p1, v5}, Lio/flutter/plugin/common/MethodCall;->argument(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Ljava/lang/String;

    .line 74
    invoke-virtual {p1, v4}, Lio/flutter/plugin/common/MethodCall;->argument(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Ljava/util/Map;

    .line 75
    invoke-virtual {p1, v3}, Lio/flutter/plugin/common/MethodCall;->argument(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    move-object v10, p1

    check-cast v10, Ljava/lang/Boolean;

    const/4 v7, 0x0

    move-object v5, p0

    move-object v6, p2

    .line 70
    invoke-direct/range {v5 .. v10}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->presentPaywall(Lio/flutter/plugin/common/MethodChannel$Result;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;)V

    return-void

    :sswitch_2
    move-object v1, p2

    .line 61
    const-string p1, "setCustomerCenterCallbacks"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    .line 63
    :cond_2
    invoke-direct {p0}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->ensureCustomerCenterListenerRegistered()V

    .line 64
    invoke-interface {v1, v2}, Lio/flutter/plugin/common/MethodChannel$Result;->success(Ljava/lang/Object;)V

    return-void

    :sswitch_3
    move-object v1, p2

    .line 61
    const-string p2, "presentPaywallIfNeeded"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    :goto_0
    move-object v5, p0

    goto :goto_2

    .line 78
    :cond_3
    const-string p2, "requiredEntitlementIdentifier"

    invoke-virtual {p1, p2}, Lio/flutter/plugin/common/MethodCall;->argument(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    move-object v2, p2

    check-cast v2, Ljava/lang/String;

    .line 79
    invoke-virtual {p1, v5}, Lio/flutter/plugin/common/MethodCall;->argument(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    .line 80
    invoke-virtual {p1, v4}, Lio/flutter/plugin/common/MethodCall;->argument(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ljava/util/Map;

    .line 81
    invoke-virtual {p1, v3}, Lio/flutter/plugin/common/MethodCall;->argument(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Ljava/lang/Boolean;

    move-object v0, p0

    move-object v3, p2

    .line 82
    invoke-direct/range {v0 .. v5}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->presentPaywall(Lio/flutter/plugin/common/MethodChannel$Result;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;)V

    move-object v5, v0

    return-void

    :sswitch_4
    move-object v5, p0

    move-object v1, p2

    .line 61
    const-string p1, "presentCustomerCenter"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_2

    .line 90
    :cond_4
    invoke-direct {p0, v1}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->presentCustomerCenter(Lio/flutter/plugin/common/MethodChannel$Result;)V

    return-void

    :cond_5
    :goto_1
    move-object v5, p0

    move-object v1, p2

    .line 94
    :goto_2
    invoke-interface {v1}, Lio/flutter/plugin/common/MethodChannel$Result;->notImplemented()V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x5357c492 -> :sswitch_4
        -0x18f07677 -> :sswitch_3
        0x2f615979 -> :sswitch_2
        0x4ff69537 -> :sswitch_1
        0x5bc3672e -> :sswitch_0
    .end sparse-switch
.end method

.method public onReattachedToActivityForConfigChanges(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    invoke-virtual {p0, p1}, Lcom/revenuecat/purchases_ui_flutter/PurchasesUiFlutterPlugin;->onAttachedToActivity(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V

    return-void
.end method
