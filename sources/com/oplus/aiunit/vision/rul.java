package com.oplus.aiunit.vision;

import android.opengl.GLES30;
import android.opengl.GLU;
import com.oplus.aiunit.vision.pri;
import java.time.Duration;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class rul extends Lambda implements Function0<Object> {
    final /* synthetic */ Duration $timeout;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rul(Duration duration) {
        super(0);
        this.$timeout = duration;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long glFenceSync = GLES30.glFenceSync(37143, 0);
        int glClientWaitSync = GLES30.glClientWaitSync(glFenceSync, 1, this.$timeout.toNanos());
        GLES30.glDeleteSync(glFenceSync);
        switch (glClientWaitSync) {
            case 37146:
            case 37148:
                return pri.i.e.f8652a;
            case 37147:
                return pri.i.f.f8653a;
            case 37149:
                String gluErrorString = GLU.gluErrorString(glClientWaitSync);
                Intrinsics.checkNotNullExpressionValue(gluErrorString, "gluErrorString(...)");
                return new pri.i.g(glClientWaitSync, gluErrorString);
            default:
                String gluErrorString2 = GLU.gluErrorString(glClientWaitSync);
                Intrinsics.checkNotNullExpressionValue(gluErrorString2, "gluErrorString(...)");
                return new pri.i.g(glClientWaitSync, gluErrorString2);
        }
    }
}
