package com.facebook.appevents.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserJourneyTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0007J\n\u0010\r\u001a\u0004\u0018\u00010\bH\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0007J\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0014J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/facebook/appevents/internal/UserJourneyTracker;", "", "()V", "currentActivity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "currentScreenTitle", "Ljava/util/concurrent/atomic/AtomicReference;", "", "tracking", "Ljava/util/concurrent/atomic/AtomicBoolean;", "clear", "", "getCurrentScreenTitle", "isMetadataCollectionEnabled", "", "onActivityDestroyed", "activity", "onActivityDestroyed$facebook_core_release", "onActivityResumed", "onActivityResumed$facebook_core_release", "startTracking", "application", "Landroid/app/Application;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UserJourneyTracker {
    private static volatile WeakReference<Activity> currentActivity;
    public static final UserJourneyTracker INSTANCE = new UserJourneyTracker();
    private static final AtomicBoolean tracking = new AtomicBoolean(false);
    private static final AtomicReference<String> currentScreenTitle = new AtomicReference<>();

    private UserJourneyTracker() {
    }

    @JvmStatic
    public static final void startTracking(Application application) {
        if (CrashShieldHandler.isObjectCrashing(UserJourneyTracker.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(application, "application");
            if (tracking.compareAndSet(false, true)) {
                application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.appevents.internal.UserJourneyTracker.startTracking.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(outState, "outState");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        UserJourneyTracker.INSTANCE.onActivityResumed$facebook_core_release(activity);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        UserJourneyTracker.INSTANCE.onActivityDestroyed$facebook_core_release(activity);
                    }
                });
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, UserJourneyTracker.class);
        }
    }

    @JvmStatic
    public static final boolean isMetadataCollectionEnabled() {
        if (CrashShieldHandler.isObjectCrashing(UserJourneyTracker.class)) {
            return false;
        }
        try {
            return FacebookSdk.getAutoLogMetaDataEnabled() && FeatureManager.isEnabled(FeatureManager.Feature.MetadataBasic);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, UserJourneyTracker.class);
            return false;
        }
    }

    @JvmStatic
    public static final String getCurrentScreenTitle() {
        if (CrashShieldHandler.isObjectCrashing(UserJourneyTracker.class)) {
            return null;
        }
        try {
            if (isMetadataCollectionEnabled()) {
                return currentScreenTitle.get();
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, UserJourneyTracker.class);
            return null;
        }
    }

    @JvmStatic
    public static final void clear() {
        if (CrashShieldHandler.isObjectCrashing(UserJourneyTracker.class)) {
            return;
        }
        try {
            currentActivity = null;
            currentScreenTitle.set(null);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, UserJourneyTracker.class);
        }
    }

    public final void onActivityResumed$facebook_core_release(Activity activity) {
        String string;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!FacebookSdk.getAutoLogMetaDataEnabled()) {
                clear();
                return;
            }
            currentActivity = new WeakReference<>(activity);
            AtomicReference<String> atomicReference = currentScreenTitle;
            CharSequence title = activity.getTitle();
            String str = null;
            if (title != null && (string = title.toString()) != null && string.length() > 0) {
                str = string;
            }
            atomicReference.set(str);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    public final void onActivityDestroyed$facebook_core_release(Activity activity) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            WeakReference<Activity> weakReference = currentActivity;
            if ((weakReference != null ? weakReference.get() : null) == activity) {
                clear();
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }
}
