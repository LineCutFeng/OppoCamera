package com.oplus.gallery.videoeditorpage.video.business.filter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Observer;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.fi6;
import com.oplus.aiunit.vision.gi6;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.um2;
import com.oplus.aiunit.vision.ym4;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.filter.EditorFilterSubUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.BottomActionBar;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: EditorFilterSubUIController.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/filter/EditorFilterSubUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController;", "", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$d;", "Lcom/oplus/gallery/business_lib/template/editor/widget/EditorLinearListView$e;", com.baidu.mapauto.auth.net.a.b, "b", "c", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorFilterSubUIController extends EditorTrackBaseUIController<Object> implements EditorLinearListView.d, EditorLinearListView.e {
    public final boolean A;
    public float[] C;
    public COUISeekBar D;
    public a E;
    public EditorFilterSubUIController$initAdapter$1 F;
    public EditorLinearListView G;
    public final a z;
    public final c B = new c(1.0f, 4);
    public final ArrayList H = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final b P = new b(this);

    /* compiled from: EditorFilterSubUIController.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void H(int i);

        void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z);

        void onStopTrackingTouch(COUISeekBar cOUISeekBar);

        void w(int i, FilterEntity filterEntity);
    }

    /* compiled from: EditorFilterSubUIController.kt */
    /* loaded from: classes11.dex */
    public final class b implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void H(View view, int i, sl6 sl6) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            List<T> list;
            sl6 sl62;
            EditorFilterSubUIController editorFilterSubUIController = EditorFilterSubUIController.this;
            EditorFilterSubUIController$initAdapter$1 editorFilterSubUIController$initAdapter$1 = editorFilterSubUIController.F;
            if (editorFilterSubUIController$initAdapter$1 != null && (list = editorFilterSubUIController$initAdapter$1.c) != 0 && (sl62 = (sl6) list.get(i)) != null) {
                if (!TextUtils.isEmpty(sl62.getCenterText())) {
                    sl62.setCenterText("");
                    EditorFilterSubUIController$initAdapter$1 editorFilterSubUIController$initAdapter$12 = editorFilterSubUIController.F;
                    if (editorFilterSubUIController$initAdapter$12 != null) {
                        editorFilterSubUIController$initAdapter$12.Q(i);
                    }
                }
                editorFilterSubUIController.q0(i);
                FilterEntity filterEntity = (FilterEntity) CollectionsKt.getOrNull(editorFilterSubUIController.H, i);
                a aVar = editorFilterSubUIController.E;
                if (aVar != null) {
                    if (filterEntity != null) {
                        filterEntity.getFilePath();
                    }
                    aVar.w(i, filterEntity);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            EditorFilterSubUIController editorFilterSubUIController = EditorFilterSubUIController.this;
            c cVar = editorFilterSubUIController.B;
            if (cVar.f15742a != i) {
                cVar.f15742a = i;
                EditorLinearListView editorLinearListView = editorFilterSubUIController.G;
                if (editorLinearListView != null) {
                    editorLinearListView.setKeepFocusItemPosition(i);
                }
                COUISeekBar cOUISeekBar = editorFilterSubUIController.D;
                if (cOUISeekBar != null) {
                    cOUISeekBar.stopPhysicsMove();
                }
            }
        }
    }

    /* compiled from: EditorFilterSubUIController.kt */
    /* loaded from: classes11.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public int f15742a;
        public float b;
        public String c;

        public c() {
            this(0.0f, 7);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f15742a == cVar.f15742a && Float.compare(this.b, cVar.b) == 0 && Intrinsics.areEqual(this.c, cVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + ym4.a(this.b, Integer.hashCode(this.f15742a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SelectedFilterBean(filterIndex=");
            sb.append(this.f15742a);
            sb.append(", filterValue=");
            sb.append(this.b);
            sb.append(", filterPath=");
            return q15.a(sb, this.c, ')');
        }

        public c(float f, int i) {
            f = (i & 2) != 0 ? 1.0f : f;
            String str = (i & 4) != 0 ? "" : null;
            Intrinsics.checkNotNullParameter(str, "filterPath");
            this.f15742a = 0;
            this.b = f;
            this.c = str;
        }
    }

    /* compiled from: EditorFilterSubUIController.kt */
    /* loaded from: classes11.dex */
    public static final class d implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15743a;

        public d(fi6 fi6) {
            Intrinsics.checkNotNullParameter(fi6, "function");
            this.f15743a = fi6;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15743a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15743a;
        }

        public final int hashCode() {
            return this.f15743a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15743a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorFilterSubUIController(Context context, EditorControlView editorControlView, a aVar, boolean z) {
        super(context, editorControlView, aVar, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(aVar, "state");
        this.z = aVar;
        this.A = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.videoeditor_filter_library_menu_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        super.O();
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.j.findViewById(R$id.filter_list);
        this.G = editorLinearListView;
        if (editorLinearListView != null) {
            editorLinearListView.setDisplayInCenter(true);
            editorLinearListView.setHorizontalFlingFriction(EditorLinearListView.E);
            editorLinearListView.setOnAdsorptionChangeListener(this);
            editorLinearListView.setOnCenterViewChangedListener(this);
        }
        COUISeekBar cOUISeekBar = (COUISeekBar) this.j.findViewById(R$id.filter_seek_bar);
        this.D = cOUISeekBar;
        if (cOUISeekBar != null) {
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            AppUiResponder.b R = R();
            Intrinsics.checkNotNullExpressionValue(R, "getCurrentAppUIConfig(...)");
            um2.a(cOUISeekBar, context, R, R$dimen.videoeditor_filter_seekbar_width);
        }
        COUISeekBar cOUISeekBar2 = this.D;
        if (cOUISeekBar2 != null) {
            cOUISeekBar2.setMin(0);
            cOUISeekBar2.setMax(100);
            cOUISeekBar2.setProgress(100);
        }
        COUISeekBar cOUISeekBar3 = this.D;
        if (cOUISeekBar3 != null) {
            cOUISeekBar3.setOnSeekBarChangeListener(this.P);
        }
        BottomActionBar bottomActionBar = this.g;
        if (bottomActionBar != null) {
            bottomActionBar.a(this.A);
        }
        kg8.b("EditorFilterSubUIController", 3, "[initAdapter]");
        EditorFilterSubUIController$initAdapter$1 editorFilterSubUIController$initAdapter$1 = new EditorFilterSubUIController$initAdapter$1(this, this.c, this.O);
        editorFilterSubUIController$initAdapter$1.L(this.B.f15742a);
        editorFilterSubUIController$initAdapter$1.f13607a = true;
        editorFilterSubUIController$initAdapter$1.l = false;
        editorFilterSubUIController$initAdapter$1.f = new b();
        EditorLinearListView editorLinearListView2 = this.G;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setAdapter(editorFilterSubUIController$initAdapter$1);
        }
        this.F = editorFilterSubUIController$initAdapter$1;
        this.z.x.observe(this, new d(new fi6(this)));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        super.P();
        EditorFilterSubUIController$initAdapter$1 editorFilterSubUIController$initAdapter$1 = this.F;
        if (editorFilterSubUIController$initAdapter$1 != null) {
            editorFilterSubUIController$initAdapter$1.f = null;
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.overlap_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_preview_tab_filter;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean Y() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = new StringBuilder("adsorptionComplete: ");
        sb.append(i);
        sb.append(", filterIndex = ");
        c cVar = this.B;
        ij8.b(sb, cVar.f15742a, "EditorFilterSubUIController", 3);
        if (cVar.f15742a != i) {
            view.performClick();
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            VibratorUtils.e(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        COUISeekBar cOUISeekBar = this.D;
        if (cOUISeekBar != null) {
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            AppUiResponder.b R = R();
            Intrinsics.checkNotNullExpressionValue(R, "getCurrentAppUIConfig(...)");
            um2.a(cOUISeekBar, context, R, R$dimen.videoeditor_filter_seekbar_width);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void e0() {
        super.e0();
        this.z.z0(Boolean.FALSE);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void g0(ITimeline iTimeline) {
        Unit unit;
        Intrinsics.checkNotNullParameter(iTimeline, "timeline");
        float[] fArr = this.C;
        if (fArr != null) {
            c cVar = this.B;
            int i = cVar.f15742a;
            ij8.b(be8.a("resetStateByCurrentTimeline, prePos = ", i, ", filterIndex = "), cVar.f15742a, "EditorFilterSubUIController", 3);
            int i2 = cVar.f15742a;
            if (i != i2) {
                fArr[i] = 1.0f;
                r0(i2, i);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("EditorFilterSubUIController", 3, "resetStateByCurrentTimeline, FilterValue array is null!", null);
        }
    }

    public final float n0() {
        int i;
        float[] fArr = this.C;
        if (fArr == null || (i = this.B.f15742a) >= fArr.length || i < 0) {
            return -1.0f;
        }
        return fArr[i];
    }

    public final void o0(String str) {
        Intrinsics.checkNotNullParameter(str, "filterPath");
        kg8.b("EditorFilterSubUIController", 3, "selectFilter, filterPath:".concat(str));
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            c cVar = this.B;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            cVar.c = str;
            return;
        }
        int i = 0;
        if (!TextUtils.isEmpty(str)) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                String filePath = ((FilterEntity) arrayList.get(i2)).getFilePath();
                if (!TextUtils.isEmpty(filePath)) {
                    Intrinsics.checkNotNull(filePath);
                    if (StringsKt__StringsKt.contains$default(str, filePath, false, 2, (Object) null)) {
                        i = i2;
                        break;
                    }
                }
                i2++;
            }
        }
        kg8.b("EditorFilterSubUIController", 3, "selectFilter, setSelection:" + i);
        q0(i);
        EditorLinearListView editorLinearListView = this.G;
        if (editorLinearListView != null) {
            editorLinearListView.setKeepFocusItemPosition(i);
        }
        EditorLinearListView editorLinearListView2 = this.G;
        if (editorLinearListView2 != null) {
            editorLinearListView2.scrollToPosition(i);
        }
    }

    public final void p0(float f) {
        Unit unit;
        StringBuilder sb = new StringBuilder("setFilterValue, value = ");
        sb.append(f);
        sb.append(", filterIndex = ");
        c cVar = this.B;
        ij8.b(sb, cVar.f15742a, "EditorFilterSubUIController", 3);
        float[] fArr = this.C;
        if (fArr != null) {
            if (f < 0.0f) {
                fArr[0] = f;
            } else {
                int i = cVar.f15742a;
                if (i < fArr.length) {
                    fArr[i] = f;
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            cVar.b = f;
            kg8.l("EditorFilterSubUIController", 3, "FilterValue array is null!", null);
        }
    }

    public final void q0(int i) {
        c cVar = this.B;
        int i2 = cVar.f15742a;
        cVar.f15742a = i;
        COUISeekBar cOUISeekBar = this.D;
        if (cOUISeekBar != null) {
            cOUISeekBar.setProgress((int) ((n0() * ((float) 100)) + 0.5f));
        }
        r0(cVar.f15742a, i2);
    }

    public final void r0(int i, int i2) {
        kg8.b("EditorFilterSubUIController", 3, cfi.a("showOrHideSeekBar, position: ", i, ", prePosition = ", i2));
        if (i <= 0) {
            COUISeekBar cOUISeekBar = this.D;
            if (cOUISeekBar != null) {
                cOUISeekBar.setVisibility(4);
                return;
            }
            return;
        }
        COUISeekBar cOUISeekBar2 = this.D;
        if (cOUISeekBar2 != null) {
            cOUISeekBar2.setVisibility(0);
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    public final void w(int i, int i2, View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        EditorLinearListView editorLinearListView = this.G;
        if (editorLinearListView == null || editorLinearListView.p) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.c("EditorFilterSubUIController", 3, gi6.INSTANCE);
        } else {
            view.post(new Runnable(view, i2) { // from class: com.oplus.aiunit.vision.ei6
                public final /* synthetic */ View b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    EditorFilterSubUIController editorFilterSubUIController = EditorFilterSubUIController.this;
                    Intrinsics.checkNotNullParameter(editorFilterSubUIController, "this$0");
                    View view2 = this.b;
                    Intrinsics.checkNotNullParameter(view2, "$view");
                    editorFilterSubUIController.a0(this.c, view2);
                }
            });
        }
    }
}
