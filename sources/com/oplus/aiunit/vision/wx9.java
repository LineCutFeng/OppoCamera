package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.nearx.cloudconfig.api.StatisticHandler;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyCenterHelper.kt */
/* loaded from: classes6.dex */
public final class wx9 implements StatisticHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k1a f11897a;

    public wx9(k1a k1a) {
        this.f11897a = k1a;
    }

    @Override // com.heytap.nearx.cloudconfig.api.StatisticHandler
    public final void recordCustomEvent(Context context, int i, String str, String str2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "categoryId");
        Intrinsics.checkNotNullParameter(str2, "eventId");
        Intrinsics.checkNotNullParameter(map, "map");
        a8l a8l = this.f11897a.b;
        if (a8l != null) {
            a8l.a();
        }
    }
}
