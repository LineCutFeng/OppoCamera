package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.selector.TextEffectsType;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.ProgressSeekbar;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackgroundSelector.kt */
/* loaded from: classes11.dex */
public final class vj1 extends tvl {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vj1(PageType pageType) {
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
        TextEffectsType textEffectsType2 = TextEffectsType.CORNERS;
        if (progressId == textEffectsType2.getProgressId()) {
            m03 m033 = this.c;
            if (m033 != null) {
                m033.p(pageType, textEffectsType2, f);
                return;
            }
            return;
        }
        TextEffectsType textEffectsType3 = TextEffectsType.MARGIN;
        if (progressId == textEffectsType3.getProgressId() && (m03 = this.c) != null) {
            m03.p(pageType, textEffectsType3, f);
        }
    }

    @Override // com.oplus.aiunit.vision.tvl, com.oplus.aiunit.vision.mv1
    public final void e() {
        this.d.clear();
        super.e();
    }

    @Override // com.oplus.aiunit.vision.tvl
    public final List<TextEffectsType> i() {
        return CollectionsKt.listOf((Object[]) new TextEffectsType[]{TextEffectsType.TRANSPARENT, TextEffectsType.CORNERS, TextEffectsType.MARGIN});
    }

    @Override // com.oplus.aiunit.vision.mv1
    public final void f() {
    }
}
