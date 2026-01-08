package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.Context;
import android.icu.util.Calendar;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes9.dex */
public class LastMonthMemories extends Memories {
    private static final String STOP_REASON_CREATED_IN_DATE_RANGE = "LastMonthMemories_CreatedInDateRange";
    private static final String STOP_REASON_HAS_CREATED = "LastMonthMemories_HasCreated";
    private static final String STOP_REASON_LESS_THAN_1_MONTH = "LastMonthMemories_LessThan1Month";
    private static final String STOP_REASON_SCAN_SIZE_NOT_ENOUGH = "LastMonthMemories_ScanSizeNotEnough";
    private static final String TAG = "LastMonthMemories";

    public LastMonthMemories(Context context) {
        super(context);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return createMemories(this.mMediaItemList);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 1004;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 104;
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
        if (k == 0 || ovc.l(k, System.currentTimeMillis()) >= 1) {
            return true;
        }
        kg8.d(TAG, "prepareMemories, current time interval last LastMonthMemories time less than 1 month!");
        this.mStopReason = STOP_REASON_LESS_THAN_1_MONTH;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        ovc.b k = ovc.k(-1);
        ovc.b bVar = new ovc.b();
        Date date = new Date(k.f8241a);
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i = 7;
        int i2 = instance.get(7);
        if (i2 == 1) {
            i = 8;
        } else if (i2 != 2) {
            i = 14 - (i2 - 2);
        }
        Date date2 = new Date(k.f8241a);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        instance2.add(5, i);
        bVar.f8241a = instance2.getTime().getTime();
        bVar.b = k.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(1001);
        arrayList.add(1002);
        arrayList.add(1003);
        if (gvc.x(bVar, arrayList)) {
            kg8.e(TAG, "getDateOptimalItemList:memories has created in date range!", null);
            this.mStopReason = STOP_REASON_CREATED_IN_DATE_RANGE;
            return false;
        }
        ArrayList<qlc> h = gvc.h(this.mContext, k, this.mMemoriesPicMin);
        kg8.F(TAG, "getDateOptimalItemList itemList size:" + h.size());
        this.mMediaItemList = gvc.d(h, getLabelFilterIdList());
        kg8.F(TAG, "getDateOptimalItemList filteredItemList size:" + this.mMediaItemList.size());
        List<qlc> list = this.mMediaItemList;
        if (list != null && list.size() > this.mMemoriesPicMin) {
            return true;
        }
        this.mStopReason = STOP_REASON_SCAN_SIZE_NOT_ENOUGH;
        return false;
    }
}
