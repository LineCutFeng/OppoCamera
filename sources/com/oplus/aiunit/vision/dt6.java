package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.ViewGroup;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.app.enhance.common.EnhanceMenuDataAdapter;
import com.oplus.gallery.pictureeditorpage.app.enhance.correct.CorrectView;
import com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: EditorSuperTextAdjustUIController.kt */
@SourceDebugExtension({"SMAP\nEditorSuperTextAdjustUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSuperTextAdjustUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/adjust/EditorSuperTextAdjustUIController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1855#2,2:280\n*S KotlinDebug\n*F\n+ 1 EditorSuperTextAdjustUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/adjust/EditorSuperTextAdjustUIController\n*L\n128#1:280,2\n*E\n"})
/* loaded from: classes10.dex */
public final class dt6 extends pe6 implements CorrectView.a {
    public final q8h A;
    public pil B;
    public EnhanceMenuDataAdapter C;
    public boolean H;
    public rtb O;
    public CorrectView P;
    public ObjectAnimator Q;
    public boolean R;
    public Function1<? super yvl, ? extends Object> S;
    public List<? extends yvl> D = CollectionsKt.emptyList();
    public int E = -1;
    public int F = -1;
    public int G = -1;
    public final Lazy T = LazyKt.lazy(new b(this));

    /* compiled from: EditorSuperTextAdjustUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a implements BaseEditRecycleAdapter.a<yvl> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dt6 f3405a;

        public a(dt6 dt6) {
            this.f3405a = dt6;
        }

        @Override // com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter.a
        public final /* bridge */ /* synthetic */ void a(Object obj) {
            yvl yvl = (yvl) obj;
        }

        @Override // com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter.a
        public final void b(int i, Object obj) {
            boolean z;
            yvl yvl = (yvl) obj;
            kg8.e("EditorSuperTextAdjustUIController", "onItemClick: position = " + i + " , entry = " + yvl, null);
            dt6 dt6 = this.f3405a;
            if (i != dt6.F) {
                Function1<? super yvl, ? extends Object> function1 = dt6.S;
                if (function1 != null) {
                    function1.invoke(yvl);
                }
                dt6.E = dt6.F;
                dt6.C0(i);
                boolean z2 = true;
                if (dt6.F != dt6.G) {
                    z = true;
                } else {
                    z = false;
                }
                dt6.H = z;
                EditorBottomActionBar editorBottomActionBar = dt6.k;
                if (!dt6.R && !z) {
                    z2 = false;
                }
                editorBottomActionBar.c(z2);
            }
        }
    }

    /* compiled from: EditorSuperTextAdjustUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<iwh> {
        final /* synthetic */ dt6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(dt6 dt6) {
            super(0);
            this.this$0 = dt6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final iwh invoke() {
            return this.this$0.A.T();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dt6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        this.A = q8h;
        this.b = CollectionsKt.listOf(Integer.valueOf(R$id.horizontal_list));
    }

    public final void A0() {
        CorrectView correctView = this.P;
        if (correctView != null) {
            correctView.setVisibility(8);
        }
        ObjectAnimator objectAnimator = this.Q;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            objectAnimator.cancel();
        }
        i0(this.P, false);
    }

    public final void B0() {
        int i;
        pil pil = this.B;
        if (pil != null) {
            i = pil.d.e;
        } else {
            i = 0;
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(this.D.indexOf(xvl.a(i)), 0);
        this.G = coerceAtLeast;
        C0(coerceAtLeast);
        EnhanceMenuDataAdapter enhanceMenuDataAdapter = this.C;
        if (enhanceMenuDataAdapter != null) {
            enhanceMenuDataAdapter.F(this.G);
        }
    }

    public final void C0(int i) {
        int coerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        this.F = coerceAtLeast;
        EditorLinearListView editorLinearListView = this.o;
        if (editorLinearListView != null) {
            editorLinearListView.smoothScrollToPosition(coerceAtLeast);
            this.o.setKeepFocusItemPosition(coerceAtLeast);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        CorrectView correctView = this.P;
        if (correctView != null) {
            correctView.invalidate();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        super.G();
        A0();
        ((iwh) this.T.getValue()).f();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_super_text_image_adjust;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_enhance_text_efffect_toolbar_landscape;
        }
        return R$layout.picture3d_enhance_text_efffect_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void V() {
        rtb rtb = this.O;
        if (rtb != null) {
            rtb.a(0);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        this.o = (EditorLinearListView) this.g.findViewById(R$id.horizontal_list);
        ArrayList arrayList = xvl.f12294a;
        Intrinsics.checkNotNullExpressionValue(arrayList, "getTextEnhanceEntryList(...)");
        this.D = arrayList;
        EnhanceMenuDataAdapter enhanceMenuDataAdapter = new EnhanceMenuDataAdapter(this.c, arrayList);
        enhanceMenuDataAdapter.f15322a = true;
        enhanceMenuDataAdapter.g = new a(this);
        this.C = enhanceMenuDataAdapter;
        ((iwh) this.T.getValue()).h(new ecb() { // from class: com.oplus.aiunit.vision.ct6
            @Override // com.oplus.aiunit.vision.ecb
            public final Object e(fcb fcb) {
                dt6 dt6 = dt6.this;
                Intrinsics.checkNotNullParameter(dt6, "this$0");
                Intrinsics.checkNotNullParameter(fcb, "it");
                for (yvl yvl : dt6.D) {
                    yvl.d = BitmapFactory.decodeResource(dt6.c.getResources(), yvl.b);
                }
                return Boolean.valueOf(t3c.a().post(new ct(dt6, 11)));
            }
        });
        this.o.setAdapter(this.C);
        B0();
        ld6.d(this.k, true, 100, null);
        ld6.d(this.g, true, 100, null);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.enhance.correct.CorrectView.a
    public final void g(boolean z) {
        boolean z2;
        this.R = z;
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (z || this.H) {
            z2 = true;
        } else {
            z2 = false;
        }
        editorBottomActionBar.c(z2);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void l0() {
        this.R = false;
        this.H = false;
        B0();
        CorrectView correctView = this.P;
        if (correctView != null) {
            correctView.A();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void q0(int i) {
        if (i == 2) {
            if (this.O == null) {
                this.O = new rtb(this.d.r0(), R$string.picture3d_super_text_adjusting);
                Unit unit = Unit.INSTANCE;
            }
            rtb rtb = this.O;
            if (rtb != null) {
                rtb.e(500);
            }
        }
    }

    public final pil z0(Bitmap bitmap) {
        pil updateImagePack;
        CorrectView correctView = this.P;
        if (correctView == null || (updateImagePack = correctView.getUpdateImagePack()) == null) {
            return null;
        }
        cjl c = updateImagePack.c();
        if (bitmap != null) {
            c.f2823a = bitmap;
        }
        pil pil = new pil(c);
        pil.d.e = ((yvl) this.D.get(this.F)).c;
        return pil;
    }
}
