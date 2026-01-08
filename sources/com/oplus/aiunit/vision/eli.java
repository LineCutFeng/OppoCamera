package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class eli implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ContentValues f3747a;

    public /* synthetic */ eli(ContentValues contentValues) {
        this.f3747a = contentValues;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        Void r1 = (Void) obj;
        ContentValues contentValues = this.f3747a;
        Intrinsics.checkNotNullParameter(contentValues, "$values");
        return contentValues;
    }
}
