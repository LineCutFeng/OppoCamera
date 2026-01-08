package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.gallery.foundation.database.album.entry.a;
import java.math.RoundingMode;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class hxj implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5255a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hxj(Object obj, int i) {
        this.f5255a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f5255a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Map map = (Map) obj2;
                Cursor cursor = (Cursor) obj;
                Intrinsics.checkNotNullParameter(map, "$this_apply");
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        e7c.c(map, String.valueOf(tgc.z(cursor.getFloat(0), 2, RoundingMode.HALF_EVEN)));
                    }
                }
                return Unit.INSTANCE;
            case 1:
                a aVar = (a) obj2;
                Void r3 = (Void) obj;
                mc0 mc0 = mc0.f7111a;
                Intrinsics.checkNotNullParameter(aVar, "$album");
                return dm0.a(aVar, true);
            default:
                ContentValues[] contentValuesArr = (ContentValues[]) obj2;
                Void r32 = (Void) obj;
                j6n j6n = j6n.f5784a;
                Intrinsics.checkNotNullParameter(contentValuesArr, "$values");
                return contentValuesArr;
        }
    }
}
