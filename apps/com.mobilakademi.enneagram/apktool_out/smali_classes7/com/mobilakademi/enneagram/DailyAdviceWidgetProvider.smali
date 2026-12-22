.class public final Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;
.super Landroid/appwidget/AppWidgetProvider;
.source "DailyAdviceWidgetProvider.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0016\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;",
        "Landroid/appwidget/AppWidgetProvider;",
        "<init>",
        "()V",
        "onUpdate",
        "",
        "context",
        "Landroid/content/Context;",
        "appWidgetManager",
        "Landroid/appwidget/AppWidgetManager;",
        "appWidgetIds",
        "",
        "onReceive",
        "intent",
        "Landroid/content/Intent;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

.field private static final apiUrl:Ljava/lang/String; = "https://3663247626.mehmetaca.com/Tavsiye/GetUserLastTavsiye"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 18
    invoke-direct {p0}, Landroid/appwidget/AppWidgetProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "intent"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    invoke-super {p0, p1, p2}, Landroid/appwidget/AppWidgetProvider;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V

    .line 31
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    const-string v0, "com.mobilakademi.enneagram.DAILY_ADVICE_WIDGET_REFRESH"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 32
    sget-object p2, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    invoke-virtual {p2, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->refresh(Landroid/content/Context;)V

    .line 33
    sget-object p2, Lcom/mobilakademi/enneagram/DailyAdviceWidgetScheduler;->INSTANCE:Lcom/mobilakademi/enneagram/DailyAdviceWidgetScheduler;

    invoke-virtual {p2, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetScheduler;->scheduleNextMidnight(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method public onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appWidgetManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appWidgetIds"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    sget-object v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    invoke-static {v0, p1, p2, p3}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->access$showLoading(Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V

    .line 25
    invoke-virtual {v0, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->refresh(Landroid/content/Context;)V

    .line 26
    sget-object p2, Lcom/mobilakademi/enneagram/DailyAdviceWidgetScheduler;->INSTANCE:Lcom/mobilakademi/enneagram/DailyAdviceWidgetScheduler;

    invoke-virtual {p2, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetScheduler;->scheduleNextMidnight(Landroid/content/Context;)V

    return-void
.end method
