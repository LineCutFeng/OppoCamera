package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ContentValuesExt.kt */
@SourceDebugExtension({"SMAP\nContentValuesExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentValuesExt.kt\ncom/oplus/gallery/business_lib/model/data/base/item/ContentValuesExtKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n13309#2,2:98\n1#3:100\n*S KotlinDebug\n*F\n+ 1 ContentValuesExt.kt\ncom/oplus/gallery/business_lib/model/data/base/item/ContentValuesExtKt\n*L\n39#1:98,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wt4 {
    public static final boolean a(ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(contentValues, "<this>");
        Integer asInteger = contentValues.getAsInteger("is_trashed");
        if (asInteger != null && asInteger.intValue() == 1) {
            return true;
        }
        Integer asInteger2 = contentValues.getAsInteger("invalid");
        if (asInteger2 != null && asInteger2.intValue() == 5) {
            return true;
        }
        return false;
    }

    public static final boolean b(ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(contentValues, "<this>");
        Integer asInteger = contentValues.getAsInteger("invalid");
        if (asInteger == null) {
            return false;
        }
        int intValue = asInteger.intValue();
        if (a(contentValues) || !m65.K(intValue)) {
            return false;
        }
        return true;
    }
}
