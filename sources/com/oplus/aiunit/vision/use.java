package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class use implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10961a;
    public final /* synthetic */ Object b;

    public /* synthetic */ use(Object obj, int i) {
        this.f10961a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f10961a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ContentValues contentValues = (ContentValues) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$contentValues");
                return contentValues;
            case 1:
                ContentValues contentValues2 = (ContentValues) obj2;
                Void r22 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues2, "$updateValue");
                return contentValues2;
            default:
                Void r23 = (Void) obj;
                String[] strArr = zb0.F;
                return (ContentValues[]) ((List) obj2).toArray(new ContentValues[0]);
        }
    }
}
