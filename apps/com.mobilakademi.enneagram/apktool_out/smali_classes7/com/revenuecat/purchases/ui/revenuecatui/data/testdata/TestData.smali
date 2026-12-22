.class public final Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;
.super Ljava/lang/Object;
.source "TestData.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Components;,
        Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Constants;,
        Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u0008\u00c0\u0002\u0018\u00002\u00020\u0001:\u0003\u0017\u0018\u0019B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0006R\u0011\u0010\u0011\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0006R\u0011\u0010\u0013\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0006\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;",
        "",
        "()V",
        "offeringWithNoPaywall",
        "Lcom/revenuecat/purchases/Offering;",
        "getOfferingWithNoPaywall",
        "()Lcom/revenuecat/purchases/Offering;",
        "template1Offering",
        "getTemplate1Offering",
        "template1OfferingNoFooter",
        "getTemplate1OfferingNoFooter",
        "template2Offering",
        "getTemplate2Offering",
        "template3Offering",
        "getTemplate3Offering",
        "template4Offering",
        "getTemplate4Offering",
        "template5Offering",
        "getTemplate5Offering",
        "template7CustomPackageOffering",
        "getTemplate7CustomPackageOffering",
        "template7Offering",
        "getTemplate7Offering",
        "Components",
        "Constants",
        "Packages",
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


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;

.field private static final offeringWithNoPaywall:Lcom/revenuecat/purchases/Offering;

.field private static final template1Offering:Lcom/revenuecat/purchases/Offering;

.field private static final template1OfferingNoFooter:Lcom/revenuecat/purchases/Offering;

.field private static final template2Offering:Lcom/revenuecat/purchases/Offering;

.field private static final template3Offering:Lcom/revenuecat/purchases/Offering;

.field private static final template4Offering:Lcom/revenuecat/purchases/Offering;

.field private static final template5Offering:Lcom/revenuecat/purchases/Offering;

.field private static final template7CustomPackageOffering:Lcom/revenuecat/purchases/Offering;

.field private static final template7Offering:Lcom/revenuecat/purchases/Offering;


# direct methods
.method static constructor <clinit>()V
    .locals 24

    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;

    invoke-direct {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;-><init>()V

    sput-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;

    .line 113
    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getMonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v1

    .line 112
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    .line 115
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v5

    .line 110
    new-instance v2, Lcom/revenuecat/purchases/Offering;

    const/16 v10, 0x60

    const/4 v11, 0x0

    const-string v3, "Template1"

    const-string v4, ""

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-direct/range {v2 .. v11}, Lcom/revenuecat/purchases/Offering;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/Offering$PaywallComponents;Ljava/net/URL;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v2, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->offeringWithNoPaywall:Lcom/revenuecat/purchases/Offering;

    .line 123
    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getMonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v1

    .line 122
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    .line 125
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v5

    .line 126
    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template1TestDataKt;->getTemplate1(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v7

    .line 120
    new-instance v2, Lcom/revenuecat/purchases/Offering;

    const-string v3, "Template1"

    const-string v4, ""

    invoke-direct/range {v2 .. v11}, Lcom/revenuecat/purchases/Offering;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/Offering$PaywallComponents;Ljava/net/URL;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v2, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template1Offering:Lcom/revenuecat/purchases/Offering;

    .line 133
    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getMonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v1

    .line 132
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    .line 135
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v5

    .line 136
    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template1TestDataKt;->getTemplate1(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v7

    .line 137
    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template1TestDataKt;->getTemplate1(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v1

    invoke-virtual {v1}, Lcom/revenuecat/purchases/paywalls/PaywallData;->getConfig()Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration;

    move-result-object v8

    const/16 v22, 0x1e3f

    const/16 v23, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-static/range {v8 .. v23}, Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration;->copy$default(Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration;Ljava/util/List;Ljava/lang/String;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$Images;Ljava/util/Map;ZZLjava/net/URL;Ljava/net/URL;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration$ColorInformation;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;ILjava/lang/Object;)Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration;

    move-result-object v9

    const/16 v16, 0xfd

    const/4 v8, 0x0

    const/4 v11, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    .line 136
    invoke-static/range {v7 .. v17}, Lcom/revenuecat/purchases/paywalls/PaywallData;->copy$default(Lcom/revenuecat/purchases/paywalls/PaywallData;Ljava/lang/String;Lcom/revenuecat/purchases/paywalls/PaywallData$Configuration;Ljava/net/URL;ILjava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;ILjava/lang/Object;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v7

    .line 130
    new-instance v2, Lcom/revenuecat/purchases/Offering;

    const/16 v10, 0x60

    const/4 v11, 0x0

    const-string v3, "Template1"

    const-string v4, ""

    const/4 v9, 0x0

    invoke-direct/range {v2 .. v11}, Lcom/revenuecat/purchases/Offering;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/Offering$PaywallComponents;Ljava/net/URL;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v2, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template1OfferingNoFooter:Lcom/revenuecat/purchases/Offering;

    const/4 v1, 0x4

    .line 149
    new-array v2, v1, [Lcom/revenuecat/purchases/Package;

    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getWeekly()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    const/4 v4, 0x0

    aput-object v3, v2, v4

    .line 150
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getMonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    const/4 v5, 0x1

    aput-object v3, v2, v5

    .line 151
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getAnnual()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    const/4 v6, 0x2

    aput-object v3, v2, v6

    .line 152
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getLifetime()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    const/4 v7, 0x3

    aput-object v3, v2, v7

    .line 148
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    .line 154
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v11

    .line 155
    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template2TestDataKt;->getTemplate2(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v13

    .line 146
    new-instance v8, Lcom/revenuecat/purchases/Offering;

    const/16 v16, 0x60

    const-string v9, "Template2"

    const-string v10, ""

    invoke-direct/range {v8 .. v17}, Lcom/revenuecat/purchases/Offering;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/Offering$PaywallComponents;Ljava/net/URL;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template2Offering:Lcom/revenuecat/purchases/Offering;

    .line 162
    sget-object v2, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getMonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v2

    .line 161
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    .line 164
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v11

    .line 165
    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template3TestDataKt;->getTemplate3(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v13

    .line 159
    new-instance v8, Lcom/revenuecat/purchases/Offering;

    const-string v9, "Template3"

    const-string v10, ""

    invoke-direct/range {v8 .. v17}, Lcom/revenuecat/purchases/Offering;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/Offering$PaywallComponents;Ljava/net/URL;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template3Offering:Lcom/revenuecat/purchases/Offering;

    .line 172
    new-array v2, v1, [Lcom/revenuecat/purchases/Package;

    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getMonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v4

    .line 173
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getSemester()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v5

    .line 174
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getAnnual()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v6

    .line 175
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getWeekly()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v7

    .line 171
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    .line 177
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v11

    .line 178
    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template4TestDataKt;->getTemplate4(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v13

    .line 169
    new-instance v8, Lcom/revenuecat/purchases/Offering;

    const-string v9, "Template4"

    const-string v10, ""

    invoke-direct/range {v8 .. v17}, Lcom/revenuecat/purchases/Offering;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/Offering$PaywallComponents;Ljava/net/URL;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template4Offering:Lcom/revenuecat/purchases/Offering;

    .line 185
    new-array v2, v6, [Lcom/revenuecat/purchases/Package;

    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getMonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v4

    .line 186
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getAnnual()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v5

    .line 184
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    .line 188
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v11

    .line 189
    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template5TestDataKt;->getTemplate5(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v13

    .line 182
    new-instance v8, Lcom/revenuecat/purchases/Offering;

    const-string v9, "Template5"

    const-string v10, ""

    invoke-direct/range {v8 .. v17}, Lcom/revenuecat/purchases/Offering;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/Offering$PaywallComponents;Ljava/net/URL;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template5Offering:Lcom/revenuecat/purchases/Offering;

    const/4 v2, 0x6

    .line 196
    new-array v3, v2, [Lcom/revenuecat/purchases/Package;

    sget-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v8}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getMonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v8

    aput-object v8, v3, v4

    .line 197
    sget-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v8}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getAnnual()Lcom/revenuecat/purchases/Package;

    move-result-object v8

    aput-object v8, v3, v5

    .line 198
    sget-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v8}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getBimonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v8

    aput-object v8, v3, v6

    .line 199
    sget-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v8}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getQuarterly()Lcom/revenuecat/purchases/Package;

    move-result-object v8

    aput-object v8, v3, v7

    .line 200
    sget-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v8}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getSemester()Lcom/revenuecat/purchases/Package;

    move-result-object v8

    aput-object v8, v3, v1

    .line 201
    sget-object v8, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v8}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getLifetime()Lcom/revenuecat/purchases/Package;

    move-result-object v8

    const/4 v9, 0x5

    aput-object v8, v3, v9

    .line 195
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v14

    .line 203
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v13

    .line 204
    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template7TestDataKt;->getTemplate7(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v15

    .line 193
    new-instance v10, Lcom/revenuecat/purchases/Offering;

    const/16 v18, 0x60

    const-string v11, "Template7"

    const-string v12, ""

    const/16 v16, 0x0

    invoke-direct/range {v10 .. v19}, Lcom/revenuecat/purchases/Offering;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/Offering$PaywallComponents;Ljava/net/URL;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v10, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template7Offering:Lcom/revenuecat/purchases/Offering;

    .line 211
    new-array v2, v2, [Lcom/revenuecat/purchases/Package;

    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getMonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v4

    .line 212
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getAnnual()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v5

    .line 213
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getBimonthly()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v6

    .line 214
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getQuarterly()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v7

    .line 215
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getSemester()Lcom/revenuecat/purchases/Package;

    move-result-object v3

    aput-object v3, v2, v1

    .line 216
    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;

    invoke-virtual {v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData$Packages;->getLifetime()Lcom/revenuecat/purchases/Package;

    move-result-object v1

    aput-object v1, v2, v9

    .line 210
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v14

    .line 218
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object v13

    .line 219
    invoke-static {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/templates/Template7CustomPackagesTestDataKt;->getTemplate7CustomPackages(Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;)Lcom/revenuecat/purchases/paywalls/PaywallData;

    move-result-object v15

    .line 208
    new-instance v10, Lcom/revenuecat/purchases/Offering;

    const-string v11, "Template7CustomPackage"

    const-string v12, ""

    invoke-direct/range {v10 .. v19}, Lcom/revenuecat/purchases/Offering;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/revenuecat/purchases/paywalls/PaywallData;Lcom/revenuecat/purchases/Offering$PaywallComponents;Ljava/net/URL;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v10, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template7CustomPackageOffering:Lcom/revenuecat/purchases/Offering;

    const/16 v0, 0x8

    sput v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 55
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getOfferingWithNoPaywall()Lcom/revenuecat/purchases/Offering;
    .locals 1

    .line 110
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->offeringWithNoPaywall:Lcom/revenuecat/purchases/Offering;

    return-object v0
.end method

.method public final getTemplate1Offering()Lcom/revenuecat/purchases/Offering;
    .locals 1

    .line 120
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template1Offering:Lcom/revenuecat/purchases/Offering;

    return-object v0
.end method

.method public final getTemplate1OfferingNoFooter()Lcom/revenuecat/purchases/Offering;
    .locals 1

    .line 130
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template1OfferingNoFooter:Lcom/revenuecat/purchases/Offering;

    return-object v0
.end method

.method public final getTemplate2Offering()Lcom/revenuecat/purchases/Offering;
    .locals 1

    .line 146
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template2Offering:Lcom/revenuecat/purchases/Offering;

    return-object v0
.end method

.method public final getTemplate3Offering()Lcom/revenuecat/purchases/Offering;
    .locals 1

    .line 159
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template3Offering:Lcom/revenuecat/purchases/Offering;

    return-object v0
.end method

.method public final getTemplate4Offering()Lcom/revenuecat/purchases/Offering;
    .locals 1

    .line 169
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template4Offering:Lcom/revenuecat/purchases/Offering;

    return-object v0
.end method

.method public final getTemplate5Offering()Lcom/revenuecat/purchases/Offering;
    .locals 1

    .line 182
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template5Offering:Lcom/revenuecat/purchases/Offering;

    return-object v0
.end method

.method public final getTemplate7CustomPackageOffering()Lcom/revenuecat/purchases/Offering;
    .locals 1

    .line 208
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template7CustomPackageOffering:Lcom/revenuecat/purchases/Offering;

    return-object v0
.end method

.method public final getTemplate7Offering()Lcom/revenuecat/purchases/Offering;
    .locals 1

    .line 193
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/testdata/TestData;->template7Offering:Lcom/revenuecat/purchases/Offering;

    return-object v0
.end method
