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
public class LastThreeMonthMemories extends Memories {
    private static final String STOP_REASON_HAS_CREATED = "LastThreeMonthMemories_HasCreated";
    private static final String STOP_REASON_LESS_THAN_3_MONTHS = "LastThreeMonthMemories_LessThan3Months";
    private static final String STOP_REASON_SCAN_SIZE_NOT_ENOUGH = "LastThreeMonthMemories_ScanSizeNotEnough";
    private static final String TAG = "LastThreeMonthMemories";

    public LastThreeMonthMemories(Context context) {
        super(context);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return createMemories(this.mMediaItemList);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 1005;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 105;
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
        if (k == 0 || ovc.l(k, System.currentTimeMillis()) >= 3) {
            return true;
        }
        kg8.d(TAG, "prepareMemories, current time interval last LastThreeMonthMemories time less than 3 months!");
        this.mStopReason = STOP_REASON_LESS_THAN_3_MONTHS;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        ovc.b bVar = new ovc.b();
        bVar.f8241a = ovc.k(-3).f8241a;
        bVar.b = ovc.k(-1).b;
        ArrayList<qlc> h = gvc.h(this.mContext, bVar, this.mMemoriesPicMin);
        kg8.B(TAG, "getDateOptimalItemList itemList size:" + h.size());
        this.mMediaItemList = gvc.d(h, getLabelFilterIdList());
        kg8.B(TAG, "getDateOptimalItemList filteredItemList size:" + this.mMediaItemList.size());
        List<qlc> list = this.mMediaItemList;
        if (list != null && list.size() > this.mMemoriesPicMin) {
            return true;
        }
        this.mStopReason = STOP_REASON_SCAN_SIZE_NOT_ENOUGH;
        return false;
    }
}
