package dev.hyo.openiap.store;

import android.content.Context;
import dev.hyo.openiap.OpenIapLog;
import dev.hyo.openiap.OpenIapProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenIapStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002\u001a\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\n"}, d2 = {"buildModule", "Ldev/hyo/openiap/OpenIapProtocol;", "context", "Landroid/content/Context;", "store", "", "appId", "loadHorizonModule", "loadAmazonModule", "loadPlayModule", "openiap_playRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OpenIapStoreKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0088, code lost:
    
        if (r6.equals("horizon") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
    
        if (r6.equals("quest") != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
    
        if (r6.equals("meta") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009d, code lost:
    
        dev.hyo.openiap.OpenIapLog.INSTANCE.debug("Loading OpenIapModule (Horizon flavor)", "OpenIapStore");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00af, code lost:
    
        if (r6.equals("fire") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b8, code lost:
    
        if (r6.equals("fireos") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c1, code lost:
    
        if (r6.equals("amazon") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
    
        dev.hyo.openiap.OpenIapLog.INSTANCE.debug("Loading OpenIapModule (Amazon flavor)", "OpenIapStore");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return loadHorizonModule(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return loadAmazonModule(r5);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final dev.hyo.openiap.OpenIapProtocol buildModule(android.content.Context r5, java.lang.String r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dev.hyo.openiap.store.OpenIapStoreKt.buildModule(android.content.Context, java.lang.String, java.lang.String):dev.hyo.openiap.OpenIapProtocol");
    }

    private static final OpenIapProtocol loadHorizonModule(Context context) {
        try {
            Object objNewInstance = Class.forName("dev.hyo.openiap.OpenIapModule").getConstructor(Context.class).newInstance(context);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type dev.hyo.openiap.OpenIapProtocol");
            OpenIapProtocol openIapProtocol = (OpenIapProtocol) objNewInstance;
            OpenIapLog.INSTANCE.debug("Successfully loaded OpenIapModule (Horizon flavor)", "OpenIapStore");
            return openIapProtocol;
        } catch (Throwable th) {
            throw new IllegalStateException("Failed to load OpenIapModule (Horizon flavor). Make sure you're using the Horizon flavor.", th);
        }
    }

    private static final OpenIapProtocol loadAmazonModule(Context context) {
        try {
            Object objNewInstance = Class.forName("dev.hyo.openiap.OpenIapModule").getConstructor(Context.class).newInstance(context);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type dev.hyo.openiap.OpenIapProtocol");
            OpenIapProtocol openIapProtocol = (OpenIapProtocol) objNewInstance;
            OpenIapLog.INSTANCE.debug("Successfully loaded OpenIapModule (Amazon flavor)", "OpenIapStore");
            return openIapProtocol;
        } catch (Throwable th) {
            throw new IllegalStateException("Failed to load OpenIapModule (Amazon flavor). Make sure you're using the Amazon flavor.", th);
        }
    }

    private static final OpenIapProtocol loadPlayModule(Context context) {
        try {
            Object objNewInstance = Class.forName("dev.hyo.openiap.OpenIapModule").getConstructor(Context.class).newInstance(context);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type dev.hyo.openiap.OpenIapProtocol");
            return (OpenIapProtocol) objNewInstance;
        } catch (Throwable th) {
            throw new IllegalStateException("Failed to load OpenIapModule. Make sure you're using the Play flavor.", th);
        }
    }
}
