package com.oplus.gallery.videoeditorpage.video.business.base;

import android.content.Context;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.cz0;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.h9a;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.lll;
import com.oplus.aiunit.vision.lw6;
import com.oplus.aiunit.vision.nkl;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.rok;
import com.oplus.aiunit.vision.yfj;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.adjust.EditorAdjustSubUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.menu.EditorMenuUIController;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.gallery.videoeditorpage.widget.BottomActionBar;
import com.oplus.gallery.videoeditorpage.widget.EditTimelineView;
import com.oplus.gallery.videoeditorpage.widget.PlaySeekBar;
import com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class EditorBaseUIController<T> implements View.OnClickListener, BaseRecycleAdapter.a<T>, EditTimelineView.e, LifecycleOwner, h9a, ViewModelStoreOwner {

    /* renamed from: a  reason: collision with root package name */
    public final int f15709a;
    public final LifecycleRegistry b;
    public Context c;
    @Deprecated
    public final ViewGroup d;
    public final ee6 e;
    public final LayoutInflater f;
    public BottomActionBar g;
    public lw6 h;
    public View i;
    public ViewGroup j;
    public final ViewGroup k;
    public TrackLayout l;
    public final BaseActivity m;
    public ImageView n = null;
    public ViewGroup o = null;
    public a p;
    public ViewModelStore q;
    public final ViewGroup r;

    /* loaded from: classes11.dex */
    public interface a<U> {
    }

    public EditorBaseUIController(@NonNull Context context, ViewGroup viewGroup, ee6<?> ee6) {
        this.c = context;
        this.d = viewGroup;
        this.e = ee6;
        this.f = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f15709a = context.getResources().getDimensionPixelOffset(R$dimen.videoeditor_overlap_container_size);
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.b = lifecycleRegistry;
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        BaseActivity baseActivity = (BaseActivity) context;
        this.m = baseActivity;
        ViewGroup viewGroup2 = (ViewGroup) baseActivity.findViewById(R$id.editor_root_view);
        this.k = viewGroup2;
        this.r = (ViewGroup) viewGroup2.findViewById(R$id.sub_menu_container);
    }

    public static void I(EditorBaseUIController editorBaseUIController) {
        ViewGroup viewGroup;
        View view = editorBaseUIController.i;
        if (view != null && (viewGroup = editorBaseUIController.j) != null) {
            viewGroup.removeView(view);
            if (editorBaseUIController.j.getChildCount() == 0) {
                editorBaseUIController.j.setVisibility(4);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    public int C(@NonNull AppUiResponder.b bVar) {
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void J(com.oplus.aiunit.vision.ipa r36) {
        /*
        // Method dump skipped, instructions count: 485
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController.J(com.oplus.aiunit.vision.ipa):void");
    }

    public void L() {
        kg8.b("EditorBaseUIController", 3, "[getEnterAnimMap]");
    }

    public boolean M() {
        kg8.b("EditorBaseUIController", 3, "[getExitAnimMap]");
        return false;
    }

    public final boolean N(boolean z) {
        boolean z2;
        TrackLayout trackLayout;
        if (z) {
            return false;
        }
        if (!V() || (trackLayout = this.l) == null || (this instanceof EditorMenuUIController)) {
            z2 = false;
        } else {
            if (trackLayout.getVisibility() == 8) {
                this.l.setVisibility(0);
            }
            HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
            cz0.d(this.l, true, false);
            z2 = true;
        }
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            cz0.d(viewGroup, true, false);
            z2 = true;
        }
        if (z2 || M()) {
            return true;
        }
        return false;
    }

    public void O() {
        int i;
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_START);
        lw6 lw6 = this.h;
        ViewGroup viewGroup = this.k;
        if (lw6 == null) {
            lw6 lw62 = new lw6();
            this.h = lw62;
            lw62.c((BaseActivity) this.c);
            int C = C(R());
            if (C == 0) {
                kg8.b("EditorBaseUIController", 3, "[inflateContentLayout] unnecessary inflate layout, because layout id is invalid");
            } else {
                int Q = Q();
                if (Q != 0) {
                    ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(Q);
                    this.j = viewGroup2;
                    View inflate = this.f.inflate(C, viewGroup2, false);
                    this.j.addView(inflate);
                    this.i = inflate;
                    ViewGroup viewGroup3 = this.j;
                    if (Z()) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    viewGroup3.setVisibility(i);
                    this.j.bringToFront();
                }
            }
            this.h.d(this, null);
            this.l = (TrackLayout) viewGroup.findViewById(R$id.editor_track_layout);
            BottomActionBar bottomActionBar = (BottomActionBar) this.j.findViewById(R$id.bottom_action_bar);
            if (bottomActionBar != null) {
                this.g = bottomActionBar;
                if (c0()) {
                    this.g.a(true);
                } else if (T() != 0) {
                    this.g.setTitle(this.c.getResources().getString(T()));
                    this.g.a(false);
                } else {
                    kg8.b("EditorBaseUIController", 3, "[initBottomActionBar] no title");
                }
                this.g.setVisibility(0);
                this.g.setApplyAllListener(new rok(this));
            }
            HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
            int id = this.l.getId();
            int id2 = this.r.getId();
            if (cz0.d == -1) {
                cz0.d = id;
            }
            if (cz0.e == -1) {
                cz0.e = id2;
            }
        }
        if (U() && this.n == null) {
            this.o = (ViewGroup) viewGroup.findViewById(R$id.ll_preview_icon_layout);
            this.n = (ImageView) LayoutInflater.from(this.c).inflate(R$layout.videoeditor_transform_reset_button, (ViewGroup) null);
            if (this.o != null) {
                int dimensionPixelSize = this.c.getResources().getDimensionPixelSize(R$dimen.editor_operation_icon_size);
                if (this.o instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                    layoutParams.addRule(21);
                    layoutParams.addRule(15);
                    layoutParams.setMarginEnd(this.c.getResources().getDimensionPixelSize(R$dimen.editor_operation_margin_end));
                    this.n.setLayoutParams(layoutParams);
                } else {
                    this.n.setLayoutParams(new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                }
                this.o.addView(this.n);
            }
        }
    }

    public void P() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ImageView imageView;
        if (!(!U() || (viewGroup2 = this.o) == null || (imageView = this.n) == null)) {
            viewGroup2.removeView(imageView);
            this.o = null;
            this.n = null;
        }
        Lifecycle.Event event = Lifecycle.Event.ON_STOP;
        LifecycleRegistry lifecycleRegistry = this.b;
        lifecycleRegistry.handleLifecycleEvent(event);
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        ViewModelStore viewModelStore = this.q;
        if (viewModelStore != null) {
            viewModelStore.clear();
        }
        BottomActionBar bottomActionBar = this.g;
        if (bottomActionBar != null) {
            bottomActionBar.setApplyAllListener(null);
        }
        if (N(false)) {
            cz0.a(new lll(this, 1));
            return;
        }
        View view = this.i;
        if (view != null && (viewGroup = this.j) != null) {
            viewGroup.removeView(view);
            if (this.j.getChildCount() == 0) {
                this.j.setVisibility(4);
            }
        }
    }

    public int Q() {
        return 0;
    }

    public final AppUiResponder.b R() {
        BaseActivity baseActivity = this.m;
        if (baseActivity != null) {
            return baseActivity.k();
        }
        return new AppUiResponder.b();
    }

    public final int S() {
        boolean z;
        int i = R$dimen.videoeditor_second_menu_layout_margin;
        Context context = this.c;
        Intrinsics.checkNotNullParameter(context, "context");
        if (((int) ((((float) UIUtil.LARGE_WIDTH_DP) * context.getResources().getDisplayMetrics().density) + 0.5f)) < context.getResources().getDisplayMetrics().widthPixels) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = R$dimen.videoeditor_second_menu_layout_margin_large;
        } else if (yfj.v(this.c)) {
            i = R$dimen.videoeditor_second_menu_layout_margin_middle;
        }
        return this.c.getResources().getDimensionPixelSize(i);
    }

    public int T() {
        return 0;
    }

    public boolean U() {
        return this instanceof EditorAdjustSubUIController;
    }

    public final boolean V() {
        ee6 ee6 = this.e;
        if (ee6 != null) {
            return ee6.W().m;
        }
        return false;
    }

    public final boolean W() {
        ee6 ee6 = this.e;
        if (ee6 == null) {
            kg8.j(3, "EditorBaseUIController", "updateKeyframeEffect. state is null.");
            return false;
        } else if (ee6.X() != PageLevelEnum.PAGE_LEVEL_FIRST || V()) {
            return false;
        } else {
            return true;
        }
    }

    public boolean X() {
        ee6 ee6 = this.e;
        if (ee6 == null) {
            kg8.j(3, "EditorBaseUIController", "updateKeyframeEffect. state is null.");
            return false;
        } else if (ee6.X() == PageLevelEnum.PAGE_LEVEL_SECOND) {
            return V();
        } else {
            return false;
        }
    }

    public boolean Y() {
        return this instanceof EditorAdjustSubUIController;
    }

    public boolean Z() {
        return true;
    }

    public boolean c0() {
        return false;
    }

    public void d0(@NonNull AppUiResponder.b bVar) {
        ee6 ee6;
        lw6 lw6 = this.h;
        if (lw6 != null) {
            pd6 pd6 = new pd6(bVar, false);
            Intrinsics.checkNotNullParameter(pd6, "config");
            lw6.a(pd6);
        }
        if (this.j != null) {
            i0(R$id.editor_track_layout);
            i0(R$id.menu_container);
        }
        TrackLayout trackLayout = this.l;
        if (trackLayout != null && (ee6 = this.e) != null) {
            trackLayout.k(ee6.f.t());
            this.l.j(X(), W());
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    @Nullable
    public final ViewGroup e() {
        return this.d;
    }

    public void e0() {
        kim.g(R$string.videoeditor_bottom_title_chip_toast);
    }

    public void f0(boolean z) {
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        boolean N = N(z);
        if (this.j != null && N) {
            cz0.a(new Function0(z) { // from class: com.oplus.aiunit.vision.ke6
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    EditorBaseUIController editorBaseUIController = EditorBaseUIController.this;
                    editorBaseUIController.getClass();
                    kg8.b("EditorBaseUIController", 3, "[pause] pauseAfterAnimator");
                    if (this.b) {
                        return null;
                    }
                    BottomActionBar bottomActionBar = editorBaseUIController.g;
                    if (bottomActionBar != null) {
                        bottomActionBar.setVisibility(8);
                    }
                    ViewGroup viewGroup = editorBaseUIController.j;
                    if (viewGroup == null) {
                        return null;
                    }
                    viewGroup.setVisibility(4);
                    return null;
                }
            });
        } else if (!z) {
            BottomActionBar bottomActionBar = this.g;
            if (bottomActionBar != null) {
                bottomActionBar.setVisibility(8);
            }
            ViewGroup viewGroup = this.j;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    @NonNull
    public final ViewModelStore getViewModelStore() {
        if (this.q == null) {
            this.q = new ViewModelStore();
        }
        return this.q;
    }

    public void h0(boolean z) {
        TrackLayout trackLayout;
        ee6 ee6;
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        BottomActionBar bottomActionBar = this.g;
        if (!(bottomActionBar == null || bottomActionBar.getVisibility() == 0)) {
            this.g.setVisibility(0);
        }
        Context context = this.c;
        int i = 8;
        if (context instanceof EditorActivity) {
            boolean Y = Y();
            PlaySeekBar playSeekBar = ((EditorActivity) context).V;
            if (playSeekBar != null) {
                if (Y) {
                    playSeekBar.setVisibility(0);
                } else {
                    playSeekBar.setVisibility(8);
                }
            }
            EditorActivity editorActivity = (EditorActivity) this.c;
            boolean Y2 = Y();
            editorActivity.getClass();
            if (Y2) {
                ArrayList arrayList = nkl.f7635a;
                synchronized (nkl.class) {
                    Intrinsics.checkNotNullParameter(editorActivity, "activity");
                    Result.Companion companion = Result.Companion;
                    editorActivity.getWindow().getDecorView().setSystemGestureExclusionRects(nkl.f7635a);
                    Throwable r0 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                    if (r0 != null) {
                        kg8.K("SystemGestureExclusion", "activeSystemGestureExclusionRect, e:", r0);
                    }
                }
            } else {
                nkl.a(editorActivity);
            }
        }
        if (this.j != null) {
            for (int i2 = 0; i2 < this.j.getChildCount(); i2++) {
                this.j.getChildAt(i2).setVisibility(8);
            }
            this.j.setVisibility(0);
            ViewGroup viewGroup = this.r;
            if (viewGroup != null && (ee6 = this.e) != null && this.j.getId() == R$id.menu_container && ee6.X() == PageLevelEnum.PAGE_LEVEL_SECOND) {
                if (!X()) {
                    i = 4;
                }
                viewGroup.setVisibility(i);
            }
        }
        View view = this.i;
        if (view != null) {
            view.bringToFront();
            this.i.setVisibility(0);
        }
        if (this.l != null) {
            if (!V() || !Z()) {
                this.l.setVisibility(4);
            } else {
                this.l.setVisibility(0);
                this.l.bringToFront();
            }
        }
        if (this.j != null) {
            i0(R$id.editor_track_layout);
            i0(R$id.menu_container);
        }
        TrackLayout trackLayout2 = this.l;
        if (trackLayout2 != null) {
            trackLayout2.j(X(), W());
        }
        if (!z) {
            if (V() && (trackLayout = this.l) != null) {
                cz0.c(trackLayout, false, false);
            }
            ViewGroup viewGroup2 = this.j;
            if (viewGroup2 != null) {
                cz0.c(viewGroup2, false, false);
            }
            L();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter.a
    public void i(View view, int i, T t) {
        a aVar = this.p;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    public final void i0(int i) {
        int i2;
        int i3;
        ViewGroup viewGroup = (ViewGroup) this.k.findViewById(i);
        kg8.b("EditorBaseUIController", 3, "[updateContainerSize] container = " + viewGroup);
        if (viewGroup == null) {
            kg8.j(3, "EditorBaseUIController", "[updateContainerSize] container is null");
        } else if (this.e == null) {
            kg8.j(3, "EditorBaseUIController", "[updateContainerSize] mEditorState is null");
        } else {
            Context context = this.c;
            boolean X = X();
            Intrinsics.checkNotNullParameter(context, "context");
            if (i == R$id.menu_container) {
                if (X) {
                    i2 = R$dimen.videoeditor_menu_container_second_page_has_track_size;
                } else {
                    i2 = R$dimen.videoeditor_menu_container_size;
                }
            } else if (i == R$id.sub_menu_container) {
                i2 = R$dimen.videoeditor_sub_menu_container_size;
            } else if (i == R$id.editor_track_layout) {
                if (X) {
                    i2 = R$dimen.videoeditor_track_layout_second_page_has_track_size;
                } else {
                    i2 = R$dimen.videoeditor_track_layout_size;
                }
            } else if (i == R$id.overlap_container) {
                i2 = R$dimen.videoeditor_overlap_container_size;
            } else {
                i2 = -1;
            }
            if (i2 == -1) {
                i3 = -1;
            } else {
                i3 = context.getResources().getDimensionPixelSize(i2);
            }
            Size size = new Size(-1, i3);
            kg8.b("EditorBaseUIController", 3, "[updateContainerSize] targetSize = " + size);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams.width != size.getWidth() || layoutParams.height != size.getHeight()) {
                layoutParams.width = size.getWidth();
                layoutParams.height = size.getHeight();
                viewGroup.requestLayout();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (hel.b()) {
            kg8.I("EditorBaseUIController", "onClick() isDoubleClick v = " + view);
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    @NonNull
    public List<Integer> r() {
        return Collections.emptyList();
    }

    public void g0(ITimeline iTimeline) {
    }

    @Override // com.oplus.aiunit.vision.h9a
    public void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.BaseRecycleAdapter.a
    public void c(int i, View view, Object obj) {
    }
}
