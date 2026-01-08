package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.ContentUris;
import android.content.Context;
import com.oplus.aiunit.vision.bvc;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.puc;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import java.util.List;

/* loaded from: classes9.dex */
public class BabyMemories extends Memories {
    private static final String STOP_REASON_CREATE_EMPTY = "BabyMemories_CreateEmpty";
    private static final String STOP_REASON_CREATE_FAILED = "BabyMemories_CreateFailed";
    private static final String STOP_REASON_LESS_THAN_4_DAYS = "BabyMemories_LessThan4Days";
    private static final String STOP_REASON_SCAN_FAILED = "BabyMemories_ScanFailed";
    private static final String TAG = "BabyMemories";
    private int mNameType = -1;

    public BabyMemories(Context context) {
        super(context);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 3006;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        if (this.mNameType < 0) {
            this.mNameType = puc.c[puc.f.nextInt(2)];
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
        if (k == 0 || ovc.b(k, System.currentTimeMillis()) >= Memories.getIntOptimalConfig("face_memories_interval")) {
            return true;
        }
        kg8.d(TAG, "prepareMemories, current time interval last BabyMemories time less than 4 days!");
        this.mStopReason = STOP_REASON_LESS_THAN_4_DAYS;
        return false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x005c */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean scanMemories() {
        /*
        // Method dump skipped, instructions count: 283
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.memories.item.BabyMemories.scanMemories():boolean");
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
