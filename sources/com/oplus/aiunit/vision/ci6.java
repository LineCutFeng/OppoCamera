package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.rg6;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterManager;
import com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.base.c;
import com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterUIController;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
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

/* compiled from: EditorFilterState.kt */
@SourceDebugExtension({"SMAP\nEditorFilterState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorFilterState.kt\ncom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,169:1\n766#2:170\n857#2,2:171\n1045#2:173\n288#2,2:177\n46#3,3:174\n*S KotlinDebug\n*F\n+ 1 EditorFilterState.kt\ncom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterState\n*L\n63#1:170\n63#1:171,2\n63#1:173\n131#1:177,2\n107#1:174,3\n*E\n"})
/* loaded from: classes11.dex */
public final class ci6 extends c<EditorFilterUIController> {

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EditorFilterState.kt\ncom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterState\n*L\n1#1,328:1\n63#2:329\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((BaseVideoClipEffect) t).getInTime()), Long.valueOf(((BaseVideoClipEffect) t2).getInTime()));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ci6(Context context, EditorControlView editorControlView, WeakReference<igm> weakReference) {
        super("EditorFilterState", context, editorControlView, weakReference);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        Intrinsics.checkNotNullParameter(weakReference, "weakTimelineViewModel");
    }

    @Override // com.oplus.aiunit.vision.du6
    public final int E0() {
        return 8;
    }

    @Override // com.oplus.aiunit.vision.du6
    public final rg6 M0() {
        return rg6.a.a(EditorTrackScene.FILTER);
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
        EditorFilterUIController editorFilterUIController = new EditorFilterUIController(context, editorControlView, this, this, igm, z);
        editorFilterUIController.x = this;
        return editorFilterUIController;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTrackScene V() {
        return EditorTrackScene.FILTER;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c, com.oplus.aiunit.vision.du6
    public final void W0(nc3 nc3, IBaseClip iBaseClip) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(nc3, "clipModel");
        Intrinsics.checkNotNullParameter(iBaseClip, "baseVideoFx");
        nc3.k = iBaseClip;
        if (iBaseClip instanceof BaseVideoClipEffect) {
            BaseVideoClipEffect baseVideoClipEffect = (BaseVideoClipEffect) iBaseClip;
            String stringValue = baseVideoClipEffect.getStringValue(Const.NVE_KEY_LUT_PATH);
            Iterator<T> it = FilterManager.INSTANCE.getFilterCaches().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((FilterEntity) obj).getFilePath(), stringValue)) {
                    break;
                }
            }
            FilterEntity filterEntity = (FilterEntity) obj;
            if (filterEntity == null || (str = filterEntity.getFilterName()) == null) {
                str = baseVideoClipEffect.getZhName();
            }
            baseVideoClipEffect.setZhName(str);
            baseVideoClipEffect.setChName(str);
            baseVideoClipEffect.setEnName(str);
            nc3.l = baseVideoClipEffect.getZhName();
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        if (e0()) {
            return PageLevelEnum.PAGE_LEVEL_SECOND;
        }
        return PageLevelEnum.PAGE_LEVEL_FIRST;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final List<BaseVideoClipEffect> a0() {
        boolean z;
        ArrayList P0 = P0();
        ArrayList arrayList = new ArrayList();
        Iterator it = P0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((BaseVideoClipEffect) next).getEffectType() == 8) {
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
        com.oplus.gallery.videoeditorpage.video.business.filter.a aVar = new com.oplus.gallery.videoeditorpage.video.business.filter.a(context, editorControlView, i);
        if (i == 1) {
            aVar.l = ((EditorFilterUIController) this.f3646a).C;
        }
        Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type T of com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterState.getState");
        return aVar;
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
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        ipa ipa = null;
        if (iBaseClip instanceof MeicamClipMultiFilterEffect) {
            MeicamClipMultiFilterEffect copyClipEffect = ((MeicamClipMultiFilterEffect) iBaseClip).copyClipEffect(new by6(j, j2));
            ipa B0 = B0(j, j2);
            if (B0 == null) {
                kg8.K("EditorFilterState", "getOrLog: processFxWhenCopy videoClip is null.", null);
            } else {
                ipa = B0;
            }
            if (ipa != null) {
                ipa.T0(copyClipEffect);
            }
            return new Pair<>(copyClipEffect, OperationType.FILTER_COPY);
        }
        kg8.l("EditorFilterState", 3, "[processFxWhenCopy]: fx is not MeicamClipMultiFilterEffect", null);
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final void d1(IBaseClip iBaseClip) {
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        this.g.d(OperationType.FILTER_DELETE, "");
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean e0() {
        EditorFilterUIController editorFilterUIController = (EditorFilterUIController) this.f3646a;
        if (editorFilterUIController == null) {
            return a0().isEmpty();
        }
        if (!editorFilterUIController.Z()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.c
    public final void e1(IBaseClip iBaseClip) {
        BaseVideoClipEffect baseVideoClipEffect;
        Intrinsics.checkNotNullParameter(iBaseClip, "fx");
        ipa G0 = G0();
        if (G0 != null) {
            if (iBaseClip instanceof BaseVideoClipEffect) {
                baseVideoClipEffect = (BaseVideoClipEffect) iBaseClip;
            } else {
                baseVideoClipEffect = null;
            }
            ((brc) G0).p1(baseVideoClipEffect);
        }
    }
}
