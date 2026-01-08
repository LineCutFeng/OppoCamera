package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.rg6;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.base.c;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorAdjustState.kt */
@SourceDebugExtension({"SMAP\nEditorAdjustState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorAdjustState.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/EditorAdjustState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n766#2:160\n857#2,2:161\n1045#2:163\n*S KotlinDebug\n*F\n+ 1 EditorAdjustState.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/EditorAdjustState\n*L\n68#1:160\n68#1:161,2\n69#1:163\n*E\n"})
/* loaded from: classes11.dex */
public final class db6 extends c<EditorAdjustUIController> {

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EditorAdjustState.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/EditorAdjustState\n*L\n1#1,328:1\n69#2:329\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((BaseVideoClipEffect) t).getInTime()), Long.valueOf(((BaseVideoClipEffect) t2).getInTime()));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public db6(Context context, EditorControlView editorControlView, WeakReference<igm> weakReference) {
        super("EditorAdjustState", context, editorControlView, weakReference);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(weakReference, "weakTimelineViewModel");
    }

    @Override // com.oplus.aiunit.vision.du6
    public final int E0() {
        return 10;
    }

    @Override // com.oplus.aiunit.vision.du6
    public final rg6 M0() {
        return rg6.a.a(EditorTrackScene.ADJUST);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        igm igm;
        boolean z = !a0().isEmpty();
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null) {
            igm = weakReference.get();
        } else {
            igm = null;
        }
        EditorAdjustUIController editorAdjustUIController = new EditorAdjustUIController(context, editorControlView, this, this, igm, z);
        editorAdjustUIController.x = this;
        return editorAdjustUIController;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTrackScene V() {
        return EditorTrackScene.ADJUST;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        if (e0()) {
            return PageLevelEnum.PAGE_LEVEL_SECOND;
        }
        return PageLevelEnum.PAGE_LEVEL_FIRST;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final List<IBaseClip> a0() {
        boolean z;
        ArrayList P0 = P0();
        ArrayList arrayList = new ArrayList();
        Iterator it = P0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((BaseVideoClipEffect) next).getEffectType() == 10) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new a());
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final <T extends du6<EditorTrackBaseUIController<Object>>> T a1(int i) {
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        fb6 fb6 = new fb6(context, editorControlView, this.q);
        if (i == 1) {
            fb6.l = ((EditorAdjustUIController) this.f3646a).C;
        }
        Intrinsics.checkNotNull(fb6, "null cannot be cast to non-null type T of com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustState.getState");
        return fb6;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final VideoClipPlaybackMode b0() {
        if (e0()) {
            return VideoClipPlaybackMode.SINGLE_VIDEO_CLIP;
        }
        return VideoClipPlaybackMode.MULTI_VIDEO_CLIPS;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final Pair<BaseVideoClipEffect, OperationType> c1(IBaseClip iBaseClip, long j, long j2) {
        BaseVideoClipEffect baseVideoClipEffect;
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        if (!(iBaseClip instanceof MeicamClipMultiEffect)) {
            return null;
        }
        cv a2 = eb6.a((MeicamClipMultiEffect) iBaseClip, new Pair(Long.valueOf(j), Long.valueOf(j2)));
        ipa B0 = B0(j, j2);
        if (B0 != null) {
            baseVideoClipEffect = B0.j(a2);
        } else {
            baseVideoClipEffect = null;
        }
        if (baseVideoClipEffect == null) {
            return null;
        }
        return new Pair<>(baseVideoClipEffect, OperationType.ADJUST);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final void d1(IBaseClip iBaseClip) {
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        this.g.d(OperationType.ADJUST, "");
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean e0() {
        EditorAdjustUIController editorAdjustUIController = (EditorAdjustUIController) this.f3646a;
        if (editorAdjustUIController == null) {
            return a0().isEmpty();
        }
        if (!editorAdjustUIController.Z()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final void e1(IBaseClip iBaseClip) {
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        ipa G0 = G0();
        if (G0 != null) {
            ((brc) G0).Q((BaseVideoClipEffect) iBaseClip);
        }
    }
}
