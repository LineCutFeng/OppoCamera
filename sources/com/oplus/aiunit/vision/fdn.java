package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEditVM.kt */
/* loaded from: classes10.dex */
public final class fdn extends Lambda implements Function1<Map.Entry<? extends yde, ? extends d4a>, Boolean> {
    public static final fdn INSTANCE = new fdn();

    public fdn() {
        super(1);
    }

    public final Boolean invoke(Map.Entry<? extends yde, ? extends d4a> entry) {
        boolean z;
        Intrinsics.checkNotNullParameter(entry, TrackHelper.KEY_ENTRY);
        if (entry.getKey() instanceof syn) {
            Object key = entry.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkRecord");
            if (((syn) key).o()) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
