package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class gc5 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4524a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gc5(Object obj, int i) {
        this.f4524a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f4524a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ContentValues contentValues = (ContentValues) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$contentValues");
                return contentValues;
            default:
                f3j f3j = (f3j) obj2;
                Void r22 = (Void) obj;
                h2j h2j = h2j.f4894a;
                Intrinsics.checkNotNullParameter(f3j, "$entity");
                h2j.f4894a.getClass();
                return h2j.a(f3j);
        }
    }
}
