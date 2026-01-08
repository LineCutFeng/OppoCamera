package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class oci implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7988a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oci(Object obj, int i) {
        this.f7988a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f7988a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Long l = (Long) obj2;
                Void r3 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                if (l != null) {
                    contentValues.put("tagflags", Long.valueOf(l.longValue()));
                }
                return contentValues;
            default:
                tzi tzi = (tzi) obj2;
                Void r32 = (Void) obj;
                x1j x1j = x1j.f11936a;
                Intrinsics.checkNotNullParameter(tzi, "$entity");
                x1j.f11936a.getClass();
                return x1j.a(tzi);
        }
    }
}
