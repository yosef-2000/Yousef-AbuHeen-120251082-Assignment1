
package com.example.eventapp2024_2025;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.eventapp2024_2025.databinding.ItemEventBinding;

import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    List<Event> events;

    public EventAdapter(List<Event> events) {
        this.events = events;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        ItemEventBinding binding = ItemEventBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);

        return new EventViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {

        Event event = events.get(position);

        holder.binding.eventTitleTv.setText(event.getEventTitle());

        holder.binding.eventLocationTv.setText(event.getEventLocation());

        holder.binding.eventDateTv.setText(event.getEventDate().toString());

        holder.binding.ticketPriceTv.setText("Ticket Price: " + event.getTicketPrice());

        holder.binding.eventPhotoIv.setImageBitmap(event.getEventPhoto());
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    public class EventViewHolder extends RecyclerView.ViewHolder {

        ItemEventBinding binding;

        public EventViewHolder(ItemEventBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
