package com.example.eventapp2024_2025;

import android.graphics.Bitmap;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(
        foreignKeys = {
                @ForeignKey(
                        entity = User.class,//يعني الجدول الأب اللي بدنا نربط عليه هو جدول User
                        parentColumns = {"userId"},//يعني العمود الموجود في جدول User اللي بنربط عليه
                        childColumns = {"eventOrganizer"}//يعني العمود الموجود داخل جدول Event واللي رح يحمل قيمة userId
                ),
                @ForeignKey(
                        entity = Category.class,
                        parentColumns = {"categoryId"},
                        childColumns = "eventCategory")
        }
)
public class Event {
    @PrimaryKey(autoGenerate = true)
    private int eventId;

    private String eventTitle;

    private String eventLocation;

    private Date eventDate;

    private int eventOrganizer;

    private double ticketPrice;

    private String eventDescription;

    private int eventCategory;

    private Bitmap eventPhoto;

    private boolean isVirtual;

    private int numberOfTickets;

    public Event(String eventTitle, String eventLocation, Date eventDate, int eventOrganizer, double ticketPrice, String eventDescription, int eventCategory, Bitmap eventPhoto, boolean isVirtual, int numberOfTickets) {
        this.eventTitle = eventTitle;
        this.eventLocation = eventLocation;
        this.eventDate = eventDate;
        this.eventOrganizer = eventOrganizer;
        this.ticketPrice = ticketPrice;
        this.eventDescription = eventDescription;
        this.eventCategory = eventCategory;
        this.eventPhoto = eventPhoto;
        this.isVirtual = isVirtual;
        this.numberOfTickets = numberOfTickets;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getEventTitle() {
        return eventTitle;
    }

    public void setEventTitle(String eventTitle) {
        this.eventTitle = eventTitle;
    }

    public String getEventLocation() {
        return eventLocation;
    }

    public void setEventLocation(String eventLocation) {
        this.eventLocation = eventLocation;
    }

    public Date getEventDate() {
        return eventDate;
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }

    public int getEventOrganizer() {
        return eventOrganizer;
    }

    public void setEventOrganizer(int eventOrganizer) {
        this.eventOrganizer = eventOrganizer;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getEventDescription() {
        return eventDescription;
    }

    public void setEventDescription(String eventDescription) {
        this.eventDescription = eventDescription;
    }

    public int getEventCategory() {
        return eventCategory;
    }

    public void setEventCategory(int eventCategory) {
        this.eventCategory = eventCategory;
    }

    public Bitmap getEventPhoto() {
        return eventPhoto;
    }

    public void setEventPhoto(Bitmap eventPhoto) {
        this.eventPhoto = eventPhoto;
    }

    public boolean isVirtual() {
        return isVirtual;
    }

    public void setVirtual(boolean virtual) {
        isVirtual = virtual;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }
}
