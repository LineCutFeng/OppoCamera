package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class cn8 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2908a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cn8(Object obj, int i) {
        this.f2908a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f2908a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                s1f s1f = (s1f) obj2;
                Void r3 = (Void) obj;
                Intrinsics.checkNotNullParameter(s1f, "$cluster");
                s1f.getClass();
                ContentValues contentValues = new ContentValues();
                Boolean bool = s1f.k;
                if (bool != null) {
                    contentValues.put("is_default_cover", Boolean.valueOf(bool.booleanValue()));
                }
                return contentValues;
            default:
                Void r32 = (Void) obj;
                wh0 wh0 = (wh0) ((Map.Entry) obj2).getValue();
                wh0.getClass();
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("bucket_id", Integer.valueOf(wh0.f11691a));
                contentValues2.put("custom_name", wh0.b);
                contentValues2.put("rename_time", Long.valueOf(wh0.c));
                contentValues2.put("folder_path", wh0.d);
                return contentValues2;
        }
    }
}
