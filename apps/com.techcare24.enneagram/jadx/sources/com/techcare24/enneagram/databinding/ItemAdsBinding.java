package com.techcare24.enneagram.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.models.classes.Ads;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemAdsBinding extends ViewDataBinding {
    public final LinearLayout adsBannerLayout;
    public final LinearLayout adsWithContentLayout;
    public final ImageView bannerAdsImageView;
    public final TextView descriptionTextView;
    public final ImageView logoImageView;

    @Bindable
    protected Ads mAds;
    public final TextView titleTextView;

    public abstract void setAds(Ads ads);

    protected ItemAdsBinding(Object _bindingComponent, View _root, int _localFieldCount, LinearLayout adsBannerLayout, LinearLayout adsWithContentLayout, ImageView bannerAdsImageView, TextView descriptionTextView, ImageView logoImageView, TextView titleTextView) {
        super(_bindingComponent, _root, _localFieldCount);
        this.adsBannerLayout = adsBannerLayout;
        this.adsWithContentLayout = adsWithContentLayout;
        this.bannerAdsImageView = bannerAdsImageView;
        this.descriptionTextView = descriptionTextView;
        this.logoImageView = logoImageView;
        this.titleTextView = titleTextView;
    }

    public Ads getAds() {
        return this.mAds;
    }

    public static ItemAdsBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAdsBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (ItemAdsBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_ads, root, attachToRoot, component);
    }

    public static ItemAdsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAdsBinding inflate(LayoutInflater inflater, Object component) {
        return (ItemAdsBinding) ViewDataBinding.inflateInternal(inflater, R.layout.item_ads, null, false, component);
    }

    public static ItemAdsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAdsBinding bind(View view, Object component) {
        return (ItemAdsBinding) bind(component, view, R.layout.item_ads);
    }
}
