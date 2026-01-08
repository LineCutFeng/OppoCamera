package com.oplus.aiunit.vision;

import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class qjm extends Lambda implements Function0<fin> {
    public static final qjm INSTANCE = new qjm();

    public qjm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final fin invoke() {
        fin h = ewi.h();
        return h == null ? new fin(VideoUtils.VIDEO_RESOLUTION_1920, VideoUtils.VIDEO_RESOLUTION_1080, 30.0f, null) : h;
    }
}
