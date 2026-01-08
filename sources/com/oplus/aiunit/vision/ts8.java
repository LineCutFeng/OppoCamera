package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ts8 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10491a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ts8(Object obj, int i) {
        this.f10491a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f10491a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                return (ContentValues) obj2;
            default:
                String str = (String) obj2;
                Void r22 = (Void) obj;
                Intrinsics.checkNotNullParameter(str, "$title");
                ContentValues contentValues = new ContentValues();
                contentValues.put("album_name", str);
                return contentValues;
        }
    }
}
