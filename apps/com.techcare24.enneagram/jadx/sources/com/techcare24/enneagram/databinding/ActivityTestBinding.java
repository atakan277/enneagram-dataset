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
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.activities.TestActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityTestBinding extends ViewDataBinding {
    public final LinearLayout buttonsLayout;
    public final LinearLayout fbAdViewLayout;

    @Bindable
    protected TestActivity mCallback;
    public final ImageView mainImageView;
    public final Button nextBtn;
    public final Button previousBtn;
    public final TextView questionNumber;
    public final RecyclerView questionsList;

    public abstract void setCallback(TestActivity callback);

    protected ActivityTestBinding(Object _bindingComponent, View _root, int _localFieldCount, LinearLayout buttonsLayout, LinearLayout fbAdViewLayout, ImageView mainImageView, Button nextBtn, Button previousBtn, TextView questionNumber, RecyclerView questionsList) {
        super(_bindingComponent, _root, _localFieldCount);
        this.buttonsLayout = buttonsLayout;
        this.fbAdViewLayout = fbAdViewLayout;
        this.mainImageView = mainImageView;
        this.nextBtn = nextBtn;
        this.previousBtn = previousBtn;
        this.questionNumber = questionNumber;
        this.questionsList = questionsList;
    }

    public TestActivity getCallback() {
        return this.mCallback;
    }

    public static ActivityTestBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTestBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ActivityTestBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_test, root, attachToRoot, component);
    }

    public static ActivityTestBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTestBinding inflate(LayoutInflater inflater, Object component) {
        return (ActivityTestBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_test, null, false, component);
    }

    public static ActivityTestBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTestBinding bind(View view, Object component) {
        return (ActivityTestBinding) bind(component, view, R.layout.activity_test);
    }
}
