package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.selector.TextEffectsType;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.ProgressSeekbar;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShadowSelector.kt */
/* loaded from: classes11.dex */
public final class z4k extends tvl {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z4k(PageType pageType) {
        super(pageType);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    @Override // com.oplus.aiunit.vision.tvl, com.oplus.gallery.videoeditorpage.video.business.caption.widget.ProgressSeekbar.a
    public final void b(ProgressSeekbar progressSeekbar, float f, boolean z) {
        m03 m03;
        Intrinsics.checkNotNullParameter(progressSeekbar, "seekBar");
        int progressId = progressSeekbar.getProgressId();
        TextEffectsType textEffectsType = TextEffectsType.TRANSPARENT;
        int progressId2 = textEffectsType.getProgressId();
        PageType pageType = this.f7342a;
        if (progressId == progressId2) {
            m03 m032 = this.c;
            if (m032 != null) {
                m032.p(pageType, textEffectsType, f);
                return;
            }
            return;
        }
        TextEffectsType textEffectsType2 = TextEffectsType.BLUR;
        if (progressId == textEffectsType2.getProgressId()) {
            m03 m033 = this.c;
            if (m033 != null) {
                m033.p(pageType, textEffectsType2, f);
                return;
            }
            return;
        }
        TextEffectsType textEffectsType3 = TextEffectsType.ANGLE;
        if (progressId == textEffectsType3.getProgressId()) {
            m03 m034 = this.c;
            if (m034 != null) {
                m034.p(pageType, textEffectsType3, f);
                return;
            }
            return;
        }
        TextEffectsType textEffectsType4 = TextEffectsType.DISTANCE;
        if (progressId == textEffectsType4.getProgressId() && (m03 = this.c) != null) {
            m03.p(pageType, textEffectsType4, f);
        }
    }

    @Override // com.oplus.aiunit.vision.tvl
    public final List<TextEffectsType> i() {
        return CollectionsKt.listOf((Object[]) new TextEffectsType[]{TextEffectsType.TRANSPARENT, TextEffectsType.BLUR, TextEffectsType.ANGLE, TextEffectsType.DISTANCE});
    }

    @Override // com.oplus.aiunit.vision.mv1
    public final void f() {
    }
}
