package com.josyam01.disney_marvelstudios.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.josyam01.disney_marvelstudios.databinding.ItemHeroBinding;
import com.josyam01.disney_marvelstudios.models.Superhero;
import java.util.ArrayList;
import java.util.List;

public class MarvelAdapter extends RecyclerView.Adapter<MarvelAdapter.ViewHolder> {

    private List<Superhero> heroes = new ArrayList<>();
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Superhero hero);
    }

    public MarvelAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setHeroes(List<Superhero> newHeroes) {
        androidx.recyclerview.widget.DiffUtil.DiffResult diffResult = androidx.recyclerview.widget.DiffUtil.calculateDiff(new androidx.recyclerview.widget.DiffUtil.Callback() {
            @Override
            public int getOldListSize() {
                return heroes.size();
            }

            @Override
            public int getNewListSize() {
                return newHeroes.size();
            }

            @Override
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                return heroes.get(oldItemPosition).getId() == newHeroes.get(newItemPosition).getId();
            }

            @Override
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                return heroes.get(oldItemPosition).equals(newHeroes.get(newItemPosition));
            }
        });
        this.heroes = new ArrayList<>(newHeroes);
        diffResult.dispatchUpdatesTo(this);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemHeroBinding binding = ItemHeroBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(heroes.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return heroes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemHeroBinding binding;

        public ViewHolder(ItemHeroBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Superhero hero, OnItemClickListener listener) {
            binding.tvHeroName.setText(hero.getName());
            binding.tvHeroDescription.setText(hero.getPublisher());
            
            Glide.with(binding.ivHeroThumbnail.getContext())
                    .load(hero.getImageUrl())
                    .placeholder(android.R.drawable.progress_horizontal)
                    .error(android.R.drawable.stat_notify_error)
                    .into(binding.ivHeroThumbnail);

            itemView.setOnClickListener(v -> listener.onItemClick(hero));
        }
    }
}