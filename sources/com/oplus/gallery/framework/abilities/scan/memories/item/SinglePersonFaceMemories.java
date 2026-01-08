package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.aw;
import com.oplus.aiunit.vision.bel;
import com.oplus.aiunit.vision.bvc;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.puc;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.yfa;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public class SinglePersonFaceMemories extends Memories {
    private static final String STOP_REASON_CREATED_FAILED = "SinglePersonFaceMemories_CreatedFailed";
    private static final String STOP_REASON_ITEM_LIST_EMPTY = "SinglePersonFaceMemories_ItemListEmpty";
    private static final String STOP_REASON_LESS_THAN_4_DAYS = "SinglePersonFaceMemories_LessThan4Days";
    private static final String STOP_REASON_SCAN_FAILED = "SinglePersonFaceMemories_ScanFailed";
    private static final String TAG = "SinglePersonFaceMemories";
    private int mNameType = -1;

    public SinglePersonFaceMemories(Context context) {
        super(context);
    }

    private String getName(String str) {
        if (TextUtils.isEmpty(str)) {
            return getMemoriesName();
        }
        long parseLong = Long.parseLong(str);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 9;
        aVar.f = new String[]{"group_name"};
        aVar.g = aw.a("group_id = ", parseLong);
        aVar.m = new bel("group_name");
        return (String) j35.b.c(aVar.b());
    }

    private static int getPictureCountOfSingleFace(Context context, long j) {
        Throwable th;
        Exception e;
        try {
            int i = 0;
            Cursor cursor = null;
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(gvc.r(context));
                sb.append(" AND (invalid IN (0,4)) AND is_recycled != 1 AND group_id = ");
                Pattern pattern = m65.f7057a;
                sb.append(j);
                sb.append(" AND is_single_face = 1 ");
                String sb2 = sb.toString();
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.f = m65.l();
                aVar.g = sb2;
                aVar.m = new e93();
                Cursor cursor2 = (Cursor) j35.b.c(aVar.b());
                if (cursor2 != null) {
                    try {
                        if (cursor2.moveToNext()) {
                            i = cursor2.getInt(0);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor = cursor2;
                        kg8.I(TAG, "getPictureCountOfSingleFace exception:" + e);
                        yfa.a(cursor);
                        return i;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursor2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
                yfa.a(cursor2);
            } catch (Exception e3) {
                e = e3;
            }
            return i;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 3002;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        if (this.mNameType < 0) {
            this.mNameType = puc.b[puc.f.nextInt(2)];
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
        kg8.d(TAG, "prepareMemories,current time interval last SinglePersonFaceMemories time less than 4 days!");
        this.mStopReason = STOP_REASON_LESS_THAN_4_DAYS;
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a0  */
    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean scanMemories() {
        /*
        // Method dump skipped, instructions count: 333
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.memories.item.SinglePersonFaceMemories.scanMemories():boolean");
    }

    private boolean createMemories(List<qlc> list, String str) {
        int i;
        if (list == null || list.isEmpty()) {
            this.mStopReason = STOP_REASON_ITEM_LIST_EMPTY;
            return false;
        }
        kg8.B(TAG, "createMemories size:" + list.size() + ", type:" + getMemoriesId());
        ovc.b c = ovc.c(list);
        String name = getName(str);
        int memoriesId = getMemoriesId();
        long j = c.f8241a;
        long j2 = c.b;
        int nameType = getNameType();
        try {
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 0;
            aVar.b = 3;
            aVar.f = new bvc(memoriesId, nameType, j, j2, name, str);
            i = (int) ContentUris.parseId(aVar.a().a());
        } catch (Exception e) {
            kg8.M("MemoriesProviderHelper", e);
            i = -1;
        }
        if (i != -1) {
            return processMemoriesItems(i, list, c.f8241a, c.b);
        }
        kg8.I(TAG, "createMemories create memories failed!");
        this.mStopReason = STOP_REASON_CREATED_FAILED;
        return false;
    }
}
