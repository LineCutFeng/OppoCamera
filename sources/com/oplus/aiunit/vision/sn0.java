package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class sn0 implements s7a {
    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (cursor == null || cursor.getCount() <= 0) {
            return new ArrayList();
        }
        kg8.b("AlbumsBRComponent", 3, "getBackupAlbumRenameData, count: " + cursor.getCount());
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(new wh0(cursor));
        }
        return arrayList;
    }
}
