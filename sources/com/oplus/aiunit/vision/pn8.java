package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class pn8 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8578a;
    public final /* synthetic */ ContentValues b;

    public /* synthetic */ pn8(int i, ContentValues contentValues) {
        this.f8578a = i;
        this.b = contentValues;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f8578a;
        ContentValues contentValues = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$value");
                return contentValues;
            default:
                Void r22 = (Void) obj;
                xc5 xc5 = xc5.f12049a;
                Intrinsics.checkNotNullParameter(contentValues, "$contentValues");
                return contentValues;
        }
    }
}
