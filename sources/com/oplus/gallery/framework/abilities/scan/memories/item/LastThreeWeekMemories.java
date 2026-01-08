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
public class LastThreeWeekMemories extends Memories {
    private static final String STOP_REASON_CREATED_IN_DATE_RANGE = "LastThreeWeekMemories_CreatedInDateRange";
    private static final String STOP_REASON_HAS_CREATED = "LastThreeWeekMemories_HasCreated";
    private static final String STOP_REASON_LESS_THAN_3_WEEKS = "LastThreeWeekMemories_LessThan3Weeks";
    private static final String STOP_REASON_SCAN_SIZE_NOT_ENOUGH = "LastThreeWeekMemories_ScanSizeNotEnough";
    private static final String TAG = "LastThreeWeekMemories";

    public LastThreeWeekMemories(Context context) {
        super(context);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return createMemories(this.mMediaItemList);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 1003;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 103;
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
        if (k == 0 || ovc.o(k, System.currentTimeMillis()) >= 3) {
            return true;
        }
        kg8.d(TAG, "prepareMemories, current time interval last LastThreeWeekMemories time less than 3 weeks!");
        this.mStopReason = STOP_REASON_LESS_THAN_3_WEEKS;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        ovc.b bVar = new ovc.b();
        bVar.f8241a = ovc.n(-3).f8241a;
        bVar.b = ovc.n(-1).b;
        ovc.b bVar2 = new ovc.b();
        bVar2.f8241a = ovc.n(-2).f8241a;
        bVar2.b = bVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(1001);
        arrayList.add(1002);
        if (gvc.x(bVar2, arrayList)) {
            kg8.e(TAG, "scanMemories, memories has created in date range!", null);
            this.mStopReason = STOP_REASON_CREATED_IN_DATE_RANGE;
            return false;
        }
        ArrayList<qlc> h = gvc.h(this.mContext, bVar, this.mMemoriesPicMin);
        kg8.F(TAG, "scanMemories itemList size:" + h.size());
        this.mMediaItemList = gvc.d(h, getLabelFilterIdList());
        kg8.F(TAG, "scanMemories filteredItemList size:" + this.mMediaItemList.size());
        List<qlc> list = this.mMediaItemList;
        if (list != null && list.size() > this.mMemoriesPicMin) {
            return true;
        }
        this.mStopReason = STOP_REASON_SCAN_SIZE_NOT_ENOUGH;
        return false;
    }
}
