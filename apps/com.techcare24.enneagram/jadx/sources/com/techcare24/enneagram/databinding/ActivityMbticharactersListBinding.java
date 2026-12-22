package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivityMbticharactersListBinding extends ViewDataBinding {
    public final ImageView appImage;
    public final RecyclerView charactersList;
    public final LinearLayout fbAdViewLayout2;
    public final ImageView headerImageView;
    public final View line;
    public final CardView mbtiTestLayout;

    protected ActivityMbticharactersListBinding(Object _bindingComponent, View _root, int _localFieldCount, ImageView appImage, RecyclerView charactersList, LinearLayout fbAdViewLayout2, ImageView headerImageView, View line, CardView mbtiTestLayout) {
        super(_bindingComponent, _root, _localFieldCount);
        this.appImage = appImage;
        this.charactersList = charactersList;
        this.fbAdViewLayout2 = fbAdViewLayout2;
        this.headerImageView = headerImageView;
        this.line = line;
        this.mbtiTestLayout = mbtiTestLayout;
    }

    public static ActivityMbticharactersListBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityMbticharactersListBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ActivityMbticharactersListBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_mbticharacters_list, root, attachToRoot, component);
    }

    public static ActivityMbticharactersListBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityMbticharactersListBinding inflate(LayoutInflater inflater, Object component) {
        return (ActivityMbticharactersListBinding) ViewDataBinding.inflateInternal(inflater, R.layout.activity_mbticharacters_list, null, false, component);
    }

    public static ActivityMbticharactersListBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityMbticharactersListBinding bind(View view, Object component) {
        return (ActivityMbticharactersListBinding) bind(component, view, R.layout.activity_mbticharacters_list);
    }
}
