package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommonConfigHandler.kt */
/* loaded from: classes9.dex */
public class cm4<T> implements yp4<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final String f2892a;
    public final Function1<Context, T> b;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.content.Context, ? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public cm4(String str, Function1<? super Context, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(str, "configName");
        Intrinsics.checkNotNullParameter(function1, "content");
        this.f2892a = str;
        this.b = function1;
    }

    @Override // com.oplus.aiunit.vision.yp4
    public final void a(m7a m7a, Object obj) {
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        Intrinsics.checkNotNullParameter(obj, "data");
        StringBuilder sb = new StringBuilder("[write] config is ");
        String str = this.f2892a;
        sb.append(str);
        sb.append(", content is ");
        sb.append(obj);
        kg8.e("CommonConfig", sb.toString(), null);
        if (obj instanceof Integer) {
            m7a.z1(((Number) obj).intValue(), str);
        } else if (obj instanceof Boolean) {
            m7a.w2(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof String) {
            m7a.d0(str, (String) obj);
        } else if (obj instanceof Long) {
            m7a.p6(((Number) obj).longValue(), str);
        } else if (obj instanceof Float) {
            m7a.m0(((Number) obj).floatValue(), str);
        } else {
            m7a.m6(obj, str);
        }
    }

    @Override // com.oplus.aiunit.vision.yp4
    public final String getConfigName() {
        return this.f2892a;
    }
}
