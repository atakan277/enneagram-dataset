package com.techcare24.enneagram.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.databinding.ItemAdsBinding;
import com.techcare24.enneagram.models.classes.Ads;
import com.techcare24.enneagram.viewHolders.AdsViewHolder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class AdsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private ArrayList<Ads> adsList = new ArrayList<>();
    private Context context;

    public AdsAdapter(Context context) {
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new AdsViewHolder((ItemAdsBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_ads, parent, false), this.context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Ads ads = this.adsList.get(position);
        AdsViewHolder adsViewHolder = (AdsViewHolder) holder;
        adsViewHolder.getAdsBinding().setAds(ads);
        adsViewHolder.setImage(ads);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.adsList.size();
    }

    public void setData(ArrayList<Ads> aNews) {
        this.adsList = aNews;
        notifyDataSetChanged();
    }
}
