package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigStates.kt */
/* loaded from: classes8.dex */
public final class vq4 {
    public static String a(c.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(", ", "separator");
        Intrinsics.checkNotNullParameter("", "prefix");
        Intrinsics.checkNotNullParameter("", "postfix");
        Intrinsics.checkNotNullParameter(BaseDrawConfig.ELLIPSIS, "truncated");
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(sb, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        Intrinsics.checkNotNullParameter(", ", "separator");
        Intrinsics.checkNotNullParameter("", "prefix");
        Intrinsics.checkNotNullParameter("", "postfix");
        Intrinsics.checkNotNullParameter(BaseDrawConfig.ELLIPSIS, "truncated");
        sb.append((CharSequence) "");
        sb.append((CharSequence) "");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
