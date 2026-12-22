.class final Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;
.super Landroid/widget/FrameLayout;
.source "VideoView.kt"

# interfaces
.implements Landroid/widget/MediaController$MediaPlayerControl;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;,
        Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0017\u0008\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0002@AB+\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0002\u0010\nJ\u0008\u0010!\u001a\u00020\"H\u0002J\u0008\u0010#\u001a\u00020\u0008H\u0016J\u0008\u0010$\u001a\u00020\u0008H\u0016J\u0008\u0010%\u001a\u00020\u0008H\u0016J\u0008\u0010&\u001a\u00020\u0017H\u0016J\u0008\u0010\'\u001a\u00020\u0017H\u0016J\u0008\u0010(\u001a\u00020\u0017H\u0016J\u0008\u0010)\u001a\u00020\u0017H\u0016J\u0006\u0010*\u001a\u00020+J\u0008\u0010,\u001a\u00020\u0008H\u0016J\u0008\u0010-\u001a\u00020\"H\u0014J\u0008\u0010.\u001a\u00020\"H\u0016J\u0008\u0010/\u001a\u00020\"H\u0002J\u0006\u00100\u001a\u00020\"J\u0010\u00101\u001a\u00020\"2\u0006\u00102\u001a\u00020\u0017H\u0002J\u0010\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020\u0017H\u0016J\u000e\u00105\u001a\u00020\"2\u0006\u00106\u001a\u00020\u0008J\u000e\u00107\u001a\u00020\"2\u0006\u00108\u001a\u00020\u0008J\u000e\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020+J\u000e\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u0019J\u000e\u0010=\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0008\u0010>\u001a\u00020\"H\u0016J\u0006\u0010?\u001a\u00020\"R\u000e\u0010\u000b\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000c\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0008X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0008X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006B"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;",
        "Landroid/widget/FrameLayout;",
        "Landroid/widget/MediaController$MediaPlayerControl;",
        "context",
        "Landroid/content/Context;",
        "attrs",
        "Landroid/util/AttributeSet;",
        "showControls",
        "",
        "muteAudio",
        "(Landroid/content/Context;Landroid/util/AttributeSet;ZZ)V",
        "autoStart",
        "controller",
        "Landroid/widget/MediaController;",
        "layoutListener",
        "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;",
        "looping",
        "player",
        "Landroid/media/MediaPlayer;",
        "prepared",
        "released",
        "resumePlayWhenReady",
        "resumePosMs",
        "",
        "scaleType",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;",
        "texture",
        "Landroid/view/TextureView;",
        "uri",
        "Landroid/net/Uri;",
        "videoHeight",
        "videoWidth",
        "viewTreeObserverListening",
        "applySizing",
        "",
        "canPause",
        "canSeekBackward",
        "canSeekForward",
        "getAudioSessionId",
        "getBufferPercentage",
        "getCurrentPosition",
        "getDuration",
        "getPlaybackState",
        "Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;",
        "isPlaying",
        "onDetachedFromWindow",
        "pause",
        "prepareIfNeeded",
        "release",
        "safeSeekTo",
        "position",
        "seekTo",
        "pos",
        "setAutoStart",
        "enabled",
        "setLooping",
        "loop",
        "setPlaybackState",
        "state",
        "setScaleType",
        "type",
        "setVideoURI",
        "start",
        "startIfNeeded",
        "PlaybackState",
        "ScaleType",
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
.field private autoStart:Z

.field private controller:Landroid/widget/MediaController;

.field private final layoutListener:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

.field private looping:Z

.field private final muteAudio:Z

.field private final player:Landroid/media/MediaPlayer;

.field private prepared:Z

.field private released:Z

.field private resumePlayWhenReady:Z

.field private resumePosMs:I

.field private scaleType:Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;

.field private final showControls:Z

.field private final texture:Landroid/view/TextureView;

.field private uri:Landroid/net/Uri;

.field private videoHeight:I

.field private videoWidth:I

.field private viewTreeObserverListening:Z


# direct methods
.method public static synthetic $r8$lambda$3ANzRa7dwicyhJ1DWqNsJrXsyYI(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Landroid/media/MediaPlayer;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepareIfNeeded$lambda$4(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Landroid/media/MediaPlayer;)V

    return-void
.end method

.method public static synthetic $r8$lambda$MK5l5EUZh3ndUUfVXmhUeFT-IMY(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Landroid/media/MediaPlayer;II)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepareIfNeeded$lambda$5(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Landroid/media/MediaPlayer;II)V

    return-void
.end method

.method public static synthetic $r8$lambda$l7njPpmaRgVq0WrjBhd1jBh3E7s(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->_init_$lambda$2(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$u2oZlZVl-5Tp4bB3DOYmzJH3wEk(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V
    .locals 0

    invoke-static {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->layoutListener$lambda$0(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;ZZ)V
    .locals 4

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 71
    iput-boolean p3, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->showControls:Z

    .line 72
    iput-boolean p4, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->muteAudio:Z

    .line 77
    new-instance p2, Landroid/view/TextureView;

    invoke-direct {p2, p1}, Landroid/view/TextureView;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->texture:Landroid/view/TextureView;

    .line 78
    new-instance p4, Landroid/media/MediaPlayer;

    invoke-direct {p4}, Landroid/media/MediaPlayer;-><init>()V

    iput-object p4, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    const/4 p4, 0x1

    .line 87
    iput-boolean p4, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->autoStart:Z

    .line 88
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;->FIT:Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;

    iput-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->scaleType:Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;

    .line 94
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$$ExternalSyntheticLambda0;

    invoke-direct {v0, p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$$ExternalSyntheticLambda0;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    iput-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->layoutListener:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 98
    invoke-virtual {p0, p4}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->setClipToPadding(Z)V

    .line 99
    invoke-virtual {p0, p4}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->setClipChildren(Z)V

    .line 102
    move-object v0, p2

    check-cast v0, Landroid/view/View;

    .line 103
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    const/16 v3, 0x11

    invoke-direct {v1, v2, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    check-cast v1, Landroid/view/ViewGroup$LayoutParams;

    .line 101
    invoke-virtual {p0, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 106
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$1;

    invoke-direct {v0, p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$1;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    check-cast v0, Landroid/view/TextureView$SurfaceTextureListener;

    invoke-virtual {p2, v0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 147
    new-instance p2, Landroid/widget/MediaController;

    invoke-direct {p2, p1}, Landroid/widget/MediaController;-><init>(Landroid/content/Context;)V

    .line 148
    move-object p1, p0

    check-cast p1, Landroid/widget/MediaController$MediaPlayerControl;

    invoke-virtual {p2, p1}, Landroid/widget/MediaController;->setMediaPlayer(Landroid/widget/MediaController$MediaPlayerControl;)V

    if-eqz p3, :cond_0

    .line 150
    move-object p1, p0

    check-cast p1, Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/widget/MediaController;->setAnchorView(Landroid/view/View;)V

    .line 151
    invoke-virtual {p2, p4}, Landroid/widget/MediaController;->setEnabled(Z)V

    .line 147
    :cond_0
    iput-object p2, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->controller:Landroid/widget/MediaController;

    .line 154
    new-instance p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$$ExternalSyntheticLambda1;

    invoke-direct {p1, p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$$ExternalSyntheticLambda1;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    invoke-virtual {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    .line 68
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZZ)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ZZ)V
    .locals 8

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v3, 0x0

    move-object v1, p0

    move-object v2, p1

    move v4, p2

    move v5, p3

    invoke-direct/range {v1 .. v7}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method private static final _init_$lambda$2(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Landroid/view/View;)V
    .locals 0

    .line 155
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->showControls:Z

    if-eqz p1, :cond_0

    .line 156
    iget-object p0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->controller:Landroid/widget/MediaController;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/widget/MediaController;->show()V

    :cond_0
    return-void
.end method

.method public static final synthetic access$applySizing(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V
    .locals 0

    .line 66
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->applySizing()V

    return-void
.end method

.method public static final synthetic access$getLayoutListener$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;
    .locals 0

    .line 66
    iget-object p0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->layoutListener:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    return-object p0
.end method

.method public static final synthetic access$getPlayer$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)Landroid/media/MediaPlayer;
    .locals 0

    .line 66
    iget-object p0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    return-object p0
.end method

.method public static final synthetic access$getPrepared$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)Z
    .locals 0

    .line 66
    iget-boolean p0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    return p0
.end method

.method public static final synthetic access$getReleased$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)Z
    .locals 0

    .line 66
    iget-boolean p0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    return p0
.end method

.method public static final synthetic access$getResumePlayWhenReady$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)Z
    .locals 0

    .line 66
    iget-boolean p0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePlayWhenReady:Z

    return p0
.end method

.method public static final synthetic access$getResumePosMs$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)I
    .locals 0

    .line 66
    iget p0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    return p0
.end method

.method public static final synthetic access$getViewTreeObserverListening$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)Z
    .locals 0

    .line 66
    iget-boolean p0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->viewTreeObserverListening:Z

    return p0
.end method

.method public static final synthetic access$prepareIfNeeded(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V
    .locals 0

    .line 66
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepareIfNeeded()V

    return-void
.end method

.method public static final synthetic access$safeSeekTo(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;I)V
    .locals 0

    .line 66
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->safeSeekTo(I)V

    return-void
.end method

.method public static final synthetic access$setResumePlayWhenReady$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Z)V
    .locals 0

    .line 66
    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePlayWhenReady:Z

    return-void
.end method

.method public static final synthetic access$setResumePosMs$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;I)V
    .locals 0

    .line 66
    iput p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    return-void
.end method

.method public static final synthetic access$setViewTreeObserverListening$p(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Z)V
    .locals 0

    .line 66
    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->viewTreeObserverListening:Z

    return-void
.end method

.method private final applySizing()V
    .locals 9

    .line 292
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-nez v0, :cond_4

    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->getWidth()I

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->getHeight()I

    move-result v0

    if-eqz v0, :cond_4

    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->videoWidth:I

    if-eqz v0, :cond_4

    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->videoHeight:I

    if-nez v0, :cond_0

    goto :goto_1

    .line 294
    :cond_0
    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->getWidth()I

    move-result v0

    .line 295
    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->getHeight()I

    move-result v1

    int-to-float v2, v0

    int-to-float v3, v1

    div-float v4, v2, v3

    .line 297
    iget v5, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->videoWidth:I

    int-to-float v5, v5

    iget v6, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->videoHeight:I

    int-to-float v6, v6

    div-float/2addr v5, v6

    .line 299
    iget-object v6, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->texture:Landroid/view/TextureView;

    invoke-virtual {v6}, Landroid/view/TextureView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v6

    const-string v7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"

    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Landroid/widget/FrameLayout$LayoutParams;

    .line 300
    iget-object v7, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->scaleType:Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;

    sget-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;->FIT:Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;

    if-ne v7, v8, :cond_2

    cmpl-float v4, v5, v4

    if-lez v4, :cond_1

    .line 302
    iput v0, v6, Landroid/widget/FrameLayout$LayoutParams;->width:I

    div-float/2addr v2, v5

    float-to-int v0, v2

    .line 303
    iput v0, v6, Landroid/widget/FrameLayout$LayoutParams;->height:I

    goto :goto_0

    .line 305
    :cond_1
    iput v1, v6, Landroid/widget/FrameLayout$LayoutParams;->height:I

    mul-float/2addr v3, v5

    float-to-int v0, v3

    .line 306
    iput v0, v6, Landroid/widget/FrameLayout$LayoutParams;->width:I

    goto :goto_0

    :cond_2
    cmpl-float v4, v5, v4

    if-lez v4, :cond_3

    .line 310
    iput v1, v6, Landroid/widget/FrameLayout$LayoutParams;->height:I

    mul-float/2addr v3, v5

    float-to-int v0, v3

    .line 311
    iput v0, v6, Landroid/widget/FrameLayout$LayoutParams;->width:I

    goto :goto_0

    .line 313
    :cond_3
    iput v0, v6, Landroid/widget/FrameLayout$LayoutParams;->width:I

    div-float/2addr v2, v5

    float-to-int v0, v2

    .line 314
    iput v0, v6, Landroid/widget/FrameLayout$LayoutParams;->height:I

    :goto_0
    const/16 v0, 0x11

    .line 317
    iput v0, v6, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 318
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->texture:Landroid/view/TextureView;

    check-cast v6, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v0, v6}, Landroid/view/TextureView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 319
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->texture:Landroid/view/TextureView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/TextureView;->setVisibility(I)V

    .line 320
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->texture:Landroid/view/TextureView;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Landroid/view/TextureView;->setAlpha(F)V

    .line 321
    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->invalidate()V

    :cond_4
    :goto_1
    return-void
.end method

.method private static final layoutListener$lambda$0(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V
    .locals 0

    .line 94
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->applySizing()V

    return-void
.end method

.method private final prepareIfNeeded()V
    .locals 3

    .line 239
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-eqz v0, :cond_0

    goto :goto_1

    .line 241
    :cond_0
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->uri:Landroid/net/Uri;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    .line 242
    iput-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    .line 243
    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v1}, Landroid/media/MediaPlayer;->reset()V

    .line 244
    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v1, v2, v0}, Landroid/media/MediaPlayer;->setDataSource(Landroid/content/Context;Landroid/net/Uri;)V

    .line 241
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    goto :goto_1

    .line 247
    :cond_2
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    new-instance v1, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$$ExternalSyntheticLambda2;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    invoke-virtual {v0, v1}, Landroid/media/MediaPlayer;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V

    .line 275
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    new-instance v1, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$$ExternalSyntheticLambda3;

    invoke-direct {v1, p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$$ExternalSyntheticLambda3;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    invoke-virtual {v0, v1}, Landroid/media/MediaPlayer;->setOnVideoSizeChangedListener(Landroid/media/MediaPlayer$OnVideoSizeChangedListener;)V

    .line 283
    :try_start_0
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->prepareAsync()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 286
    iget-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-eqz v1, :cond_3

    :goto_1
    return-void

    :cond_3
    throw v0
.end method

.method private static final prepareIfNeeded$lambda$4(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Landroid/media/MediaPlayer;)V
    .locals 2

    .line 248
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x1

    .line 249
    iput-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    .line 250
    invoke-virtual {p1}, Landroid/media/MediaPlayer;->getVideoWidth()I

    move-result v1

    iput v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->videoWidth:I

    .line 251
    invoke-virtual {p1}, Landroid/media/MediaPlayer;->getVideoHeight()I

    move-result v1

    iput v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->videoHeight:I

    .line 252
    iget-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->looping:Z

    invoke-virtual {p1, v1}, Landroid/media/MediaPlayer;->setLooping(Z)V

    .line 253
    iget-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->muteAudio:Z

    if-eqz v1, :cond_1

    .line 255
    new-instance v1, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$prepareIfNeeded$2$1;

    invoke-direct {v1, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$prepareIfNeeded$2$1;-><init>(Landroid/media/MediaPlayer;)V

    check-cast v1, Lkotlin/jvm/functions/Function0;

    sget-object p1, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$prepareIfNeeded$2$2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$prepareIfNeeded$2$2;

    check-cast p1, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/VideoViewKt;->access$safely(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V

    .line 261
    :cond_1
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->applySizing()V

    .line 262
    iget p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    if-lez p1, :cond_2

    .line 263
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->safeSeekTo(I)V

    goto :goto_0

    :cond_2
    if-nez p1, :cond_3

    .line 266
    invoke-direct {p0, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->safeSeekTo(I)V

    .line 268
    :cond_3
    :goto_0
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->autoStart:Z

    if-nez p1, :cond_4

    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePlayWhenReady:Z

    if-eqz p1, :cond_5

    .line 269
    :cond_4
    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->start()V

    .line 272
    :cond_5
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->showControls:Z

    if-eqz p1, :cond_6

    iget-object p0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->controller:Landroid/widget/MediaController;

    if-eqz p0, :cond_6

    invoke-virtual {p0}, Landroid/widget/MediaController;->show()V

    :cond_6
    :goto_1
    return-void
.end method

.method private static final prepareIfNeeded$lambda$5(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;Landroid/media/MediaPlayer;II)V
    .locals 0

    .line 276
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-eqz p1, :cond_0

    return-void

    .line 277
    :cond_0
    iput p2, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->videoWidth:I

    .line 278
    iput p3, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->videoHeight:I

    .line 279
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->applySizing()V

    return-void
.end method

.method private final safeSeekTo(I)V
    .locals 2

    .line 325
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$safeSeekTo$1;

    invoke-direct {v0, p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$safeSeekTo$1;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;I)V

    check-cast v0, Lkotlin/jvm/functions/Function0;

    const/4 p1, 0x0

    const/4 v1, 0x2

    invoke-static {v0, p1, v1, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/VideoViewKt;->safely$default(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public canPause()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public canSeekBackward()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public canSeekForward()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public getAudioSessionId()I
    .locals 1

    .line 361
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getAudioSessionId()I

    move-result v0

    return v0
.end method

.method public getBufferPercentage()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getCurrentPosition()I
    .locals 1

    .line 349
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    move-result v0

    return v0

    :cond_0
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    return v0
.end method

.method public getDuration()I
    .locals 1

    .line 347
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getDuration()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final getPlaybackState()Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;
    .locals 3

    .line 166
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    if-eqz v0, :cond_0

    .line 168
    :try_start_0
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 170
    :catchall_0
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    goto :goto_0

    .line 173
    :cond_0
    iget v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    .line 175
    :goto_0
    iget-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    if-eqz v1, :cond_1

    .line 177
    :try_start_1
    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v1}, Landroid/media/MediaPlayer;->isPlaying()Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    const/4 v1, 0x0

    goto :goto_1

    .line 182
    :cond_1
    iget-boolean v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePlayWhenReady:Z

    .line 184
    :goto_1
    new-instance v2, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;

    invoke-direct {v2, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;-><init>(IZ)V

    return-object v2
.end method

.method public isPlaying()Z
    .locals 1

    .line 356
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method protected onDetachedFromWindow()V
    .locals 0

    .line 364
    invoke-super {p0}, Landroid/widget/FrameLayout;->onDetachedFromWindow()V

    .line 365
    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->release()V

    return-void
.end method

.method public pause()V
    .locals 3

    .line 340
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-nez v0, :cond_0

    .line 341
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$pause$1;

    invoke-direct {v0, p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$pause$1;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    check-cast v0, Lkotlin/jvm/functions/Function0;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-static {v0, v2, v1, v2}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/VideoViewKt;->safely$default(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final release()V
    .locals 3

    .line 222
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 223
    :cond_0
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->controller:Landroid/widget/MediaController;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/widget/MediaController;->hide()V

    .line 224
    :cond_1
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$release$1;

    invoke-direct {v0, p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$release$1;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    check-cast v0, Lkotlin/jvm/functions/Function0;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, v1, v2, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/VideoViewKt;->safely$default(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 227
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$release$2;

    invoke-direct {v0, p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$release$2;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    check-cast v0, Lkotlin/jvm/functions/Function0;

    invoke-static {v0, v1, v2, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/VideoViewKt;->safely$default(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 230
    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->release()V

    const/4 v0, 0x1

    .line 231
    iput-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    .line 232
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->viewTreeObserverListening:Z

    if-eqz v0, :cond_2

    .line 233
    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->layoutListener:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    const/4 v0, 0x0

    .line 234
    iput-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->viewTreeObserverListening:Z

    :cond_2
    :goto_0
    return-void
.end method

.method public seekTo(I)V
    .locals 0

    .line 352
    iput p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    .line 353
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->safeSeekTo(I)V

    return-void
.end method

.method public final setAutoStart(Z)V
    .locals 0

    .line 218
    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->autoStart:Z

    return-void
.end method

.method public final setLooping(Z)V
    .locals 1

    .line 213
    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->looping:Z

    .line 214
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v0, p1}, Landroid/media/MediaPlayer;->setLooping(Z)V

    :cond_0
    return-void
.end method

.method public final setPlaybackState(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;)V
    .locals 1

    const-string/jumbo v0, "state"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    invoke-virtual {p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;->getPositionMs()I

    move-result v0

    iput v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    .line 189
    invoke-virtual {p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;->getPlayWhenReady()Z

    move-result p1

    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePlayWhenReady:Z

    .line 190
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    if-eqz p1, :cond_1

    .line 191
    iget p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->safeSeekTo(I)V

    .line 192
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePlayWhenReady:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->start()V

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->pause()V

    :cond_1
    return-void
.end method

.method public final setScaleType(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;)V
    .locals 1

    const-string/jumbo v0, "type"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->scaleType:Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;

    .line 209
    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->applySizing()V

    return-void
.end method

.method public final setVideoURI(Landroid/net/Uri;)V
    .locals 1

    const-string/jumbo v0, "uri"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    iput-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->uri:Landroid/net/Uri;

    const/4 p1, 0x0

    .line 198
    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    .line 200
    iget p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePosMs:I

    if-nez p1, :cond_0

    .line 201
    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->autoStart:Z

    iput-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->resumePlayWhenReady:Z

    .line 204
    :cond_0
    iget-object p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->texture:Landroid/view/TextureView;

    invoke-virtual {p1}, Landroid/view/TextureView;->isAvailable()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-boolean p1, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-nez p1, :cond_1

    invoke-direct {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepareIfNeeded()V

    :cond_1
    return-void
.end method

.method public start()V
    .locals 3

    .line 332
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-nez v0, :cond_0

    .line 333
    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$start$1;

    invoke-direct {v0, p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$start$1;-><init>(Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;)V

    check-cast v0, Lkotlin/jvm/functions/Function0;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-static {v0, v2, v1, v2}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/VideoViewKt;->safely$default(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final startIfNeeded()V
    .locals 1

    .line 370
    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->prepared:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->released:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->player:Landroid/media/MediaPlayer;

    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    move-result v0

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->autoStart:Z

    if-eqz v0, :cond_0

    .line 371
    invoke-virtual {p0}, Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;->start()V

    :cond_0
    return-void
.end method
