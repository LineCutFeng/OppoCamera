package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;

/* compiled from: NvsCropEditor.java */
/* loaded from: classes10.dex */
public final class knd {

    /* renamed from: a  reason: collision with root package name */
    public final NvsVideoClip f6393a;
    public NvsVideoFx b;
    public NvsVideoFx c;

    public knd(NvsVideoClip nvsVideoClip) {
        this.f6393a = nvsVideoClip;
    }

    public final void a(String str) {
        int rawFxCount;
        NvsVideoClip nvsVideoClip = this.f6393a;
        if (nvsVideoClip != null && (rawFxCount = nvsVideoClip.getRawFxCount()) > 0) {
            for (int i = 0; i < rawFxCount; i++) {
                NvsVideoFx rawFxByIndex = nvsVideoClip.getRawFxByIndex(i);
                if (rawFxByIndex != null && TextUtils.equals(rawFxByIndex.getBuiltinVideoFxName(), str)) {
                    nvsVideoClip.removeRawFx(i);
                    return;
                }
            }
        }
    }
}
