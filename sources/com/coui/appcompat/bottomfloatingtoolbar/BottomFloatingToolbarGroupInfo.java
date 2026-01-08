package com.coui.appcompat.bottomfloatingtoolbar;

import android.graphics.RectF;
import com.oplus.aiunit.vision.kj1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
class BottomFloatingToolbarGroupInfo {
    private int mGroupId;
    private int mGroupWidth;
    private List<BottomFloatingToolbarItemInfo> mItemInfoList = new ArrayList();
    private RectF mGroupBounds = new RectF();

    public RectF getGroupBounds() {
        return this.mGroupBounds;
    }

    public int getGroupId() {
        return this.mGroupId;
    }

    public int getGroupWidth() {
        return this.mGroupWidth;
    }

    public List<BottomFloatingToolbarItemInfo> getItemInfoList() {
        return this.mItemInfoList;
    }

    public void setGroupId(int i) {
        this.mGroupId = i;
    }

    public void setGroupWidth(int i) {
        this.mGroupWidth = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BottomFloatingToolbarGroupInfo{mGroupBounds=");
        sb.append(this.mGroupBounds);
        sb.append(", mItemInfoList=");
        sb.append(this.mItemInfoList);
        sb.append(", mGroupWidth=");
        sb.append(this.mGroupWidth);
        sb.append(", mGroupId=");
        return kj1.a(sb, this.mGroupId, '}');
    }
}
