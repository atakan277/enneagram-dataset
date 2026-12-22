.class public final Lcom/mobilakademi/enneagram/MainActivity;
.super Lio/flutter/embedding/android/FlutterFragmentActivity;
.source "MainActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000c\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0008\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/mobilakademi/enneagram/MainActivity;",
        "Lio/flutter/embedding/android/FlutterFragmentActivity;",
        "<init>",
        "()V",
        "channelName",
        "",
        "channel",
        "Lio/flutter/plugin/common/MethodChannel;",
        "configureFlutterEngine",
        "",
        "flutterEngine",
        "Lio/flutter/embedding/engine/FlutterEngine;",
        "onNewIntent",
        "intent",
        "Landroid/content/Intent;",
        "consumeWidgetTavsiyeId",
        "",
        "app_release"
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
.field private channel:Lio/flutter/plugin/common/MethodChannel;

.field private final channelName:Ljava/lang/String;


# direct methods
.method public static synthetic $r8$lambda$XjHvRhu_PZJt4l7ZjTYhHWXgSwg(Lcom/mobilakademi/enneagram/MainActivity;Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/mobilakademi/enneagram/MainActivity;->configureFlutterEngine$lambda$0(Lcom/mobilakademi/enneagram/MainActivity;Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 8
    invoke-direct {p0}, Lio/flutter/embedding/android/FlutterFragmentActivity;-><init>()V

    .line 9
    const-string v0, "com.mobilakademi.enneagram/daily_advice_widget"

    iput-object v0, p0, Lcom/mobilakademi/enneagram/MainActivity;->channelName:Ljava/lang/String;

    return-void
.end method

.method private static final configureFlutterEngine$lambda$0(Lcom/mobilakademi/enneagram/MainActivity;Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V
    .locals 5

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    iget-object v0, p1, Lio/flutter/plugin/common/MethodCall;->method:Ljava/lang/String;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, 0x50ee3218

    if-eq v1, v2, :cond_5

    const v2, 0x5dc3e373

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eq v1, v2, :cond_2

    const v2, 0x6c49b506

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const-string/jumbo v1, "syncUser"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 19
    iget-object p1, p1, Lio/flutter/plugin/common/MethodCall;->arguments:Ljava/lang/Object;

    instance-of v0, p1, Ljava/util/Map;

    if-eqz v0, :cond_1

    move-object v4, p1

    check-cast v4, Ljava/util/Map;

    .line 20
    :cond_1
    sget-object p1, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->INSTANCE:Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;

    check-cast p0, Landroid/content/Context;

    invoke-virtual {p1, p0, v4}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->saveUser(Landroid/content/Context;Ljava/util/Map;)V

    .line 21
    sget-object p1, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    invoke-virtual {p1, p0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->refresh(Landroid/content/Context;)V

    .line 22
    sget-object p1, Lcom/mobilakademi/enneagram/DailyAdviceWidgetScheduler;->INSTANCE:Lcom/mobilakademi/enneagram/DailyAdviceWidgetScheduler;

    invoke-virtual {p1, p0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetScheduler;->scheduleNextMidnight(Landroid/content/Context;)V

    .line 23
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    invoke-interface {p2, p0}, Lio/flutter/plugin/common/MethodChannel$Result;->success(Ljava/lang/Object;)V

    return-void

    .line 17
    :cond_2
    const-string/jumbo v1, "syncAdvice"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    .line 26
    :cond_3
    iget-object p1, p1, Lio/flutter/plugin/common/MethodCall;->arguments:Ljava/lang/Object;

    instance-of v0, p1, Ljava/util/Map;

    if-eqz v0, :cond_4

    move-object v4, p1

    check-cast v4, Ljava/util/Map;

    .line 27
    :cond_4
    sget-object p1, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->INSTANCE:Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;

    check-cast p0, Landroid/content/Context;

    invoke-virtual {p1, p0, v4}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->saveAdvice(Landroid/content/Context;Ljava/util/Map;)V

    .line 28
    sget-object p1, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    invoke-virtual {p1, p0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->refresh(Landroid/content/Context;)V

    .line 29
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    invoke-interface {p2, p0}, Lio/flutter/plugin/common/MethodChannel$Result;->success(Ljava/lang/Object;)V

    return-void

    .line 17
    :cond_5
    const-string p1, "getInitialTavsiyeId"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_0

    .line 31
    :cond_6
    invoke-direct {p0}, Lcom/mobilakademi/enneagram/MainActivity;->consumeWidgetTavsiyeId()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {p2, p0}, Lio/flutter/plugin/common/MethodChannel$Result;->success(Ljava/lang/Object;)V

    return-void

    .line 32
    :cond_7
    :goto_0
    invoke-interface {p2}, Lio/flutter/plugin/common/MethodChannel$Result;->notImplemented()V

    return-void
.end method

.method private final consumeWidgetTavsiyeId()I
    .locals 3

    .line 48
    invoke-virtual {p0}, Lcom/mobilakademi/enneagram/MainActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string/jumbo v1, "widget_tavsiye_id"

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v2

    :cond_0
    if-lez v2, :cond_1

    .line 50
    invoke-virtual {p0}, Lcom/mobilakademi/enneagram/MainActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    :cond_1
    return v2
.end method


# virtual methods
.method public configureFlutterEngine(Lio/flutter/embedding/engine/FlutterEngine;)V
    .locals 2

    const-string v0, "flutterEngine"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    invoke-super {p0, p1}, Lio/flutter/embedding/android/FlutterFragmentActivity;->configureFlutterEngine(Lio/flutter/embedding/engine/FlutterEngine;)V

    .line 15
    new-instance v0, Lio/flutter/plugin/common/MethodChannel;

    invoke-virtual {p1}, Lio/flutter/embedding/engine/FlutterEngine;->getDartExecutor()Lio/flutter/embedding/engine/dart/DartExecutor;

    move-result-object p1

    invoke-virtual {p1}, Lio/flutter/embedding/engine/dart/DartExecutor;->getBinaryMessenger()Lio/flutter/plugin/common/BinaryMessenger;

    move-result-object p1

    iget-object v1, p0, Lcom/mobilakademi/enneagram/MainActivity;->channelName:Ljava/lang/String;

    invoke-direct {v0, p1, v1}, Lio/flutter/plugin/common/MethodChannel;-><init>(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/mobilakademi/enneagram/MainActivity;->channel:Lio/flutter/plugin/common/MethodChannel;

    .line 16
    new-instance p1, Lcom/mobilakademi/enneagram/MainActivity$$ExternalSyntheticLambda0;

    invoke-direct {p1, p0}, Lcom/mobilakademi/enneagram/MainActivity$$ExternalSyntheticLambda0;-><init>(Lcom/mobilakademi/enneagram/MainActivity;)V

    invoke-virtual {v0, p1}, Lio/flutter/plugin/common/MethodChannel;->setMethodCallHandler(Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;)V

    return-void
.end method

.method protected onNewIntent(Landroid/content/Intent;)V
    .locals 2

    const-string v0, "intent"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    invoke-super {p0, p1}, Lio/flutter/embedding/android/FlutterFragmentActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 39
    invoke-virtual {p0, p1}, Lcom/mobilakademi/enneagram/MainActivity;->setIntent(Landroid/content/Intent;)V

    .line 41
    invoke-direct {p0}, Lcom/mobilakademi/enneagram/MainActivity;->consumeWidgetTavsiyeId()I

    move-result p1

    if-lez p1, :cond_0

    .line 43
    iget-object v0, p0, Lcom/mobilakademi/enneagram/MainActivity;->channel:Lio/flutter/plugin/common/MethodChannel;

    if-eqz v0, :cond_0

    const-string v1, "openAdvice"

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
