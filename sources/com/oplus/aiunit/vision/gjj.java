package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class gjj implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4610a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gjj(Object obj, int i) {
        this.f4610a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f4610a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                return (ContentValues[]) ((ArrayList) obj2).toArray(new ContentValues[0]);
            case 1:
                return xe7.invokeSuspend$lambda$0((ContentValues) obj2, (Void) obj);
            default:
                tzi tzi = (tzi) obj2;
                Void r22 = (Void) obj;
                x1j x1j = x1j.f11936a;
                Intrinsics.checkNotNullParameter(tzi, "$entity");
                x1j.f11936a.getClass();
                return x1j.a(tzi);
        }
    }
}
