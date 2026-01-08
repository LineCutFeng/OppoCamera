package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.puc;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.zhb;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class PetMemories extends Memories {
    private static final String KEY_LABEL_PET = "宠物";
    private static final String STOP_REASON_LESS_THAN_30_DAYS = "PetMemories_LessThan30Days";
    private static final String STOP_REASON_SCAN_SIZE_NOT_ENOUGH = "PetMemories_ScanSizeNotEnough";
    private static final String TAG = "PetMemories";
    private int mNameType = -1;
    private long mLastMemoriesTime = 0;

    public PetMemories(Context context) {
        super(context);
    }

    private ArrayList<qlc> getItemListOfPet(Context context, ovc.b bVar, int i) {
        Throwable th;
        Exception e;
        Cursor cursor;
        try {
            ArrayList arrayList = new ArrayList();
            Cursor cursor2 = null;
            try {
                int d = zhb.d(KEY_LABEL_PET);
                String r = gvc.r(context);
                String str = r.replace("_data ", "local_media._data ") + " AND scene_id = " + d + " AND " + m65.m("scan_label") + " AND is_recycled != 1 AND datetaken BETWEEN " + bVar.f8241a + " AND " + bVar.b + " GROUP BY local_media._id;";
                gfi.a aVar = new gfi.a();
                aVar.f6623a = 0;
                aVar.b = 20;
                aVar.h = new e93();
                aVar.f = "SELECT local_media._id FROM local_media INNER JOIN scan_label ON local_media._data=scan_label._data WHERE " + str.toString();
                aVar.g = null;
                cursor = (Cursor) j35.b.d(aVar.a());
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    kg8.I(TAG, "getItemListOfPet exception:" + e);
                    yfa.a(cursor2);
                    return gvc.l(context, arrayList);
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    yfa.a(cursor2);
                    throw th;
                }
                if (cursor.getCount() > i) {
                    int columnIndex = cursor.getColumnIndex("_id");
                    while (cursor.moveToNext()) {
                        arrayList.add(Integer.valueOf(cursor.getInt(columnIndex)));
                    }
                    yfa.a(cursor);
                    return gvc.l(context, arrayList);
                }
            }
            kg8.I(TAG, "getItemListOfPet, pic count is less than " + i + ",dataRange =" + bVar);
            yfa.a(cursor);
            return null;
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
        return 5001;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        if (this.mNameType < 0) {
            this.mNameType = puc.e[puc.f.nextInt(2)];
        }
        return this.mNameType;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        long k = gvc.k(getMemoriesId());
        this.mLastMemoriesTime = k;
        if (k == 0 || ovc.b(k, System.currentTimeMillis()) >= Memories.getIntOptimalConfig("pet_memories_interval")) {
            return true;
        }
        kg8.d(TAG, "prepareMemories, current time interval last PetMemories taken time less than 30 days!");
        this.mStopReason = STOP_REASON_LESS_THAN_30_DAYS;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        ovc.b bVar = new ovc.b();
        bVar.f8241a = this.mLastMemoriesTime;
        bVar.b = System.currentTimeMillis();
        this.mMediaItemList = gvc.d(getItemListOfPet(this.mContext, bVar, this.mMemoriesPicMin), getLabelFilterIdList());
        kg8.d(TAG, "scanMemories, mMediaItemList size:" + this.mMediaItemList.size());
        if (this.mMediaItemList.size() > this.mMemoriesPicMin) {
            return true;
        }
        this.mStopReason = STOP_REASON_SCAN_SIZE_NOT_ENOUGH;
        return false;
    }
}
