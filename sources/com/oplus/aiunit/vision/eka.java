package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IResponse.kt */
/* loaded from: classes6.dex */
public final class eka {

    /* renamed from: a  reason: collision with root package name */
    public final int f3725a;
    public final String b;
    public final Map<String, String> c;
    public final Function0<byte[]> d;
    public final Function0<Long> e;
    public final Map<String, Object> f;

    public eka(int i, String str, Map<String, String> map, Function0<byte[]> function0, Function0<Long> function02, Map<String, Object> map2) {
        Intrinsics.checkParameterIsNotNull(str, "message");
        Intrinsics.checkParameterIsNotNull(map, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
        Intrinsics.checkParameterIsNotNull(function0, "bodyFunction");
        Intrinsics.checkParameterIsNotNull(function02, "contentLengthFunction");
        Intrinsics.checkParameterIsNotNull(map2, "configs");
        this.f3725a = i;
        this.b = str;
        this.c = map;
        this.d = function0;
        this.e = function02;
        this.f = map2;
    }

    public final Object a() {
        Intrinsics.checkParameterIsNotNull("targetIp", "key");
        Map<String, Object> map = this.f;
        if (map != null) {
            return map.get("targetIp");
        }
        return null;
    }
}
