.class Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;
.super Lio/flutter/plugin/common/StandardMessageCodec;
.source "Messages.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/googlesignin/Messages;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "PigeonCodec"
.end annotation


# static fields
.field public static final INSTANCE:Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 498
    new-instance v0, Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;

    invoke-direct {v0}, Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;-><init>()V

    sput-object v0, Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;->INSTANCE:Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 500
    invoke-direct {p0}, Lio/flutter/plugin/common/StandardMessageCodec;-><init>()V

    return-void
.end method


# virtual methods
.method protected readValueOfType(BLjava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 0

    packed-switch p1, :pswitch_data_0

    .line 515
    invoke-super {p0, p1, p2}, Lio/flutter/plugin/common/StandardMessageCodec;->readValueOfType(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 513
    :pswitch_0
    invoke-virtual {p0, p2}, Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;->readValue(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    invoke-static {p1}, Lio/flutter/plugins/googlesignin/Messages$UserData;->fromList(Ljava/util/ArrayList;)Lio/flutter/plugins/googlesignin/Messages$UserData;

    move-result-object p1

    return-object p1

    .line 511
    :pswitch_1
    invoke-virtual {p0, p2}, Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;->readValue(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    invoke-static {p1}, Lio/flutter/plugins/googlesignin/Messages$InitParams;->fromList(Ljava/util/ArrayList;)Lio/flutter/plugins/googlesignin/Messages$InitParams;

    move-result-object p1

    return-object p1

    .line 507
    :pswitch_2
    invoke-virtual {p0, p2}, Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;->readValue(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 508
    :cond_0
    invoke-static {}, Lio/flutter/plugins/googlesignin/Messages$SignInType;->values()[Lio/flutter/plugins/googlesignin/Messages$SignInType;

    move-result-object p2

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->intValue()I

    move-result p1

    aget-object p1, p2, p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch -0x7f
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected writeValue(Ljava/io/ByteArrayOutputStream;Ljava/lang/Object;)V
    .locals 1

    .line 521
    instance-of v0, p2, Lio/flutter/plugins/googlesignin/Messages$SignInType;

    if-eqz v0, :cond_1

    const/16 v0, 0x81

    .line 522
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    if-nez p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    .line 523
    :cond_0
    check-cast p2, Lio/flutter/plugins/googlesignin/Messages$SignInType;

    iget p2, p2, Lio/flutter/plugins/googlesignin/Messages$SignInType;->index:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    :goto_0
    invoke-virtual {p0, p1, p2}, Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;->writeValue(Ljava/io/ByteArrayOutputStream;Ljava/lang/Object;)V

    return-void

    .line 524
    :cond_1
    instance-of v0, p2, Lio/flutter/plugins/googlesignin/Messages$InitParams;

    if-eqz v0, :cond_2

    const/16 v0, 0x82

    .line 525
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 526
    check-cast p2, Lio/flutter/plugins/googlesignin/Messages$InitParams;

    invoke-virtual {p2}, Lio/flutter/plugins/googlesignin/Messages$InitParams;->toList()Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;->writeValue(Ljava/io/ByteArrayOutputStream;Ljava/lang/Object;)V

    return-void

    .line 527
    :cond_2
    instance-of v0, p2, Lio/flutter/plugins/googlesignin/Messages$UserData;

    if-eqz v0, :cond_3

    const/16 v0, 0x83

    .line 528
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 529
    check-cast p2, Lio/flutter/plugins/googlesignin/Messages$UserData;

    invoke-virtual {p2}, Lio/flutter/plugins/googlesignin/Messages$UserData;->toList()Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lio/flutter/plugins/googlesignin/Messages$PigeonCodec;->writeValue(Ljava/io/ByteArrayOutputStream;Ljava/lang/Object;)V

    return-void

    .line 531
    :cond_3
    invoke-super {p0, p1, p2}, Lio/flutter/plugin/common/StandardMessageCodec;->writeValue(Ljava/io/ByteArrayOutputStream;Ljava/lang/Object;)V

    return-void
.end method
