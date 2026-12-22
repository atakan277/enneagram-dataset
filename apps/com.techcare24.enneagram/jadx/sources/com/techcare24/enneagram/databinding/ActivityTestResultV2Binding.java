package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.bikomobile.donutprogress.DonutProgress;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.activities.TestResultActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityTestResultV2Binding extends ViewDataBinding {
    public final LinearLayout buttonsLayout;
    public final TextView char1Title;
    public final DonutProgress char1Value;
    public final TextView char2Title;
    public final DonutProgress char2Value;
    public final TextView char3Title;
    public final DonutProgress char3Value;
    public final LinearLayout fbAdViewLayout;
    public final Button homeBtn;

    @Bindable
    protected TestResultActivity mCallback;
    public final CardView resChar1Layout;
    public final TextView resChar1Title;
    public final CardView resChar2Layout;
    public final TextView resChar2Title;
    public final CardView resChar3Layout;
    public final TextView resChar3Title;
    public final Button testAgainBtn;

    public abstract void setCallback(TestResultActivity callback);

    protected ActivityTestResultV2Binding(Object _bindingComponent, View _root, int _localFieldCount, LinearLayout buttonsLayout, TextView char1Title, DonutProgress char1Value, TextView char2Title, DonutProgress char2Value, TextView char3Title, DonutProgress char3Value, LinearLayout fbAdViewLayout, Button homeBtn, CardView resChar1Layout, TextView resChar1Title, CardView resChar2Layout, TextView resChar2Title, CardView resChar3Layout, TextView resChar3Title, Button testAgainBtn) {
        super(_bindingComponent, _root, _localFieldCount);
        this.buttonsLayout = buttonsLayout;
        this.char1Title = char1Title;
        this.char1Value = char1Value;
        this.char2Title = char2Title;
        this.char2Value = char2Value;
        this.char3Title = char3Title;
        this.char3Value = char3Value;
        this.fbAdViewLayout = fbAdViewLayout;
        this.homeBtn = homeBtn;
        this.resChar1Layout = resChar1Layout;
        this.resChar1Title = resChar1Title;
        this.resChar2Layout = resChar2Layout;
        this.resChar2Title = resChar2Title;
        this.resChar3Layout = resChar3Layout;
        this.resChar3Title = resChar3Title;
        this.testAgainBtn = testAgainBtn;
    }

    public TestResultActivity getCallback() {
        return this.mCallback;
    }

    public static ActivityTestResultV2Binding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTestResultV2Binding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ActivityTestResultV2Binding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_test_result_v2, root, attachToRoot, component);
    }

    public static ActivityTestResultV2Binding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTestResultV2Binding inflate(LayoutInflater inflater, Object component) {
        return (ActivityTestResultV2Binding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_test_result_v2, null, false, component);
    }

    public static ActivityTestResultV2Binding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityTestResultV2Binding bind(View view, Object component) {
        return (ActivityTestResultV2Binding) bind(component, view, R.layout.activity_test_result_v2);
    }
}
