package com.oplus.gallery.videoeditorpage.video.business.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.appcompat.app.AlertDialog;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.b0f;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.e6a;
import com.oplus.aiunit.vision.ebe;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.eu6;
import com.oplus.aiunit.vision.f6a;
import com.oplus.aiunit.vision.fu6;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.ggm;
import com.oplus.aiunit.vision.gu6;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.hu6;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.j3k;
import com.oplus.aiunit.vision.ju6;
import com.oplus.aiunit.vision.k53;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.ocb;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.rae;
import com.oplus.aiunit.vision.va6;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.xpc;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zr6;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: EditorTrackBaseUIController.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseUIController;", "Lcom/oplus/aiunit/vision/ebe;", "Lcom/oplus/aiunit/vision/e6a;", "Lcom/oplus/aiunit/vision/rae;", "Lcom/oplus/aiunit/vision/f6a;", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorTrackBaseUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorTrackBaseUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,477:1\n45#2,4:478\n45#2,4:482\n*S KotlinDebug\n*F\n+ 1 EditorTrackBaseUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController\n*L\n418#1:478,4\n420#1:482,4\n*E\n"})
/* loaded from: classes11.dex */
public abstract class EditorTrackBaseUIController<T> extends EditorBaseUIController<T> implements ebe, e6a, rae, f6a {
    public final EditorTrackScene s;
    public final int t;
    public final Lazy u;
    public final Lazy v;
    public igm w;
    public a x;
    public boolean y;

    /* compiled from: EditorTrackBaseUIController.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void q(long j);
    }

    /* compiled from: EditorTrackBaseUIController.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isRollback;
        final /* synthetic */ ScrollMode $mode;
        final /* synthetic */ boolean $needSeek;
        final /* synthetic */ int $scrollX;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, ScrollMode scrollMode, boolean z, boolean z2) {
            super(0);
            this.$scrollX = i;
            this.$mode = scrollMode;
            this.$isRollback = z;
            this.$needSeek = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onScrolling] scrollX = " + this.$scrollX + ", mode = " + this.$mode + ", isRollback = " + this.$isRollback + ", needSeek = " + this.$needSeek;
        }
    }

    /* compiled from: EditorTrackBaseUIController.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ EditorTrackBaseUIController<T> $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorTrackBaseUIController<T> editorTrackBaseUIController) {
            super(0);
            this.$this_run = editorTrackBaseUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onScrolling] listener = null. " + this.$this_run;
        }
    }

    /* compiled from: EditorTrackBaseUIController.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function4<Boolean, Bitmap, Long, String, Unit> {
        final /* synthetic */ com.oplus.gallery.videoeditorpage.video.business.cover.c $state;
        final /* synthetic */ EditorTrackBaseUIController<T> this$0;

        /* compiled from: EditorTrackBaseUIController.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ com.oplus.gallery.videoeditorpage.video.business.cover.c $state;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(com.oplus.gallery.videoeditorpage.video.business.cover.c cVar) {
                super(0);
                this.$state = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$state.r0(OperationType.COVER);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorTrackBaseUIController<T> editorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.cover.c cVar) {
            super(4);
            this.this$0 = editorTrackBaseUIController;
            this.$state = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Bitmap bitmap, Long l, String str) {
            invoke(bool.booleanValue(), bitmap, l, str);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, Bitmap bitmap, Long l, String str) {
            String str2;
            if (bitmap == null || !z) {
                kg8.l("EditorTrackBaseUIController", 3, "[coverBitmapJob] coverBitmap is null", null);
                return;
            }
            EditorTrackBaseUIController<T> editorTrackBaseUIController = this.this$0;
            Context context = editorTrackBaseUIController.c;
            EditorActivity editorActivity = context instanceof EditorActivity ? (EditorActivity) context : null;
            if (editorActivity == null) {
                StringBuilder sb = new StringBuilder("[coverBitmapJob] context is not EditorActivity. context = ");
                Context context2 = editorTrackBaseUIController.c;
                if (context2 != null) {
                    Intrinsics.checkNotNull(context2);
                    str2 = context2.getClass().getName();
                } else {
                    str2 = null;
                }
                sb.append(str2);
                kg8.l("EditorTrackBaseUIController", 3, sb.toString(), null);
                return;
            }
            editorTrackBaseUIController.e.f.t().setCoverBitmap(EditorCoverHelper.CoverMode.GALLERY_COVER, 0L, str);
            igm igm = this.this$0.w;
            if (igm != null) {
                igm.G(bitmap);
            }
            fw4.b(y41.f12395a, new a(this.$state));
            BuildersKt.launch(y41.f12395a, Dispatchers.getMain(), CoroutineStart.DEFAULT, new va6(editorActivity));
        }
    }

    /* compiled from: EditorTrackBaseUIController.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<hu6> {
        final /* synthetic */ EditorTrackBaseUIController<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditorTrackBaseUIController<T> editorTrackBaseUIController) {
            super(0);
            this.this$0 = editorTrackBaseUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final hu6 invoke() {
            EditorTrackScene l0 = this.this$0.l0();
            Intrinsics.checkNotNullParameter(l0, "trackScene");
            switch (gu6.f4755a[l0.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    return new hu6(true, true, 28);
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    return new hu6(true, true, true, true, true);
                default:
                    return new hu6(false, false, 31);
            }
        }
    }

    /* compiled from: EditorTrackBaseUIController.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<ju6> {
        final /* synthetic */ EditorTrackBaseUIController<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(EditorTrackBaseUIController<T> editorTrackBaseUIController) {
            super(0);
            this.this$0 = editorTrackBaseUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ju6 invoke() {
            return this.this$0.e.W();
        }
    }

    public /* synthetic */ EditorTrackBaseUIController() {
        throw null;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorTrackBaseUIController(Context context, ViewGroup viewGroup, du6<?> du6, igm igm) {
        super(context, viewGroup, du6);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(du6, "state");
        EditorTrackScene V = du6.V();
        Intrinsics.checkNotNullExpressionValue(V, "getEditorTrackScene(...)");
        this.s = V;
        this.t = 5;
        this.u = LazyKt.lazy(new f(this));
        this.v = LazyKt.lazy(new e(this));
        this.w = igm;
    }

    @Override // com.oplus.aiunit.vision.ebe
    @CallSuper
    public void A(int i, ScrollMode scrollMode, boolean z) {
        boolean z2;
        Unit unit;
        Intrinsics.checkNotNullParameter(scrollMode, RequestParamConstant.RSP_KEY_MODE);
        if (scrollMode == ScrollMode.PLAY || scrollMode == ScrollMode.SCALE || scrollMode == ScrollMode.SMOOTH) {
            z2 = false;
        } else {
            z2 = true;
        }
        kg8.c("EditorTrackBaseUIController", 3, new b(i, scrollMode, z, z2));
        if (z2) {
            a aVar = this.x;
            if (aVar != null) {
                xmm xmm = xmm.f12190a;
                long j = (long) i;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                xmm.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                aVar.q(xmm.c(j));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.s("EditorTrackBaseUIController", 3, null, new c(this), 4);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.e6a
    public void B(ClipViewWrapper clipViewWrapper, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(clipViewWrapper, "clipViewWrapper");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000f, code lost:
        if (r2.J() == true) goto L_0x0013;
     */
    @Override // com.oplus.aiunit.vision.e6a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void H() {
        /*
            r2 = this;
            com.oplus.aiunit.vision.ee6 r2 = r2.e
            if (r2 == 0) goto L_0x0007
            com.oplus.aiunit.vision.ch6 r2 = r2.f
            goto L_0x0008
        L_0x0007:
            r2 = 0
        L_0x0008:
            if (r2 == 0) goto L_0x0012
            boolean r0 = r2.J()
            r1 = 1
            if (r0 != r1) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r1 = 0
        L_0x0013:
            if (r1 == 0) goto L_0x0018
            r2.n0()
        L_0x0018:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController.H():void");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    @CallSuper
    public void O() {
        super.O();
        igm igm = this.w;
        if (igm != null) {
            igm.p = this.t;
            if (k0().b) {
                if (k0().f5229a) {
                    ArrayList arrayList = igm.n;
                    if (!arrayList.contains(this)) {
                        arrayList.add(this);
                    }
                } else {
                    igm.m = this;
                }
            }
            if (k0().c) {
                igm.d = this;
            }
            if (k0().e) {
                igm.j = this;
            }
            if (k0().d) {
                igm.o = this;
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public void P() {
        du6 du6;
        super.P();
        ee6 ee6 = this.e;
        if (ee6 instanceof du6) {
            du6 = (du6) ee6;
        } else {
            du6 = null;
        }
        if (du6 != null) {
            du6.Y0();
        }
        igm igm = this.w;
        if (igm != null) {
            if (k0().b) {
                if (k0().f5229a) {
                    ArrayList arrayList = igm.n;
                    if (arrayList.contains(this)) {
                        arrayList.remove(this);
                    }
                } else {
                    igm.m = null;
                }
            }
            if (k0().c) {
                igm.d = null;
            }
            if (k0().e) {
                igm.j = null;
            }
            if (k0().d) {
                igm.o = null;
            }
        }
        this.w = null;
        this.x = null;
    }

    @Override // com.oplus.aiunit.vision.rae
    @CallSuper
    public final void a(boolean z) {
        ee6 ee6 = this.e;
        if (ee6 != null) {
            ee6.t0(z);
        }
    }

    @Override // com.oplus.aiunit.vision.rae
    @CallSuper
    public final void b() {
        EditorActivity editorActivity;
        boolean z;
        ee6 ee6 = this.e;
        if (ee6 != null) {
            Context context = null;
            if (hel.b()) {
                kg8.K("EditorBaseState", "onAddButtonClick() isDoubleClick", null);
                return;
            }
            ee6.v0();
            Context context2 = (Context) ((zr6) ee6.b);
            ocb ocb = ocb.f7983a;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(ee6, "state");
            if (context2 instanceof EditorActivity) {
                editorActivity = (EditorActivity) context2;
            } else {
                editorActivity = null;
            }
            if (editorActivity == null) {
                kg8.l("JointHelper", 3, "[gotoGallerySelection] context is not EditorActivity. context = ".concat(context2.getClass().getName()), null);
                return;
            }
            ch6 ch6 = ee6.f;
            if (ch6 == null) {
                kg8.l("JointHelper", 3, "[gotoGallerySelection] editorEngine is null", null);
            } else if (ch6.t() == null) {
                kg8.l("JointHelper", 3, "[gotoGallerySelection] currentTimeline is null", null);
            } else {
                List<ipa> U = ee6.U();
                if (U == null) {
                    kg8.l("JointHelper", 3, "[gotoGallerySelection] videoClips is null", null);
                } else if (U.size() >= 50) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    Context context3 = zt4.f13129a;
                    if (context3 != null) {
                        context = context3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    String string = context.getString(R$string.videoeditor_import_tip);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String format = String.format(string, Arrays.copyOf(new Object[]{50}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    kim.h(format);
                } else {
                    ArrayList<String> arrayList = new ArrayList<>();
                    for (ipa ipa : U) {
                        String O0 = ipa.O0();
                        if (O0 != null) {
                            Intrinsics.checkNotNull(O0);
                            String a2 = xpc.a(O0);
                            if (a2 == null) {
                                a2 = O0;
                            }
                            if (a2.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z || arrayList.contains(a2)) {
                                kg8.l("JointHelper", 3, "[gotoGallerySelection] rawFilePath is empty or already exists. srcFilePath = ".concat(O0), null);
                            } else {
                                arrayList.add(a2);
                            }
                        }
                    }
                    FragmentManager supportFragmentManager = editorActivity.getSupportFragmentManager();
                    Bundle createBundle = new SelectInputData(0, true, false, 2, 0, 50 - U.size(), 0, R$string.videoeditor_import_tip, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, "from_video_editor", null, false, 0, 0, false, false, 133168981, null).createBundle();
                    createBundle.putString("request_key", "videoEditorPicker.requestKey");
                    createBundle.putStringArrayList("selected_paths", arrayList);
                    PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
                    if (panelDialog != null) {
                        panelDialog.R1("videoEditorPicker.requestKey", new b0f(editorActivity, ee6, 1));
                    }
                }
            }
        }
    }

    public void f() {
        x();
    }

    @Override // com.oplus.aiunit.vision.ebe
    public void h(ScrollMode scrollMode) {
        Intrinsics.checkNotNullParameter(scrollMode, RequestParamConstant.RSP_KEY_MODE);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public void h0(boolean z) {
        xmm xmm = xmm.f12190a;
        ju6 m0 = m0();
        MeicamTimeline t = this.e.f.t();
        Intrinsics.checkNotNullExpressionValue(t, "getCurrentTimeline(...)");
        xmm.getClass();
        Intrinsics.checkNotNullParameter(m0, "trackConfig");
        Intrinsics.checkNotNullParameter(t, "timeLine");
        if (m0.f == 1) {
            if (xmm.i == 0) {
                xmm.i = t.getDuration();
            }
            xmm.c = Math.round((((double) ((Number) xmm.b.getValue()).intValue()) / ((((double) m0.h) / ((double) xmm.i)) / ((double) 1.0f))) / 1.5d);
        } else {
            xmm.c = m0.g;
        }
        TrackLayout trackLayout = this.l;
        if (trackLayout != null) {
            trackLayout.l(m0());
        }
        super.h0(z);
    }

    public final void j0(SparseArray<ArrayList<nc3>> sparseArray, ScrollMode scrollMode) {
        ch6 ch6;
        igm igm;
        Long second;
        Intrinsics.checkNotNullParameter(sparseArray, "clips");
        Intrinsics.checkNotNullParameter(scrollMode, "scrollMode");
        ee6 ee6 = this.e;
        if (ee6 != null && (ch6 = ee6.f) != null && (igm = this.w) != null) {
            long B = ch6.B();
            if (ch6.J()) {
                B = -1;
            } else {
                Pair<Long, Long> u = ch6.u();
                if (!(u == null || (second = u.getSecond()) == null || B != second.longValue())) {
                    Long first = u.getFirst();
                    Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
                    B = first.longValue();
                }
            }
            ju6 m0 = m0();
            MeicamTimeline t = ch6.t();
            igm.B = -1;
            ggm ggm = igm.v;
            TrackLayout trackLayout = igm.b;
            if (ggm != null) {
                trackLayout.removeCallbacks(ggm);
            }
            igm.c = sparseArray;
            ggm ggm2 = new ggm(igm, B, m0, scrollMode, t, sparseArray);
            igm.v = ggm2;
            trackLayout.post(ggm2);
        }
    }

    public final hu6 k0() {
        return (hu6) this.v.getValue();
    }

    @Override // com.oplus.aiunit.vision.e6a
    public void l(ClipViewWrapper clipViewWrapper, ClipSelectType clipSelectType) {
        Intrinsics.checkNotNullParameter(clipSelectType, "selectType");
        kg8.b("EditorTrackBaseUIController", 3, "[onClipSelect] view: " + clipViewWrapper + ", selectType:  " + clipSelectType);
    }

    public EditorTrackScene l0() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.f6a
    @CallSuper
    public final void m() {
        ch6 ch6;
        ee6 ee6 = this.e;
        if (ee6 != null) {
            ch6 = ee6.f;
        } else {
            ch6 = null;
        }
        if (ch6 != null && ch6.J()) {
            ch6.n0();
        }
    }

    public final ju6 m0() {
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ju6) value;
    }

    @Override // com.oplus.aiunit.vision.ebe
    @CallSuper
    public void onBegin() {
        ch6 ch6 = this.e.f;
        if (ch6 != null && ch6.J()) {
            ch6.n0();
        }
    }

    @Override // com.oplus.aiunit.vision.e6a
    public final void p(long j) {
        a aVar = this.x;
        if (aVar != null) {
            aVar.q(j);
        }
    }

    @Override // com.oplus.aiunit.vision.rae
    public final void q() {
        if (!hel.b()) {
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            EditorControlView editorControlView = this.e.c;
            Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
            com.oplus.gallery.videoeditorpage.video.business.cover.c cVar = new com.oplus.gallery.videoeditorpage.video.business.cover.c(context, editorControlView, new WeakReference(this.w));
            cVar.v0();
            Context context2 = this.c;
            Intrinsics.checkNotNullExpressionValue(context2, "mContext");
            AlertDialog alertDialog = new j3k(context2, new eu6(this, cVar), new fu6(this, cVar)).d;
            if (alertDialog != null) {
                alertDialog.show();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.e6a
    public nc3 v(int i, int i2, int i3, int i4, long j, nc3 nc3) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.rae
    public boolean x() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e6a
    public void G() {
    }

    @Override // com.oplus.aiunit.vision.e6a
    public void s() {
    }

    @Override // com.oplus.aiunit.vision.f6a
    public final void z() {
    }

    @Override // com.oplus.aiunit.vision.e6a
    public void k(long j) {
    }

    @Override // com.oplus.aiunit.vision.f6a
    public final void y(float f2) {
    }

    @Override // com.oplus.aiunit.vision.rae
    public void n(int i, boolean z) {
    }
}
