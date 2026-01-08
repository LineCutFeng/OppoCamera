package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class er8 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3813a;
    public final /* synthetic */ Object b;

    public /* synthetic */ er8(Object obj, int i) {
        this.f3813a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f3813a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ContentValues contentValues = (ContentValues) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$contentValues");
                return contentValues;
            default:
                l3j l3j = (l3j) obj2;
                Void r22 = (Void) obj;
                k2j k2j = k2j.f6135a;
                Intrinsics.checkNotNullParameter(l3j, "$entity");
                k2j.f6135a.getClass();
                return k2j.a(l3j);
        }
    }
}
