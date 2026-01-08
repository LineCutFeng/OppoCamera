package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class rvb implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9645a;
    public final /* synthetic */ ContentValues b;

    public /* synthetic */ rvb(int i, ContentValues contentValues) {
        this.f9645a = i;
        this.b = contentValues;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f9645a;
        ContentValues contentValues = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                return contentValues;
            default:
                Void r22 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$cv");
                return contentValues;
        }
    }
}
