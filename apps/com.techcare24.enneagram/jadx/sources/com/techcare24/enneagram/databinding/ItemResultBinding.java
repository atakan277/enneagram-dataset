package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemResultBinding extends ViewDataBinding {
    public final CardView char1;
    public final TextView char1Title;
    public final CardView char2;
    public final TextView char2Title;
    public final CardView char3;
    public final TextView char3Title;
    public final CardView char4;
    public final TextView char4Title;
    public final LinearLayout charactersLayout;
    public final TextView contentTextView;
    public final LinearLayout fbAdViewLayout;
    public final TextView titleTextView;

    protected ItemResultBinding(Object _bindingComponent, View _root, int _localFieldCount, CardView char1, TextView char1Title, CardView char2, TextView char2Title, CardView char3, TextView char3Title, CardView char4, TextView char4Title, LinearLayout charactersLayout, TextView contentTextView, LinearLayout fbAdViewLayout, TextView titleTextView) {
        super(_bindingComponent, _root, _localFieldCount);
        this.char1 = char1;
        this.char1Title = char1Title;
        this.char2 = char2;
        this.char2Title = char2Title;
        this.char3 = char3;
        this.char3Title = char3Title;
        this.char4 = char4;
        this.char4Title = char4Title;
        this.charactersLayout = charactersLayout;
        this.contentTextView = contentTextView;
        this.fbAdViewLayout = fbAdViewLayout;
        this.titleTextView = titleTextView;
    }

    public static ItemResultBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemResultBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ItemResultBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_result, root, attachToRoot, component);
    }

    public static ItemResultBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemResultBinding inflate(LayoutInflater inflater, Object component) {
        return (ItemResultBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_result, null, false, component);
    }

    public static ItemResultBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemResultBinding bind(View view, Object component) {
        return (ItemResultBinding) bind(component, view, R.layout.item_result);
    }
}
