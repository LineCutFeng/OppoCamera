package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.album.entry.b;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class oj0 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8078a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oj0(Object obj, int i) {
        this.f8078a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f8078a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                b bVar = (b) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(bVar, "$bucket");
                return dm0.b(bVar);
            default:
                ContentValues contentValues = (ContentValues) obj2;
                Void r22 = (Void) obj;
                Lazy<String> lazy = ek5.f3723a;
                Intrinsics.checkNotNullParameter(contentValues, "$contentValues");
                return contentValues;
        }
    }
}
