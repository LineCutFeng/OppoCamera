package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.cic;
import com.videoeditor.requestconverter.data.networkdata.BaseItemOfCategoryBean;
import java.util.List;

/* loaded from: classes4.dex */
public class BaseCategoryResponseBean<T extends BaseItemOfCategoryBean> {
    @SerializedName("categoryId")
    private int mCategoryId;
    @SerializedName("list")
    private List<T> mItemOfCategoryBeanList;
    @SerializedName("number")
    private int mNumber;
    @SerializedName("offset")
    private int mOffset;
    @SerializedName("sum")
    private int mSum;

    public int getCategoryId() {
        return this.mCategoryId;
    }

    public List<T> getItemOfCategoryBeanList() {
        return this.mItemOfCategoryBeanList;
    }

    public int getNumber() {
        return this.mNumber;
    }

    public int getOffset() {
        return this.mOffset;
    }

    public int getSum() {
        return this.mSum;
    }

    public void setCategoryId(int i) {
        this.mCategoryId = i;
    }

    public void setItemOfCategoryBeanList(List<T> list) {
        this.mItemOfCategoryBeanList = list;
    }

    public void setNumber(int i) {
        this.mNumber = i;
    }

    public void setOffset(int i) {
        this.mOffset = i;
    }

    public void setSum(int i) {
        this.mSum = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseCategoryResponseBean{mItemOfCategoryBeanList='");
        sb.append(this.mItemOfCategoryBeanList);
        sb.append("', mNumber='");
        sb.append(this.mNumber);
        sb.append("', mSum='");
        sb.append(this.mSum);
        sb.append("', mOffset='");
        sb.append(this.mOffset);
        sb.append("', mCategoryId='");
        return cic.a(sb, this.mCategoryId, "'}");
    }
}
