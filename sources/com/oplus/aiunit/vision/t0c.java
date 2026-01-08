package com.oplus.aiunit.vision;

import android.database.Cursor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LongConverter.kt */
@SourceDebugExtension({"SMAP\nLongConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongConverter.kt\ncom/oplus/gallery/foundation/dbaccess/convert/LongConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
/* loaded from: classes9.dex */
public final class t0c implements s7a<Cursor, Long> {

    /* renamed from: a  reason: collision with root package name */
    public final String f10164a;

    public t0c(String str) {
        Intrinsics.checkNotNullParameter(str, "columnName");
        this.f10164a = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final Long convert(Cursor cursor) {
        boolean z;
        Cursor cursor2 = cursor;
        if (cursor2 == null) {
            return null;
        }
        Integer valueOf = Integer.valueOf(cursor2.getColumnIndex(this.f10164a));
        if (valueOf.intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf == null) {
            return null;
        }
        int intValue = valueOf.intValue();
        if (cursor2.moveToNext()) {
            return Long.valueOf(cursor2.getLong(intValue));
        }
        return null;
    }
}
