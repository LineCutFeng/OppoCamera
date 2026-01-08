package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CustomInfoTextUtil.kt */
/* loaded from: classes9.dex */
public final class a15 implements dyi {

    /* renamed from: a  reason: collision with root package name */
    public static final a15 f1745a = new a15();

    @JvmStatic
    public static final String b(String str) {
        Intrinsics.checkNotNullParameter(str, "string");
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            stringBuffer.append("\\u" + Integer.toHexString(charAt));
        }
        return stringBuffer.toString();
    }

    @JvmStatic
    public static final String c(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "string");
        StringBuffer stringBuffer = new StringBuffer();
        try {
            Result.Companion companion = Result.Companion;
            List list = StringsKt__StringsKt.split$default(str, new String[]{"\\u"}, false, 0, 6, (Object) null);
            int size = list.size();
            for (int i = 1; i < size; i++) {
                stringBuffer.append((char) Integer.parseInt((String) list.get(i), CharsKt.checkRadix(16)));
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.K("CustomInfoTextUtil", "unicodeToString, fail: " + r5.getMessage(), null);
        }
        return stringBuffer.toString();
    }

    @Override // com.oplus.aiunit.vision.dyi
    @Nullable
    public zwi a(@NonNull zwi zwi, @NonNull uie uie) {
        return zwi;
    }
}
