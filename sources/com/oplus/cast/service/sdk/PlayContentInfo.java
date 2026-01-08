package com.oplus.cast.service.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.vdo;
import java.util.Objects;

/* loaded from: classes7.dex */
public class PlayContentInfo implements Parcelable {
    public static final Parcelable.Creator<PlayContentInfo> CREATOR = new a();
    private String mCurrentPlayUniqueId;
    private String mCurrentPlayer;
    private String mCustomExtra;
    private int mDuration;
    private int mMuted;
    private double mPlaySpeed;
    private int mPlayState;
    private int mPosition;
    private int mVolume;

    /* loaded from: classes7.dex */
    public class a implements Parcelable.Creator<PlayContentInfo> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PlayContentInfo createFromParcel(Parcel parcel) {
            return new PlayContentInfo(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PlayContentInfo[] newArray(int i) {
            return new PlayContentInfo[i];
        }
    }

    public PlayContentInfo() {
        this.mCurrentPlayer = null;
        this.mPlayState = 0;
        this.mCurrentPlayUniqueId = null;
        this.mPosition = 0;
        this.mDuration = 0;
        this.mVolume = 0;
        this.mMuted = 0;
        this.mPlaySpeed = 1.0d;
        this.mCustomExtra = null;
    }

    public void clear() {
        this.mCurrentPlayer = null;
        this.mPlayState = 0;
        this.mCurrentPlayUniqueId = null;
        this.mPosition = 0;
        this.mDuration = 0;
        this.mVolume = 0;
        this.mMuted = 0;
        this.mPlaySpeed = 1.0d;
        this.mCustomExtra = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PlayContentInfo playContentInfo = (PlayContentInfo) obj;
        String str = this.mCurrentPlayer;
        if ((str != null && !str.equals(playContentInfo.mCurrentPlayer)) || this.mPlayState != playContentInfo.mPlayState) {
            return false;
        }
        String str2 = this.mCurrentPlayUniqueId;
        if ((str2 == null || str2.equals(playContentInfo.mCurrentPlayUniqueId)) && this.mPosition == playContentInfo.mPosition && this.mDuration == playContentInfo.mDuration) {
            return true;
        }
        return false;
    }

    public String getCurrentPlayUniqueId() {
        return this.mCurrentPlayUniqueId;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public int getMute() {
        return this.mMuted;
    }

    public double getPlaySpeed() {
        return this.mPlaySpeed;
    }

    public int getPlayState() {
        return this.mPlayState;
    }

    public String getPlayerName() {
        return this.mCurrentPlayer;
    }

    public int getPosition() {
        return this.mPosition;
    }

    public int getVolume() {
        return this.mVolume;
    }

    public String getmCustomExtra() {
        return this.mCustomExtra;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return Objects.hash(this.mCurrentPlayer, Integer.valueOf(this.mPlayState), this.mCurrentPlayUniqueId, Double.valueOf(this.mPlaySpeed), this.mCustomExtra);
    }

    public void setCurrentPlayUniqueId(String str) {
        this.mCurrentPlayUniqueId = str;
    }

    public void setCustomExtra(String str) {
        this.mCustomExtra = str;
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    public void setMute(int i) {
        this.mMuted = i;
    }

    public void setPlaySpeed(double d) {
        this.mPlaySpeed = d;
    }

    public void setPlayState(int i) {
        this.mPlayState = i;
    }

    public void setPlayerName(String str) {
        this.mCurrentPlayer = str;
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    public void setVolume(int i) {
        this.mVolume = i;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("PlayInfo{mCurrentPlayer='");
        sb.append(this.mCurrentPlayer);
        sb.append("', mPlayState='");
        sb.append(this.mPlayState);
        sb.append("', mCurrentPlayUniqueId='");
        sb.append(this.mCurrentPlayUniqueId);
        sb.append("', mPosition=");
        sb.append(this.mPosition);
        sb.append(", mDuration='");
        sb.append(this.mDuration);
        sb.append("', mVolume='");
        sb.append(this.mVolume);
        sb.append("', mMuted='");
        sb.append(this.mMuted);
        sb.append("', mPlaySpeed='");
        sb.append(this.mPlaySpeed);
        sb.append("', mCustomExtra='");
        return vdo.a(sb, this.mCustomExtra, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mCurrentPlayer);
        parcel.writeInt(this.mPlayState);
        parcel.writeString(this.mCurrentPlayUniqueId);
        parcel.writeInt(this.mPosition);
        parcel.writeInt(this.mDuration);
        parcel.writeInt(this.mVolume);
        parcel.writeInt(this.mMuted);
        parcel.writeDouble(this.mPlaySpeed);
        parcel.writeString(this.mCustomExtra);
    }

    public PlayContentInfo(Parcel parcel) {
        this.mCurrentPlayer = null;
        this.mPlayState = 0;
        this.mCurrentPlayUniqueId = null;
        this.mPosition = 0;
        this.mDuration = 0;
        this.mVolume = 0;
        this.mMuted = 0;
        this.mPlaySpeed = 1.0d;
        this.mCustomExtra = null;
        this.mCurrentPlayer = parcel.readString();
        this.mPlayState = parcel.readInt();
        this.mCurrentPlayUniqueId = parcel.readString();
        this.mPosition = parcel.readInt();
        this.mDuration = parcel.readInt();
        this.mVolume = parcel.readInt();
        this.mMuted = parcel.readInt();
        this.mPlaySpeed = parcel.readDouble();
        this.mCustomExtra = parcel.readString();
    }
}
