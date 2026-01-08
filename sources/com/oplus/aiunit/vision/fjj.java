package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class fjj implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4169a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fjj(Object obj, int i) {
        this.f4169a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f4169a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                return (ContentValues[]) ((List) obj2).toArray(new ContentValues[0]);
            default:
                ContentValues contentValues = (ContentValues) obj2;
                Void r22 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$validValue");
                return contentValues;
        }
    }
}
