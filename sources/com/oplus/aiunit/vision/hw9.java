package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HealthPluginSupportCheckStrategy.kt */
/* loaded from: classes9.dex */
public final class hw9 extends pej {
    public final x1a c;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public hw9() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.jv9 r0 = com.oplus.aiunit.vision.jv9.f6062a
            com.oplus.aiunit.vision.bi r1 = new com.oplus.aiunit.vision.bi
            com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin r2 = com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin.HEALTH_CLASSIFY
            com.oplus.aiunit.vision.ai r2 = r2.getDownloadPlugin()
            java.lang.String r3 = "health_classify_plugin_search_download_state"
            java.lang.String r4 = "health_classify_plugin_show_timestamp"
            r1.<init>(r2, r3, r4)
            java.lang.String r2 = "pluginState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            r5.<init>(r0)
            r5.c = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hw9.<init>():void");
    }

    @Override // com.oplus.aiunit.vision.pej
    public final List<hca<Bundle, Unit>> b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt.listOf(new nv9());
    }

    @Override // com.oplus.aiunit.vision.pej
    public final x1a c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.pej
    public final String d() {
        return "HealthPluginSupportCheckStrategy";
    }

    @Override // com.oplus.aiunit.vision.pej
    public final void f(Context context, yla yla) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(yla, "settingsAbility");
        yla.U6(context, "is_agree_ai_unit_privacy");
    }
}
