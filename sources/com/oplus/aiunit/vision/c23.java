package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class c23 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2622a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c23(Object obj, int i) {
        this.f2622a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f2622a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ContentValues contentValues = (ContentValues) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$values");
                return contentValues;
            default:
                List list = (List) obj2;
                Void r22 = (Void) obj;
                Intrinsics.checkNotNullParameter(list, "$insertContentValues");
                return (ContentValues[]) list.toArray(new ContentValues[0]);
        }
    }
}
