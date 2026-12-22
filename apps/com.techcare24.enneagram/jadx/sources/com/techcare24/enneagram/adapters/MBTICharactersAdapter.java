package com.techcare24.enneagram.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.databinding.ItemMbtiCharacterBinding;
import com.techcare24.enneagram.models.classes.MBTICharacter;
import com.techcare24.enneagram.viewHolders.MBTICharacterViewHolder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class MBTICharactersAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private ArrayList<MBTICharacter> data = new ArrayList<>();

    public MBTICharactersAdapter(Context context) {
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new MBTICharacterViewHolder((ItemMbtiCharacterBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_mbti_character, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        ((MBTICharacterViewHolder) holder).setContent(this.data.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public void setData(ArrayList<MBTICharacter> data) {
        this.data = data;
        notifyDataSetChanged();
    }
}
