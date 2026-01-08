package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class pci implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8436a;
    public final /* synthetic */ ContentValues b;

    public /* synthetic */ pci(int i, ContentValues contentValues) {
        this.f8436a = i;
        this.b = contentValues;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f8436a;
        ContentValues contentValues = this.b;
        switch (i) {
            case 0:
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$values");
                return contentValues;
            case 1:
                Void r22 = (Void) obj;
                uwj uwj = uwj.f11008a;
                Intrinsics.checkNotNullParameter(contentValues, "$contentValues");
                return contentValues;
            default:
                Void r23 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$cv");
                return contentValues;
        }
    }
}
