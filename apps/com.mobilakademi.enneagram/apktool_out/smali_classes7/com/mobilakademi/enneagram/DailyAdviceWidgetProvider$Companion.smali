.class public final Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;
.super Ljava/lang/Object;
.source "DailyAdviceWidgetProvider.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDailyAdviceWidgetProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyAdviceWidgetProvider.kt\ncom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n13430#2,2:242\n13430#2,2:244\n1#3:246\n*S KotlinDebug\n*F\n+ 1 DailyAdviceWidgetProvider.kt\ncom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion\n*L\n91#1:242,2\n100#1:244,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\tJ \u0010\n\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0008\u001a\u00020\tH\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;",
        "",
        "<init>",
        "()V",
        "apiUrl",
        "",
        "refresh",
        "",
        "context",
        "Landroid/content/Context;",
        "showLoading",
        "appWidgetManager",
        "Landroid/appwidget/AppWidgetManager;",
        "appWidgetIds",
        "",
        "updateWidgets",
        "advice",
        "Lcom/mobilakademi/enneagram/WidgetAdvice;",
        "buildViews",
        "Landroid/widget/RemoteViews;",
        "fetchAdvice",
        "firebaseUId",
        "parseAdvice",
        "response",
        "saveCachedAdvice",
        "readCachedAdvice",
        "contentTextSize",
        "",
        "content",
        "hasTitle",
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


# direct methods
.method public static synthetic $r8$lambda$cNDsetBeEGaOKT45QYwdaXfTzTw(Landroid/content/Context;)V
    .locals 0

    invoke-static {p0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->refresh$lambda$0(Landroid/content/Context;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$showLoading(Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 0

    .line 37
    invoke-direct {p0, p1, p2, p3}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->showLoading(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V

    return-void
.end method

.method private final buildViews(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)Landroid/widget/RemoteViews;
    .locals 7

    .line 104
    new-instance v0, Landroid/widget/RemoteViews;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    sget v2, Lcom/mobilakademi/enneagram/R$layout;->daily_advice_widget:I

    invoke-direct {v0, v1, v2}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 105
    invoke-virtual {p2}, Lcom/mobilakademi/enneagram/WidgetAdvice;->getTitle()Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    const-string v3, "365"

    if-eqz v2, :cond_0

    move-object v1, v3

    :cond_0
    check-cast v1, Ljava/lang/String;

    .line 106
    invoke-virtual {p2}, Lcom/mobilakademi/enneagram/WidgetAdvice;->getContent()Ljava/lang/String;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    .line 107
    move-object v4, v1

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v5

    const/4 v6, 0x0

    if-nez v5, :cond_1

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    move v1, v6

    .line 109
    :goto_0
    sget v3, Lcom/mobilakademi/enneagram/R$id;->daily_advice_widget_title:I

    invoke-virtual {v0, v3, v4}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 111
    sget v3, Lcom/mobilakademi/enneagram/R$id;->daily_advice_widget_title:I

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    const/16 v6, 0x8

    .line 110
    :goto_1
    invoke-virtual {v0, v3, v6}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 114
    sget v3, Lcom/mobilakademi/enneagram/R$id;->daily_advice_widget_content:I

    move-object v4, v2

    check-cast v4, Ljava/lang/CharSequence;

    invoke-virtual {v0, v3, v4}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 116
    sget v3, Lcom/mobilakademi/enneagram/R$id;->daily_advice_widget_content:I

    if-eqz v1, :cond_3

    const/16 v4, 0x40

    const/16 v5, 0x44

    const/16 v6, 0x47

    goto :goto_2

    :cond_3
    const/16 v4, 0x1a

    const/16 v5, 0x21

    const/16 v6, 0x12

    .line 117
    :goto_2
    invoke-static {v6, v4, v5}, Landroid/graphics/Color;->rgb(III)I

    move-result v4

    .line 115
    invoke-virtual {v0, v3, v4}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 120
    sget v3, Lcom/mobilakademi/enneagram/R$id;->daily_advice_widget_content:I

    const/4 v4, 0x2

    .line 122
    invoke-direct {p0, v2, v1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->contentTextSize(Ljava/lang/String;Z)F

    move-result v2

    .line 119
    invoke-virtual {v0, v3, v4, v2}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 125
    sget v2, Lcom/mobilakademi/enneagram/R$id;->daily_advice_widget_content:I

    if-eqz v1, :cond_4

    const/4 v1, 0x6

    goto :goto_3

    :cond_4
    const/4 v1, 0x7

    .line 124
    :goto_3
    const-string v3, "setMaxLines"

    invoke-virtual {v0, v2, v3, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 130
    new-instance v1, Landroid/content/Intent;

    const-class v2, Lcom/mobilakademi/enneagram/MainActivity;

    invoke-direct {v1, p1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v2, 0x14000000

    .line 131
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 132
    invoke-virtual {p2}, Lcom/mobilakademi/enneagram/WidgetAdvice;->getTavsiyeId()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "enneagram://daily-advice-widget/"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 133
    const-string/jumbo v2, "widget_tavsiye_id"

    invoke-virtual {p2}, Lcom/mobilakademi/enneagram/WidgetAdvice;->getTavsiyeId()I

    move-result p2

    invoke-virtual {v1, v2, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/16 p2, 0x16e

    const/high16 v2, 0xc000000

    .line 135
    invoke-static {p1, p2, v1, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p1

    .line 141
    sget p2, Lcom/mobilakademi/enneagram/R$id;->daily_advice_widget_root:I

    invoke-virtual {v0, p2, p1}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    return-object v0
.end method

.method private final contentTextSize(Ljava/lang/String;Z)F
    .locals 6

    const/high16 v0, 0x41800000    # 16.0f

    const/high16 v1, 0x41700000    # 15.0f

    const/16 v2, 0x91

    const/high16 v3, 0x41600000    # 14.0f

    const/16 v4, 0xd2

    const/16 v5, 0x118

    if-eqz p2, :cond_3

    .line 218
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-le p2, v5, :cond_0

    return v3

    .line 219
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-le p2, v4, :cond_1

    return v1

    .line 220
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-le p1, v2, :cond_2

    return v0

    :cond_2
    const/high16 p1, 0x41880000    # 17.0f

    return p1

    .line 225
    :cond_3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-le p2, v5, :cond_4

    return v3

    .line 226
    :cond_4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-le p2, v4, :cond_5

    return v1

    .line 227
    :cond_5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-le p1, v2, :cond_6

    return v0

    :cond_6
    const/high16 p1, 0x41980000    # 19.0f

    return p1
.end method

.method private final fetchAdvice(Landroid/content/Context;Ljava/lang/String;)Lcom/mobilakademi/enneagram/WidgetAdvice;
    .locals 6

    .line 147
    sget-object v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->INSTANCE:Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;

    invoke-virtual {v0, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 148
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 151
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    const/16 v2, 0x52

    .line 152
    const-string v3, "appId"

    invoke-interface {p1, v3, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v1

    .line 153
    const-string v2, "appPlatformId"

    const/4 v3, 0x1

    invoke-interface {p1, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v1, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v1

    .line 154
    const-string v2, "appToken"

    const-string v4, ""

    invoke-interface {p1, v2, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v4, v5

    :goto_0
    invoke-virtual {v1, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v1

    const/16 v2, 0x12

    .line 155
    const-string v4, "appVersionCode"

    invoke-interface {p1, v4, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p1

    invoke-virtual {v1, v4, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object p1

    .line 156
    const-string v1, "firebaseUId"

    invoke-virtual {p1, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    .line 149
    const-string p2, "baseRequest"

    invoke-virtual {v0, p2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    .line 158
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    const-string/jumbo p2, "toString(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    new-instance p2, Ljava/net/URL;

    const-string v0, "https://3663247626.mehmetaca.com/Tavsiye/GetUserLastTavsiye"

    invoke-direct {p2, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p2

    const-string v0, "null cannot be cast to non-null type java.net.HttpURLConnection"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Ljava/net/HttpURLConnection;

    .line 161
    const-string v0, "POST"

    invoke-virtual {p2, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const/16 v0, 0x3a98

    .line 162
    invoke-virtual {p2, v0}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 163
    invoke-virtual {p2, v0}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 164
    invoke-virtual {p2, v3}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    .line 165
    const-string v0, "Content-Type"

    const-string v1, "application/json"

    invoke-virtual {p2, v0, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 169
    :try_start_0
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v1

    check-cast v1, Ljava/io/Closeable;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    :try_start_1
    move-object v2, v1

    check-cast v2, Ljava/io/OutputStream;

    sget-object v3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    const-string v3, "getBytes(...)"

    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/io/OutputStream;->write([B)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    invoke-static {v1, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 170
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    const/16 v1, 0xc8

    if-eq p1, v1, :cond_1

    .line 176
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object v0

    .line 171
    :cond_1
    :try_start_3
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p1

    const-string v1, "getInputStream(...)"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    new-instance v2, Ljava/io/InputStreamReader;

    invoke-direct {v2, p1, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    check-cast v2, Ljava/io/Reader;

    instance-of p1, v2, Ljava/io/BufferedReader;

    if-eqz p1, :cond_2

    check-cast v2, Ljava/io/BufferedReader;

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/io/BufferedReader;

    const/16 v1, 0x2000

    invoke-direct {p1, v2, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    move-object v2, p1

    :goto_1
    check-cast v2, Ljava/io/Closeable;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    :try_start_4
    move-object p1, v2

    check-cast p1, Ljava/io/BufferedReader;

    check-cast p1, Ljava/io/Reader;

    invoke-static {p1}, Lkotlin/io/TextStreamsKt;->readText(Ljava/io/Reader;)Ljava/lang/String;

    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    invoke-static {v2, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 172
    invoke-direct {p0, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->parseAdvice(Ljava/lang/String;)Lcom/mobilakademi/enneagram/WidgetAdvice;

    move-result-object p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 176
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object p1

    :catchall_0
    move-exception p1

    .line 171
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :catchall_1
    move-exception v1

    :try_start_7
    invoke-static {v2, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v1
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :catchall_2
    move-exception p1

    .line 169
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :catchall_3
    move-exception v2

    :try_start_9
    invoke-static {v1, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    :catchall_4
    move-exception p1

    .line 176
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->disconnect()V

    throw p1

    :catch_0
    invoke-virtual {p2}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object v0
.end method

.method private final parseAdvice(Ljava/lang/String;)Lcom/mobilakademi/enneagram/WidgetAdvice;
    .locals 8

    .line 181
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string/jumbo p1, "tavsiye"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 182
    :cond_0
    new-instance v0, Lcom/mobilakademi/enneagram/WidgetAdvice;

    .line 183
    const-string/jumbo v1, "tavsiyeId"

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    .line 184
    const-string/jumbo v3, "tavsiyeTitleText"

    const-string v4, "365"

    invoke-virtual {p1, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "optString(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    const-string/jumbo v5, "tavsiyeIcerikText"

    const-string v6, ""

    invoke-virtual {p1, v5, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 186
    const-string v7, "dayId"

    invoke-virtual {p1, v7, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v2

    .line 187
    const-string/jumbo v7, "tavsiyeBackgroundImageUrl"

    invoke-virtual {p1, v7, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move v4, v2

    move-object v2, v3

    move-object v3, v5

    move-object v5, p1

    .line 182
    invoke-direct/range {v0 .. v5}, Lcom/mobilakademi/enneagram/WidgetAdvice;-><init>(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    return-object v0
.end method

.method private final readCachedAdvice(Landroid/content/Context;)Lcom/mobilakademi/enneagram/WidgetAdvice;
    .locals 8

    .line 202
    sget-object v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->INSTANCE:Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;

    invoke-virtual {v0, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 203
    const-string v0, "lastContent"

    const-string v1, ""

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    move-object v5, v1

    goto :goto_0

    :cond_0
    move-object v5, v0

    .line 204
    :goto_0
    move-object v0, v5

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    return-object p1

    .line 206
    :cond_1
    new-instance v2, Lcom/mobilakademi/enneagram/WidgetAdvice;

    .line 207
    const-string v0, "lastTavsiyeId"

    const/4 v3, 0x0

    invoke-interface {p1, v0, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    .line 208
    const-string v4, "lastTitle"

    const-string v6, "365"

    invoke-interface {p1, v4, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_2

    move-object v4, v6

    .line 210
    :cond_2
    const-string v6, "lastDayId"

    invoke-interface {p1, v6, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v6

    .line 211
    const-string v3, "lastImageUrl"

    invoke-interface {p1, v3, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_3

    move-object v7, v1

    goto :goto_1

    :cond_3
    move-object v7, p1

    :goto_1
    move v3, v0

    .line 206
    invoke-direct/range {v2 .. v7}, Lcom/mobilakademi/enneagram/WidgetAdvice;-><init>(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    return-object v2
.end method

.method private static final refresh$lambda$0(Landroid/content/Context;)V
    .locals 7

    .line 42
    sget-object v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->INSTANCE:Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;

    invoke-virtual {v0, p0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 43
    const-string v1, "firebaseUId"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    .line 45
    :goto_0
    move-object v0, v2

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 46
    sget-object v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    .line 48
    new-instance v1, Lcom/mobilakademi/enneagram/WidgetAdvice;

    const/4 v5, 0x0

    .line 53
    const-string v6, ""

    const/4 v2, 0x0

    .line 48
    const-string v3, "365"

    const-string v4, "Bug\u00fcn\u00fcn tavsiyesini g\u00f6rmek i\u00e7in Enneagram\'a giri\u015f yap."

    invoke-direct/range {v1 .. v6}, Lcom/mobilakademi/enneagram/WidgetAdvice;-><init>(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 46
    invoke-direct {v0, p0, v1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->updateWidgets(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)V

    return-void

    .line 59
    :cond_1
    sget-object v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    invoke-direct {v0, p0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->readCachedAdvice(Landroid/content/Context;)Lcom/mobilakademi/enneagram/WidgetAdvice;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 60
    sget-object v1, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    invoke-direct {v1, p0, v0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->updateWidgets(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)V

    .line 62
    :cond_2
    sget-object v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    invoke-direct {v0, p0, v2}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->fetchAdvice(Landroid/content/Context;Ljava/lang/String;)Lcom/mobilakademi/enneagram/WidgetAdvice;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 64
    sget-object v1, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    invoke-direct {v1, p0, v0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->saveCachedAdvice(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)V

    .line 65
    sget-object v1, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;->Companion:Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;

    invoke-direct {v1, p0, v0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->updateWidgets(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)V

    :cond_3
    return-void
.end method

.method private final saveCachedAdvice(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)V
    .locals 2

    .line 192
    sget-object v0, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->INSTANCE:Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;

    invoke-virtual {v0, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetPrefs;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 193
    const-string v0, "lastTavsiyeId"

    invoke-virtual {p2}, Lcom/mobilakademi/enneagram/WidgetAdvice;->getTavsiyeId()I

    move-result v1

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 194
    const-string v0, "lastTitle"

    invoke-virtual {p2}, Lcom/mobilakademi/enneagram/WidgetAdvice;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 195
    const-string v0, "lastContent"

    invoke-virtual {p2}, Lcom/mobilakademi/enneagram/WidgetAdvice;->getContent()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 196
    const-string v0, "lastDayId"

    invoke-virtual {p2}, Lcom/mobilakademi/enneagram/WidgetAdvice;->getDayId()I

    move-result v1

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 197
    const-string v0, "lastImageUrl"

    invoke-virtual {p2}, Lcom/mobilakademi/enneagram/WidgetAdvice;->getImageUrl()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 198
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method private final showLoading(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 7

    .line 75
    invoke-direct {p0, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->readCachedAdvice(Landroid/content/Context;)Lcom/mobilakademi/enneagram/WidgetAdvice;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 77
    invoke-direct {p0, p1, v0}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->updateWidgets(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)V

    return-void

    .line 83
    :cond_0
    new-instance v1, Lcom/mobilakademi/enneagram/WidgetAdvice;

    const/4 v5, 0x0

    .line 88
    const-string v6, ""

    const/4 v2, 0x0

    .line 83
    const-string v3, "365"

    const-string v4, "Bug\u00fcn\u00fcn tavsiyesi haz\u0131rlan\u0131yor."

    invoke-direct/range {v1 .. v6}, Lcom/mobilakademi/enneagram/WidgetAdvice;-><init>(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    invoke-direct {p0, p1, v1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->buildViews(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)Landroid/widget/RemoteViews;

    move-result-object p1

    .line 242
    array-length v0, p3

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    aget v2, p3, v1

    .line 91
    invoke-virtual {p2, v2, p1}, Landroid/appwidget/AppWidgetManager;->updateAppWidget(ILandroid/widget/RemoteViews;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method private final updateWidgets(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)V
    .locals 4

    .line 95
    invoke-static {p1}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object v0

    .line 97
    new-instance v1, Landroid/content/ComponentName;

    const-class v2, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider;

    invoke-direct {v1, p1, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 96
    invoke-virtual {v0, v1}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v1

    .line 99
    invoke-direct {p0, p1, p2}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion;->buildViews(Landroid/content/Context;Lcom/mobilakademi/enneagram/WidgetAdvice;)Landroid/widget/RemoteViews;

    move-result-object p1

    .line 100
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 244
    array-length p2, v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, p2, :cond_0

    aget v3, v1, v2

    .line 100
    invoke-virtual {v0, v3, p1}, Landroid/appwidget/AppWidgetManager;->updateAppWidget(ILandroid/widget/RemoteViews;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public final refresh(Landroid/content/Context;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    new-instance v0, Ljava/lang/Thread;

    .line 67
    new-instance v1, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion$$ExternalSyntheticLambda0;

    invoke-direct {v1, p1}, Lcom/mobilakademi/enneagram/DailyAdviceWidgetProvider$Companion$$ExternalSyntheticLambda0;-><init>(Landroid/content/Context;)V

    .line 41
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 67
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method
