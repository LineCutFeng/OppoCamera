package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.album.entry.a;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class nj0 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7614a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nj0(Object obj, int i) {
        this.f7614a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f7614a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                a aVar = (a) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(aVar, "$album");
                return dm0.a(aVar, false);
            default:
                ContentValues contentValues = (ContentValues) obj2;
                Void r22 = (Void) obj;
                Lazy<String> lazy = ek5.f3723a;
                Intrinsics.checkNotNullParameter(contentValues, "$contentValues");
                return contentValues;
        }
    }
}
