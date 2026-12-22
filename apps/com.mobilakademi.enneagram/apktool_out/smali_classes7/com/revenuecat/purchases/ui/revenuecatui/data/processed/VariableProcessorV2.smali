.class public final Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;
.super Ljava/lang/Object;
.source "VariableProcessorV2.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;,
        Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;,
        Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVariableProcessorV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VariableProcessorV2.kt\ncom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,692:1\n1317#2:693\n1318#2:698\n1557#3:694\n1628#3,3:695\n1611#3,9:699\n1863#3:708\n1864#3:710\n1620#3:711\n1797#3,3:712\n1#4:709\n1#4:715\n*S KotlinDebug\n*F\n+ 1 VariableProcessorV2.kt\ncom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2\n*L\n127#1:693\n127#1:698\n132#1:694\n132#1:695,3\n163#1:699,9\n163#1:708\n163#1:710\n163#1:711\n177#1:712,3\n163#1:709\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000e\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u00c0\u0002\u0018\u00002\u00020\u0001:\u0002{|B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J&\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u001e2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e06H\u0002J&\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020\u001e2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e06H\u0002Jj\u0010;\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u001e2\u000c\u0010<\u001a\u0008\u0012\u0004\u0012\u00020\u001e0=2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e062\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020JH\u0002JZ\u0010K\u001a\u00020\u001e2\u0006\u0010L\u001a\u00020\u001e2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e062\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020JJ\u0014\u0010M\u001a\u00020\r*\u00020\u00082\u0006\u0010N\u001a\u00020OH\u0002J\u001c\u0010P\u001a\u00020Q*\u00020R2\u0006\u00109\u001a\u00020\u001e2\u0006\u0010E\u001a\u00020\tH\u0002J\"\u0010S\u001a\u0004\u0018\u00010\u001e*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e062\u0006\u0010T\u001a\u00020\u0010H\u0002JR\u0010U\u001a\u0004\u0018\u00010\u001e*\u0002082\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e062\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020JH\u0002J\u001c\u0010V\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010W\u001a\u0002032\u0006\u0010X\u001a\u00020GH\u0002J\u001e\u0010Y\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0006\u0010X\u001a\u00020G2\u0006\u0010I\u001a\u00020JH\u0002J\"\u0010Z\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J\"\u0010[\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J/\u0010\\\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0006\u0010N\u001a\u00020O2\u0017\u0010]\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001e0^\u00a2\u0006\u0002\u0008_H\u0002J\"\u0010`\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J\"\u0010a\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J*\u0010b\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0006\u0010X\u001a\u00020G2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J*\u0010c\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0006\u0010X\u001a\u00020G2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002JC\u0010d\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e062\u0006\u0010N\u001a\u00020O2\u0017\u0010e\u001a\u0013\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020f0^\u00a2\u0006\u0002\u0008_H\u0002J*\u0010g\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0006\u0010X\u001a\u00020G2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J*\u0010h\u001a\u0004\u0018\u00010\u001e*\u00020\u00082\u0006\u0010X\u001a\u00020G2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J\"\u0010i\u001a\u0004\u0018\u00010\u001e*\u00020\t2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J\"\u0010j\u001a\u0004\u0018\u00010\u001e*\u00020\t2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J\"\u0010k\u001a\u0004\u0018\u00010\u001e*\u00020\t2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J\"\u0010l\u001a\u0004\u0018\u00010\u001e*\u00020\t2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002J\"\u0010m\u001a\u0004\u0018\u00010\u001e*\u00020D2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e06H\u0002JJ\u0010n\u001a\u00020\u001e*\u00020\u001e2<\u0010U\u001a8\u0012\u0013\u0012\u00110\u001e\u00a2\u0006\u000c\u0008p\u0012\u0008\u0008q\u0012\u0004\u0008\u0008(r\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001e0=\u00a2\u0006\u000c\u0008p\u0012\u0008\u0008q\u0012\u0004\u0008\u0008(s\u0012\u0004\u0012\u00020\u001e0oH\u0002J\u0014\u0010t\u001a\u00020Q*\u00020R2\u0006\u00109\u001a\u00020\u001eH\u0002J\u0014\u0010u\u001a\u00020Q*\u00020R2\u0006\u00104\u001a\u00020\u001eH\u0002J\u0014\u0010v\u001a\u00020Q*\u00020R2\u0006\u00109\u001a\u00020\u001eH\u0002J\u001c\u0010w\u001a\u00020Q*\u00020R2\u0006\u0010x\u001a\u00020\u001e2\u0006\u0010y\u001a\u00020\u001eH\u0002J\u001c\u0010z\u001a\u00020Q*\u00020R2\u0006\u0010x\u001a\u00020\u001e2\u0006\u0010y\u001a\u00020\u001eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u0008*\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0018\u0010\u000c\u001a\u00020\r*\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u000eR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0014R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0010*\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0012R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0010*\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0014R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0010*\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0014R\u001e\u0010\u0019\u001a\u00020\u0010*\u00020\u00138BX\u0082\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u0014R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001e*\u00020\u00088BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010 R\u001a\u0010!\u001a\u0004\u0018\u00010\u001e*\u00020\u00088BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010 R\u001a\u0010#\u001a\u0004\u0018\u00010\u001e*\u00020\u00088BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010 R\u001a\u0010%\u001a\u0004\u0018\u00010\u001e*\u00020\u00088BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010 R\u0018\u0010\'\u001a\u00020\u001e*\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008(\u0010)R\u0018\u0010*\u001a\u00020\u001e*\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010)R\u0018\u0010,\u001a\u00020\u001e*\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008-\u0010)R\u0018\u0010.\u001a\u00020\u001e*\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008/\u0010)R\u001a\u00100\u001a\u0004\u0018\u00010\u0008*\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00081\u0010\u000b\u00a8\u0006}"
    }
    d2 = {
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;",
        "",
        "()V",
        "PERCENT_SCALE",
        "",
        "regex",
        "Lkotlin/text/Regex;",
        "firstIntroOffer",
        "Lcom/revenuecat/purchases/models/PricingPhase;",
        "Lcom/revenuecat/purchases/Package;",
        "getFirstIntroOffer",
        "(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;",
        "isLifetime",
        "",
        "(Lcom/revenuecat/purchases/Package;)Z",
        "periodUnitAbbreviatedLocalizationKey",
        "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
        "getPeriodUnitAbbreviatedLocalizationKey",
        "(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
        "Lcom/revenuecat/purchases/models/Period;",
        "(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
        "periodUnitLocalizationKey",
        "getPeriodUnitLocalizationKey",
        "periodValueWithUnitAbbreviatedLocalizationKey",
        "getPeriodValueWithUnitAbbreviatedLocalizationKey",
        "periodValueWithUnitLocalizationKey",
        "getPeriodValueWithUnitLocalizationKey$annotations",
        "(Lcom/revenuecat/purchases/models/Period;)V",
        "getPeriodValueWithUnitLocalizationKey",
        "productOfferPeriodInDays",
        "",
        "getProductOfferPeriodInDays",
        "(Lcom/revenuecat/purchases/models/PricingPhase;)Ljava/lang/String;",
        "productOfferPeriodInMonths",
        "getProductOfferPeriodInMonths",
        "productOfferPeriodInWeeks",
        "getProductOfferPeriodInWeeks",
        "productOfferPeriodInYears",
        "getProductOfferPeriodInYears",
        "roundedValueInDays",
        "getRoundedValueInDays",
        "(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;",
        "roundedValueInMonths",
        "getRoundedValueInMonths",
        "roundedValueInWeeks",
        "getRoundedValueInWeeks",
        "roundedValueInYears",
        "getRoundedValueInYears",
        "secondIntroOffer",
        "getSecondIntroOffer",
        "findFunction",
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;",
        "functionIdentifier",
        "functionCompatibilityMap",
        "",
        "findVariable",
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;",
        "variableIdentifier",
        "variableCompatibilityMap",
        "getVariableValue",
        "functionIdentifiers",
        "",
        "localizedVariableKeys",
        "variableConfig",
        "Lcom/revenuecat/purchases/UiConfig$VariableConfig;",
        "variableDataProvider",
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;",
        "packageContext",
        "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;",
        "rcPackage",
        "currencyLocale",
        "Ljava/util/Locale;",
        "dateLocale",
        "date",
        "Ljava/util/Date;",
        "processVariables",
        "template",
        "canDisplay",
        "unit",
        "Lcom/revenuecat/purchases/models/Period$Unit;",
        "failedToGetValue",
        "",
        "Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;",
        "getStringOrLogError",
        "key",
        "getValue",
        "processFunction",
        "function",
        "locale",
        "productOfferEndDate",
        "productOfferPeriod",
        "productOfferPeriodAbbreviated",
        "productOfferPeriodInPeriodUnit",
        "calculateValue",
        "Lkotlin/Function1;",
        "Lkotlin/ExtensionFunctionType;",
        "productOfferPeriodWithUnit",
        "productOfferPrice",
        "productOfferPricePerDay",
        "productOfferPricePerMonth",
        "productOfferPricePerPeriod",
        "calculatePrice",
        "Lcom/revenuecat/purchases/models/Price;",
        "productOfferPricePerWeek",
        "productOfferPricePerYear",
        "productPeriod",
        "productPeriodAbbreviated",
        "productPeriodWithUnit",
        "productPeriodly",
        "relativeDiscount",
        "replaceVariablesWithValues",
        "Lkotlin/Function2;",
        "Lkotlin/ParameterName;",
        "name",
        "variable",
        "functions",
        "unknownVariable",
        "unsupportedFunctionWithoutFallback",
        "unsupportedVariableWithoutFallback",
        "usingFallbackFunction",
        "original",
        "fallback",
        "usingFallbackVariable",
        "Function",
        "Variable",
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

.field public static final INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

.field private static final PERCENT_SCALE:F = 100.0f

.field private static final regex:Lkotlin/text/Regex;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;-><init>()V

    sput-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    .line 91
    new-instance v0, Lkotlin/text/Regex;

    const-string v1, "\\{\\{\\s*(.*?)\\s*\\}\\}"

    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->regex:Lkotlin/text/Regex;

    const/16 v0, 0x8

    sput v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$getRoundedValueInDays(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;
    .locals 0

    .line 19
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getRoundedValueInDays(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getRoundedValueInMonths(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;
    .locals 0

    .line 19
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getRoundedValueInMonths(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getRoundedValueInWeeks(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;
    .locals 0

    .line 19
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getRoundedValueInWeeks(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getRoundedValueInYears(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;
    .locals 0

    .line 19
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getRoundedValueInYears(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getVariableValue(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcom/revenuecat/purchases/UiConfig$VariableConfig;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Ljava/util/Locale;Ljava/util/Date;)Ljava/lang/String;
    .locals 0

    .line 19
    invoke-direct/range {p0 .. p10}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getVariableValue(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcom/revenuecat/purchases/UiConfig$VariableConfig;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Ljava/util/Locale;Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final canDisplay(Lcom/revenuecat/purchases/models/PricingPhase;Lcom/revenuecat/purchases/models/Period$Unit;)Z
    .locals 0

    .line 690
    invoke-virtual {p2}, Lcom/revenuecat/purchases/models/Period$Unit;->ordinal()I

    move-result p2

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/PricingPhase;->getBillingPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object p1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period$Unit;->ordinal()I

    move-result p1

    if-gt p2, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private final failedToGetValue(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;Lcom/revenuecat/purchases/Package;)V
    .locals 2

    .line 235
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Could not process value for variable \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\' for package \'"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    invoke-virtual {p3}, Lcom/revenuecat/purchases/Package;->getIdentifier()Ljava/lang/String;

    move-result-object p2

    .line 235
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    const-string p2, "\'. Please check that the product for that package matches the requirements for that variable. Defaulting to empty string."

    .line 235
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 234
    invoke-virtual {p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->w(Ljava/lang/String;)V

    return-void
.end method

.method private final findFunction(Ljava/lang/String;Ljava/util/Map;)Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;"
        }
    .end annotation

    .line 213
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;->Companion:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function$Companion;

    invoke-virtual {v0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function$Companion;->valueOfIdentifier(Ljava/lang/String;)Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 217
    :cond_0
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 219
    invoke-direct {p0, v0, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->findFunction(Ljava/lang/String;Ljava/util/Map;)Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;

    move-result-object p2

    if-eqz p2, :cond_1

    .line 221
    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    sget-object v2, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;

    invoke-direct {v1, v2, p1, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->usingFallbackFunction(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;Ljava/lang/String;)V

    return-object p2

    :cond_1
    return-object v1

    .line 224
    :cond_2
    sget-object p2, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;

    invoke-direct {p0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->unsupportedFunctionWithoutFallback(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;)V

    return-object v1
.end method

.method private final findVariable(Ljava/lang/String;Ljava/util/Map;)Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;"
        }
    .end annotation

    .line 195
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;->Companion:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable$Companion;

    invoke-virtual {v0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable$Companion;->valueOfIdentifier(Ljava/lang/String;)Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 199
    :cond_0
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 201
    invoke-direct {p0, v0, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->findVariable(Ljava/lang/String;Ljava/util/Map;)Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;

    move-result-object p2

    if-eqz p2, :cond_1

    .line 203
    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    sget-object v2, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;

    invoke-direct {v1, v2, p1, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->usingFallbackVariable(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;Ljava/lang/String;)V

    return-object p2

    :cond_1
    return-object v1

    .line 206
    :cond_2
    sget-object p2, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;

    invoke-direct {p0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->unsupportedVariableWithoutFallback(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;)V

    return-object v1
.end method

.method private final getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;
    .locals 1

    .line 590
    invoke-virtual {p1}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getDefaultOption()Lcom/revenuecat/purchases/models/SubscriptionOption;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/SubscriptionOption;->getFreePhase()Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/SubscriptionOption;->getIntroPhase()Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private final getPeriodUnitAbbreviatedLocalizationKey(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;
    .locals 1

    .line 602
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 603
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->LIFETIME:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 605
    :cond_0
    invoke-virtual {p1}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodUnitAbbreviatedLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private final getPeriodUnitAbbreviatedLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;
    .locals 1

    .line 618
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object p1

    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$WhenMappings;->$EnumSwitchMapping$2:[I

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period$Unit;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_4

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    const/4 v0, 0x3

    if-eq p1, v0, :cond_2

    const/4 v0, 0x4

    if-eq p1, v0, :cond_1

    const/4 v0, 0x5

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 623
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 622
    :cond_1
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->YEAR_SHORT:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 621
    :cond_2
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->MONTH_SHORT:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 620
    :cond_3
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->WEEK_SHORT:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 619
    :cond_4
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->DAY_SHORT:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1
.end method

.method private final getPeriodUnitLocalizationKey(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;
    .locals 1

    .line 599
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->LIFETIME:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    :cond_0
    invoke-virtual {p1}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodUnitLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private final getPeriodUnitLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;
    .locals 1

    .line 609
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object p1

    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$WhenMappings;->$EnumSwitchMapping$2:[I

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period$Unit;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_4

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    const/4 v0, 0x3

    if-eq p1, v0, :cond_2

    const/4 v0, 0x4

    if-eq p1, v0, :cond_1

    const/4 v0, 0x5

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 614
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 613
    :cond_1
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->YEAR:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 612
    :cond_2
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->MONTH:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 611
    :cond_3
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->WEEK:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 610
    :cond_4
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->DAY:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1
.end method

.method private final getPeriodValueWithUnitAbbreviatedLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;
    .locals 1

    .line 669
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object p1

    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$WhenMappings;->$EnumSwitchMapping$2:[I

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period$Unit;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_4

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    const/4 v0, 0x3

    if-eq p1, v0, :cond_2

    const/4 v0, 0x4

    if-eq p1, v0, :cond_1

    const/4 v0, 0x5

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 674
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 673
    :cond_1
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_YEARS_SHORT:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 672
    :cond_2
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_MONTHS_SHORT:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 671
    :cond_3
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_WEEKS_SHORT:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 670
    :cond_4
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_DAYS_SHORT:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1
.end method

.method private final getPeriodValueWithUnitLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;
    .locals 4

    .line 630
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->DAY:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_0

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_DAY_ZERO:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 631
    :cond_0
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->WEEK:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_1

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_WEEK_ZERO:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 632
    :cond_1
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->MONTH:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_2

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_MONTH_ZERO:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 633
    :cond_2
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->YEAR:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_3

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_YEAR_ZERO:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 636
    :cond_3
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_4

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v2, Lcom/revenuecat/purchases/models/Period$Unit;->DAY:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v2, :cond_4

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_DAY_ONE:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 637
    :cond_4
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-ne v0, v1, :cond_5

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v2, Lcom/revenuecat/purchases/models/Period$Unit;->WEEK:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v2, :cond_5

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_WEEK_ONE:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 638
    :cond_5
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-ne v0, v1, :cond_6

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v2, Lcom/revenuecat/purchases/models/Period$Unit;->MONTH:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v2, :cond_6

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_MONTH_ONE:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 639
    :cond_6
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-ne v0, v1, :cond_7

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->YEAR:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_7

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_YEAR_ONE:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 642
    :cond_7
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_8

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v2, Lcom/revenuecat/purchases/models/Period$Unit;->DAY:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v2, :cond_8

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_DAY_TWO:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 643
    :cond_8
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-ne v0, v1, :cond_9

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v2, Lcom/revenuecat/purchases/models/Period$Unit;->WEEK:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v2, :cond_9

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_WEEK_TWO:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 644
    :cond_9
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-ne v0, v1, :cond_a

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v2, Lcom/revenuecat/purchases/models/Period$Unit;->MONTH:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v2, :cond_a

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_MONTH_TWO:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 645
    :cond_a
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-ne v0, v1, :cond_b

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->YEAR:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_b

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_YEAR_TWO:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 648
    :cond_b
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    const/4 v1, 0x3

    const/4 v2, 0x5

    if-gt v1, v0, :cond_c

    if-ge v0, v2, :cond_c

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v3, Lcom/revenuecat/purchases/models/Period$Unit;->DAY:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v3, :cond_c

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_DAY_FEW:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 649
    :cond_c
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-gt v1, v0, :cond_d

    if-ge v0, v2, :cond_d

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v3, Lcom/revenuecat/purchases/models/Period$Unit;->WEEK:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v3, :cond_d

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_WEEK_FEW:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 650
    :cond_d
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-gt v1, v0, :cond_e

    if-ge v0, v2, :cond_e

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v3, Lcom/revenuecat/purchases/models/Period$Unit;->MONTH:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v3, :cond_e

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_MONTH_FEW:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 651
    :cond_e
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-gt v1, v0, :cond_f

    if-ge v0, v2, :cond_f

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->YEAR:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_f

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_YEAR_FEW:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 654
    :cond_f
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    const/16 v1, 0xb

    if-gt v2, v0, :cond_10

    if-ge v0, v1, :cond_10

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v3, Lcom/revenuecat/purchases/models/Period$Unit;->DAY:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v3, :cond_10

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_DAY_MANY:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 655
    :cond_10
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-gt v2, v0, :cond_11

    if-ge v0, v1, :cond_11

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v3, Lcom/revenuecat/purchases/models/Period$Unit;->WEEK:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v3, :cond_11

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_WEEK_MANY:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 656
    :cond_11
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-gt v2, v0, :cond_12

    if-ge v0, v1, :cond_12

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v3, Lcom/revenuecat/purchases/models/Period$Unit;->MONTH:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v3, :cond_12

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_MONTH_MANY:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 657
    :cond_12
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v0

    if-gt v2, v0, :cond_13

    if-ge v0, v1, :cond_13

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->YEAR:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_13

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_YEAR_MANY:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 660
    :cond_13
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->DAY:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_14

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_DAY_OTHER:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 661
    :cond_14
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->WEEK:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_15

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_WEEK_OTHER:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 662
    :cond_15
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/models/Period$Unit;->MONTH:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne v0, v1, :cond_16

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_MONTH_OTHER:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 663
    :cond_16
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object p1

    sget-object v0, Lcom/revenuecat/purchases/models/Period$Unit;->YEAR:Lcom/revenuecat/purchases/models/Period$Unit;

    if-ne p1, v0, :cond_17

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_YEAR_OTHER:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1

    .line 665
    :cond_17
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->NUM_DAY_OTHER:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    return-object p1
.end method

.method private static synthetic getPeriodValueWithUnitLocalizationKey$annotations(Lcom/revenuecat/purchases/models/Period;)V
    .locals 0

    return-void
.end method

.method private final getProductOfferPeriodInDays(Lcom/revenuecat/purchases/models/PricingPhase;)Ljava/lang/String;
    .locals 2

    .line 554
    sget-object v0, Lcom/revenuecat/purchases/models/Period$Unit;->DAY:Lcom/revenuecat/purchases/models/Period$Unit;

    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPeriodInDays$1;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPeriodInDays$1;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPeriodInPeriodUnit(Lcom/revenuecat/purchases/models/PricingPhase;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getProductOfferPeriodInMonths(Lcom/revenuecat/purchases/models/PricingPhase;)Ljava/lang/String;
    .locals 2

    .line 560
    sget-object v0, Lcom/revenuecat/purchases/models/Period$Unit;->MONTH:Lcom/revenuecat/purchases/models/Period$Unit;

    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPeriodInMonths$1;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPeriodInMonths$1;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPeriodInPeriodUnit(Lcom/revenuecat/purchases/models/PricingPhase;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getProductOfferPeriodInWeeks(Lcom/revenuecat/purchases/models/PricingPhase;)Ljava/lang/String;
    .locals 2

    .line 557
    sget-object v0, Lcom/revenuecat/purchases/models/Period$Unit;->WEEK:Lcom/revenuecat/purchases/models/Period$Unit;

    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPeriodInWeeks$1;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPeriodInWeeks$1;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPeriodInPeriodUnit(Lcom/revenuecat/purchases/models/PricingPhase;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getProductOfferPeriodInYears(Lcom/revenuecat/purchases/models/PricingPhase;)Ljava/lang/String;
    .locals 2

    .line 563
    sget-object v0, Lcom/revenuecat/purchases/models/Period$Unit;->YEAR:Lcom/revenuecat/purchases/models/Period$Unit;

    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPeriodInYears$1;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPeriodInYears$1;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPeriodInPeriodUnit(Lcom/revenuecat/purchases/models/PricingPhase;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getRoundedValueInDays(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;
    .locals 2

    .line 678
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValueInDays()D

    move-result-wide v0

    invoke-static {v0, v1}, Lkotlin/math/MathKt;->roundToInt(D)I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getRoundedValueInMonths(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;
    .locals 2

    .line 684
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValueInMonths()D

    move-result-wide v0

    invoke-static {v0, v1}, Lkotlin/math/MathKt;->roundToInt(D)I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getRoundedValueInWeeks(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;
    .locals 2

    .line 681
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValueInWeeks()D

    move-result-wide v0

    invoke-static {v0, v1}, Lkotlin/math/MathKt;->roundToInt(D)I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getRoundedValueInYears(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;
    .locals 2

    .line 687
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValueInYears()D

    move-result-wide v0

    invoke-static {v0, v1}, Lkotlin/math/MathKt;->roundToInt(D)I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getSecondIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;
    .locals 2

    .line 593
    invoke-virtual {p1}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getDefaultOption()Lcom/revenuecat/purchases/models/SubscriptionOption;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/SubscriptionOption;->getFreePhase()Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/SubscriptionOption;->getIntroPhase()Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method private final getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 420
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_0

    .line 421
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Could not find localized string for variable key: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->e(Ljava/lang/String;)V

    :cond_0
    return-object p1
.end method

.method private final getValue(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;Ljava/util/Map;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Ljava/util/Locale;Ljava/util/Date;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;",
            "Lcom/revenuecat/purchases/Package;",
            "Ljava/util/Locale;",
            "Ljava/util/Locale;",
            "Ljava/util/Date;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 272
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/16 v0, 0x2f

    const/4 v1, 0x0

    packed-switch p1, :pswitch_data_0

    .line 408
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_0
    invoke-virtual {p5}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getName()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 406
    :pswitch_1
    invoke-direct {p0, p4, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->relativeDiscount(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 404
    :pswitch_2
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getSecondIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-direct {p0, p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPeriodAbbreviated(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v1

    .line 402
    :pswitch_3
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getSecondIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-direct {p0, p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPeriod(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v1

    .line 401
    :pswitch_4
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getSecondIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-direct {p0, p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPrice(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    return-object v1

    .line 400
    :pswitch_5
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-direct {p0, p1, p7, p8}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferEndDate(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Date;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_3
    return-object v1

    .line 398
    :pswitch_6
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-direct {p0, p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPeriodWithUnit(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_4
    return-object v1

    .line 396
    :pswitch_7
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getProductOfferPeriodInYears(Lcom/revenuecat/purchases/models/PricingPhase;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_5
    return-object v1

    .line 395
    :pswitch_8
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getProductOfferPeriodInMonths(Lcom/revenuecat/purchases/models/PricingPhase;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_6
    return-object v1

    .line 394
    :pswitch_9
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getProductOfferPeriodInWeeks(Lcom/revenuecat/purchases/models/PricingPhase;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_7
    return-object v1

    .line 393
    :pswitch_a
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getProductOfferPeriodInDays(Lcom/revenuecat/purchases/models/PricingPhase;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_8
    return-object v1

    .line 391
    :pswitch_b
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-direct {p0, p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPeriodAbbreviated(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_9
    return-object v1

    .line 389
    :pswitch_c
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_a

    invoke-direct {p0, p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPeriod(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_a
    return-object v1

    .line 387
    :pswitch_d
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-direct {p0, p1, p6, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPricePerYear(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_b
    return-object v1

    .line 384
    :pswitch_e
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_c

    invoke-direct {p0, p1, p6, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPricePerMonth(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_c
    return-object v1

    .line 381
    :pswitch_f
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_d

    invoke-direct {p0, p1, p6, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPricePerWeek(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_d
    return-object v1

    .line 378
    :pswitch_10
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_e

    invoke-direct {p0, p1, p6, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPricePerDay(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_e
    return-object v1

    .line 376
    :pswitch_11
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getFirstIntroOffer(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/models/PricingPhase;

    move-result-object p1

    if-eqz p1, :cond_f

    invoke-direct {p0, p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPrice(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_f
    return-object v1

    .line 375
    :pswitch_12
    invoke-direct {p0, p5, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productPeriodWithUnit(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 374
    :pswitch_13
    invoke-virtual {p5}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    if-eqz p1, :cond_10

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getRoundedValueInYears(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_10
    return-object v1

    .line 373
    :pswitch_14
    invoke-virtual {p5}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    if-eqz p1, :cond_11

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getRoundedValueInMonths(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_11
    return-object v1

    .line 372
    :pswitch_15
    invoke-virtual {p5}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    if-eqz p1, :cond_12

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getRoundedValueInWeeks(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_12
    return-object v1

    .line 371
    :pswitch_16
    invoke-virtual {p5}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    if-eqz p1, :cond_13

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getRoundedValueInDays(Lcom/revenuecat/purchases/models/Period;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_13
    return-object v1

    .line 370
    :pswitch_17
    invoke-direct {p0, p5, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productPeriodAbbreviated(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 369
    :pswitch_18
    invoke-direct {p0, p5, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productPeriod(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 356
    :pswitch_19
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result p1

    if-eqz p1, :cond_14

    .line 359
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 356
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPrice(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 365
    :cond_14
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 362
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPricePerYear(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 342
    :pswitch_1a
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result p1

    if-eqz p1, :cond_15

    .line 345
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 342
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPrice(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 351
    :cond_15
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 348
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPricePerMonth(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 328
    :pswitch_1b
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result p1

    if-eqz p1, :cond_16

    .line 331
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 328
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPrice(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 337
    :cond_16
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 334
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPricePerWeek(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 314
    :pswitch_1c
    invoke-direct {p0, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result p1

    if-eqz p1, :cond_17

    .line 317
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 314
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPrice(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 323
    :cond_17
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 320
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPricePerDay(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 303
    :pswitch_1d
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 300
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPrice(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    .line 305
    sget-object p3, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {p3, p5, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productPeriodAbbreviated(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p2

    .line 307
    invoke-direct {p3, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result p3

    if-eqz p3, :cond_18

    return-object p1

    :cond_18
    if-eqz p2, :cond_19

    .line 308
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_19
    return-object v1

    .line 290
    :pswitch_1e
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 287
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPrice(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    .line 292
    sget-object p3, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {p3, p5, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productPeriod(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p2

    .line 294
    invoke-direct {p3, p5}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result p3

    if-eqz p3, :cond_1a

    return-object p1

    :cond_1a
    if-eqz p2, :cond_1b

    .line 295
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1b
    return-object v1

    .line 284
    :pswitch_1f
    invoke-virtual {p4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getShowZeroDecimalPlacePrices()Z

    move-result p1

    .line 281
    invoke-virtual {p3, p5, p6, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;->localizedPrice(Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 279
    :pswitch_20
    invoke-direct {p0, p5, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productPeriodly(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 276
    :pswitch_21
    invoke-virtual {p5}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getPrice()Lcom/revenuecat/purchases/models/Price;

    move-result-object p1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Price;->getCurrencyCode()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Currency;->getInstance(Ljava/lang/String;)Ljava/util/Currency;

    move-result-object p1

    .line 277
    invoke-virtual {p1, p6}, Ljava/util/Currency;->getSymbol(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 273
    :pswitch_22
    invoke-virtual {p5}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getPrice()Lcom/revenuecat/purchases/models/Price;

    move-result-object p1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Price;->getCurrencyCode()Ljava/lang/String;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final getVariableValue(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcom/revenuecat/purchases/UiConfig$VariableConfig;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Ljava/util/Locale;Ljava/util/Date;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/revenuecat/purchases/UiConfig$VariableConfig;",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;",
            "Lcom/revenuecat/purchases/Package;",
            "Ljava/util/Locale;",
            "Ljava/util/Locale;",
            "Ljava/util/Date;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 162
    invoke-virtual {p4}, Lcom/revenuecat/purchases/UiConfig$VariableConfig;->getVariableCompatibilityMap()Ljava/util/Map;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->findVariable(Ljava/lang/String;Ljava/util/Map;)Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;

    move-result-object v0

    .line 163
    check-cast p2, Ljava/lang/Iterable;

    .line 699
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    check-cast v1, Ljava/util/Collection;

    .line 708
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 707
    check-cast v2, Ljava/lang/String;

    .line 163
    sget-object v3, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-virtual {p4}, Lcom/revenuecat/purchases/UiConfig$VariableConfig;->getFunctionCompatibilityMap()Ljava/util/Map;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->findFunction(Ljava/lang/String;Ljava/util/Map;)Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 707
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 711
    :cond_1
    check-cast v1, Ljava/util/List;

    .line 164
    const-string v2, ""

    if-nez v0, :cond_2

    .line 165
    sget-object p2, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;

    invoke-direct {p0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->unknownVariable(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;)V

    return-object v2

    :cond_2
    move-object p2, p0

    move-object p4, p3

    move-object p3, v0

    .line 168
    invoke-direct/range {p2 .. p10}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getValue(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Variable;Ljava/util/Map;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Ljava/util/Locale;Ljava/util/Date;)Ljava/lang/String;

    move-result-object p3

    if-eqz p3, :cond_3

    .line 177
    check-cast v1, Ljava/lang/Iterable;

    .line 713
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p4

    :goto_1
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    move-result p5

    if-eqz p5, :cond_4

    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;

    .line 178
    sget-object p6, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {p6, p3, p5, p8}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->processFunction(Ljava/lang/String;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p3

    goto :goto_1

    :cond_3
    const/4 p3, 0x0

    :cond_4
    if-eqz p3, :cond_5

    return-object p3

    .line 185
    :cond_5
    sget-object p3, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;

    invoke-direct {p0, p3, p1, p7}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->failedToGetValue(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;Lcom/revenuecat/purchases/Package;)V

    return-object v2
.end method

.method private final isLifetime(Lcom/revenuecat/purchases/Package;)Z
    .locals 1

    .line 596
    invoke-virtual {p1}, Lcom/revenuecat/purchases/Package;->getPackageType()Lcom/revenuecat/purchases/PackageType;

    move-result-object p1

    sget-object v0, Lcom/revenuecat/purchases/PackageType;->LIFETIME:Lcom/revenuecat/purchases/PackageType;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private final processFunction(Ljava/lang/String;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;Ljava/util/Locale;)Ljava/lang/String;
    .locals 3

    .line 411
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$WhenMappings;->$EnumSwitchMapping$1:[I

    invoke-virtual {p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$Function;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_4

    const/4 v1, 0x2

    if-eq p2, v1, :cond_3

    const/4 v1, 0x3

    if-ne p2, v1, :cond_2

    .line 415
    move-object p2, p1

    check-cast p2, Ljava/lang/CharSequence;

    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result p2

    if-lez p2, :cond_1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    invoke-static {v1}, Ljava/lang/Character;->isLowerCase(C)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {v1, p3}, Lkotlin/text/CharsKt;->titlecase(CLjava/util/Locale;)Ljava/lang/String;

    move-result-object p3

    goto :goto_0

    :cond_0
    invoke-static {v1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object p3

    :goto_0
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    const-string/jumbo p3, "substring(...)"

    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_1
    return-object p1

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 413
    :cond_3
    sget-object p2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, p2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string/jumbo p2, "toUpperCase(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    .line 412
    :cond_4
    sget-object p2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, p2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string/jumbo p2, "toLowerCase(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method private final productOfferEndDate(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Date;)Ljava/lang/String;
    .locals 3

    .line 573
    invoke-static {p2}, Ljava/util/Calendar;->getInstance(Ljava/util/Locale;)Ljava/util/Calendar;

    move-result-object v0

    .line 574
    invoke-virtual {v0, p3}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 575
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/PricingPhase;->getBillingPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValueInDays()D

    move-result-wide v1

    invoke-static {v1, v2}, Lkotlin/math/MathKt;->roundToInt(D)I

    move-result p1

    const/4 p3, 0x6

    invoke-virtual {v0, p3, p1}, Ljava/util/Calendar;->add(II)V

    .line 576
    invoke-virtual {v0}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    move-result-object p1

    const/4 p3, 0x1

    .line 578
    invoke-static {p3, p2}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    move-result-object p2

    .line 579
    invoke-virtual {p2, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final productOfferPeriod(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 537
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/PricingPhase;->getBillingPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodUnitLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 538
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {v0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private final productOfferPeriodAbbreviated(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 543
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/PricingPhase;->getBillingPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodUnitAbbreviatedLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 544
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {v0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private final productOfferPeriodInPeriodUnit(Lcom/revenuecat/purchases/models/PricingPhase;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Lcom/revenuecat/purchases/models/Period$Unit;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/revenuecat/purchases/models/Period;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 551
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {v0, p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->canDisplay(Lcom/revenuecat/purchases/models/PricingPhase;Lcom/revenuecat/purchases/models/Period$Unit;)Z

    move-result p2

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/PricingPhase;->getBillingPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1

    :cond_1
    return-object v0
.end method

.method private final productOfferPeriodWithUnit(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 569
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/PricingPhase;->getBillingPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodValueWithUnitLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object v0

    invoke-direct {p0, p2, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 570
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/PricingPhase;->getBillingPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "format(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private final productOfferPrice(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 490
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/PricingPhase;->getPrice()Lcom/revenuecat/purchases/models/Price;

    move-result-object v0

    invoke-virtual {v0}, Lcom/revenuecat/purchases/models/Price;->getAmountMicros()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    .line 491
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->FREE_PRICE:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    invoke-direct {p0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 493
    :cond_0
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/PricingPhase;->getPrice()Lcom/revenuecat/purchases/models/Price;

    move-result-object p1

    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Price;->getFormatted()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final productOfferPricePerDay(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Ljava/util/Locale;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 500
    sget-object v0, Lcom/revenuecat/purchases/models/Period$Unit;->DAY:Lcom/revenuecat/purchases/models/Period$Unit;

    new-instance v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPricePerDay$1;

    invoke-direct {v1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPricePerDay$1;-><init>(Ljava/util/Locale;)V

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, p3, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPricePerPeriod(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final productOfferPricePerMonth(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Ljava/util/Locale;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 512
    sget-object v0, Lcom/revenuecat/purchases/models/Period$Unit;->MONTH:Lcom/revenuecat/purchases/models/Period$Unit;

    new-instance v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPricePerMonth$1;

    invoke-direct {v1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPricePerMonth$1;-><init>(Ljava/util/Locale;)V

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, p3, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPricePerPeriod(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final productOfferPricePerPeriod(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/revenuecat/purchases/models/Period$Unit;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Lcom/revenuecat/purchases/models/Price;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 525
    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {v0, p1, p3}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->canDisplay(Lcom/revenuecat/purchases/models/PricingPhase;Lcom/revenuecat/purchases/models/Period$Unit;)Z

    move-result p3

    const/4 v1, 0x0

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    .line 526
    invoke-interface {p4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/revenuecat/purchases/models/Price;

    if-eqz p1, :cond_2

    .line 528
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Price;->getAmountMicros()J

    move-result-wide p3

    const-wide/16 v1, 0x0

    cmp-long p3, p3, v1

    if-nez p3, :cond_1

    .line 529
    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->FREE_PRICE:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    invoke-direct {v0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 531
    :cond_1
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Price;->getFormatted()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    return-object v1
.end method

.method private final productOfferPricePerWeek(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Ljava/util/Locale;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 506
    sget-object v0, Lcom/revenuecat/purchases/models/Period$Unit;->WEEK:Lcom/revenuecat/purchases/models/Period$Unit;

    new-instance v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPricePerWeek$1;

    invoke-direct {v1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPricePerWeek$1;-><init>(Ljava/util/Locale;)V

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, p3, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPricePerPeriod(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final productOfferPricePerYear(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/models/PricingPhase;",
            "Ljava/util/Locale;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 518
    sget-object v0, Lcom/revenuecat/purchases/models/Period$Unit;->YEAR:Lcom/revenuecat/purchases/models/Period$Unit;

    new-instance v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPricePerYear$1;

    invoke-direct {v1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$productOfferPricePerYear$1;-><init>(Ljava/util/Locale;)V

    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-direct {p0, p1, p3, v0, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->productOfferPricePerPeriod(Lcom/revenuecat/purchases/models/PricingPhase;Ljava/util/Map;Lcom/revenuecat/purchases/models/Period$Unit;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final productPeriod(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/Package;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 446
    invoke-virtual {p1}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object v0

    invoke-interface {v0}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object v0

    .line 449
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->LIFETIME:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    invoke-direct {p0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 v1, 0x0

    if-nez v0, :cond_1

    return-object v1

    .line 451
    :cond_1
    invoke-virtual {v0}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_3

    .line 453
    invoke-direct {p0, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodValueWithUnitLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object p1

    invoke-direct {p0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 454
    invoke-virtual {v0}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-static {p2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "format(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_2
    return-object v1

    .line 455
    :cond_3
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodUnitLocalizationKey(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object p1

    if-eqz p1, :cond_4

    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {v0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_4
    return-object v1
.end method

.method private final productPeriodAbbreviated(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/Package;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 462
    invoke-virtual {p1}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object v0

    invoke-interface {v0}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object v0

    .line 465
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->LIFETIME:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    invoke-direct {p0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 v1, 0x0

    if-nez v0, :cond_1

    return-object v1

    .line 467
    :cond_1
    invoke-virtual {v0}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_3

    invoke-direct {p0, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodValueWithUnitAbbreviatedLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 468
    sget-object v2, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {v2, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {v0}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-static {p2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "format(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_2
    return-object v1

    .line 471
    :cond_3
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodUnitAbbreviatedLocalizationKey(Lcom/revenuecat/purchases/Package;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object p1

    if-eqz p1, :cond_4

    sget-object v0, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {v0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_4
    return-object v1
.end method

.method private final productPeriodWithUnit(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/Package;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 479
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->LIFETIME:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    invoke-direct {p0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 480
    :cond_0
    invoke-virtual {p1}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object p1

    invoke-interface {p1}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    .line 482
    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {v1, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodValueWithUnitLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object v2

    invoke-direct {v1, p2, v2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_1

    .line 483
    invoke-virtual {p1}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "format(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_1
    return-object v0
.end method

.method private final productPeriodly(Lcom/revenuecat/purchases/Package;Ljava/util/Map;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/Package;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 425
    invoke-virtual {p1}, Lcom/revenuecat/purchases/Package;->getProduct()Lcom/revenuecat/purchases/models/StoreProduct;

    move-result-object v0

    invoke-interface {v0}, Lcom/revenuecat/purchases/models/StoreProduct;->getPeriod()Lcom/revenuecat/purchases/models/Period;

    move-result-object v0

    .line 428
    invoke-direct {p0, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->isLifetime(Lcom/revenuecat/purchases/Package;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->LIFETIME:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    invoke-direct {p0, p2, p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    if-nez v0, :cond_1

    return-object p1

    .line 430
    :cond_1
    invoke-virtual {v0}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result v1

    const/4 v2, 0x1

    if-le v1, v2, :cond_3

    .line 432
    invoke-direct {p0, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getPeriodValueWithUnitLocalizationKey(Lcom/revenuecat/purchases/models/Period;)Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    move-result-object v1

    invoke-direct {p0, p2, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_2

    .line 433
    invoke-virtual {v0}, Lcom/revenuecat/purchases/models/Period;->getValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "format(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_2
    return-object p1

    .line 435
    :cond_3
    invoke-virtual {v0}, Lcom/revenuecat/purchases/models/Period;->getUnit()Lcom/revenuecat/purchases/models/Period$Unit;

    move-result-object v0

    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$WhenMappings;->$EnumSwitchMapping$2:[I

    invoke-virtual {v0}, Lcom/revenuecat/purchases/models/Period$Unit;->ordinal()I

    move-result v0

    aget v0, v1, v0

    if-eq v0, v2, :cond_8

    const/4 v1, 0x2

    if-eq v0, v1, :cond_7

    const/4 v1, 0x3

    if-eq v0, v1, :cond_6

    const/4 v1, 0x4

    if-eq v0, v1, :cond_5

    const/4 v1, 0x5

    if-ne v0, v1, :cond_4

    move-object v0, p1

    goto :goto_0

    .line 440
    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 439
    :cond_5
    sget-object v0, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->YEARLY:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    goto :goto_0

    .line 438
    :cond_6
    sget-object v0, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->MONTHLY:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    goto :goto_0

    .line 437
    :cond_7
    sget-object v0, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->WEEKLY:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    goto :goto_0

    .line 436
    :cond_8
    sget-object v0, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->DAILY:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    :goto_0
    if-eqz v0, :cond_9

    .line 441
    sget-object p1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    invoke-direct {p1, p2, v0}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p1

    :cond_9
    return-object p1
.end method

.method private final relativeDiscount(Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;Ljava/util/Map;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 583
    invoke-virtual {p1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;->getDiscountRelativeToMostExpensivePerMonth()Ljava/lang/Double;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 584
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v1

    const/high16 p1, 0x42c80000    # 100.0f

    float-to-double v3, p1

    mul-double/2addr v1, v3

    invoke-static {v1, v2}, Lkotlin/math/MathKt;->roundToInt(D)I

    move-result p1

    .line 586
    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->INSTANCE:Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;

    sget-object v2, Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;->PERCENT:Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;

    invoke-direct {v1, p2, v2}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->getStringOrLogError(Ljava/util/Map;Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "format(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_0
    return-object v0
.end method

.method private final replaceVariablesWithValues(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 123
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    sget-object v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->regex:Lkotlin/text/Regex;

    move-object v2, p1

    check-cast v2, Ljava/lang/CharSequence;

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static {v1, v2, v5, v3, v4}, Lkotlin/text/Regex;->findAll$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;IILjava/lang/Object;)Lkotlin/sequences/Sequence;

    move-result-object v1

    .line 693
    invoke-interface {v1}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v3, v5

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lkotlin/text/MatchResult;

    .line 129
    invoke-interface {v4}, Lkotlin/text/MatchResult;->getRange()Lkotlin/ranges/IntRange;

    move-result-object v6

    invoke-virtual {v6}, Lkotlin/ranges/IntRange;->getFirst()I

    move-result v6

    invoke-virtual {v0, v2, v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 131
    invoke-interface {v4}, Lkotlin/text/MatchResult;->getDestructured()Lkotlin/text/MatchResult$Destructured;

    move-result-object v3

    invoke-virtual {v3}, Lkotlin/text/MatchResult$Destructured;->getMatch()Lkotlin/text/MatchResult;

    move-result-object v3

    invoke-interface {v3}, Lkotlin/text/MatchResult;->getGroupValues()Ljava/util/List;

    move-result-object v3

    const/4 v6, 0x1

    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 132
    move-object v7, v3

    check-cast v7, Ljava/lang/CharSequence;

    const-string/jumbo v3, "|"

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v8

    const/4 v11, 0x6

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v7 .. v12}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 694
    new-instance v7, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-static {v3, v8}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v7, Ljava/util/Collection;

    .line 695
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 696
    check-cast v8, Ljava/lang/String;

    .line 132
    check-cast v8, Ljava/lang/CharSequence;

    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    .line 696
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 697
    :cond_0
    check-cast v7, Ljava/util/List;

    .line 134
    invoke-interface {v7, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 135
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v8

    if-le v8, v6, :cond_1

    check-cast v7, Ljava/lang/Iterable;

    invoke-static {v7, v6}, Lkotlin/collections/CollectionsKt;->drop(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v7

    goto :goto_2

    :cond_1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v7

    .line 138
    :goto_2
    invoke-interface {p2, v3, v7}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    invoke-interface {v4}, Lkotlin/text/MatchResult;->getRange()Lkotlin/ranges/IntRange;

    move-result-object v3

    invoke-virtual {v3}, Lkotlin/ranges/IntRange;->getLast()I

    move-result v3

    add-int/2addr v3, v6

    goto/16 :goto_0

    .line 144
    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {v0, v2, v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 123
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string/jumbo p2, "toString(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method private final unknownVariable(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;)V
    .locals 2

    .line 231
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unknown variable: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ". Defaulting to empty string."

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 230
    invoke-virtual {p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->e(Ljava/lang/String;)V

    return-void
.end method

.method private final unsupportedFunctionWithoutFallback(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;)V
    .locals 2

    .line 257
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Paywall function \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\' is not supported and no backwards compatible replacement found."

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 256
    invoke-virtual {p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->e(Ljava/lang/String;)V

    return-void
.end method

.method private final unsupportedVariableWithoutFallback(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;)V
    .locals 2

    .line 246
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Paywall variable \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\' is not supported and no backwards compatible replacement found."

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 245
    invoke-virtual {p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->e(Ljava/lang/String;)V

    return-void
.end method

.method private final usingFallbackFunction(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 251
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Paywall function \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\' is not supported. Using backward compatible \'"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    const-string p2, "\' instead."

    .line 251
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 250
    invoke-virtual {p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->w(Ljava/lang/String;)V

    return-void
.end method

.method private final usingFallbackVariable(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 241
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Paywall variable \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\' is not supported. Using backwards compatible \'"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    const-string p2, "\' instead."

    .line 241
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 240
    invoke-virtual {p1, p2}, Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Logger;->w(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final processVariables(Ljava/lang/String;Ljava/util/Map;Lcom/revenuecat/purchases/UiConfig$VariableConfig;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Ljava/util/Locale;Ljava/util/Date;)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Lcom/revenuecat/purchases/paywalls/components/common/VariableLocalizationKey;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/revenuecat/purchases/UiConfig$VariableConfig;",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;",
            "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;",
            "Lcom/revenuecat/purchases/Package;",
            "Ljava/util/Locale;",
            "Ljava/util/Locale;",
            "Ljava/util/Date;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    const-string/jumbo v0, "template"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "localizedVariableKeys"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "variableConfig"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "variableDataProvider"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packageContext"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "rcPackage"

    move-object/from16 v6, p6

    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currencyLocale"

    move-object/from16 v7, p7

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dateLocale"

    move-object/from16 v8, p8

    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "date"

    move-object/from16 v9, p9

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    new-instance v1, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$processVariables$1;

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v1 .. v9}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2$processVariables$1;-><init>(Ljava/util/Map;Lcom/revenuecat/purchases/UiConfig$VariableConfig;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessor$PackageContext;Lcom/revenuecat/purchases/Package;Ljava/util/Locale;Ljava/util/Locale;Ljava/util/Date;)V

    check-cast v1, Lkotlin/jvm/functions/Function2;

    invoke-direct {p0, p1, v1}, Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableProcessorV2;->replaceVariablesWithValues(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
