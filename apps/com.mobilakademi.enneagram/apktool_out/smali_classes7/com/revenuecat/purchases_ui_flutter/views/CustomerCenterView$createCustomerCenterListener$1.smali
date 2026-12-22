.class public final Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;
.super Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;
.source "CustomerCenterView.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->createCustomerCenterListener()Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\r*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H\u0016J\u001e\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u0006H\u0016J\u001e\u0010\t\u001a\u00020\u00032\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u0006H\u0016J\u0008\u0010\u000b\u001a\u00020\u0003H\u0016J\u0010\u0010\u000c\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u001a\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00072\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016\u00a8\u0006\u0015"
    }
    d2 = {
        "com/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1",
        "Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;",
        "onRestoreStartedWrapper",
        "",
        "onRestoreCompletedWrapper",
        "customerInfo",
        "",
        "",
        "",
        "onRestoreFailedWrapper",
        "error",
        "onShowingManageSubscriptionsWrapper",
        "onFeedbackSurveyCompletedWrapper",
        "feedbackSurveyOptionId",
        "onManagementOptionSelectedWrapper",
        "action",
        "url",
        "customAction",
        "purchaseIdentifier",
        "onCustomActionSelectedWrapper",
        "actionId",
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
.field final synthetic this$0:Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;


# direct methods
.method constructor <init>(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)V
    .locals 0

    iput-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;

    .line 46
    invoke-direct {p0}, Lcom/revenuecat/purchases/hybridcommon/ui/CustomerCenterListenerWrapper;-><init>()V

    return-void
.end method


# virtual methods
.method public onCustomActionSelectedWrapper(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    const-string v0, "actionId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    iget-object v1, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;

    invoke-static {v1}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v1

    const/4 v2, 0x2

    .line 98
    new-array v2, v2, [Lkotlin/Pair;

    const/4 v3, 0x0

    invoke-static {v0, p1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p1

    aput-object p1, v2, v3

    .line 99
    const-string p1, "purchaseIdentifier"

    invoke-static {p1, p2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p1

    const/4 p2, 0x1

    aput-object p1, v2, p2

    .line 97
    invoke-static {v2}, Lkotlin/collections/MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    .line 95
    const-string p2, "onCustomActionSelected"

    invoke-virtual {v1, p2, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onFeedbackSurveyCompletedWrapper(Ljava/lang/String;)V
    .locals 2

    const-string v0, "feedbackSurveyOptionId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    .line 67
    const-string v1, "optionId"

    invoke-static {v1, p1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p1

    .line 66
    invoke-static {p1}, Lkotlin/collections/MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    .line 64
    const-string v1, "onFeedbackSurveyCompleted"

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onManagementOptionSelectedWrapper(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    const-string v0, "action"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const/4 v1, 0x2

    .line 76
    new-array v1, v1, [Lkotlin/Pair;

    const-string v2, "optionId"

    invoke-static {v2, p1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p1

    const/4 v2, 0x0

    aput-object p1, v1, v2

    .line 77
    const-string/jumbo p1, "url"

    invoke-static {p1, p2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p1

    const/4 p2, 0x1

    aput-object p1, v1, p2

    .line 75
    invoke-static {v1}, Lkotlin/collections/MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    .line 73
    const-string p2, "onManagementOptionSelected"

    invoke-virtual {v0, p2, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onManagementOptionSelectedWrapper(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    const-string p2, "action"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onRestoreCompletedWrapper(Ljava/util/Map;)V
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

    .line 52
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const-string v1, "onRestoreCompleted"

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onRestoreFailedWrapper(Ljava/util/Map;)V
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

    .line 56
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const-string v1, "onRestoreFailed"

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onRestoreStartedWrapper()V
    .locals 3

    .line 48
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const-string v1, "onRestoreStarted"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onShowingManageSubscriptionsWrapper()V
    .locals 3

    .line 60
    iget-object v0, p0, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView$createCustomerCenterListener$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;

    invoke-static {v0}, Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;->access$getMethodChannel$p(Lcom/revenuecat/purchases_ui_flutter/views/CustomerCenterView;)Lio/flutter/plugin/common/MethodChannel;

    move-result-object v0

    const-string v1, "onShowingManageSubscriptions"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lio/flutter/plugin/common/MethodChannel;->invokeMethod(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method
