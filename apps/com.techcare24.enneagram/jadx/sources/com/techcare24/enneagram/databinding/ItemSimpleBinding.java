package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemSimpleBinding extends ViewDataBinding {
    public final View line;
    public final TextView titleTextView;

    protected ItemSimpleBinding(Object _bindingComponent, View _root, int _localFieldCount, View line, TextView titleTextView) {
        super(_bindingComponent, _root, _localFieldCount);
        this.line = line;
        this.titleTextView = titleTextView;
    }

    public static ItemSimpleBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSimpleBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ItemSimpleBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_simple, root, attachToRoot, component);
    }

    public static ItemSimpleBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSimpleBinding inflate(LayoutInflater inflater, Object component) {
        return (ItemSimpleBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_simple, null, false, component);
    }

    public static ItemSimpleBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSimpleBinding bind(View view, Object component) {
        return (ItemSimpleBinding) bind(component, view, R.layout.item_simple);
    }
}
