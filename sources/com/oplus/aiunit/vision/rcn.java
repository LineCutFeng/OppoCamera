package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import com.meicam.sdk.NvsVideoResolution;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEdgeEditorImp.kt */
/* loaded from: classes10.dex */
public final class rcn implements jpa {

    /* renamed from: a  reason: collision with root package name */
    public final NvsTimeline f9376a;
    public final NvsVideoClip b;
    public NvsVideoFx c;
    public final boolean d = true;

    public rcn(NvsStreamingContext nvsStreamingContext, NvsTimeline nvsTimeline, NvsVideoClip nvsVideoClip) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        this.f9376a = nvsTimeline;
        this.b = nvsVideoClip;
    }

    public final void a(float f, RectF rectF) {
        Size size;
        boolean z;
        RectF rectF2;
        Unit unit;
        NvsVideoFx appendBuiltinFx;
        NvsVideoResolution videoRes;
        if (!this.d) {
            kg8.s("OliveVideoEdgeEditorImp", 3, null, ncn.INSTANCE, 4);
            return;
        }
        NvsTimeline nvsTimeline = this.f9376a;
        if (nvsTimeline == null || (videoRes = nvsTimeline.getVideoRes()) == null) {
            size = new Size(0, 0);
        } else {
            size = new Size(videoRes.imageWidth, videoRes.imageHeight);
        }
        if (size.getWidth() == 0 || size.getHeight() == 0) {
            kg8.s("OliveVideoEdgeEditorImp", 3, null, ocn.INSTANCE, 4);
        } else if (Float.compare(f, 1.0f) <= 0) {
            kg8.s("OliveVideoEdgeEditorImp", 3, null, pcn.INSTANCE, 4);
        } else {
            NvsVideoFx nvsVideoFx = this.c;
            NvsVideoClip nvsVideoClip = this.b;
            if (nvsVideoClip != null) {
                int fxCount = nvsVideoClip.getFxCount();
                for (int i = 0; i < fxCount; i++) {
                    if (Intrinsics.areEqual(nvsVideoClip.getFxByIndex(i), nvsVideoFx)) {
                        nvsVideoClip.removeFx(i);
                    }
                }
            }
            if (rectF == null || !(!rectF.isEmpty())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                rectF2 = rectF;
            } else {
                rectF2 = new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight());
            }
            if (nvsVideoClip == null || (appendBuiltinFx = nvsVideoClip.appendBuiltinFx("Transform 2D")) == null) {
                unit = null;
            } else {
                this.c = appendBuiltinFx;
                appendBuiltinFx.setRegional(true);
                float width = (float) (size.getWidth() / 2);
                float f2 = (rectF2.left - width) / width;
                float f3 = (rectF2.right - width) / width;
                float height = (float) (size.getHeight() / 2);
                float f4 = (height - rectF2.top) / height;
                float f5 = (height - rectF2.bottom) / height;
                appendBuiltinFx.setRegion(new float[]{f2, f4, f2, f5, f3, f5, f3, f4});
                float centerX = rectF2.centerX() - width;
                float f6 = (float) 2;
                appendBuiltinFx.setFloatVal("Anchor X", (double) (centerX / f6));
                appendBuiltinFx.setFloatVal("Anchor Y", (double) ((rectF2.centerY() - height) / f6));
                double d = (double) f;
                appendBuiltinFx.setFloatVal("Scale X", d);
                appendBuiltinFx.setFloatVal("Scale Y", d);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.s("OliveVideoEdgeEditorImp", 3, null, qcn.INSTANCE, 4);
            }
        }
    }
}
