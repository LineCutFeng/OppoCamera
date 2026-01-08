package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.Context;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class LastWeekMemories extends Memories {
    private static final String STOP_REASON_HAS_CREATED = "LastWeekMemories_HasCreated";
    private static final String STOP_REASON_LESS_THAN_1_WEEK = "LastWeekMemories_LessThan1Week";
    private static final String STOP_REASON_SCAN_SIZE_NOT_ENOUGH = "LastWeekMemories_ScanSizeNotEnough";
    private static final String TAG = "LastWeekMemories";

    public LastWeekMemories(Context context) {
        super(context);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return createMemories(this.mMediaItemList);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 1001;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 101;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        if (gvc.w(getMemoriesGroupType())) {
            kg8.B(TAG, "prepareMemories, optimal date memories has created in this week!");
            this.mStopReason = STOP_REASON_HAS_CREATED;
            return false;
        }
        long k = gvc.k(getMemoriesId());
        if (k == 0 || ovc.o(k, System.currentTimeMillis()) >= 1) {
            return true;
        }
        kg8.d(TAG, "prepareMemories, current time interval last LastWeekMemories time less than 1 week!");
        this.mStopReason = STOP_REASON_LESS_THAN_1_WEEK;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        ArrayList<qlc> h = gvc.h(this.mContext, ovc.n(-1), this.mMemoriesPicMin);
        kg8.B(TAG, "scanMemories itemList size:" + h.size());
        this.mMediaItemList = gvc.d(h, getLabelFilterIdList());
        kg8.B(TAG, "scanMemories filteredItemList size:" + this.mMediaItemList.size());
        List<qlc> list = this.mMediaItemList;
        if (list != null && list.size() > this.mMemoriesPicMin) {
            return true;
        }
        this.mStopReason = STOP_REASON_SCAN_SIZE_NOT_ENOUGH;
        return false;
    }
}
