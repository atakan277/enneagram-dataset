package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityWhatIsEnneagramBinding extends ViewDataBinding {
    public final LinearLayout fbAdViewLayout;
    public final LinearLayout fbAdViewLayout1;
    public final ImageView mainImageView;
    public final TextView titleTextView;

    protected ActivityWhatIsEnneagramBinding(Object _bindingComponent, View _root, int _localFieldCount, LinearLayout fbAdViewLayout, LinearLayout fbAdViewLayout1, ImageView mainImageView, TextView titleTextView) {
        super(_bindingComponent, _root, _localFieldCount);
        this.fbAdViewLayout = fbAdViewLayout;
        this.fbAdViewLayout1 = fbAdViewLayout1;
        this.mainImageView = mainImageView;
        this.titleTextView = titleTextView;
    }

    public static ActivityWhatIsEnneagramBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityWhatIsEnneagramBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ActivityWhatIsEnneagramBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_what_is_enneagram, root, attachToRoot, component);
    }

    public static ActivityWhatIsEnneagramBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityWhatIsEnneagramBinding inflate(LayoutInflater inflater, Object component) {
        return (ActivityWhatIsEnneagramBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_what_is_enneagram, null, false, component);
    }

    public static ActivityWhatIsEnneagramBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityWhatIsEnneagramBinding bind(View view, Object component) {
        return (ActivityWhatIsEnneagramBinding) bind(component, view, R.layout.activity_what_is_enneagram);
    }
}
