package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.vision.ch6;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class ith implements ch6.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rsh f5630a;

    /* compiled from: PreviewAnimControllerImpl.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ITimeline $timeline;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ITimeline iTimeline) {
            super(0);
            this.$timeline = iTimeline;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onCurrentTimelineChange] timelineSize=");
            ITimeline iTimeline = this.$timeline;
            Integer num = null;
            sb.append(iTimeline != null ? Integer.valueOf(iTimeline.getWidth()) : null);
            sb.append('*');
            ITimeline iTimeline2 = this.$timeline;
            if (iTimeline2 != null) {
                num = Integer.valueOf(iTimeline2.getHeight());
            }
            sb.append(num);
            return sb.toString();
        }
    }

    public ith(rsh rsh) {
        this.f5630a = rsh;
    }

    @Override // com.oplus.aiunit.vision.ch6.a
    public final void w(ITimeline iTimeline, boolean z) {
        kg8.c("PreviewAnimControllerImpl", 3, new a(iTimeline));
        if (iTimeline != null) {
            rsh rsh = this.f5630a;
            if (rsh.s.getWidth() != iTimeline.getWidth() || rsh.s.getHeight() != iTimeline.getHeight()) {
                kg8.c("PreviewAnimControllerImpl", 3, qsh.INSTANCE);
                rsh.f = false;
                int width = iTimeline.getWidth();
                int height = iTimeline.getHeight();
                kg8.c("PreviewAnimControllerImpl", 3, new eth(width, height, false));
                if (width != rsh.s.getWidth() || height != rsh.s.getHeight()) {
                    rsh.s = new Size(width, height);
                    RectF value = rsh.k.getValue();
                    if (value != null) {
                        RectF rectF = aji.f1957a;
                        Intrinsics.checkNotNullParameter(value, "<this>");
                        rsh.h(new Size(tgc.x(value.width()), tgc.x(value.height())), rsh.s);
                    }
                    rsh.f(new fth(width, height, rsh, false), true);
                }
            }
        }
    }
}
