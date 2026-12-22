package dev.hyo.openiap;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import dev.hyo.openiap.store.OpenIapStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IapContext.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\fJ*\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013R\u0019\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Ldev/hyo/openiap/IapContext;", "", "<init>", "()V", "LocalOpenIapStore", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Ldev/hyo/openiap/store/OpenIapStore;", "getLocalOpenIapStore", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "rememberOpenIapStore", "context", "Landroid/content/Context;", "(Landroid/content/Context;Landroidx/compose/runtime/Composer;II)Ldev/hyo/openiap/store/OpenIapStore;", "OpenIapProvider", "", "store", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ldev/hyo/openiap/store/OpenIapStore;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "openiap_playRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IapContext {
    public static final int $stable = 0;
    public static final IapContext INSTANCE = new IapContext();
    private static final ProvidableCompositionLocal<OpenIapStore> LocalOpenIapStore = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: dev.hyo.openiap.IapContext$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return IapContext.LocalOpenIapStore$lambda$0();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpenIapStore LocalOpenIapStore$lambda$0() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpenIapProvider$lambda$3(IapContext iapContext, OpenIapStore openIapStore, Function2 function2, int i, int i2, Composer composer, int i3) {
        iapContext.OpenIapProvider(openIapStore, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private IapContext() {
    }

    public final ProvidableCompositionLocal<OpenIapStore> getLocalOpenIapStore() {
        return LocalOpenIapStore;
    }

    public final OpenIapStore rememberOpenIapStore(Context context, Composer composer, int i, int i2) {
        composer.startReplaceableGroup(74756117);
        ComposerKt.sourceInformation(composer, "C(rememberOpenIapStore)22@853L7,24@945L49:IapContext.kt#a9ha85");
        if ((i2 & 1) != 0) {
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            context = (Context) objConsume;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(74756117, i, -1, "dev.hyo.openiap.IapContext.rememberOpenIapStore (IapContext.kt:22)");
        }
        Context applicationContext = context.getApplicationContext();
        composer.startReplaceableGroup(5004770);
        ComposerKt.sourceInformation(composer, "CC(remember):IapContext.kt#9igjgp");
        boolean zChanged = composer.changed(applicationContext);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            Intrinsics.checkNotNull(applicationContext);
            objRememberedValue = new OpenIapStore(applicationContext);
            composer.updateRememberedValue(objRememberedValue);
        }
        OpenIapStore openIapStore = (OpenIapStore) objRememberedValue;
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return openIapStore;
    }

    public final void OpenIapProvider(OpenIapStore openIapStore, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-64591406);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(OpenIapProvider)P(1)33@1215L92:IapContext.kt#a9ha85");
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && composerStartRestartGroup.changedInstance(openIapStore)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if ((i & BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT) == 0) {
            i3 |= composerStartRestartGroup.changed(this) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "30@1135L22");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                openIapStore = rememberOpenIapStore(null, composerStartRestartGroup, (i3 >> 3) & 112, 1);
                i3 &= -15;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-64591406, i3, -1, "dev.hyo.openiap.IapContext.OpenIapProvider (IapContext.kt:32)");
            }
            CompositionLocalKt.CompositionLocalProvider(LocalOpenIapStore.provides(openIapStore), ComposableLambdaKt.composableLambda(composerStartRestartGroup, 687349394, true, new Function2() { // from class: dev.hyo.openiap.IapContext$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IapContext.OpenIapProvider$lambda$2(content, (Composer) obj, ((Integer) obj2).intValue());
                }
            }), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final OpenIapStore openIapStore2 = openIapStore;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: dev.hyo.openiap.IapContext$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IapContext.OpenIapProvider$lambda$3(this.f$0, openIapStore2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpenIapProvider$lambda$2(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C34@1288L9:IapContext.kt#a9ha85");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(687349394, i, -1, "dev.hyo.openiap.IapContext.OpenIapProvider.<anonymous> (IapContext.kt:34)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
