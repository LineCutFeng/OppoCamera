package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class kxm implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6513a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kxm(Object obj, int i) {
        this.f6513a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f6513a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                String str = (String) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(str, "$name");
                ContentValues contentValues = new ContentValues();
                contentValues.put("travel_destination", str);
                return contentValues;
            default:
                ContentValues contentValues2 = (ContentValues) obj2;
                Void r22 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues2, "$contentValues");
                contentValues2.remove("widget_code");
                return contentValues2;
        }
    }
}
