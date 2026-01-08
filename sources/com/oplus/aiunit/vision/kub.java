package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class kub implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6474a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kub(Object obj, int i) {
        this.f6474a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f6474a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                return (ContentValues) obj2;
            case 1:
                ContentValues contentValues = (ContentValues) obj2;
                Void r22 = (Void) obj;
                sud sud = sud.f10084a;
                Intrinsics.checkNotNullParameter(contentValues, "$value");
                return contentValues;
            case 2:
                Void r23 = (Void) obj;
                return (ContentValues) obj2;
            default:
                szi szi = (szi) obj2;
                Void r24 = (Void) obj;
                r2j r2j = r2j.f9255a;
                Intrinsics.checkNotNullParameter(szi, "$entity");
                r2j.f9255a.getClass();
                return r2j.b(szi);
        }
    }
}
