package com.techcare24.enneagram.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare24.enneagram.R;
import com.techcare24.enneagram.databinding.ItemCharacterBinding;
import com.techcare24.enneagram.interfaces.CharacterClickedDelegate;
import com.techcare24.enneagram.models.classes.Character;
import com.techcare24.enneagram.viewHolders.CharacterViewHolder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CharactersAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private ArrayList<Character> data = new ArrayList<>();

    public CharactersAdapter(Context context) {
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new CharacterViewHolder((ItemCharacterBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_character, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        CharacterViewHolder characterViewHolder = (CharacterViewHolder) holder;
        characterViewHolder.setContent(this.data.get(position));
        characterViewHolder.setDelegate((CharacterClickedDelegate) this.context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public void setData(ArrayList<Character> data) {
        this.data = data;
        notifyDataSetChanged();
    }
}
