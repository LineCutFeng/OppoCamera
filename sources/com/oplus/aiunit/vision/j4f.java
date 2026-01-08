package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PetPluginSupportCheckStrategy.kt */
/* loaded from: classes9.dex */
public final class j4f extends pej {
    public final x1a c;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public j4f() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.i4f r0 = com.oplus.aiunit.vision.i4f.f5344a
            com.oplus.aiunit.vision.bi r1 = new com.oplus.aiunit.vision.bi
            com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin r2 = com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin.AI_PETS
            com.oplus.aiunit.vision.ai r2 = r2.getDownloadPlugin()
            java.lang.String r3 = "ai_pets_plugin_download_state"
            java.lang.String r4 = "ai_pets_plugin_show_timestamp"
            r1.<init>(r2, r3, r4)
            java.lang.String r2 = "pluginState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            r5.<init>(r0)
            r5.c = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j4f.<init>():void");
    }

    @Override // com.oplus.aiunit.vision.pej
    public final List<e4f> b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt.listOf(new e4f());
    }

    @Override // com.oplus.aiunit.vision.pej
    public final x1a c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.pej
    public final String d() {
        return "PetPluginSupportCheckStrategy";
    }

    @Override // com.oplus.aiunit.vision.pej
    public final void f(Context context, yla yla) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(yla, "settingsAbility");
        yla.U6(context, "is_agree_ai_unit_privacy");
    }
}
