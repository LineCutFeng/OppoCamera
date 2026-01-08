package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.concurrent.Future;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: DataSourceType.kt */
/* loaded from: classes8.dex */
public class d65 implements qia {

    /* renamed from: a */
    public static long f3125a;
    public static String b;

    public static final Object b(Future future) {
        Object obj;
        Intrinsics.checkNotNullParameter(future, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(future.get());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("ThreadExt", "future get error", r0);
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    @JvmStatic
    public static final int c(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "filePath");
        String g = OplusEnvironment.g();
        String e = OplusEnvironment.e();
        boolean z2 = true;
        if (g == null || !(StringsKt__StringsJVMKt.startsWith$default(str, g, false, 2, null))) {
            z = false;
        } else {
            z = true;
        }
        if (e == null || !(StringsKt__StringsJVMKt.startsWith$default(str, e, false, 2, null))) {
            z2 = false;
        }
        if (z && z2) {
            Intrinsics.checkNotNull(g);
            int length = g.length();
            Intrinsics.checkNotNull(e);
            if (length >= e.length()) {
                return 5;
            }
            return 6;
        } else if (z) {
            return 5;
        } else {
            if (z2) {
                return 6;
            }
            return 0;
        }
    }

    public static void d(String str, Exception exc) {
        String str2;
        StringBuilder b2 = zm7.b(str, EventType.EventAssociationExtra.JOINT);
        if (exc.getMessage() != null) {
            str2 = exc.getMessage();
        } else {
            str2 = exc.getLocalizedMessage();
        }
        b2.append(str2);
        Log.e("IDHelper", b2.toString());
    }

    public static void e(String str) {
        Log.e("IDHelper", str);
    }

    public static String f(String str) {
        int length;
        if (TextUtils.isEmpty(str) || (length = str.length()) == 1) {
            return str;
        }
        if (length <= 8) {
            StringBuilder sb = new StringBuilder();
            int i = length - (length / 2);
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 < i) {
                    sb.append(ProxyConfig.MATCH_ALL_SCHEMES);
                } else {
                    sb.append(str.charAt(i2));
                }
            }
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("*(");
        int i3 = length - 4;
        sb2.append(i3);
        sb2.append(")");
        StringBuilder sb3 = new StringBuilder(sb2.toString());
        while (i3 < length) {
            sb3.append(str.charAt(i3));
            i3++;
        }
        return sb3.toString();
    }

    public static /* synthetic */ void g(h2h h2h, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        h2h.r(str, str2, null);
    }

    @Override // com.oplus.aiunit.vision.qia
    public Rect a(Drawable drawable, int i, int i2, float f) {
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(drawable, "content");
        Intrinsics.checkNotNullParameter(drawable, "content");
        if (i * i2 <= 0) {
            kg8.i("PhotoDisplayContentAdapter", t2h.INSTANCE, 2);
            return new Rect();
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth == 0 || intrinsicHeight == 0) {
            kg8.i("PhotoDisplayContentAdapter", u2h.INSTANCE, 2);
            return new Rect();
        }
        if (intrinsicWidth * i2 > i * intrinsicHeight) {
            f2 = (float) intrinsicHeight;
            f3 = (float) i2;
        } else {
            f2 = (float) intrinsicWidth;
            f3 = (float) i;
        }
        float f4 = f2 / f3;
        int i3 = (int) (((float) i) * f4);
        int i4 = (int) (((float) i2) * f4);
        int i5 = (intrinsicHeight - i4) / 2;
        int i6 = (intrinsicWidth - i3) / 2;
        return new Rect(i6, i5, i3 + i6, i4 + i5);
    }
}
