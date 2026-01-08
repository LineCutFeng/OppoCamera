package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkEditingVM.kt */
/* loaded from: classes10.dex */
public final class xqn extends Lambda implements Function1<Map.Entry<? extends yde, ? extends d4a>, Boolean> {
    public static final xqn INSTANCE = new xqn();

    public xqn() {
        super(1);
    }

    public final Boolean invoke(Map.Entry<? extends yde, ? extends d4a> entry) {
        boolean z;
        Intrinsics.checkNotNullParameter(entry, "it");
        if (entry.getKey() instanceof syn) {
            Object key = entry.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkRecord");
            if (!((syn) key).o()) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
