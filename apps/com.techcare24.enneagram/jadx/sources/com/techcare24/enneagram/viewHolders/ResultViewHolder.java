package com.techcare24.enneagram.viewHolders;

import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.techcare24.enneagram.BuildConfig;
import com.techcare24.enneagram.activities.MBTICharacterActivity;
import com.techcare24.enneagram.databinding.ItemResultBinding;
import com.techcare24.enneagram.models.classes.ResultItem;
import com.techcare24.enneagram.models.classes.ResultItemTag;
import com.techcare24.enneagram.utils.OnSingleClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class ResultViewHolder extends RecyclerView.ViewHolder {
    private ItemResultBinding binding;

    public ResultViewHolder(ItemResultBinding binding) {
        super(binding.getRoot());
        this.binding = binding;
    }

    public void setContent(ResultItem item) {
        if (item.getTitle().isEmpty()) {
            this.binding.titleTextView.setVisibility(8);
        } else {
            this.binding.titleTextView.setVisibility(0);
            this.binding.titleTextView.setText(item.getTitle());
        }
        if (item.getTag() == ResultItemTag.PARENT || item.getTag() == ResultItemTag.FRIEND || item.getTag() == ResultItemTag.BEST_JOBS || item.getTag() == ResultItemTag.EXPECTED_PROBLEMS || item.getTag() == ResultItemTag.ADVICE || item.getTag() == ResultItemTag.FEELING || item.getTag() == ResultItemTag.MBTI_TYPE) {
            this.binding.fbAdViewLayout.setVisibility(0);
            if (item.getTag() == ResultItemTag.PARENT) {
                initRectangleAds(this.binding.fbAdViewLayout, BuildConfig.FB_MEDIUM_RECTANGLE5_ADS_ID);
            } else if (item.getTag() == ResultItemTag.MBTI_TYPE) {
                initRectangleAds(this.binding.fbAdViewLayout, BuildConfig.FB_MEDIUM_RECTANGLE6_ADS_ID);
            } else if (item.getTag() == ResultItemTag.FRIEND) {
                initRectangleAds(this.binding.fbAdViewLayout, BuildConfig.FB_MEDIUM_RECTANGLE7_ADS_ID);
            } else if (item.getTag() == ResultItemTag.ADVICE) {
                initRectangleAds(this.binding.fbAdViewLayout, BuildConfig.FB_MEDIUM_RECTANGLE8_ADS_ID);
            } else if (item.getTag() == ResultItemTag.EXPECTED_PROBLEMS) {
                initRectangleAds(this.binding.fbAdViewLayout, BuildConfig.FB_MEDIUM_RECTANGLE9_ADS_ID);
            } else if (item.getTag() == ResultItemTag.FEELING) {
                initRectangleAds(this.binding.fbAdViewLayout, BuildConfig.FB_MEDIUM_RECTANGLE10_ADS_ID);
            } else {
                initRectangleAds(this.binding.fbAdViewLayout, BuildConfig.FB_MEDIUM_RECTANGLE11_ADS_ID);
            }
        } else {
            this.binding.fbAdViewLayout.setVisibility(8);
        }
        if (item.getType() == ResultItem.ItemType.MBTI_TYPES) {
            this.binding.contentTextView.setVisibility(8);
            this.binding.charactersLayout.setVisibility(0);
            final String[] strArrSplit = item.getContent().split(",");
            if (strArrSplit.length > 0) {
                this.binding.char1Title.setText(strArrSplit[0].trim());
                this.binding.char2Title.setText(strArrSplit[1].trim());
                this.binding.char3Title.setText(strArrSplit[2].trim());
                this.binding.char4Title.setText(strArrSplit[3].trim());
            } else {
                this.binding.charactersLayout.setVisibility(8);
                this.binding.contentTextView.setVisibility(0);
                this.binding.contentTextView.setText(item.getContent());
            }
            this.binding.char1.setOnClickListener(new OnSingleClickListener() { // from class: com.techcare24.enneagram.viewHolders.ResultViewHolder.1
                @Override // com.techcare24.enneagram.utils.OnSingleClickListener
                public void onSingleClick(View v) {
                    ResultViewHolder.this.openMBTICharacterActivity(strArrSplit[0].trim());
                }
            });
            this.binding.char2.setOnClickListener(new OnSingleClickListener() { // from class: com.techcare24.enneagram.viewHolders.ResultViewHolder.2
                @Override // com.techcare24.enneagram.utils.OnSingleClickListener
                public void onSingleClick(View v) {
                    ResultViewHolder.this.openMBTICharacterActivity(strArrSplit[1].trim());
                }
            });
            this.binding.char3.setOnClickListener(new OnSingleClickListener() { // from class: com.techcare24.enneagram.viewHolders.ResultViewHolder.3
                @Override // com.techcare24.enneagram.utils.OnSingleClickListener
                public void onSingleClick(View v) {
                    ResultViewHolder.this.openMBTICharacterActivity(strArrSplit[2].trim());
                }
            });
            this.binding.char4.setOnClickListener(new OnSingleClickListener() { // from class: com.techcare24.enneagram.viewHolders.ResultViewHolder.4
                @Override // com.techcare24.enneagram.utils.OnSingleClickListener
                public void onSingleClick(View v) {
                    ResultViewHolder.this.openMBTICharacterActivity(strArrSplit[3].trim());
                }
            });
            return;
        }
        this.binding.contentTextView.setText(item.getContent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openMBTICharacterActivity(String code) {
        Intent intent = new Intent(this.itemView.getContext(), (Class<?>) MBTICharacterActivity.class);
        intent.putExtra("result", code);
        this.itemView.getContext().startActivity(intent);
    }

    public void initRectangleAds(LinearLayout view, String adId) {
        AdView adView = new AdView(this.itemView.getContext(), adId, AdSize.RECTANGLE_HEIGHT_250);
        view.addView(adView);
        adView.loadAd(adView.buildLoadAdConfig().withAdListener(new AdListener() { // from class: com.techcare24.enneagram.viewHolders.ResultViewHolder.5
            @Override // com.facebook.ads.AdListener
            public void onAdClicked(Ad ad) {
            }

            @Override // com.facebook.ads.AdListener
            public void onLoggingImpression(Ad ad) {
            }

            @Override // com.facebook.ads.AdListener
            public void onError(Ad ad, AdError adError) {
                Log.d("ResultViewHolder", "onError: " + adError.getErrorMessage());
            }

            @Override // com.facebook.ads.AdListener
            public void onAdLoaded(Ad ad) {
                Log.d("ResultViewHolder", "onAdLoaded");
            }
        }).build());
    }
}
