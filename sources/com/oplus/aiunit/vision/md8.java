package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: FunctionVariableRequestHelper.kt */
/* loaded from: classes8.dex */
public final class md8 {

    /* renamed from: a  reason: collision with root package name */
    public final zf9 f7141a = new zf9();

    /* compiled from: FunctionVariableRequestHelper.kt */
    /* loaded from: classes8.dex */
    public interface a {
    }

    public static void a(md8 md8, Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "groupName");
        if (!vid.d()) {
            kg8.e("FunctionVariableRequestHelper", "request, group=" + str + ", isUseOpenNetwork false return", null);
            return;
        }
        md8.f7141a.a(str);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new pd8(str, context, md8, null, null), 3, null);
    }
}
