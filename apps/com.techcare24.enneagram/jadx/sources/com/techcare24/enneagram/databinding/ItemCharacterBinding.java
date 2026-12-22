package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemCharacterBinding extends ViewDataBinding {
    public final TextView charNameTextView;
    public final View line;

    protected ItemCharacterBinding(Object _bindingComponent, View _root, int _localFieldCount, TextView charNameTextView, View line) {
        super(_bindingComponent, _root, _localFieldCount);
        this.charNameTextView = charNameTextView;
        this.line = line;
    }

    public static ItemCharacterBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemCharacterBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ItemCharacterBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_character, root, attachToRoot, component);
    }

    public static ItemCharacterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemCharacterBinding inflate(LayoutInflater inflater, Object component) {
        return (ItemCharacterBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_character, null, false, component);
    }

    public static ItemCharacterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemCharacterBinding bind(View view, Object component) {
        return (ItemCharacterBinding) bind(component, view, R.layout.item_character);
    }
}
