package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class mn8 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7243a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mn8(Object obj, int i) {
        this.f7243a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f7243a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ContentValues contentValues = (ContentValues) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$cv");
                return contentValues;
            default:
                Map map = (Map) obj2;
                Void r22 = (Void) obj;
                xc5 xc5 = xc5.f12049a;
                Intrinsics.checkNotNullParameter(map, "$recordMap");
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("value", ydb.h(map));
                return contentValues2;
        }
    }
}
