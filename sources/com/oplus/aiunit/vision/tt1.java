package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class tt1 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10499a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tt1(Object obj, int i) {
        this.f10499a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f10499a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                return (ContentValues[]) obj2;
            default:
                List list = (List) obj2;
                Void r22 = (Void) obj;
                Intrinsics.checkNotNullParameter(list, "$this_run");
                return (ContentValues[]) list.toArray(new ContentValues[0]);
        }
    }
}
