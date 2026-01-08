package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.album.entry.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class tse implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10494a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tse(Object obj, int i) {
        this.f10494a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f10494a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ContentValues contentValues = (ContentValues) obj2;
                Void r2 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues, "$contentValues");
                return contentValues;
            default:
                b bVar = (b) obj2;
                Void r22 = (Void) obj;
                mc0 mc0 = mc0.f7111a;
                Intrinsics.checkNotNullParameter(bVar, "$bucket");
                return dm0.b(bVar);
        }
    }
}
