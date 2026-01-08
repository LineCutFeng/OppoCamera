package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.session.MediaLibraryService;
import java.util.ArrayList;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class z51 implements s7a, Bundleable.Creator {
    public static double a(double d, double d2, double d3, double d4) {
        return ((d - d2) * d3) + d4;
    }

    public static String b(int i, String str, int i2) {
        return i + str + i2;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(cursor.getString(0));
        }
        kg8.b("FavoritesProviderHelper", 3, "getAllPathList size: " + arrayList.size());
        return arrayList;
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return MediaLibraryService.LibraryParams.a(bundle);
    }
}
