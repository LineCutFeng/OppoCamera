package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class hho extends FrameDetector {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hho(Context context) {
        super(context, "image_clip");
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
