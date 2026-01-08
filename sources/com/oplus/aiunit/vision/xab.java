package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IqaQualityScanner.kt */
/* loaded from: classes9.dex */
public final class xab extends wt1 {
    public final String f = "IqaQualityScanner";
    public final tab g;
    public final uab h;

    public xab(Context context) {
        super(context);
        tab tab = new tab(context);
        this.g = tab;
        this.h = new uab(context, tab);
    }

    @Override // com.oplus.aiunit.vision.io
    public final rxj c() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.io
    public final b3d d() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.io
    public final String f() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.wt1
    public final Map l(ArrayList arrayList) {
        int i;
        HashMap hashMap;
        Intrinsics.checkNotNullParameter(arrayList, "dataList");
        int i2 = this.d;
        HashMap hashMap2 = null;
        if (!arrayList.isEmpty()) {
            if (i2 < 0) {
                i = 0;
            } else {
                i = 1;
            }
            int i3 = 999 - i;
            ArrayList arrayList2 = new ArrayList();
            int size = ((arrayList.size() - 1) / i3) + 1;
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 * i3;
                i4++;
                arrayList2.add(arrayList.subList(i5, Math.min(i4 * i3, arrayList.size())));
            }
            HashMap hashMap3 = new HashMap();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                if (list == null || list.isEmpty()) {
                    hashMap = null;
                } else {
                    hashMap = new HashMap();
                    String str = "quality_score IS NOT NULL AND " + m65.G(list.size(), "_data");
                    String[] C = m65.C(list);
                    if (i2 >= 0) {
                        str = eq.a(str, " AND quality_version >= ?");
                        C = (String[]) Arrays.copyOf(C, C.length + 1);
                        C[C.length - 1] = String.valueOf(i2);
                    }
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 0;
                    aVar.f = new String[]{"_data", "quality_score"};
                    aVar.g = str;
                    aVar.h = C;
                    aVar.m = new e93();
                    Cursor cursor = (Cursor) qci.a(aVar);
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() > 0) {
                                int columnIndex = cursor.getColumnIndex("_data");
                                int columnIndex2 = cursor.getColumnIndex("quality_score");
                                while (cursor.moveToNext()) {
                                    hashMap.put(cursor.getString(columnIndex), Float.valueOf(cursor.getFloat(columnIndex2)));
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                cursor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                }
                hashMap3.putAll(hashMap);
            }
            hashMap2 = hashMap3;
        }
        if (hashMap2 == null) {
            return MapsKt.emptyMap();
        }
        return hashMap2;
    }

    @Override // com.oplus.aiunit.vision.wt1
    public final void m(HashMap hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "newFeatureMap");
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (arrayList.isEmpty() || ((List) arrayList.get(arrayList.size() - 1)).size() >= 500) {
                arrayList.add(new ArrayList());
            }
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.e.put("no-notify", "1");
            aVar.g = "_data = ? ";
            aVar.h = new String[]{(String) entry.getKey()};
            aVar.f = new zs8(i, entry);
            ((List) arrayList.get(arrayList.size() - 1)).add(new h6n(aVar));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 0;
            aVar2.b = 0;
            aVar2.b((List) it.next());
            new nz1(aVar2).a();
        }
        if (!arrayList.isEmpty()) {
            u7n.b(null, 0, 0);
        }
    }
}
