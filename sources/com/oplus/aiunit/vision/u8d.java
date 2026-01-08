package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class u8d implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10695a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u8d(Object obj, int i) {
        this.f10695a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f10695a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Void r7 = (Void) obj;
                return zj1.a((zj1) obj2);
            case 1:
                p3j[] p3jArr = (p3j[]) obj2;
                Void r72 = (Void) obj;
                t2j t2j = t2j.f10193a;
                Intrinsics.checkNotNullParameter(p3jArr, "$entities");
                int length = p3jArr.length;
                ContentValues[] contentValuesArr = new ContentValues[length];
                for (int i2 = 0; i2 < length; i2++) {
                    p3j p3j = p3jArr[i2];
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("word_id", p3j.f8329a);
                    contentValues.put("lang_code", p3j.b);
                    contentValues.put("lang_text", p3j.c);
                    contentValuesArr[i2] = contentValues;
                }
                return contentValuesArr;
            default:
                Void r73 = (Void) obj;
                return (ContentValues) obj2;
        }
    }
}
