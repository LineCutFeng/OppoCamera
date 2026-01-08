package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class gxm implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4835a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gxm(Object obj, int i) {
        this.f4835a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f4835a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                uwm uwm = (uwm) obj2;
                Void r3 = (Void) obj;
                Intrinsics.checkNotNullParameter(uwm, "$image");
                ContentValues contentValues = new ContentValues();
                contentValues.put("score", Float.valueOf(uwm.q));
                contentValues.put("model_version", uwm.r);
                return contentValues;
            default:
                ContentValues contentValues2 = (ContentValues) obj2;
                Void r32 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues2, "$value");
                return contentValues2;
        }
    }
}
