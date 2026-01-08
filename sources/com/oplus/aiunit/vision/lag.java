package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import com.oplus.gallery.business_lib.videoedit.b;
import com.oplus.gallery.business_lib.videoedit.j;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuGifActionRule.kt */
/* loaded from: classes8.dex */
public final class lag extends Lambda implements Function0<VideoEditSpecHelper> {
    public static final lag INSTANCE = new lag();

    public lag() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final VideoEditSpecHelper invoke() {
        VideoEditSpecHelper.EngineType engineType = VideoEditSpecHelper.EngineType.Meicam;
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        if (j.f13724a[engineType.ordinal()] == 1) {
            return new VideoEditSpecHelper(new b());
        }
        throw new NoWhenBranchMatchedException();
    }
}
