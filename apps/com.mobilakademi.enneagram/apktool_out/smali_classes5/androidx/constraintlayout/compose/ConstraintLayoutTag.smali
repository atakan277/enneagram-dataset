.class final Landroidx/constraintlayout/compose/ConstraintLayoutTag;
.super Landroidx/compose/ui/platform/InspectorValueInfo;
.source "ConstraintLayoutTag.kt"

# interfaces
.implements Landroidx/compose/ui/layout/ParentDataModifier;
.implements Landroidx/constraintlayout/compose/ConstraintLayoutTagParentData;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B.\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u000b\u00a2\u0006\u0002\u0010\u000cJ\u0013\u0010\u0010\u001a\u00020\u00112\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\u0008\u0010\u0014\u001a\u00020\u0015H\u0016J\u0008\u0010\u0016\u001a\u00020\u0005H\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u0013*\u00020\u00182\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0016R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000e\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/ConstraintLayoutTag;",
        "Landroidx/compose/ui/layout/ParentDataModifier;",
        "Landroidx/constraintlayout/compose/ConstraintLayoutTagParentData;",
        "Landroidx/compose/ui/platform/InspectorValueInfo;",
        "constraintLayoutTag",
        "",
        "constraintLayoutId",
        "inspectorInfo",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/platform/InspectorInfo;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V",
        "getConstraintLayoutId",
        "()Ljava/lang/String;",
        "getConstraintLayoutTag",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
        "toString",
        "modifyParentData",
        "Landroidx/compose/ui/unit/Density;",
        "parentData",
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


# instance fields
.field private final constraintLayoutId:Ljava/lang/String;

.field private final constraintLayoutTag:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/platform/InspectorInfo;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 60
    invoke-direct {p0, p3}, Landroidx/compose/ui/platform/InspectorValueInfo;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 57
    iput-object p1, p0, Landroidx/constraintlayout/compose/ConstraintLayoutTag;->constraintLayoutTag:Ljava/lang/String;

    .line 58
    iput-object p2, p0, Landroidx/constraintlayout/compose/ConstraintLayoutTag;->constraintLayoutId:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    .line 69
    :cond_0
    instance-of v0, p1, Landroidx/constraintlayout/compose/ConstraintLayoutTag;

    if-eqz v0, :cond_1

    check-cast p1, Landroidx/constraintlayout/compose/ConstraintLayoutTag;

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_2

    const/4 p1, 0x0

    return p1

    .line 70
    :cond_2
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/ConstraintLayoutTag;->getConstraintLayoutTag()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Landroidx/constraintlayout/compose/ConstraintLayoutTag;->getConstraintLayoutTag()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public getConstraintLayoutId()Ljava/lang/String;
    .locals 1

    .line 58
    iget-object v0, p0, Landroidx/constraintlayout/compose/ConstraintLayoutTag;->constraintLayoutId:Ljava/lang/String;

    return-object v0
.end method

.method public getConstraintLayoutTag()Ljava/lang/String;
    .locals 1

    .line 57
    iget-object v0, p0, Landroidx/constraintlayout/compose/ConstraintLayoutTag;->constraintLayoutTag:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 65
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/ConstraintLayoutTag;->getConstraintLayoutTag()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method

.method public modifyParentData(Landroidx/compose/ui/unit/Density;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 73
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ConstraintLayoutTag(id="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/constraintlayout/compose/ConstraintLayoutTag;->getConstraintLayoutTag()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
