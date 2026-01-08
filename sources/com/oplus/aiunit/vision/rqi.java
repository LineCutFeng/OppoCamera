package com.oplus.aiunit.vision;

import android.content.ContentValues;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class rqi implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f9580a;
    public final /* synthetic */ long b;

    public /* synthetic */ rqi(String str, long j) {
        this.f9580a = str;
        this.b = j;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        Void r4 = (Void) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("custom_name", this.f9580a);
        contentValues.put("rename_time", Long.valueOf(this.b));
        return contentValues;
    }
}
