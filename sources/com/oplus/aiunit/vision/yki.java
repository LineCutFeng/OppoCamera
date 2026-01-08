package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecycleItemPathListCovert.kt */
/* loaded from: classes8.dex */
public final class yki implements s7a<Cursor, List<fue>> {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f12590a = {"_id", "media_type"};

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<fue> convert(Cursor cursor) {
        fue fue;
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        if (cursor2 == null) {
            kg8.o("RecycleItemPathListCovert", "convert cursor is null!", null);
        } else if (cursor2.getCount() <= 0) {
            kg8.K("RecycleItemPathListCovert", "convert cursor is empty!", null);
        } else {
            while (cursor2.moveToNext()) {
                int i = cursor2.getInt(0);
                if (cursor2.getInt(1) == 1) {
                    fue = z1l.b.c(i);
                } else {
                    fue = z1l.c.c(i);
                }
                Intrinsics.checkNotNull(fue);
                arrayList.add(fue);
            }
        }
        return arrayList;
    }
}
