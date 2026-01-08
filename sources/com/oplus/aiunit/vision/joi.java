package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class joi implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5980a;
    public final /* synthetic */ Object b;

    public /* synthetic */ joi(Object obj, int i) {
        this.f5980a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f5980a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ContentValues contentValues = (ContentValues) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$values");
                return contentValues;
            default:
                v1j v1j = (v1j) obj2;
                Void r22 = (Void) obj;
                b2j b2j = b2j.f2196a;
                Intrinsics.checkNotNullParameter(v1j, "$entity");
                b2j.f2196a.getClass();
                return b2j.a(v1j);
        }
    }
}
