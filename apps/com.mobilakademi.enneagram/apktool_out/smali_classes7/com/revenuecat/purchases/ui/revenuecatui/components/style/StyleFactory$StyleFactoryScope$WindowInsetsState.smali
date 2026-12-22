.class final Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;
.super Ljava/lang/Object;
.source "StyleFactory.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "WindowInsetsState"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0011R\u001c\u0010\u0003\u001a\u00020\u00048FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\"\u0004\u0008\u0007\u0010\u0008R\u001c\u0010\t\u001a\u00020\u00048FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\n\u0010\u0006\"\u0004\u0008\u000b\u0010\u0008R\u000e\u0010\u000c\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000e\u0010\u0006\"\u0004\u0008\u000f\u0010\u0008R\u0018\u0010\u0010\u001a\u00020\u0004*\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u0004*\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0012R\u0018\u0010\u0014\u001a\u00020\u0004*\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0012\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;",
        "",
        "()V",
        "applyTopWindowInsets",
        "",
        "getApplyTopWindowInsets",
        "()Z",
        "setApplyTopWindowInsets",
        "(Z)V",
        "ignoreTopWindowInsets",
        "getIgnoreTopWindowInsets",
        "setIgnoreTopWindowInsets",
        "stillLookingForHeaderMedia",
        "topWindowInsetsApplied",
        "getTopWindowInsetsApplied",
        "setTopWindowInsetsApplied",
        "isHeaderImage",
        "Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;",
        "(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)Z",
        "isHeaderMedia",
        "isHeaderVideo",
        "handleHeaderMediaViewWindowInsets",
        "",
        "component",
        "revenuecatui_defaultsRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private applyTopWindowInsets:Z

.field private ignoreTopWindowInsets:Z

.field private stillLookingForHeaderMedia:Z

.field private topWindowInsetsApplied:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 129
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 160
    iput-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->stillLookingForHeaderMedia:Z

    return-void
.end method

.method private final isHeaderImage(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)Z
    .locals 2

    .line 204
    instance-of v0, p1, Lcom/revenuecat/purchases/paywalls/components/ImageComponent;

    if-eqz v0, :cond_3

    .line 205
    check-cast p1, Lcom/revenuecat/purchases/paywalls/components/ImageComponent;

    invoke-virtual {p1}, Lcom/revenuecat/purchases/paywalls/components/ImageComponent;->getSize()Lcom/revenuecat/purchases/paywalls/components/properties/Size;

    move-result-object p1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/paywalls/components/properties/Size;->getWidth()Lcom/revenuecat/purchases/paywalls/components/properties/SizeConstraint;

    move-result-object p1

    .line 206
    instance-of v0, p1, Lcom/revenuecat/purchases/paywalls/components/properties/SizeConstraint$Fill;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    .line 207
    :cond_0
    instance-of v0, p1, Lcom/revenuecat/purchases/paywalls/components/properties/SizeConstraint$Fit;

    if-eqz v0, :cond_1

    goto :goto_0

    .line 208
    :cond_1
    instance-of v1, p1, Lcom/revenuecat/purchases/paywalls/components/properties/SizeConstraint$Fixed;

    :goto_0
    if-eqz v1, :cond_2

    goto :goto_1

    .line 209
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method private final isHeaderMedia(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)Z
    .locals 1

    .line 201
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->isHeaderImage(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->isHeaderVideo(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method private final isHeaderVideo(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)Z
    .locals 2

    .line 213
    instance-of v0, p1, Lcom/revenuecat/purchases/paywalls/components/VideoComponent;

    if-eqz v0, :cond_3

    .line 214
    check-cast p1, Lcom/revenuecat/purchases/paywalls/components/VideoComponent;

    invoke-virtual {p1}, Lcom/revenuecat/purchases/paywalls/components/VideoComponent;->getSize()Lcom/revenuecat/purchases/paywalls/components/properties/Size;

    move-result-object p1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/paywalls/components/properties/Size;->getWidth()Lcom/revenuecat/purchases/paywalls/components/properties/SizeConstraint;

    move-result-object p1

    .line 215
    instance-of v0, p1, Lcom/revenuecat/purchases/paywalls/components/properties/SizeConstraint$Fill;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    .line 216
    :cond_0
    instance-of v0, p1, Lcom/revenuecat/purchases/paywalls/components/properties/SizeConstraint$Fit;

    if-eqz v0, :cond_1

    goto :goto_0

    .line 217
    :cond_1
    instance-of v1, p1, Lcom/revenuecat/purchases/paywalls/components/properties/SizeConstraint$Fixed;

    :goto_0
    if-eqz v1, :cond_2

    goto :goto_1

    .line 218
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    return p1
.end method


# virtual methods
.method public final getApplyTopWindowInsets()Z
    .locals 2

    .line 136
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->applyTopWindowInsets:Z

    const/4 v1, 0x0

    .line 137
    iput-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->applyTopWindowInsets:Z

    return v0
.end method

.method public final getIgnoreTopWindowInsets()Z
    .locals 2

    .line 147
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->ignoreTopWindowInsets:Z

    const/4 v1, 0x0

    .line 148
    iput-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->ignoreTopWindowInsets:Z

    return v0
.end method

.method public final getTopWindowInsetsApplied()Z
    .locals 1

    .line 155
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->topWindowInsetsApplied:Z

    return v0
.end method

.method public final handleHeaderMediaViewWindowInsets(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)V
    .locals 4

    const-string v0, "component"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    instance-of v0, p1, Lcom/revenuecat/purchases/paywalls/components/StackComponent;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->stillLookingForHeaderMedia:Z

    if-eqz v0, :cond_4

    .line 170
    check-cast p1, Lcom/revenuecat/purchases/paywalls/components/StackComponent;

    invoke-virtual {p1}, Lcom/revenuecat/purchases/paywalls/components/StackComponent;->getDimension()Lcom/revenuecat/purchases/paywalls/components/properties/Dimension;

    move-result-object v0

    .line 171
    instance-of v2, v0, Lcom/revenuecat/purchases/paywalls/components/properties/Dimension$ZLayer;

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    .line 172
    invoke-virtual {p1}, Lcom/revenuecat/purchases/paywalls/components/StackComponent;->getComponents()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;

    if-eqz p1, :cond_0

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->isHeaderMedia(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)Z

    move-result p1

    if-ne p1, v3, :cond_0

    move v1, v3

    :cond_0
    iput-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->topWindowInsetsApplied:Z

    goto :goto_1

    .line 176
    :cond_1
    instance-of p1, v0, Lcom/revenuecat/purchases/paywalls/components/properties/Dimension$Horizontal;

    if-eqz p1, :cond_2

    goto :goto_0

    .line 177
    :cond_2
    instance-of v3, v0, Lcom/revenuecat/purchases/paywalls/components/properties/Dimension$Vertical;

    :goto_0
    if-eqz v3, :cond_3

    .line 170
    :goto_1
    iput-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->applyTopWindowInsets:Z

    return-void

    .line 178
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_4
    return-void

    .line 182
    :cond_5
    instance-of v0, p1, Lcom/revenuecat/purchases/paywalls/components/ImageComponent;

    if-eqz v0, :cond_7

    .line 183
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->stillLookingForHeaderMedia:Z

    if-eqz v0, :cond_6

    .line 184
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->isHeaderImage(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->ignoreTopWindowInsets:Z

    .line 186
    :cond_6
    iput-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->stillLookingForHeaderMedia:Z

    return-void

    .line 189
    :cond_7
    instance-of v0, p1, Lcom/revenuecat/purchases/paywalls/components/VideoComponent;

    if-eqz v0, :cond_9

    .line 190
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->stillLookingForHeaderMedia:Z

    if-eqz v0, :cond_8

    .line 191
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->isHeaderVideo(Lcom/revenuecat/purchases/paywalls/components/PaywallComponent;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->ignoreTopWindowInsets:Z

    .line 193
    :cond_8
    iput-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->stillLookingForHeaderMedia:Z

    return-void

    .line 196
    :cond_9
    iput-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->stillLookingForHeaderMedia:Z

    return-void
.end method

.method public final setApplyTopWindowInsets(Z)V
    .locals 0

    .line 134
    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->applyTopWindowInsets:Z

    return-void
.end method

.method public final setIgnoreTopWindowInsets(Z)V
    .locals 0

    .line 145
    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->ignoreTopWindowInsets:Z

    return-void
.end method

.method public final setTopWindowInsetsApplied(Z)V
    .locals 0

    .line 155
    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/style/StyleFactory$StyleFactoryScope$WindowInsetsState;->topWindowInsetsApplied:Z

    return-void
.end method
