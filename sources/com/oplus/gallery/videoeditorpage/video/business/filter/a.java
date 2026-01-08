package com.oplus.gallery.videoeditorpage.video.business.filter;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.brc;
import com.oplus.aiunit.vision.by6;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.h40;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rg6;
import com.oplus.aiunit.vision.xaa;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterManager;
import com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorFilterSubState.kt */
@SourceDebugExtension({"SMAP\nEditorFilterSubState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorFilterSubState.kt\ncom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterSubState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,360:1\n288#2,2:361\n766#2:364\n857#2,2:365\n800#2,11:367\n1549#2:378\n1620#2,3:379\n766#2:385\n857#2,2:386\n1045#2:388\n1#3:363\n46#4,3:382\n*S KotlinDebug\n*F\n+ 1 EditorFilterSubState.kt\ncom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterSubState\n*L\n188#1:361,2\n289#1:364\n289#1:365,2\n289#1:367,11\n289#1:378\n289#1:379,3\n322#1:385\n322#1:386,2\n322#1:388\n302#1:382,3\n*E\n"})
/* loaded from: classes11.dex */
public final class a extends du6<EditorFilterSubUIController> implements EditorFilterSubUIController.a {
    public final int w;
    public final MutableLiveData<List<FilterEntity>> x = new MutableLiveData<>();
    public MeicamClipMultiFilterEffect y;
    public boolean z;

    /* compiled from: EditorFilterSubState.kt */
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.filter.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static final class C1037a extends Lambda implements Function1<List<? extends FilterEntity>, Unit> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C1037a(a aVar) {
            super(1);
            this.this$0 = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends FilterEntity> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends FilterEntity> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.this$0.x.postValue(list);
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EditorFilterSubState.kt\ncom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterSubState\n*L\n1#1,328:1\n322#2:329\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((BaseVideoClipEffect) t).getInTime()), Long.valueOf(((BaseVideoClipEffect) t2).getInTime()));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, EditorControlView editorControlView, int i) {
        super("EditorFilterSubState", context, editorControlView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        this.w = i;
    }

    @Override // com.oplus.aiunit.vision.du6
    public final List<BaseVideoClipEffect> A0() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : a0()) {
            if (!Intrinsics.areEqual((BaseVideoClipEffect) obj, this.l)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof MeicamClipMultiFilterEffect) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((MeicamClipMultiFilterEffect) it2.next()).clone());
        }
        return arrayList3;
    }

    @Override // com.oplus.aiunit.vision.du6
    public final int E0() {
        return 8;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController.a
    public final void H(int i) {
        d1(i);
    }

    @Override // com.oplus.aiunit.vision.du6
    public final rg6 M0() {
        return rg6.a.a(EditorTrackScene.FILTER);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        v0();
        StringBuilder sb = new StringBuilder("[subMenuFilterCancel]: operationHasDone = ");
        sb.append(this.z);
        sb.append(", isApplyAll = ");
        al2.b(sb, this.s, "EditorFilterSubState", 3);
        if (this.z) {
            if (this.s) {
                T0();
            }
            kg8.b("EditorFilterSubState", 3, "[subMenuFilterCancel]: remove apply filter = " + c1());
            ipa G0 = G0();
            if (G0 != null) {
                ((brc) G0).p1(c1());
            }
            MeicamClipMultiFilterEffect meicamClipMultiFilterEffect = this.y;
            if (meicamClipMultiFilterEffect != null) {
                this.l = y0(meicamClipMultiFilterEffect, new by6(meicamClipMultiFilterEffect.getInTime(), meicamClipMultiFilterEffect.getOutTime()));
                kg8.b("EditorFilterSubState", 3, "[subMenuFilterCancel]: reapply filter = " + this.l);
                xaa xaa = this.r;
                if (xaa != null) {
                    xaa.a(this.l);
                }
            }
            this.c.b(this.f.B(), true);
        }
        super.N();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        OperationType operationType;
        String str;
        v0();
        al2.b(new StringBuilder("[subMenuFilterDone]: operationHasDone = "), this.z, "EditorFilterSubState", 3);
        if (this.z) {
            kg8.b("EditorFilterSubState", 3, "[subMenuFilterDone]: current filter = " + this.l);
            xaa xaa = this.r;
            if (xaa != null) {
                xaa.a(this.l);
            }
            if (this.w == 0 || this.s) {
                operationType = OperationType.FILTER_ADD;
            } else {
                operationType = OperationType.FILTER_EDIT;
            }
            MeicamClipMultiFilterEffect c1 = c1();
            if (c1 == null || (str = c1.getStringValue(Const.NVE_KEY_LUT_PATH)) == null) {
                str = FilterManager.NONE_FILTER_FILE_PATH;
            }
            this.g.d(operationType, str);
        }
        super.O();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        v0();
        this.c.b(this.f.B(), true);
        FilterManager.INSTANCE.getResourceLists(new C1037a(this));
        String str = "";
        if (this.w == 1) {
            MeicamClipMultiFilterEffect c1 = c1();
            if (c1 != null && TextUtils.equals(c1.getName(), Const.NVE_INDEX_FX_LUT)) {
                EditorFilterSubUIController editorFilterSubUIController = (EditorFilterSubUIController) this.f3646a;
                if (editorFilterSubUIController != null) {
                    editorFilterSubUIController.p0(c1.getStrength());
                }
                EditorFilterSubUIController editorFilterSubUIController2 = (EditorFilterSubUIController) this.f3646a;
                if (editorFilterSubUIController2 != null) {
                    String stringValue = c1.getStringValue(Const.NVE_KEY_LUT_PATH);
                    if (stringValue != null) {
                        str = stringValue;
                    }
                    editorFilterSubUIController2.o0(str);
                }
                c1.getStrength();
                EditorFilterSubUIController editorFilterSubUIController3 = (EditorFilterSubUIController) this.f3646a;
                if (editorFilterSubUIController3 != null) {
                    StringBuilder sb = new StringBuilder("showOrHideSeekBarOnFirst: mSelectedFilterIndex = ");
                    EditorFilterSubUIController.c cVar = editorFilterSubUIController3.B;
                    ij8.b(sb, cVar.f15742a, "EditorFilterSubUIController", 3);
                    COUISeekBar cOUISeekBar = editorFilterSubUIController3.D;
                    if (!(cOUISeekBar == null || cVar.f15742a == 0)) {
                        cOUISeekBar.post(new h40(editorFilterSubUIController3, 4));
                    }
                }
                this.y = c1.clone();
                return;
            }
            return;
        }
        EditorFilterSubUIController editorFilterSubUIController4 = (EditorFilterSubUIController) this.f3646a;
        if (editorFilterSubUIController4 != null) {
            editorFilterSubUIController4.p0(-1.0f);
        }
        EditorFilterSubUIController editorFilterSubUIController5 = (EditorFilterSubUIController) this.f3646a;
        if (editorFilterSubUIController5 != null) {
            editorFilterSubUIController5.o0(str);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        boolean z = true;
        if (D0() == 1) {
            z = false;
        }
        EditorFilterSubUIController editorFilterSubUIController = new EditorFilterSubUIController(context, editorControlView, this, z);
        editorFilterSubUIController.E = this;
        return editorFilterSubUIController;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void R() {
        super.R();
        this.r = null;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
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
        return CollectionsKt.sortedWith(arrayList, new b());
    }

    public final MeicamClipMultiFilterEffect a1(ipa ipa, MeicamClipMultiFilterEffect meicamClipMultiFilterEffect) {
        if (TextUtils.isEmpty(meicamClipMultiFilterEffect.getStringValue(Const.NVE_KEY_LUT_PATH))) {
            kg8.l("EditorFilterSubState", 3, "addFilterToClip: filterPath is null", null);
            return null;
        }
        if (ipa == null) {
            kg8.K("EditorFilterSubState", "getOrLog: addFilterToClip currentVideoClip is null is null.", null);
            ipa = null;
        }
        if (ipa != null) {
            ipa.T0(meicamClipMultiFilterEffect);
        }
        this.z = true;
        return meicamClipMultiFilterEffect;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final VideoClipPlaybackMode b0() {
        return VideoClipPlaybackMode.SINGLE_VIDEO_CLIP;
    }

    /* renamed from: b1 */
    public final MeicamClipMultiFilterEffect y0(IBaseClip iBaseClip, by6 by6) {
        Intrinsics.checkNotNullParameter(iBaseClip, "videoFx");
        Intrinsics.checkNotNullParameter(by6, "range");
        if (iBaseClip instanceof MeicamClipMultiFilterEffect) {
            return a1(B0(by6.f2583a, by6.b), ((MeicamClipMultiFilterEffect) iBaseClip).copyClipEffect(by6));
        }
        kg8.l("EditorFilterSubState", 3, "[addVideoFxToTimeline]: videoFx is not MeicamClipMultiFilterEffect", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean c0() {
        return false;
    }

    public final MeicamClipMultiFilterEffect c1() {
        IBaseClip iBaseClip = this.l;
        if (iBaseClip instanceof MeicamClipMultiFilterEffect) {
            return (MeicamClipMultiFilterEffect) iBaseClip;
        }
        return null;
    }

    public final void d1(int i) {
        float f = ((float) i) / 100.0f;
        kg8.b("EditorFilterSubState", 3, "[updateFilterValue]: filter strength = " + f);
        MeicamClipMultiFilterEffect c1 = c1();
        if (c1 != null) {
            c1.setMultiFilterStrength(f);
        }
        EditorFilterSubUIController editorFilterSubUIController = (EditorFilterSubUIController) this.f3646a;
        if (editorFilterSubUIController != null) {
            editorFilterSubUIController.p0(f);
        }
        this.c.b(this.f.B(), true);
        this.z = true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean g0() {
        N();
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void h0(ITimeline iTimeline, boolean z) {
        Intrinsics.checkNotNullParameter(iTimeline, "timeline");
        super.h0(iTimeline, z);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController.a
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        d1(i);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController.a
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        this.z = true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController.a
    public final void w(int i, FilterEntity filterEntity) {
        float f;
        long j;
        List<BaseVideoClipEffect> x0;
        Object obj;
        ipa G0;
        boolean z;
        ipa G02;
        String str = null;
        if (filterEntity == null) {
            kg8.l("EditorFilterSubState", 3, "onFilterClick: filterEntity is null", null);
            return;
        }
        kg8.b("EditorFilterSubState", 3, "onFilterClick: filterEntity:" + filterEntity);
        float f2 = -1.0f;
        if (i == 0) {
            if (!(this.l == null || (G02 = G0()) == null)) {
                ((brc) G02).p1(c1());
            }
            this.l = null;
            EditorFilterSubUIController editorFilterSubUIController = (EditorFilterSubUIController) this.f3646a;
            if (editorFilterSubUIController != null) {
                editorFilterSubUIController.p0(-1.0f);
            }
            this.z = true;
        } else {
            EditorFilterSubUIController editorFilterSubUIController2 = (EditorFilterSubUIController) this.f3646a;
            if (editorFilterSubUIController2 != null) {
                f = editorFilterSubUIController2.n0();
            } else {
                f = -1.0f;
            }
            ipa G03 = G0();
            if (!(G03 == null || (x0 = ((brc) G03).x0()) == null)) {
                Iterator<T> it = x0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((BaseVideoClipEffect) obj).getEffectType() == 8) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                }
                BaseVideoClipEffect baseVideoClipEffect = (BaseVideoClipEffect) obj;
                if (!(baseVideoClipEffect == null || (G0 = G0()) == null)) {
                    ((brc) G0).p1(baseVideoClipEffect);
                }
            }
            ipa G04 = G0();
            ipa G05 = G0();
            long j2 = 0;
            if (G05 != null) {
                j = ((brc) G05).getInPoint();
            } else {
                j = 0;
            }
            ipa G06 = G0();
            if (G06 != null) {
                j2 = ((brc) G06).getOutPoint();
            }
            ipa G07 = G0();
            if (G07 != null) {
                str = ((brc) G07).l;
            }
            Intrinsics.checkNotNullParameter(filterEntity, "<this>");
            MeicamClipMultiFilterEffect meicamClipMultiFilterEffect = new MeicamClipMultiFilterEffect(Const.NVE_INDEX_FX_LUT, 1);
            meicamClipMultiFilterEffect.setIsRawFx(true);
            meicamClipMultiFilterEffect.setEffectType(8);
            meicamClipMultiFilterEffect.setEffectPlayDuration(j2 - j);
            meicamClipMultiFilterEffect.setInTime(j);
            meicamClipMultiFilterEffect.setOutTime(j2);
            meicamClipMultiFilterEffect.setZhName(filterEntity.getZhName());
            meicamClipMultiFilterEffect.setEnName(filterEntity.getEnName());
            meicamClipMultiFilterEffect.setChName(filterEntity.getChName());
            meicamClipMultiFilterEffect.setStrength(f);
            String filePath = filterEntity.getFilePath();
            Intrinsics.checkNotNullExpressionValue(filePath, "getFilePath(...)");
            meicamClipMultiFilterEffect.setStringValue(Const.NVE_KEY_LUT_PATH, filePath);
            meicamClipMultiFilterEffect.setTrackIndex(0);
            FilterManager filterManager = FilterManager.INSTANCE;
            String filePath2 = filterEntity.getFilePath();
            Intrinsics.checkNotNullExpressionValue(filePath2, "getFilePath(...)");
            filterManager.checkMultiFilter(meicamClipMultiFilterEffect, filePath2, str);
            this.l = a1(G04, meicamClipMultiFilterEffect);
            EditorFilterSubUIController editorFilterSubUIController3 = (EditorFilterSubUIController) this.f3646a;
            if (editorFilterSubUIController3 != null) {
                MeicamClipMultiFilterEffect c1 = c1();
                if (c1 != null) {
                    f2 = c1.getStrength();
                }
                editorFilterSubUIController3.p0(f2);
            }
        }
        this.c.b(this.f.B(), true);
    }
}
