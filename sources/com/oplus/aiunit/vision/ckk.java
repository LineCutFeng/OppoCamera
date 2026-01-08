package com.oplus.aiunit.vision;

import android.content.ContentValues;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ckk implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2831a;
    public final /* synthetic */ int b;

    public /* synthetic */ ckk(int i, int i2) {
        this.f2831a = i;
        this.b = i2;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        Void r3 = (Void) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("ordered_position", Integer.valueOf(this.f2831a));
        contentValues.put("ordered_sub_position", Integer.valueOf(this.b));
        return contentValues;
    }
}
