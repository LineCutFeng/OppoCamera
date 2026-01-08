package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.Context;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.puc;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.zhb;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class WeddingMemories extends Memories {
    private static final String KEY_LABEL_WEDDING = "婚礼";
    private static final float LABEL_PIC_PERCENT = 0.5f;
    private static final String STOP_REASON_HIGH_PRIORITY = "WeddingMemories_HighPriority";
    private static final String STOP_REASON_LABEL_NOT_EXIST = "WeddingMemories_LabelNotExist";
    private static final String STOP_REASON_SCAN_FAILED = "WeddingMemories_ScanFailed";
    private static final String TAG = "WeddingMemories";
    private int mNameType = -1;
    private int mLabelId = -1;

    public WeddingMemories(Context context) {
        super(context);
    }

    private boolean allowMemoriesCreate(List<qlc> list, long j) {
        this.mStopSubReason = null;
        ovc.b c = ovc.c(list);
        if (c == null) {
            kg8.I(TAG, "allowMemoriesCreate, dateRange is null!");
            this.mStopSubReason = "_DateRangeNull";
            return false;
        } else if (ovc.g(c.b, j) <= 0) {
            kg8.d(TAG, "allowMemoriesCreate, memories is not before today!");
            this.mStopSubReason = "_NotBeforeToday";
            return false;
        } else if (!gvc.u(c, getMemoriesId())) {
            return true;
        } else {
            kg8.d(TAG, "allowMemoriesCreate, memories has created in date range:" + c);
            this.mStopSubReason = "_CreatedInDateRange";
            return false;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 4004;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        if (this.mNameType < 0) {
            this.mNameType = puc.d[puc.f.nextInt(2)];
        }
        return this.mNameType;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean needShowNotification() {
        return isHighPriorityMemories();
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        this.mLabelId = zhb.d(KEY_LABEL_WEDDING);
        if (!isHighPriorityMemories()) {
            return true;
        }
        ovc.b h = ovc.h(-7);
        boolean t = gvc.t(h, this.mLabelId);
        kg8.B(TAG, "prepareMemories hasLabelExist:" + t + ",dateRange:" + h);
        if (!t) {
            this.mStopReason = STOP_REASON_LABEL_NOT_EXIST;
        }
        return t;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        LinkedHashMap<ovc.b, Integer> i = ovc.i(this.mContext, (int) (((float) this.mMemoriesPicMin) * 0.5f), this.mLabelId);
        long currentTimeMillis = System.currentTimeMillis();
        for (Map.Entry<ovc.b, Integer> entry : i.entrySet()) {
            List<qlc> d = gvc.d(gvc.h(this.mContext, entry.getKey(), this.mMemoriesPicMin), getLabelFilterIdList());
            this.mMediaItemList = d;
            boolean allowMemoriesCreate = allowMemoriesCreate(d, currentTimeMillis);
            StringBuilder a2 = ddo.a("scanMemories, allowMemoriesCreate:", allowMemoriesCreate, ",mMediaItemList size:");
            a2.append(this.mMediaItemList.size());
            kg8.d(TAG, a2.toString());
            if (allowMemoriesCreate && this.mMediaItemList.size() > this.mMemoriesPicMin) {
                if (((float) entry.getValue().intValue()) >= ((float) this.mMediaItemList.size()) * 0.5f) {
                    return createMemories(this.mMediaItemList);
                }
                this.mStopSubReason = "_OverSize";
            } else if (this.mStopSubReason == null) {
                this.mStopSubReason = "_ScanSizeNotEnough";
            }
            if (isHighPriorityMemories()) {
                this.mStopReason = STOP_REASON_HIGH_PRIORITY + this.mStopSubReason;
                return false;
            }
        }
        this.mStopReason = STOP_REASON_SCAN_FAILED + this.mStopSubReason;
        return false;
    }
}
