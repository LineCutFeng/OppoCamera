package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemoriesAlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class gtc extends vi0 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gtc(fue fue, boolean z) {
        super(fue, "/Memories/MemoriesAlbumSet", z);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter("/Memories/MemoriesAlbumSet", "modelType");
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void prepareCoverItems(int i, int i2) {
        etc etc;
        long currentTimeMillis;
        fue c;
        int i3;
        wmc mediaSet = getMediaSet();
        Cursor cursor = null;
        if (mediaSet instanceof etc) {
            etc = (etc) mediaSet;
        } else {
            etc = null;
        }
        if (etc != null) {
            ArrayList<wmc> arrayList = etc.r;
            int size = arrayList.size();
            int i4 = i + i2;
            if (i < 0 || i2 < 1 || i4 > size) {
                StringBuilder a2 = bl2.a("prepareCoverItemsBatch exception, , start:", i, ", count:", i2, ", size:");
                a2.append(size);
                kg8.G(3, "MemoriesAlbumSet", a2.toString());
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            while (i < i4) {
                ssc ssc = (ssc) arrayList.get(i);
                if (ssc.e.isEmpty()) {
                    kg8.b("MemoriesAlbumSet", 3, "prepareCoverItemsBatch, need prepare covers.");
                    arrayList2.add(ssc);
                }
                i++;
            }
            if (!arrayList2.isEmpty() && !arrayList2.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                HashMap hashMap = new HashMap();
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    try {
                        if (!(((ssc) arrayList2.get(i7)).y == null || (i3 = ((ssc) arrayList2.get(i7)).y.b) == 0)) {
                            arrayList3.add(Integer.valueOf(i3));
                            hashMap.put(String.valueOf(i3), (ssc) arrayList2.get(i7));
                        }
                    } catch (Exception unused) {
                        i6++;
                    }
                }
                StringBuilder a3 = be8.a("loadAllMemoriesCover warning invalidMemoriesIdCount:", i6, "  needCount:");
                a3.append(arrayList2.size());
                kg8.b("MemoriesHelper", 5, a3.toString());
                if (i6 < arrayList2.size()) {
                    try {
                        try {
                            currentTimeMillis = System.currentTimeMillis();
                            cursor = utc.f(arrayList3);
                            if (bi8.d0()) {
                                kg8.b("MemoriesHelper", 5, "[loadAllMemoriesCoverImpl] queryTime :" + (System.currentTimeMillis() - currentTimeMillis));
                            }
                        } catch (Exception e) {
                            kg8.l("MemoriesHelper", 3, "[loadAllMemoriesCoverImpl] query Exception: ", e);
                        }
                        if (!(cursor == null || cursor.getCount() == 0)) {
                            HashMap hashMap2 = new HashMap();
                            int columnIndex = cursor.getColumnIndex("set_id");
                            while (cursor.moveToNext()) {
                                int i8 = cursor.getInt(0);
                                int i9 = cursor.getInt(14);
                                int i10 = cursor.getInt(columnIndex);
                                if (i9 == 1) {
                                    c = uvb.q0.c(i8);
                                } else if (i9 == 3) {
                                    c = lxb.n0.c(i8);
                                }
                                qwb j0 = qwb.j0(c, cursor);
                                String valueOf = String.valueOf(i10);
                                List list = (List) hashMap2.getOrDefault(valueOf, new ArrayList());
                                if (list != null) {
                                    list.add(j0);
                                    hashMap2.put(valueOf, list);
                                }
                            }
                            for (String str : hashMap2.keySet()) {
                                ssc ssc2 = (ssc) hashMap.get(str);
                                if (ssc2 != null) {
                                    i5++;
                                    ssc2.C0((List) hashMap2.get(str));
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("[loadAllMemoriesCoverImpl] moveToNextTime cost:");
                            kg8 kg8 = kg8.f6299a;
                            sb.append(System.currentTimeMillis() - currentTimeMillis);
                            sb.append("  loadCount:");
                            sb.append(i5);
                            kg8.b("MemoriesHelper", 5, sb.toString());
                        }
                        kg8.G(3, "MemoriesHelper", "[loadAllMemoriesCoverImpl] cursor is null!");
                    } finally {
                        yfa.a(null);
                    }
                }
            }
        }
    }
}
