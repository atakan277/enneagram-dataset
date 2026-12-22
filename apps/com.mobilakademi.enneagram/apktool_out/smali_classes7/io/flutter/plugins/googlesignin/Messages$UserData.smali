.class public final Lio/flutter/plugins/googlesignin/Messages$UserData;
.super Ljava/lang/Object;
.source "Messages.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/googlesignin/Messages;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "UserData"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/flutter/plugins/googlesignin/Messages$UserData$Builder;
    }
.end annotation


# instance fields
.field private displayName:Ljava/lang/String;

.field private email:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private idToken:Ljava/lang/String;

.field private photoUrl:Ljava/lang/String;

.field private serverAuthCode:Ljava/lang/String;


# direct methods
.method constructor <init>()V
    .locals 0

    .line 381
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static fromList(Ljava/util/ArrayList;)Lio/flutter/plugins/googlesignin/Messages$UserData;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;)",
            "Lio/flutter/plugins/googlesignin/Messages$UserData;"
        }
    .end annotation

    .line 480
    new-instance v0, Lio/flutter/plugins/googlesignin/Messages$UserData;

    invoke-direct {v0}, Lio/flutter/plugins/googlesignin/Messages$UserData;-><init>()V

    const/4 v1, 0x0

    .line 481
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 482
    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/googlesignin/Messages$UserData;->setDisplayName(Ljava/lang/String;)V

    const/4 v1, 0x1

    .line 483
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 484
    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/googlesignin/Messages$UserData;->setEmail(Ljava/lang/String;)V

    const/4 v1, 0x2

    .line 485
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 486
    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/googlesignin/Messages$UserData;->setId(Ljava/lang/String;)V

    const/4 v1, 0x3

    .line 487
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 488
    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/googlesignin/Messages$UserData;->setPhotoUrl(Ljava/lang/String;)V

    const/4 v1, 0x4

    .line 489
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 490
    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/flutter/plugins/googlesignin/Messages$UserData;->setIdToken(Ljava/lang/String;)V

    const/4 v1, 0x5

    .line 491
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p0

    .line 492
    check-cast p0, Ljava/lang/String;

    invoke-virtual {v0, p0}, Lio/flutter/plugins/googlesignin/Messages$UserData;->setServerAuthCode(Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_2

    .line 388
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    if-eq v2, v3, :cond_1

    goto :goto_0

    .line 391
    :cond_1
    check-cast p1, Lio/flutter/plugins/googlesignin/Messages$UserData;

    .line 392
    iget-object v2, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->displayName:Ljava/lang/String;

    iget-object v3, p1, Lio/flutter/plugins/googlesignin/Messages$UserData;->displayName:Ljava/lang/String;

    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->email:Ljava/lang/String;

    iget-object v3, p1, Lio/flutter/plugins/googlesignin/Messages$UserData;->email:Ljava/lang/String;

    .line 393
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->id:Ljava/lang/String;

    iget-object v3, p1, Lio/flutter/plugins/googlesignin/Messages$UserData;->id:Ljava/lang/String;

    .line 394
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->photoUrl:Ljava/lang/String;

    iget-object v3, p1, Lio/flutter/plugins/googlesignin/Messages$UserData;->photoUrl:Ljava/lang/String;

    .line 395
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->idToken:Ljava/lang/String;

    iget-object v3, p1, Lio/flutter/plugins/googlesignin/Messages$UserData;->idToken:Ljava/lang/String;

    .line 396
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->serverAuthCode:Ljava/lang/String;

    iget-object p1, p1, Lio/flutter/plugins/googlesignin/Messages$UserData;->serverAuthCode:Ljava/lang/String;

    .line 397
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    :goto_0
    return v1
.end method

.method public getDisplayName()Ljava/lang/String;
    .locals 1

    .line 317
    iget-object v0, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->displayName:Ljava/lang/String;

    return-object v0
.end method

.method public getEmail()Ljava/lang/String;
    .locals 1

    .line 327
    iget-object v0, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->email:Ljava/lang/String;

    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 340
    iget-object v0, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->id:Ljava/lang/String;

    return-object v0
.end method

.method public getIdToken()Ljava/lang/String;
    .locals 1

    .line 363
    iget-object v0, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->idToken:Ljava/lang/String;

    return-object v0
.end method

.method public getPhotoUrl()Ljava/lang/String;
    .locals 1

    .line 353
    iget-object v0, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->photoUrl:Ljava/lang/String;

    return-object v0
.end method

.method public getServerAuthCode()Ljava/lang/String;
    .locals 1

    .line 373
    iget-object v0, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->serverAuthCode:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 6

    .line 402
    iget-object v0, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->displayName:Ljava/lang/String;

    iget-object v1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->email:Ljava/lang/String;

    iget-object v2, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->id:Ljava/lang/String;

    iget-object v3, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->photoUrl:Ljava/lang/String;

    iget-object v4, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->idToken:Ljava/lang/String;

    iget-object v5, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->serverAuthCode:Ljava/lang/String;

    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public setDisplayName(Ljava/lang/String;)V
    .locals 0

    .line 321
    iput-object p1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->displayName:Ljava/lang/String;

    return-void
.end method

.method public setEmail(Ljava/lang/String;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 334
    iput-object p1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->email:Ljava/lang/String;

    return-void

    .line 332
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Nonnull field \"email\" is null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setId(Ljava/lang/String;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 347
    iput-object p1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->id:Ljava/lang/String;

    return-void

    .line 345
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Nonnull field \"id\" is null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setIdToken(Ljava/lang/String;)V
    .locals 0

    .line 367
    iput-object p1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->idToken:Ljava/lang/String;

    return-void
.end method

.method public setPhotoUrl(Ljava/lang/String;)V
    .locals 0

    .line 357
    iput-object p1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->photoUrl:Ljava/lang/String;

    return-void
.end method

.method public setServerAuthCode(Ljava/lang/String;)V
    .locals 0

    .line 377
    iput-object p1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->serverAuthCode:Ljava/lang/String;

    return-void
.end method

.method toList()Ljava/util/ArrayList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 469
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 470
    iget-object v1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->displayName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 471
    iget-object v1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->email:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 472
    iget-object v1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->id:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 473
    iget-object v1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->photoUrl:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 474
    iget-object v1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->idToken:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 475
    iget-object v1, p0, Lio/flutter/plugins/googlesignin/Messages$UserData;->serverAuthCode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0
.end method
