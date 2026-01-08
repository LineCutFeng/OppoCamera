package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: MeicamEngineExt.kt */
/* loaded from: classes9.dex */
public final class xpc {
    public static final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "nvmPath");
        if (!c(str)) {
            return null;
        }
        String substring = str.substring(11);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        int i = StringsKt__StringsKt.indexOf$default((CharSequence) substring, '?', 0, false, 6, (Object) null);
        if (i < 0) {
            return substring;
        }
        String substring2 = substring.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        return substring2;
    }

    public static final String b(Uri uri, long j, long j2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("offset", String.valueOf(j));
        buildUpon.appendQueryParameter(SearchProtocol.QUERY_LENGTH, String.valueOf(j2));
        String builder = buildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(builder, "toString(...)");
        return lda.b("oppo://url=", builder);
    }

    public static final boolean c(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        return StringsKt__StringsJVMKt.startsWith$default(str, "oppo://url=", false, 2, null);
    }
}
