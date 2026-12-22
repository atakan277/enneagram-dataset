package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemMbtiCharacterBinding extends ViewDataBinding {
    public final ImageView charImageView;
    public final TextView charNameTextView;

    protected ItemMbtiCharacterBinding(Object _bindingComponent, View _root, int _localFieldCount, ImageView charImageView, TextView charNameTextView) {
        super(_bindingComponent, _root, _localFieldCount);
        this.charImageView = charImageView;
        this.charNameTextView = charNameTextView;
    }

    public static ItemMbtiCharacterBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemMbtiCharacterBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ItemMbtiCharacterBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_mbti_character, root, attachToRoot, component);
    }

    public static ItemMbtiCharacterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemMbtiCharacterBinding inflate(LayoutInflater inflater, Object component) {
        return (ItemMbtiCharacterBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_mbti_character, null, false, component);
    }

    public static ItemMbtiCharacterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemMbtiCharacterBinding bind(View view, Object component) {
        return (ItemMbtiCharacterBinding) bind(component, view, R.layout.item_mbti_character);
    }
}
