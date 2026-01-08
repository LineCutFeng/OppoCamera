package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.Context;
import android.database.Cursor;
import android.icu.util.Calendar;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.yfa;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;

/* loaded from: classes9.dex */
public class DayLastYearMemories extends Memories {
    private static final int DAY_LAST_YEAR_OFFSET = -1;
    private static final String STOP_REASON_HAS_CREATED = "DayLastYearMemories_HasCreated";
    private static final String STOP_REASON_SCAN_SIZE_NOT_ENOUGH = "DayLastYearMemories_ScanSizeNotEnough";
    private static final String TAG = "DayLastYearMemories";

    public DayLastYearMemories(Context context) {
        super(context);
    }

    private boolean hasMemoriesCreated() {
        Throwable th;
        Exception e;
        Cursor cursor;
        try {
            Cursor cursor2 = null;
            try {
                ovc.b h = ovc.h(0);
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 3;
                aVar.f = new String[]{"type", "taken"};
                aVar.g = "type = " + getMemoriesId() + " AND taken BETWEEN " + h.f8241a + " AND " + h.b;
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(aVar.b());
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    kg8.M(TAG, e);
                    yfa.a(cursor2);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    yfa.a(cursor2);
                    throw th;
                }
                if (cursor.getCount() != 0) {
                    yfa.a(cursor);
                    return true;
                }
            }
            yfa.a(cursor);
            return false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return createMemories(this.mMediaItemList);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 4001;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 406;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean needShowNotification() {
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        if (!hasMemoriesCreated()) {
            return true;
        }
        kg8.d(TAG, "prepareMemories, DayLastYearMemories has created today!");
        this.mStopReason = STOP_REASON_HAS_CREATED;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        ovc.b bVar = new ovc.b();
        Calendar instance = Calendar.getInstance();
        instance.set(1, instance.get(1) - 1);
        bVar.f8241a = ovc.f(instance);
        bVar.b = ovc.e(instance);
        this.mMediaItemList = gvc.d(gvc.h(this.mContext, bVar, this.mMemoriesPicMin), getLabelFilterIdList());
        kg8.d(TAG, "scanMemories, mMediaItemList size:" + this.mMediaItemList.size());
        if (this.mMediaItemList.size() > this.mMemoriesPicMin) {
            return true;
        }
        this.mStopReason = STOP_REASON_SCAN_SIZE_NOT_ENOUGH;
        return false;
    }
}
