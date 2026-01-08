package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.ld6;
import com.oplus.aiunit.vision.zd6;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import com.oplus.gallery.photoeditor.widget.ThickSizeView;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import com.oplus.gallery.pictureeditorpage.scene.Scene;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: EditorBaseUIController.java */
/* loaded from: classes10.dex */
public abstract class pe6 implements BaseRecyclerAdapter.a, gao.b, h9a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8460a;
    public final Context c;
    public final q8h d;
    public final LayoutInflater e;
    public final ViewGroup f;
    public ControlledRelativeLayout g;
    public ControlledRelativeLayout h;
    public RelativeLayout i;
    public View j;
    public EditorBottomActionBar k;
    public EditorCompareButton l;
    public ThickSizeView m;
    public RuleScrollerView n;
    public EditorLinearListView o;
    public final zd6 p;
    public final Resources q;
    public b r;
    public xln s;
    public d y;
    public List<Integer> b = CollectionsKt.emptyList();
    public boolean t = false;
    public boolean u = false;
    public boolean v = true;
    public int w = 0;
    public boolean x = true;
    public int z = -1;

    /* compiled from: EditorBaseUIController.java */
    /* loaded from: classes10.dex */
    public class a implements ld6.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.ld6.b
        public final void onAnimationEnd() {
            pe6 pe6 = pe6.this;
            if (!pe6.u) {
                pe6.G();
            }
        }
    }

    /* compiled from: EditorBaseUIController.java */
    /* loaded from: classes10.dex */
    public class b extends Handler {
        public b() {
            super(Looper.myLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            pe6 pe6;
            xln xln;
            if (message.what == 11 && (xln = (pe6 = pe6.this).s) != null) {
                EditorLinearListView editorLinearListView = pe6.o;
                xln.getClass();
                Intrinsics.checkNotNullParameter(editorLinearListView, "horizontalListView");
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new wln(xln, editorLinearListView, null), 3, null);
            }
        }
    }

    /* compiled from: EditorBaseUIController.java */
    /* loaded from: classes10.dex */
    public class c extends iqk {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
        public final boolean a() {
            pe6 pe6 = pe6.this;
            if (!pe6.p.z()) {
                return true;
            }
            pe6.p.c.getClass();
            return true;
        }

        @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
        public final boolean b(float f, float f2, float f3, float f4, kdj kdj) {
            pe6 pe6 = pe6.this;
            if (!pe6.p.z()) {
                return true;
            }
            return pe6.p.c.d(f, f2, f3, f, f2, f4, kdj);
        }

        @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
        public final boolean c(float f, float f2) {
            pe6 pe6 = pe6.this;
            if (!pe6.p.y()) {
                return true;
            }
            return pe6.p.c.onScroll(null, null, f, f2);
        }

        @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
        public final boolean f(float f, float f2, float f3, float f4) {
            pe6 pe6 = pe6.this;
            if (!pe6.p.z()) {
                return true;
            }
            return pe6.p.c.i(f, f2, f3, f, f2, f4, null);
        }
    }

    /* compiled from: EditorBaseUIController.java */
    /* loaded from: classes10.dex */
    public interface d {
        void a();

        void b();
    }

    public pe6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        this.f8460a = false;
        this.d = q8h;
        Context v0 = q8h.v0();
        this.c = v0;
        this.f = viewGroup;
        this.p = zd6;
        this.e = (LayoutInflater) v0.getSystemService("layout_inflater");
        this.q = v0.getResources();
        if (v0 instanceof PhotoEditorActivity) {
            this.f8460a = ((PhotoEditorActivity) v0).E;
        }
        kg8.d("EditorBaseUIController", "context = " + v0);
    }

    public static void k0(View view) {
        if (view != null) {
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
                return;
            }
            kg8.K("EditorBaseUIController", "removeViewFromContainer error!, view do not attach to the container, view = " + view, null);
        }
    }

    public static void o0(int i, View view) {
        if (view != null && view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public void A() {
        boolean z;
        int i;
        int i2;
        PathInterpolator pathInterpolator;
        boolean z2;
        ControlledRelativeLayout controlledRelativeLayout;
        zd6 zd6 = this.p;
        if (zd6 == null || !(zd6 instanceof no6) || !zd6.i) {
            z = false;
        } else {
            z = true;
        }
        boolean z3 = zd6 instanceof jt6;
        if (z) {
            pathInterpolator = vx0.c;
            i2 = EventType.SCENE_MODE_LEARNING;
            i = AIProtocol.PROTOCOL_VERSION_AIGC_EXP;
        } else {
            if (!z3 && !this.f8460a) {
                i2 = 300;
            } else {
                i2 = 0;
            }
            i = 0;
            pathInterpolator = null;
        }
        int i3 = R$id.toolbar_container;
        ViewGroup viewGroup = this.f;
        this.g = (ControlledRelativeLayout) viewGroup.findViewById(i3);
        this.h = (ControlledRelativeLayout) viewGroup.findViewById(R$id.title_bar_container);
        this.i = (RelativeLayout) viewGroup.findViewById(R$id.default_preview_area);
        if (this.g == null || this.h == null) {
            kg8.o("EditorBaseUIController", "createView, container is null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int N = N();
        LayoutInflater layoutInflater = this.e;
        if (N != 0) {
            this.h.setVisibility(0);
            EditorBottomActionBar editorBottomActionBar = (EditorBottomActionBar) layoutInflater.inflate(N(), (ViewGroup) this.g, false);
            this.k = editorBottomActionBar;
            arrayList.add(ld6.b(editorBottomActionBar, true, i2, pathInterpolator, i));
            int Q = Q();
            Resources resources = this.q;
            if (Q != 0) {
                this.k.setTitle(resources.getString(Q()));
            }
            if (vzl.a() != 0) {
                this.k.setActionBarTextColor(resources.getColorStateList(vzl.a(), null));
            }
            this.h.addView(this.k);
        }
        BaseActivity r0 = this.d.r0();
        AppUiResponder.b k = r0.k();
        boolean t = kw6.t(k);
        if (U(k) != 0 || !t) {
            o0(0, this.g);
        } else {
            o0(8, this.g);
        }
        int U = U(r0.k());
        if (U != 0) {
            View inflate = layoutInflater.inflate(U, (ViewGroup) this.g, false);
            this.j = inflate;
            arrayList.add(ld6.b(inflate, true, i2, pathInterpolator, i));
            this.g.addView(this.j);
            if (kw6.t(r0.k()) || (controlledRelativeLayout = this.g) == null || ((RelativeLayout.LayoutParams) controlledRelativeLayout.getLayoutParams()).height == this.c.getResources().getDimensionPixelOffset(R())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                x(this.j, true, false);
            }
        }
        if (this.h.getAlpha() <= 1.0f) {
            arrayList.add(ld6.b(this.h, true, i2, vx0.f11449a, 0));
        }
        EditorCompareButton editorCompareButton = (EditorCompareButton) viewGroup.findViewById(R$id.compare_button);
        this.l = editorCompareButton;
        editorCompareButton.setVisible(false);
        ld6.f(arrayList, i2, P(), null);
        r0.T().e(this);
        e0();
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final int C(@NonNull AppUiResponder.b bVar) {
        return U(bVar);
    }

    public void G() {
        k0(this.k);
        k0(this.j);
        k0(this.m);
        o0(0, this.g);
        this.u = true;
        this.d.r0().T().f(this);
    }

    public final AppUiResponder.b L() {
        return this.p.b.b.k();
    }

    public int N() {
        return R$layout.picture3d_editor_sub_bottom_action_bar_layout;
    }

    public int O(AppUiResponder.b bVar) {
        return R$dimen.picture3d_editor_compare_button_margin_bottom_portrait;
    }

    public int P() {
        return 0;
    }

    public int Q() {
        return 0;
    }

    public int R() {
        return R$dimen.picture3d_bottom_container_bar_height;
    }

    public int T() {
        return R$dimen.picture3d_editor_toolbar_width_landscape_default;
    }

    @VisibleForTesting(otherwise = 4)
    public abstract int U(@NonNull AppUiResponder.b bVar);

    public boolean X() {
        return !(this instanceof ig6);
    }

    @Override // com.oplus.aiunit.vision.h9a
    public void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        boolean z;
        int i2;
        ControlledRelativeLayout controlledRelativeLayout;
        boolean z2;
        boolean z3;
        PathInterpolator pathInterpolator;
        int i3;
        int i4;
        ControlledRelativeLayout controlledRelativeLayout2;
        ControlledRelativeLayout controlledRelativeLayout3;
        int i5 = kw6.i(pd6.f8441a);
        boolean t = kw6.t(pd6.f8441a);
        Context context = this.c;
        if (!t && (controlledRelativeLayout3 = this.g) != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) controlledRelativeLayout3.getLayoutParams();
            if (layoutParams.height != context.getResources().getDimensionPixelOffset(R())) {
                layoutParams.height = context.getResources().getDimensionPixelOffset(R());
                this.g.setLayoutParams(layoutParams);
            }
        }
        if (t && (controlledRelativeLayout2 = this.g) != null) {
            ViewGroup.LayoutParams layoutParams2 = controlledRelativeLayout2.getLayoutParams();
            layoutParams2.width = context.getResources().getDimensionPixelOffset(T());
            this.g.setLayoutParams(layoutParams2);
        }
        if (i5 != this.z) {
            z = true;
        } else {
            z = false;
        }
        this.z = i5;
        if (z || pd6.f8441a.b()) {
            AppUiResponder.b bVar = pd6.f8441a;
            boolean t2 = kw6.t(bVar);
            if (U(bVar) != 0 || !t2) {
                o0(0, this.g);
            } else {
                o0(8, this.g);
            }
            if (!(this.o == null || (controlledRelativeLayout = this.g) == null)) {
                if (controlledRelativeLayout.getPaddingLeft() <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int dimensionPixelOffset = baseActivity.getResources().getDimensionPixelOffset(R$dimen.picture3d_list_common_padding_horizontal);
                if (!z2) {
                    dimensionPixelOffset = 0;
                }
                if (t) {
                    dimensionPixelOffset = 0;
                }
                if (((LinearLayoutManager) this.o.getLayoutManager()).findFirstCompletelyVisibleItemPosition() == 0) {
                    this.o.scrollToPosition(0);
                }
                this.o.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
                this.o.setOrientation(i5);
                EditorLinearListView editorLinearListView = this.o;
                if (editorLinearListView.g) {
                    editorLinearListView.n = 0;
                    if (editorLinearListView.r != -1) {
                        editorLinearListView.post(new ef8(editorLinearListView, 2));
                    }
                    if (!(this.k == null || this.j == null || this.h == null)) {
                        zd6 zd6 = this.p;
                        if (zd6 == null || !(zd6 instanceof no6) || !zd6.i) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            pathInterpolator = vx0.c;
                            i4 = EventType.SCENE_MODE_LEARNING;
                            i3 = AIProtocol.PROTOCOL_VERSION_AIGC_EXP;
                        } else {
                            i4 = 300;
                            pathInterpolator = null;
                            i3 = 0;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ld6.b(this.k, true, i4, pathInterpolator, i3));
                        arrayList.add(ld6.b(this.j, true, i4, pathInterpolator, i3));
                        if (this.h.getAlpha() <= 1.0f) {
                            arrayList.add(ld6.b(this.h, true, i4, vx0.f11449a, 0));
                        }
                        ld6.f(arrayList, i4, P(), null);
                    }
                }
            }
            RuleScrollerView ruleScrollerView = this.n;
            if (ruleScrollerView != null) {
                ruleScrollerView.setOrientation(i5);
            }
            ControlledRelativeLayout controlledRelativeLayout4 = this.g;
            if (controlledRelativeLayout4 != null) {
                ViewGroup viewGroup = (ViewGroup) controlledRelativeLayout4.findViewById(R$id.toolbar_layout);
                if (viewGroup instanceof RelativeLayout) {
                    if (t) {
                        i2 = 5;
                    } else {
                        i2 = 80;
                    }
                    ((RelativeLayout) viewGroup).setGravity(i2);
                }
                View findViewById = this.g.findViewById(R$id.seekBar_layout);
                if (findViewById instanceof rga) {
                    ((rga) findViewById).setOrientation(i5);
                }
            }
            v(pd6.f8441a);
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    @NonNull
    public final ViewGroup e() {
        return this.g;
    }

    public abstract void e0();

    public void f0(boolean z) {
        View view = this.j;
        if (view != null) {
            this.w = view.getVisibility();
        }
        if (!z) {
            o0(8, this.k);
            o0(8, this.j);
        }
    }

    public final void g0(Runnable runnable) {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.post(runnable);
        }
    }

    public void h0() {
        d dVar = this.y;
        if (dVar != null) {
            dVar.b();
        }
    }

    public final void i0(View view, boolean z) {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && view != null) {
            if (z) {
                ld6.d(view, false, 300, new g67(2, this, view));
            } else {
                viewGroup.removeView(view);
            }
        }
    }

    public final void j0(View view) {
        if (this.f != null && view != null) {
            kp kpVar = new kp(this, view);
            ObjectAnimator a2 = ld6.a(view, 1.0f, 320, null);
            if (a2 != null) {
                a2.addListener(new jd6(kpVar));
                a2.setStartDelay((long) 0);
                a2.start();
            }
        }
    }

    public void m0(boolean z) {
        boolean z2 = false;
        if (this.x) {
            View view = this.j;
            if (view != null) {
                this.w = view.getVisibility();
            }
            this.x = false;
        }
        o0(0, this.k);
        o0(this.w, this.j);
        if (this.l != null && X() && this.t) {
            ViewGroup viewGroup = this.l.f15152a;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                z2 = true;
            }
            if (!z2) {
                this.l.setVisible(this.t);
            }
        }
        boolean z3 = this.v;
        ControlledRelativeLayout controlledRelativeLayout = this.g;
        if (controlledRelativeLayout != null) {
            controlledRelativeLayout.setMenuClickable(z3);
            this.v = z3;
        }
    }

    public final void n0(int i) {
        try {
            yla yla = (yla) ((GalleryApplication) this.c.getApplicationContext()).a(yla.class);
            yla.k3(i);
            yla.close();
        } catch (Exception unused) {
            kg8.I("EditorBaseUIController", "[setEditorSaveStatus] configAbility is null, return");
        }
    }

    public final void p0(boolean z) {
        this.t = z;
        if (this.l != null && X()) {
            this.l.setVisible(z);
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return this.b;
    }

    public final void r0(oaj oaj, zd6.d dVar) {
        boolean z;
        COUICheckBox cOUICheckBox;
        int i = R$string.picture3d_editor_save_dialog_title;
        int i2 = R$string.picture3d_editor_save_dialog_msg;
        if (oaj != null) {
            i = oaj.f7961a;
            i2 = oaj.b;
            z = oaj.c;
        } else {
            z = true;
        }
        Context context = this.c;
        View view = null;
        if (z) {
            view = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.editor_save_dialog_check_box_item, (ViewGroup) null);
            cOUICheckBox = (COUICheckBox) view.findViewById(R$id.checkbox);
            view.setOnClickListener(new urk(cOUICheckBox, 2));
        } else {
            cOUICheckBox = null;
        }
        er4.a aVar = new er4.a(R$style.COUIAlertDialog_List_Bottom, context, Integer.valueOf(com.oplus.gallery.photoeditor.R$style.SaveDialogColorThemeStyle));
        aVar.q(view);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setMessage(i2);
        cOUIAlertDialogBuilder.setHasMessageMerge(true);
        cOUIAlertDialogBuilder.setNeutralButton(R$string.picture3d_editor_save_dialog_overwrite_original, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(dVar, cOUICheckBox) { // from class: com.oplus.aiunit.vision.le6
            public final /* synthetic */ zd6.c b;
            public final /* synthetic */ COUICheckBox c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                pe6 pe6 = pe6.this;
                pe6.getClass();
                kg8.d("EditorBaseUIController", "[buildSaveDialog] overwrite original clicked.");
                ((zd6.d) this.b).a(i3);
                COUICheckBox cOUICheckBox2 = this.c;
                if (cOUICheckBox2 != null && cOUICheckBox2.isChecked()) {
                    pe6.n0(0);
                }
            }
        });
        cOUIAlertDialogBuilder.setPositiveButton(R$string.picture3d_editor_save_dialog_as_new, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(dVar, cOUICheckBox) { // from class: com.oplus.aiunit.vision.me6
            public final /* synthetic */ zd6.c b;
            public final /* synthetic */ COUICheckBox c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                pe6 pe6 = pe6.this;
                pe6.getClass();
                kg8.d("EditorBaseUIController", "[buildSaveDialog] as new clicked.");
                ((zd6.d) this.b).a(i3);
                COUICheckBox cOUICheckBox2 = this.c;
                if (cOUICheckBox2 != null && cOUICheckBox2.isChecked()) {
                    pe6.n0(1);
                }
            }
        });
        cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(dVar) { // from class: com.oplus.aiunit.vision.ne6

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ zd6.c f7566a;

            {
                this.f7566a = r1;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                kg8.d("EditorBaseUIController", "[buildSaveDialog] cancel clicked.");
                ((zd6.d) this.f7566a).a(i3);
            }
        });
        aVar.i(i);
        aVar.a().k();
    }

    public final void s0(oaj oaj, zd6.d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        vn6 vn6;
        boolean z4;
        boolean z5;
        zd6 zd6 = this.p;
        r86 r86 = zd6.b;
        if (r86 == null || (vn6 = r86.G) == null) {
            z3 = false;
            z2 = false;
            z = false;
        } else {
            z2 = vn6.l;
            orf orf = r86.n0;
            Scene scene = Scene.OLIVE_IMAGE;
            orf.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            fia fia = (fia) orf.d.get(scene);
            if (fia != null) {
                z4 = fia.k();
            } else {
                z4 = false;
            }
            orf orf2 = zd6.b.n0;
            orf2.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            fia fia2 = (fia) orf2.d.get(scene);
            if (fia2 != null) {
                z5 = fia2.isActive();
            } else {
                z5 = false;
            }
            if (!z4 || z5) {
                z3 = false;
            } else {
                z3 = true;
            }
            z = bq4.b("feature_is_sell_mode");
        }
        StringBuilder b2 = nx9.b("[clickDone] deleteOriginPicture=", z2, ", isShowOLiveSaveDialog: ", z3, ", isSellMode=");
        b2.append(z);
        b2.append(", name=");
        b2.append(zd6.l);
        b2.append(", this=");
        b2.append(this);
        kg8.e("EditorBaseUIController", b2.toString(), null);
        zd6 zd62 = zd6.this;
        if (z2 || z) {
            zd6.i(zd62, false);
        } else if (z3) {
            r0(oaj, dVar);
        } else {
            int f = bq4.f("image_editor_save_status", 2);
            if (f == 0) {
                zd6.i(zd62, true);
            } else if (f != 1) {
                r0(oaj, dVar);
            } else {
                zd6.i(zd62, false);
            }
        }
    }

    public void u0(boolean z) {
        if (!z) {
            ArrayList arrayList = new ArrayList();
            ControlledRelativeLayout controlledRelativeLayout = this.h;
            if (controlledRelativeLayout != null) {
                arrayList.add(ld6.b(controlledRelativeLayout, false, EventType.SCENE_MODE_LEARNING, vx0.f11449a, 0));
            }
            View view = this.j;
            if (view != null) {
                arrayList.add(ld6.b(view, false, EventType.SCENE_MODE_LEARNING, vx0.f11449a, 0));
            }
            ld6.f(arrayList, EventType.SCENE_MODE_LEARNING, 0, new a());
        }
    }

    public final void v(AppUiResponder.b bVar) {
        if (this.l != null && X()) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.l.getLayoutParams();
            layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, this.c.getResources().getDimensionPixelOffset(O(bVar)));
        }
    }

    public void w0() {
        d dVar = this.y;
        if (dVar != null) {
            dVar.a();
        }
    }

    public final void x(View view, boolean z, boolean z2) {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && view != null && view.getParent() == null) {
            viewGroup.addView(view);
            if (z) {
                ld6.d(view, true, 300, null);
            }
            if (z2) {
                view.bringToFront();
            } else {
                this.g.bringToFront();
                this.h.bringToFront();
                this.i.bringToFront();
            }
            if (this.l != null && X()) {
                this.l.bringToFront();
            }
        }
    }

    public void x0(boolean z) {
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.setSaveTextEnable(z);
        }
    }

    public final void y() {
        if (this.m == null) {
            ThickSizeView thickSizeView = new ThickSizeView(this.c);
            thickSizeView.setForceDarkAllowed(false);
            thickSizeView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.i.addView(thickSizeView);
            this.m = thickSizeView;
        }
    }

    public final void y0(boolean z) {
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.setDoneTextClickable(z);
        }
    }

    public void z(boolean z, boolean z2) {
        EditorBottomActionBar editorBottomActionBar = this.k;
        if (editorBottomActionBar != null) {
            editorBottomActionBar.d(z, z2);
        }
    }

    public void V() {
    }

    public void Z() {
    }

    public void d0() {
    }

    public void l0() {
    }

    public void t0() {
    }

    public void v0() {
    }

    public void D(boolean z) {
    }

    @Override // com.oplus.aiunit.vision.gao.b
    public final void E(boolean z) {
    }

    public void c0(boolean z) {
    }

    public void q0(int i) {
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public void H(View view, int i, Object obj) {
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public void J(View view, int i, Object obj) {
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public void i(View view, int i, Object obj) {
    }
}
