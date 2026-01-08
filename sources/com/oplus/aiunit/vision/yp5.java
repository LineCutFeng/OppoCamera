package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ServerHostRequest.kt */
/* loaded from: classes6.dex */
public final class yp5<RESULT> {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super xyj, ? extends RESULT> f12655a;
    public Function1<? super RESULT, Boolean> b;
    public final String c;
    public final boolean d;
    public final Map<String, String> e;
    public final Map<String, String> f;
    public final boolean g;

    public yp5() {
        throw null;
    }

    public yp5(String str, boolean z, Map map, boolean z2, int i) {
        z = (i & 2) != 0 ? false : z;
        map = (i & 4) != 0 ? new LinkedHashMap() : map;
        LinkedHashMap linkedHashMap = (i & 8) != 0 ? new LinkedHashMap() : null;
        z2 = (i & 16) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(map, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
        Intrinsics.checkNotNullParameter(linkedHashMap, "param");
        this.c = str;
        this.d = z;
        this.e = map;
        this.f = linkedHashMap;
        this.g = z2;
    }

    public final void a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "value");
        this.f.put(str, str2);
    }
}
