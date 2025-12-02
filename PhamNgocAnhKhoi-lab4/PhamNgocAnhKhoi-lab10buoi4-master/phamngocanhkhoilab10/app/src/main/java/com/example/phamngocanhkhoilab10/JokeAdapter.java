package com.example.phamngocanhkhoilab10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * Simple adapter for displaying medical joke summaries.
 */
public class JokeAdapter extends RecyclerView.Adapter<JokeAdapter.JokeViewHolder> {

    private final List<Joke> jokes;
    private final OnJokeClickListener listener;

    public JokeAdapter(List<Joke> jokes, OnJokeClickListener listener) {
        this.jokes = jokes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public JokeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_joke, parent, false);
        return new JokeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JokeViewHolder holder, int position) {
        Joke joke = jokes.get(position);
        holder.bind(joke, listener);
    }

    @Override
    public int getItemCount() {
        return jokes.size();
    }

    static class JokeViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvTitle;
        private final TextView tvSubtitle;
        private final ImageView imgIcon;
        private final MaterialButton btnRead;

        JokeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvJokeTitle);
            tvSubtitle = itemView.findViewById(R.id.tvJokeSubtitle);
            imgIcon = itemView.findViewById(R.id.imgJokeIcon);
            btnRead = itemView.findViewById(R.id.btnRead);
        }

        void bind(Joke joke, OnJokeClickListener listener) {
            tvTitle.setText(joke.getTitle());
            tvSubtitle.setText(joke.getSubtitle());
            imgIcon.setImageResource(joke.getIconResId());
            
            btnRead.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onJokeClick(joke);
                }
            });
        }
    }

    public interface OnJokeClickListener {
        void onJokeClick(Joke joke);
    }

    public static class Joke {
        private final String title;
        private final String subtitle;
        private final String content;
        private final int iconResId;
        private final double rating;

        public Joke(String title, String subtitle, String content) {
            this(title, subtitle, content, R.drawable.joke_icon_default, 4.8);
        }

        public Joke(String title, String subtitle, String content, int iconResId) {
            this(title, subtitle, content, iconResId, 4.8);
        }

        public Joke(String title, String subtitle, String content, int iconResId, double rating) {
            this.title = title;
            this.subtitle = subtitle;
            this.content = content;
            this.iconResId = iconResId;
            this.rating = rating;
        }

        public String getTitle() {
            return title;
        }

        public String getSubtitle() {
            return subtitle;
        }

        public String getContent() {
            return content;
        }

        public int getIconResId() {
            return iconResId;
        }

        public double getRating() {
            return rating;
        }
    }
}

