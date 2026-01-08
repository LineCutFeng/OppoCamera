package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.ContentUris;
import android.content.Context;
import com.oplus.aiunit.vision.bvc;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class TwoPersonFaceMemories extends Memories {
    private static final String STOP_REASON_CREATE_EMPTY = "TwoPersonFaceMemories_CreateEmpty";
    private static final String STOP_REASON_CREATE_FAILED = "TwoPersonFaceMemories_CreateFailed";
    private static final String STOP_REASON_LESS_THAN_4_DAYS = "TwoPersonFaceMemories_LessThan4Days";
    private static final String STOP_REASON_SCAN_FAILED = "TwoPersonFaceMemories_ScanFailed";
    private static final String TAG = "TwoPersonFaceMemories";

    public TwoPersonFaceMemories(Context context) {
        super(context);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 3003;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 304;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        long k = gvc.k(getMemoriesId());
        if (k == 0 || ovc.b(k, System.currentTimeMillis()) >= Memories.getIntOptimalConfig("face_memories_interval")) {
            return true;
        }
        kg8.d(TAG, "prepareMemories, current time interval last TwoPersonFaceMemories time less than 4 days!");
        this.mStopReason = STOP_REASON_LESS_THAN_4_DAYS;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        Iterator it = ovc.a(gvc.e(this.mContext), 2).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String a2 = ovc.c.a((ArrayList) entry.getKey());
            long o = gvc.o(getMemoriesId(), a2);
            if (o == 0 || ovc.b(o, System.currentTimeMillis()) >= Memories.getIntOptimalConfig("same_face_memories_interval")) {
                ovc.b bVar = new ovc.b();
                bVar.f8241a = o;
                bVar.b = System.currentTimeMillis();
                List<qlc> d = gvc.d(gvc.j(this.mContext, (ArrayList) entry.getValue(), bVar, this.mMemoriesPicMin), getLabelFilterIdList());
                kg8.F(TAG, "scanMemories, filteredItemList size:" + d.size());
                if (d.size() > this.mMemoriesPicMin && createMemories(d, a2)) {
                    return true;
                }
            } else {
                kg8.e(TAG, "scanMemories, current time interval last TwoPersonFaceMemories time with same person less than 30 days!", null);
            }
        }
        this.mStopReason = STOP_REASON_SCAN_FAILED;
        return false;
    }

    private boolean createMemories(List<qlc> list, String str) {
        int i;
        if (list == null || list.isEmpty()) {
            this.mStopReason = STOP_REASON_CREATE_EMPTY;
            return false;
        }
        kg8.B(TAG, "createMemories size:" + list.size() + ", type:" + getMemoriesId());
        ovc.b c = ovc.c(list);
        String memoriesName = getMemoriesName();
        int memoriesId = getMemoriesId();
        long j = c.f8241a;
        long j2 = c.b;
        int nameType = getNameType();
        try {
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 0;
            aVar.b = 3;
            aVar.f = new bvc(memoriesId, nameType, j, j2, memoriesName, str);
            i = (int) ContentUris.parseId(aVar.a().a());
        } catch (Exception e) {
            kg8.M("MemoriesProviderHelper", e);
            i = -1;
        }
        if (i != -1) {
            return processMemoriesItems(i, list, c.f8241a, c.b);
        }
        kg8.I(TAG, "createMemories create memories failed!");
        this.mStopReason = STOP_REASON_CREATE_FAILED;
        return false;
    }
}
