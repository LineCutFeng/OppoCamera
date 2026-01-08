package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;

/* compiled from: MediaIdToLocalIdConvert.kt */
/* loaded from: classes8.dex */
public final class olc implements s7a<Cursor, Map<Long, ? extends Long>> {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f8104a = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID};

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final Map<Long, ? extends Long> convert(Cursor cursor) {
        Unit unit;
        Cursor cursor2 = cursor;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cursor2 == null) {
            unit = null;
        } else if (cursor2.getCount() <= 0) {
            kg8.H("MediaIdToLocalIdConvert", 3, mlc.INSTANCE);
            return linkedHashMap;
        } else {
            while (cursor2.moveToNext()) {
                linkedHashMap.put(Long.valueOf((long) cursor2.getInt(1)), Long.valueOf((long) cursor2.getInt(0)));
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.s("MediaIdToLocalIdConvert", 3, null, nlc.INSTANCE, 4);
        }
        return linkedHashMap;
    }
}
