.class public abstract Landroidx/constraintlayout/compose/BaseKeyFramesScope;
.super Ljava/lang/Object;
.source "TransitionScope.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/BaseKeyFramesScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n1#2:970\n13579#3,2:971\n*S KotlinDebug\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/BaseKeyFramesScope\n*L\n286#1:971,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u00002\u00020\u0001B\u001b\u0008\u0004\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J5\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u0002H\u001a0\u0019\"\n\u0008\u0000\u0010\u001a*\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u0002H\u001a2\n\u0008\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0000\u00a2\u0006\u0004\u0008\u001f\u0010 R+\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\t\u0010\n\"\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0001\u0004!\"#$\u00a8\u0006%"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/BaseKeyFramesScope;",
        "",
        "targets",
        "",
        "Landroidx/constraintlayout/compose/ConstrainedLayoutReference;",
        "([Landroidx/constraintlayout/compose/ConstrainedLayoutReference;)V",
        "<set-?>",
        "Landroidx/constraintlayout/compose/Easing;",
        "easing",
        "getEasing",
        "()Landroidx/constraintlayout/compose/Easing;",
        "setEasing",
        "(Landroidx/constraintlayout/compose/Easing;)V",
        "easing$delegate",
        "Lkotlin/properties/ObservableProperty;",
        "framesContainer",
        "Landroidx/constraintlayout/core/parser/CLArray;",
        "getFramesContainer$constraintlayout_compose_release",
        "()Landroidx/constraintlayout/core/parser/CLArray;",
        "keyFramePropsObject",
        "Landroidx/constraintlayout/core/parser/CLObject;",
        "getKeyFramePropsObject$constraintlayout_compose_release",
        "()Landroidx/constraintlayout/core/parser/CLObject;",
        "targetsContainer",
        "addNameOnPropertyChange",
        "Lkotlin/properties/ObservableProperty;",
        "E",
        "Landroidx/constraintlayout/compose/NamedPropertyOrValue;",
        "initialValue",
        "nameOverride",
        "",
        "addNameOnPropertyChange$constraintlayout_compose_release",
        "(Landroidx/constraintlayout/compose/NamedPropertyOrValue;Ljava/lang/String;)Lkotlin/properties/ObservableProperty;",
        "Landroidx/constraintlayout/compose/FakeKeyFramesScope;",
        "Landroidx/constraintlayout/compose/KeyAttributesScope;",
        "Landroidx/constraintlayout/compose/KeyCyclesScope;",
        "Landroidx/constraintlayout/compose/KeyPositionsScope;",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field static final synthetic $$delegatedProperties:[Lkotlin/reflect/KProperty;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlin/reflect/KProperty<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final $stable:I


# instance fields
.field private final easing$delegate:Lkotlin/properties/ObservableProperty;

.field private final framesContainer:Landroidx/constraintlayout/core/parser/CLArray;

.field private final keyFramePropsObject:Landroidx/constraintlayout/core/parser/CLObject;

.field private final targetsContainer:Landroidx/constraintlayout/core/parser/CLArray;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    const/4 v0, 0x1

    new-array v0, v0, [Lkotlin/reflect/KProperty;

    .line 281
    new-instance v1, Lkotlin/jvm/internal/MutablePropertyReference1Impl;

    const-string v2, "easing"

    const-string v3, "getEasing()Landroidx/constraintlayout/compose/Easing;"

    const-class v4, Landroidx/constraintlayout/compose/BaseKeyFramesScope;

    const/4 v5, 0x0

    invoke-direct {v1, v4, v2, v3, v5}, Lkotlin/jvm/internal/MutablePropertyReference1Impl;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    check-cast v1, Lkotlin/jvm/internal/MutablePropertyReference1;

    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->mutableProperty1(Lkotlin/jvm/internal/MutablePropertyReference1;)Lkotlin/reflect/KMutableProperty1;

    move-result-object v1

    aput-object v1, v0, v5

    sput-object v0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->$$delegatedProperties:[Lkotlin/reflect/KProperty;

    const/16 v0, 0x8

    sput v0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->$stable:I

    return-void
.end method

.method private varargs constructor <init>([Landroidx/constraintlayout/compose/ConstrainedLayoutReference;)V
    .locals 9

    .line 273
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 275
    new-instance v0, Landroidx/constraintlayout/core/parser/CLObject;

    const/4 v1, 0x0

    new-array v2, v1, [C

    invoke-direct {v0, v2}, Landroidx/constraintlayout/core/parser/CLObject;-><init>([C)V

    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/CLObject;->clear()V

    iput-object v0, p0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->keyFramePropsObject:Landroidx/constraintlayout/core/parser/CLObject;

    .line 277
    new-instance v2, Landroidx/constraintlayout/core/parser/CLArray;

    new-array v3, v1, [C

    invoke-direct {v2, v3}, Landroidx/constraintlayout/core/parser/CLArray;-><init>([C)V

    iput-object v2, p0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->targetsContainer:Landroidx/constraintlayout/core/parser/CLArray;

    .line 278
    new-instance v3, Landroidx/constraintlayout/core/parser/CLArray;

    new-array v4, v1, [C

    invoke-direct {v3, v4}, Landroidx/constraintlayout/core/parser/CLArray;-><init>([C)V

    iput-object v3, p0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->framesContainer:Landroidx/constraintlayout/core/parser/CLArray;

    .line 281
    sget-object v4, Landroidx/constraintlayout/compose/Easing;->Companion:Landroidx/constraintlayout/compose/Easing$Companion;

    invoke-virtual {v4}, Landroidx/constraintlayout/compose/Easing$Companion;->getStandard()Landroidx/constraintlayout/compose/Easing;

    move-result-object v4

    check-cast v4, Landroidx/constraintlayout/compose/NamedPropertyOrValue;

    const-string v5, "transitionEasing"

    invoke-virtual {p0, v4, v5}, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->addNameOnPropertyChange$constraintlayout_compose_release(Landroidx/constraintlayout/compose/NamedPropertyOrValue;Ljava/lang/String;)Lkotlin/properties/ObservableProperty;

    move-result-object v4

    iput-object v4, p0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->easing$delegate:Lkotlin/properties/ObservableProperty;

    .line 284
    const-string v4, "target"

    check-cast v2, Landroidx/constraintlayout/core/parser/CLElement;

    invoke-virtual {v0, v4, v2}, Landroidx/constraintlayout/core/parser/CLObject;->put(Ljava/lang/String;Landroidx/constraintlayout/core/parser/CLElement;)V

    .line 285
    const-string v2, "frames"

    check-cast v3, Landroidx/constraintlayout/core/parser/CLElement;

    invoke-virtual {v0, v2, v3}, Landroidx/constraintlayout/core/parser/CLObject;->put(Ljava/lang/String;Landroidx/constraintlayout/core/parser/CLElement;)V

    .line 971
    array-length v0, p1

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    .line 287
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/ConstrainedLayoutReference;->getId$constraintlayout_compose_release()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->toCharArray()[C

    move-result-object v2

    const-string v3, "this as java.lang.String).toCharArray()"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 288
    iget-object v3, p0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->targetsContainer:Landroidx/constraintlayout/core/parser/CLArray;

    .line 289
    new-instance v4, Landroidx/constraintlayout/core/parser/CLString;

    invoke-direct {v4, v2}, Landroidx/constraintlayout/core/parser/CLString;-><init>([C)V

    const-wide/16 v5, 0x0

    .line 290
    invoke-virtual {v4, v5, v6}, Landroidx/constraintlayout/core/parser/CLString;->setStart(J)V

    .line 291
    array-length v2, v2

    int-to-long v5, v2

    const-wide/16 v7, 0x1

    sub-long/2addr v5, v7

    invoke-virtual {v4, v5, v6}, Landroidx/constraintlayout/core/parser/CLString;->setEnd(J)V

    .line 289
    check-cast v4, Landroidx/constraintlayout/core/parser/CLElement;

    .line 288
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/parser/CLArray;->add(Landroidx/constraintlayout/core/parser/CLElement;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public synthetic constructor <init>([Landroidx/constraintlayout/compose/ConstrainedLayoutReference;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/constraintlayout/compose/BaseKeyFramesScope;-><init>([Landroidx/constraintlayout/compose/ConstrainedLayoutReference;)V

    return-void
.end method

.method public static synthetic addNameOnPropertyChange$constraintlayout_compose_release$default(Landroidx/constraintlayout/compose/BaseKeyFramesScope;Landroidx/constraintlayout/compose/NamedPropertyOrValue;Ljava/lang/String;ILjava/lang/Object;)Lkotlin/properties/ObservableProperty;
    .locals 0

    if-nez p4, :cond_1

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 301
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->addNameOnPropertyChange$constraintlayout_compose_release(Landroidx/constraintlayout/compose/NamedPropertyOrValue;Ljava/lang/String;)Lkotlin/properties/ObservableProperty;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Super calls with default arguments not supported in this target, function: addNameOnPropertyChange"

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final addNameOnPropertyChange$constraintlayout_compose_release(Landroidx/constraintlayout/compose/NamedPropertyOrValue;Ljava/lang/String;)Lkotlin/properties/ObservableProperty;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Landroidx/constraintlayout/compose/NamedPropertyOrValue;",
            ">(TE;",
            "Ljava/lang/String;",
            ")",
            "Lkotlin/properties/ObservableProperty<",
            "TE;>;"
        }
    .end annotation

    .line 305
    new-instance v0, Landroidx/constraintlayout/compose/BaseKeyFramesScope$addNameOnPropertyChange$1;

    invoke-direct {v0, p1, p2, p0}, Landroidx/constraintlayout/compose/BaseKeyFramesScope$addNameOnPropertyChange$1;-><init>(Landroidx/constraintlayout/compose/NamedPropertyOrValue;Ljava/lang/String;Landroidx/constraintlayout/compose/BaseKeyFramesScope;)V

    check-cast v0, Lkotlin/properties/ObservableProperty;

    return-object v0
.end method

.method public final getEasing()Landroidx/constraintlayout/compose/Easing;
    .locals 3

    .line 281
    iget-object v0, p0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->easing$delegate:Lkotlin/properties/ObservableProperty;

    sget-object v1, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->$$delegatedProperties:[Lkotlin/reflect/KProperty;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-virtual {v0, p0, v1}, Lkotlin/properties/ObservableProperty;->getValue(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/compose/Easing;

    return-object v0
.end method

.method public final getFramesContainer$constraintlayout_compose_release()Landroidx/constraintlayout/core/parser/CLArray;
    .locals 1

    .line 278
    iget-object v0, p0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->framesContainer:Landroidx/constraintlayout/core/parser/CLArray;

    return-object v0
.end method

.method public final getKeyFramePropsObject$constraintlayout_compose_release()Landroidx/constraintlayout/core/parser/CLObject;
    .locals 1

    .line 275
    iget-object v0, p0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->keyFramePropsObject:Landroidx/constraintlayout/core/parser/CLObject;

    return-object v0
.end method

.method public final setEasing(Landroidx/constraintlayout/compose/Easing;)V
    .locals 3

    .line 281
    iget-object v0, p0, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->easing$delegate:Lkotlin/properties/ObservableProperty;

    sget-object v1, Landroidx/constraintlayout/compose/BaseKeyFramesScope;->$$delegatedProperties:[Lkotlin/reflect/KProperty;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-virtual {v0, p0, v1, p1}, Lkotlin/properties/ObservableProperty;->setValue(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V

    return-void
.end method
