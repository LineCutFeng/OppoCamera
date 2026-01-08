package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class qse implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9150a;
    public final /* synthetic */ ContentValues b;

    public /* synthetic */ qse(int i, ContentValues contentValues) {
        this.f9150a = i;
        this.b = contentValues;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f9150a;
        ContentValues contentValues = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$contentValues");
                return contentValues;
            default:
                Void r22 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$value");
                return contentValues;
        }
    }
}
