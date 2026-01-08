package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.baidu.platform.comjni.map.basemap.NABaseMap;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j61 implements s7a {
    public static String a(StringBuilder sb, float f, String str) {
        sb.append(f);
        sb.append(str);
        return sb.toString();
    }

    public static void b(NABaseMap nABaseMap) {
        NABaseMap.a(nABaseMap).readLock().unlock();
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Void r2 = (Void) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_favorite", (Integer) 1);
        return contentValues;
    }
}
