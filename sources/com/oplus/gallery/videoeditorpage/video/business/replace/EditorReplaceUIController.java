package com.oplus.gallery.videoeditorpage.video.business.replace;

import android.content.Context;
import androidx.lifecycle.Observer;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.j9e;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.o7h;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.replace.a;
import com.oplus.gallery.videoeditorpage.video.business.replace.view.ReplaceVideoClipView;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorReplaceUIController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/replace/EditorReplaceUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController;", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorReplaceUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorReplaceUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/replace/EditorReplaceUIController\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n45#2,4:164\n1#3:168\n*S KotlinDebug\n*F\n+ 1 EditorReplaceUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/replace/EditorReplaceUIController\n*L\n94#1:164,4\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorReplaceUIController extends EditorTrackBaseUIController<Object> {
    public final o7h A;
    public final long B;
    public final a.AbstractC1041a C;
    public int E;
    public final ITimeline z;
    public final Lazy D = LazyKt.lazy(new d(this));
    public final Lazy F = LazyKt.lazy(new e(this));
    public final EditorTrackScene G = EditorTrackScene.REPLACE;

    /* compiled from: EditorReplaceUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a implements j9e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorReplaceUIController f15774a;

        public a(EditorReplaceUIController editorReplaceUIController) {
            this.f15774a = editorReplaceUIController;
        }

        @Override // com.oplus.aiunit.vision.j9e
        public final void a(int i) {
            EditorReplaceUIController editorReplaceUIController = this.f15774a;
            if (i != editorReplaceUIController.E) {
                EditorReplaceVM n0 = editorReplaceUIController.n0();
                long a2 = (editorReplaceUIController.B * ((long) i)) / ((long) ogj.a(160));
                n0.j = a2;
                n0.f15776a.m0(a2, n0.y());
            }
        }

        @Override // com.oplus.aiunit.vision.j9e
        public final void b(int i) {
            this.f15774a.E = i;
        }

        @Override // com.oplus.aiunit.vision.j9e
        public final void onMove(int i) {
            EditorReplaceUIController editorReplaceUIController = this.f15774a;
            ch6 ch6 = editorReplaceUIController.n0().f15776a;
            if (!ch6.J()) {
                ch6 = null;
            }
            if (ch6 != null) {
                ch6.n0();
            }
            EditorReplaceVM n0 = editorReplaceUIController.n0();
            long a2 = (editorReplaceUIController.B * ((long) i)) / ((long) ogj.a(160));
            n0.j = a2;
            n0.f15776a.a0(0, a2);
            if (!Intrinsics.areEqual(editorReplaceUIController.n0().f.getValue(), 0.0f)) {
                editorReplaceUIController.n0().f.setValue(Float.valueOf(0.0f));
            }
        }
    }

    /* compiled from: EditorReplaceUIController.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ EditorReplaceUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorReplaceUIController editorReplaceUIController) {
            super(1);
            this.this$0 = editorReplaceUIController;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f);
            return Unit.INSTANCE;
        }

        public final void invoke(Float f) {
            Intrinsics.checkNotNull(f);
            ((ReplaceVideoClipView) this.this$0.D.getValue()).setTimelineSpanImageViewPlayProgress(f.floatValue());
        }
    }

    /* compiled from: EditorReplaceUIController.kt */
    /* loaded from: classes11.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15775a;

        public c(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "function");
            this.f15775a = bVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15775a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15775a;
        }

        public final int hashCode() {
            return this.f15775a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15775a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorReplaceUIController(Context context, EditorControlView editorControlView, c cVar, ITimeline iTimeline, o7h o7h, long j, a.AbstractC1041a aVar) {
        super(context, editorControlView, cVar, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(cVar, "editorReplaceState");
        Intrinsics.checkNotNullParameter(iTimeline, "replaceTimeline");
        Intrinsics.checkNotNullParameter(o7h, "itemInfo");
        Intrinsics.checkNotNullParameter(aVar, "onSelectionListener");
        this.z = iTimeline;
        this.A = o7h;
        this.B = j;
        this.C = aVar;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.videoeditor_replace_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        nc3 nc3;
        super.O();
        ee6 ee6 = this.e;
        Intrinsics.checkNotNull(ee6, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseState<@[FlexibleNullability] com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController<*>?>");
        ArrayList<nc3> arrayList = ((du6) ee6).C0(this.z).get(0);
        if (arrayList != null && (nc3 = (nc3) CollectionsKt.firstOrNull((List<? extends Object>) arrayList)) != null) {
            Lazy lazy = this.D;
            ((ReplaceVideoClipView) lazy.getValue()).c(this.B, nc3);
            ((ReplaceVideoClipView) lazy.getValue()).setOnClipViewScrollListener(new a(this));
            n0().f.observe(this, new c(new b(this)));
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        super.P();
        ((ReplaceVideoClipView) this.D.getValue()).setOnClipViewScrollListener(null);
        a.f15779a.getClass();
        NvsIconGenerator nvsIconGenerator = a.b;
        nvsIconGenerator.cancelTask(0);
        nvsIconGenerator.setIconCallback(null);
        if (!nvsIconGenerator.isReleased()) {
            nvsIconGenerator.release();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.overlap_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_ai_extract_replace;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean Y() {
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void d0(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        super.d0(bVar);
        ((ReplaceVideoClipView) this.D.getValue()).b(bVar.f14055a.f14056a.intValue(), n0().f.getValue());
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController
    public final EditorTrackScene l0() {
        return this.G;
    }

    public final EditorReplaceVM n0() {
        return (EditorReplaceVM) this.F.getValue();
    }
}
