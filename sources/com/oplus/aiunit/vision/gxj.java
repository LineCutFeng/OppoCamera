package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class gxj implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4833a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gxj(Object obj, int i) {
        this.f4833a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        Integer num;
        String str;
        int i = this.f4833a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Map map = (Map) obj2;
                Cursor cursor = (Cursor) obj;
                Intrinsics.checkNotNullParameter(map, "$this_apply");
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        if (cursor.isNull(0)) {
                            num = null;
                        } else {
                            num = Integer.valueOf(cursor.getInt(0));
                        }
                        if (num == null || (str = num.toString()) == null) {
                            str = "";
                        }
                        e7c.c(map, str);
                    }
                }
                return Unit.INSTANCE;
            case 1:
                Void r3 = (Void) obj;
                String[] strArr = g48.p;
                return (ContentValues[]) ((List) obj2).toArray(new ContentValues[0]);
            case 2:
                ContentValues[] contentValuesArr = (ContentValues[]) obj2;
                Void r32 = (Void) obj;
                j6n j6n = j6n.f5784a;
                Intrinsics.checkNotNullParameter(contentValuesArr, "$values");
                return contentValuesArr;
            default:
                ContentValues contentValues = (ContentValues) obj2;
                Void r33 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$cv");
                return contentValues;
        }
    }
}
