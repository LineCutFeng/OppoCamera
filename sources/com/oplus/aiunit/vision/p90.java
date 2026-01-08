package com.oplus.aiunit.vision;

import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiWatermarkBgExtInfo.kt */
/* loaded from: classes9.dex */
public final class p90 {

    /* renamed from: a  reason: collision with root package name */
    public short f8388a = -1;
    public String b = "";
    public String c = "";

    public p90() {
        Intrinsics.checkNotNullParameter("", "bgColor");
        Intrinsics.checkNotNullParameter("", MasterWatermarkJsonReader.Background.BACKGROUND_PATH);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiWatermarkBackgroundInfo(backgroundType=");
        sb.append((int) this.f8388a);
        sb.append(", bgColor='");
        sb.append(this.b);
        sb.append("', backgroundPath='");
        return vdo.a(sb, this.c, "')");
    }
}
