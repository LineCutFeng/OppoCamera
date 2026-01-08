package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.rvd;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpResponse.kt */
/* loaded from: classes6.dex */
public final class h1a {

    /* renamed from: a  reason: collision with root package name */
    public final eka f4886a;

    public h1a(int i, String str, Map map, rvd.b.a aVar, rvd.b.C0445b bVar, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(map, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
        Intrinsics.checkNotNullParameter(aVar, "bodyFunction");
        Intrinsics.checkNotNullParameter(bVar, "contentLengthFunction");
        Intrinsics.checkNotNullParameter(linkedHashMap, "configs");
        this.f4886a = new eka(i, str == null ? "" : str, map, aVar, bVar, linkedHashMap);
    }
}
