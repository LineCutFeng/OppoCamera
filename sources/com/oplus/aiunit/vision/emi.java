package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class emi implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3758a;
    public final /* synthetic */ Object b;

    public /* synthetic */ emi(Object obj, int i) {
        this.f3758a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f3758a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ContentValues contentValues = (ContentValues) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$it");
                return contentValues;
            default:
                List list = (List) obj2;
                Void r22 = (Void) obj;
                Intrinsics.checkNotNullParameter(list, "$values");
                return (ContentValues[]) list.toArray(new ContentValues[0]);
        }
    }
}
