package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.support.appcompat.R$color;
import com.support.dialog.R$id;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ByteArrUtils.java */
/* loaded from: classes9.dex */
public final class lh2 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6763a = {GalleryOpenProvider.COLUMN_MEDIA_ID, "datetaken", "media_type", "_id"};

    public static final int a(int i, String str, Bundle bundle) {
        Integer num;
        Intrinsics.checkParameterIsNotNull(bundle, "$this$getIntSafely");
        try {
            Result.Companion companion = Result.Companion;
            num = Result.m99constructorimpl(Integer.valueOf(bundle.getInt(str, i)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Result.m102exceptionOrNullimpl(num);
        Integer valueOf = Integer.valueOf(i);
        if (Result.m105isFailureimpl(num)) {
            num = valueOf;
        }
        return ((Number) num).intValue();
    }

    public static final long[] b(Bundle bundle, String str) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(bundle, "$this$getLongArraySafely");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(bundle.getLongArray(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Result.m102exceptionOrNullimpl(obj);
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (long[]) obj;
    }

    public static long c(Bundle bundle, String str) {
        Long l;
        Intrinsics.checkParameterIsNotNull(bundle, "$this$getLongSafely");
        try {
            Result.Companion companion = Result.Companion;
            l = Result.m99constructorimpl(Long.valueOf(bundle.getLong(str, 0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            l = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Result.m102exceptionOrNullimpl(l);
        if (Result.m105isFailureimpl(l)) {
            l = 0L;
        }
        return ((Number) l).longValue();
    }

    public static final ArrayList d(Bundle bundle, String str) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(bundle, "$this$getStringArrayListSafely");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(bundle.getStringArrayList(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Result.m102exceptionOrNullimpl(obj);
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (ArrayList) obj;
    }

    public static final String e(Bundle bundle, String str) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(bundle, "$this$getStringSafely");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(bundle.getString(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Result.m102exceptionOrNullimpl(obj);
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    public static void f(AlertDialog alertDialog) {
        View findViewById;
        int i = R$color.coui_textview_title_text_color;
        if (alertDialog != null && (findViewById = alertDialog.findViewById(R$id.rootView)) != null) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            findViewById.setBackgroundColor(ContextCompat.getColor(context, i));
        }
    }

    public static byte[] g(int i, int i2, byte[] bArr) {
        long currentTimeMillis = System.currentTimeMillis();
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        kg8.d("ByteArrUtils", "subByteArray cost time =  " + (System.currentTimeMillis() - currentTimeMillis));
        return bArr2;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        if (cursor == null) {
            kg8.o("MediaIdEntryListConvert", "convert cursor is null!", null);
        } else if (cursor.getCount() <= 0) {
            kg8.K("MediaIdEntryListConvert", "convert cursor is empty!", null);
        } else {
            while (cursor.moveToNext()) {
                jlc jlc = new jlc();
                jlc.f5943a = cursor.getInt(0);
                jlc.d = cursor.getLong(1);
                jlc.c = cursor.getInt(2);
                jlc.b = cursor.getInt(3);
                arrayList.add(jlc);
            }
        }
        return arrayList;
    }
}
