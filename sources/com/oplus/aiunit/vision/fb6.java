package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorAdjustSubState.kt */
@SourceDebugExtension({"SMAP\nEditorAdjustSubState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorAdjustSubState.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/EditorAdjustSubState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n766#2:124\n857#2,2:125\n1045#2:127\n766#2:128\n857#2,2:129\n1549#2:131\n1620#2,3:132\n*S KotlinDebug\n*F\n+ 1 EditorAdjustSubState.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/EditorAdjustSubState\n*L\n112#1:124\n112#1:125,2\n113#1:127\n117#1:128\n117#1:129,2\n117#1:131\n117#1:132,3\n*E\n"})
/* loaded from: classes11.dex */
public final class fb6 extends du6<EditorAdjustSubUIController> {

    /* compiled from: EditorAdjustSubState.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clickCancel]: processing auto enhance";
        }
    }

    /* compiled from: EditorAdjustSubState.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clickDone]: processing auto enhance";
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EditorAdjustSubState.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/EditorAdjustSubState\n*L\n1#1,328:1\n113#2:329\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((BaseVideoClipEffect) t).getInTime()), Long.valueOf(((BaseVideoClipEffect) t2).getInTime()));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fb6(Context context, EditorControlView editorControlView, WeakReference<igm> weakReference) {
        super("EditorAdjustSubState", context, editorControlView, weakReference);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
    }

    @Override // com.oplus.aiunit.vision.du6
    public final List<BaseVideoClipEffect> A0() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : a0()) {
            if (!Intrinsics.areEqual((IBaseClip) obj, this.l)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IBaseClip iBaseClip = (IBaseClip) it.next();
            Intrinsics.checkNotNull(iBaseClip, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect");
            arrayList2.add(((MeicamClipMultiEffect) iBaseClip).clone());
        }
        return arrayList2;
    }

    @Override // com.oplus.aiunit.vision.du6
    public final int E0() {
        return 10;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        Unit unit;
        if (((EditorAdjustSubUIController) this.f3646a).n0().h) {
            kg8.c("EditorAdjustSubState", 3, a.INSTANCE);
            return;
        }
        T t = this.f3646a;
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController");
        AdjustVM n0 = ((EditorAdjustSubUIController) t).n0();
        n0.F();
        fv fvVar = n0.j;
        if (fvVar != null) {
            n0.g = fvVar;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            BaseVideoClipEffect baseVideoClipEffect = n0.i;
            if (baseVideoClipEffect != null) {
                ipa C = n0.C();
                if (C != null) {
                    C.Q(baseVideoClipEffect);
                }
                n0.b.b(n0.f15704a.B(), true);
            }
        } else {
            boolean booleanValue = ((Boolean) fv.e(n0.g, 0, 2).getSecond()).booleanValue();
            for (Map.Entry entry : n0.g.f4288a.entrySet()) {
                int intValue = ((Number) entry.getKey()).intValue();
                if (intValue != 0) {
                    n0.A(intValue, booleanValue);
                }
            }
        }
        if (this.s) {
            T0();
        }
        super.N();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        Pair pair;
        jge jge;
        BaseVideoClipEffect baseVideoClipEffect;
        if (((EditorAdjustSubUIController) this.f3646a).n0().h) {
            kg8.c("EditorAdjustSubState", 3, b.INSTANCE);
            return;
        }
        v0();
        T t = this.f3646a;
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController");
        AdjustVM n0 = ((EditorAdjustSubUIController) t).n0();
        boolean z = false;
        if (n0.g.g()) {
            BaseVideoClipEffect baseVideoClipEffect2 = n0.i;
            if (baseVideoClipEffect2 != null) {
                ipa C = n0.C();
                if (C != null) {
                    C.Q(baseVideoClipEffect2);
                }
                n0.b.b(n0.f15704a.B(), true);
            }
            Boolean bool = Boolean.FALSE;
            if (n0.j != null) {
                z = true;
            }
            pair = new Pair(bool, Boolean.valueOf(z));
        } else {
            Boolean bool2 = Boolean.TRUE;
            fv fvVar = n0.j;
            if (fvVar == null || !fvVar.equals(n0.g)) {
                z = true;
            }
            pair = new Pair(bool2, Boolean.valueOf(z));
        }
        xaa xaa = this.r;
        if (xaa != null) {
            if (((Boolean) pair.getFirst()).booleanValue()) {
                baseVideoClipEffect = ((EditorAdjustSubUIController) this.f3646a).n0().i;
            } else {
                baseVideoClipEffect = null;
            }
            xaa.a(baseVideoClipEffect);
        }
        if (((Boolean) pair.getSecond()).booleanValue() && (jge = this.g) != null) {
            jge.d(OperationType.ADJUST, null);
        }
        super.O();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        boolean z;
        BaseVideoClipEffect baseVideoClipEffect;
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        ch6 ch6 = this.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "mEditorEngine");
        EditorControlView editorControlView2 = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView2, "mEditorControlView");
        if (D0() != 1) {
            z = true;
        } else {
            z = false;
        }
        IBaseClip iBaseClip = this.l;
        if (iBaseClip instanceof BaseVideoClipEffect) {
            baseVideoClipEffect = (BaseVideoClipEffect) iBaseClip;
        } else {
            baseVideoClipEffect = null;
        }
        return new EditorAdjustSubUIController(context, editorControlView, this, ch6, editorControlView2, z, baseVideoClipEffect);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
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
        return CollectionsKt.sortedWith(arrayList, new c());
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final VideoClipPlaybackMode b0() {
        return VideoClipPlaybackMode.SINGLE_VIDEO_CLIP;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.du6
    public final void y0(IBaseClip iBaseClip, by6 by6) {
        Intrinsics.checkNotNullParameter(iBaseClip, "videoFx");
        Intrinsics.checkNotNullParameter(by6, "range");
        if (iBaseClip instanceof MeicamClipMultiEffect) {
            cv a2 = eb6.a((MeicamClipMultiEffect) iBaseClip, new Pair(Long.valueOf(by6.f2583a), Long.valueOf(by6.b)));
            ipa B0 = B0(by6.f2583a, by6.b);
            if (B0 != null) {
                B0.j(a2);
            }
        }
    }
}
