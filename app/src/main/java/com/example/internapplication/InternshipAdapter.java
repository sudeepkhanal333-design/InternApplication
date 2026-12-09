package com.example.internapplication;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.RecyclerView;

import com.example.internapplication.Model.InternItem;
import com.example.internapplication.data.ApplicationStore;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class InternshipAdapter extends RecyclerView.Adapter<InternshipAdapter.ViewHolder> {

    public interface OnApplyClickListener {
        void onApply(InternItem item);
    }

    private final List<InternItem> allItems;
    private final List<InternItem> visibleItems = new ArrayList<>();
    private final String userEmail;
    private final ApplicationStore applicationStore;
    private final OnApplyClickListener applyClickListener;

    public InternshipAdapter(List<InternItem> items, String userEmail,
                             ApplicationStore applicationStore,
                             OnApplyClickListener applyClickListener) {
        this.allItems = new ArrayList<>(items);
        this.visibleItems.addAll(items);
        this.userEmail = userEmail;
        this.applicationStore = applicationStore;
        this.applyClickListener = applyClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_internship, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        InternItem item = visibleItems.get(position);
        Context context = holder.itemView.getContext();
        int accent = item.getColor();

        holder.tvTitle.setText(item.getTitle());
        holder.tvCompany.setText(item.getCompany());
        holder.tvLocation.setText("●  " + item.getLocation());
        holder.tvDescription.setText(item.getDescription());
        holder.tvAvatar.setText(item.getInitials());
        holder.tvMeta.setText(item.getStipend() + " · " + item.getDuration());

        String tag = item.getTag();
        if (tag == null || tag.isEmpty()) {
            holder.tvBadge.setVisibility(View.GONE);
        } else {
            holder.tvBadge.setVisibility(View.VISIBLE);
            holder.tvBadge.setText(tag.toUpperCase(Locale.ROOT));
            holder.tvBadge.setTextColor(accent);
            holder.tvBadge.getBackground().mutate()
                    .setTint(ColorUtils.setAlphaComponent(accent, 36));
        }

        holder.tvAvatar.getBackground().mutate().setTint(accent);
        holder.vAccentBar.getBackground().mutate().setTint(accent);

        boolean applied = applicationStore.isApplied(userEmail, item.getId());
        if (applied) {
            holder.btnApply.setText(R.string.applied);
            holder.btnApply.setBackgroundTintList(ColorStateList.valueOf(
                    ContextCompat.getColor(context, R.color.success)));
        } else {
            holder.btnApply.setText(R.string.apply);
            holder.btnApply.setBackgroundTintList(ColorStateList.valueOf(
                    ContextCompat.getColor(context, R.color.brand_primary)));
        }

        holder.btnApply.setOnClickListener(v -> {
            if (applicationStore.isApplied(userEmail, item.getId())) {
                Toast.makeText(context, R.string.already_applied, Toast.LENGTH_SHORT).show();
            } else {
                applyClickListener.onApply(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return visibleItems.size();
    }

    public int getAllCount() {
        return allItems.size();
    }

    /**
     * Filters by title, company or location. Returns the number of visible items.
     */
    public int filter(String query) {
        String needle = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        visibleItems.clear();
        if (needle.isEmpty()) {
            visibleItems.addAll(allItems);
        } else {
            for (InternItem item : allItems) {
                if (contains(item.getTitle(), needle)
                        || contains(item.getCompany(), needle)
                        || contains(item.getLocation(), needle)
                        || contains(item.getTag(), needle)) {
                    visibleItems.add(item);
                }
            }
        }
        notifyDataSetChanged();
        return visibleItems.size();
    }

    /** Refreshes the "Applied" state of a single row. */
    public void refreshApplied(int internshipId) {
        for (int i = 0; i < visibleItems.size(); i++) {
            if (visibleItems.get(i).getId() == internshipId) {
                notifyItemChanged(i);
                return;
            }
        }
    }

    private static boolean contains(String value, String needle) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(needle);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        final TextView tvTitle;
        final TextView tvCompany;
        final TextView tvLocation;
        final TextView tvDescription;
        final TextView tvAvatar;
        final TextView tvBadge;
        final TextView tvMeta;
        final MaterialButton btnApply;
        final View vAccentBar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvCompany = itemView.findViewById(R.id.tvCompany);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvAvatar = itemView.findViewById(R.id.tvAvatar);
            tvBadge = itemView.findViewById(R.id.tvBadge);
            tvMeta = itemView.findViewById(R.id.tvMeta);
            btnApply = itemView.findViewById(R.id.btnApply);
            vAccentBar = itemView.findViewById(R.id.vAccentBar);
        }
    }
}
