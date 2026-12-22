.class public final Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;
.super Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;
.source "PaywallFooterView.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;-><init>(Landroid/content/Context;ILio/flutter/plugin/common/BinaryMessenger;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPaywallFooterView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaywallFooterView.kt\ncom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,106:1\n1317#2,2:107\n*S KotlinDebug\n*F\n+ 1 PaywallFooterView.kt\ncom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1\n*L\n49#1:107,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a8\u0006\u0007"
    }
    d2 = {
        "com/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1",
        "Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;",
        "onMeasure",
        "",
        "widthMeasureSpec",
        "",
        "heightMeasureSpec",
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
.method constructor <init>(Landroid/content/Context;Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;Lkotlin/jvm/functions/Function0;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    iput-object p2, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;

    const/16 v7, 0x1e

    const/4 v8, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v6, p3

    .line 41
    invoke-direct/range {v0 .. v8}, Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;-><init>(Landroid/content/Context;Lcom/revenuecat/purchases/Offering;Lcom/revenuecat/purchases/ui/revenuecatui/PaywallListener;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/FontProvider;ZLkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method


# virtual methods
.method public onMeasure(II)V
    .locals 5

    .line 46
    invoke-super {p0, p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/views/PaywallFooterView;->onMeasure(II)V

    .line 49
    move-object p2, p0

    check-cast p2, Landroid/view/ViewGroup;

    invoke-static {p2}, Landroidx/core/view/ViewGroupKt;->getChildren(Landroid/view/ViewGroup;)Lkotlin/sequences/Sequence;

    move-result-object p2

    .line 107
    invoke-interface {p2}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    .line 50
    invoke-virtual {v3, p1, v0}, Landroid/view/View;->measure(II)V

    .line 52
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    move-result v4

    invoke-static {v1, v4}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v1

    .line 53
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredHeight()I

    move-result v3

    invoke-static {v2, v3}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v2

    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {p0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;->getSuggestedMinimumWidth()I

    move-result p1

    invoke-static {v1, p1}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result p1

    .line 56
    invoke-virtual {p0}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;->getSuggestedMinimumHeight()I

    move-result p2

    invoke-static {v2, p2}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result p2

    .line 57
    invoke-virtual {p0, p1, p2}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;->setMeasuredDimension(II)V

    .line 58
    iget-object p1, p0, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView$1;->this$0:Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;

    int-to-double v0, p2

    invoke-static {p1, v0, v1}, Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;->access$updateHeight(Lcom/revenuecat/purchases_ui_flutter/views/PaywallFooterView;D)V

    return-void
.end method
