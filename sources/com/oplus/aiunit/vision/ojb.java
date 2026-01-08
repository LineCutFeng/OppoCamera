package com.oplus.aiunit.vision;

import android.content.ContentValues;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ojb implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8083a;
    public final /* synthetic */ ContentValues b;

    public /* synthetic */ ojb(int i, ContentValues contentValues) {
        this.f8083a = i;
        this.b = contentValues;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f8083a;
        ContentValues contentValues = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                return contentValues;
            default:
                return nli.invoke$lambda$9$lambda$2(contentValues, (Void) obj);
        }
    }
}
