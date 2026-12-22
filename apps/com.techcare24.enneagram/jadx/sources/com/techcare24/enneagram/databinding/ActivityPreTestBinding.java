package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.activities.PreTestActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityPreTestBinding extends ViewDataBinding {
    public final LinearLayout fbAdViewLayout;

    @Bindable
    protected PreTestActivity mCallback;
    public final ImageView mainImageView;
    public final Button startTest;
    public final TextView titleTextView;

    public abstract void setCallback(PreTestActivity callback);

    protected ActivityPreTestBinding(Object _bindingComponent, View _root, int _localFieldCount, LinearLayout fbAdViewLayout, ImageView mainImageView, Button startTest, TextView titleTextView) {
        super(_bindingComponent, _root, _localFieldCount);
        this.fbAdViewLayout = fbAdViewLayout;
        this.mainImageView = mainImageView;
        this.startTest = startTest;
        this.titleTextView = titleTextView;
    }

    public PreTestActivity getCallback() {
        return this.mCallback;
    }

    public static ActivityPreTestBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityPreTestBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ActivityPreTestBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_pre_test, root, attachToRoot, component);
    }

    public static ActivityPreTestBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityPreTestBinding inflate(LayoutInflater inflater, Object component) {
        return (ActivityPreTestBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_pre_test, null, false, component);
    }

    public static ActivityPreTestBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityPreTestBinding bind(View view, Object component) {
        return (ActivityPreTestBinding) bind(component, view, R.layout.activity_pre_test);
    }
}
