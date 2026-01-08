package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes4.dex */
public class MusicResponseBean {
    @SerializedName("category")
    private String mCategory;
    @SerializedName("number")
    private int mNumber;
    @SerializedName("offset")
    private int mOffset;
    @SerializedName("songList")
    private List<SongListBean> mSongList;
    @SerializedName("sum")
    private int mSum;

    public String getCategory() {
        return this.mCategory;
    }

    public int getNumber() {
        return this.mNumber;
    }

    public int getOffset() {
        return this.mOffset;
    }

    public List<SongListBean> getSongList() {
        return this.mSongList;
    }

    public int getSum() {
        return this.mSum;
    }

    public void setCategory(String str) {
        this.mCategory = str;
    }

    public void setNumber(int i) {
        this.mNumber = i;
    }

    public void setOffset(int i) {
        this.mOffset = i;
    }

    public void setSongList(List<SongListBean> list) {
        this.mSongList = list;
    }

    public void setSum(int i) {
        this.mSum = i;
    }
}
