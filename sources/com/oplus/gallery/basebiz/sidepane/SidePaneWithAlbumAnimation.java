package com.oplus.gallery.basebiz.sidepane;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.view.ViewNative;
import com.oplus.aiunit.vision.ilk;
import com.oplus.aiunit.vision.ima;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nx9;
import com.oplus.gallery.basebiz.R$id;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ISidePaneAnimation.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/basebiz/sidepane/SidePaneWithAlbumAnimation;", "Lcom/oplus/aiunit/vision/ima;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nISidePaneAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ISidePaneAnimation.kt\ncom/oplus/gallery/basebiz/sidepane/SidePaneWithAlbumAnimation\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,408:1\n147#2,8:409\n147#2,8:417\n147#2,8:431\n1855#3,2:425\n1855#3,2:427\n1855#3,2:429\n1#4:439\n*S KotlinDebug\n*F\n+ 1 ISidePaneAnimation.kt\ncom/oplus/gallery/basebiz/sidepane/SidePaneWithAlbumAnimation\n*L\n158#1:409,8\n170#1:417,8\n250#1:431,8\n194#1:425,2\n200#1:427,2\n206#1:429,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SidePaneWithAlbumAnimation implements ima, DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f13473a;
    public final RecyclerView b;
    public final String c;
    public int d;
    public int e;
    public boolean g;
    public ilk f = ilk.h;
    public final Lazy h = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ISidePaneAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<List<ima>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<ima> invoke() {
            return new ArrayList();
        }
    }

    public SidePaneWithAlbumAnimation(LifecycleOwner lifecycleOwner, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f13473a = lifecycleOwner;
        this.b = recyclerView;
        this.c = "SidePaneWithAlbumAnimation#".concat(lifecycleOwner.getClass().getSimpleName());
        lifecycleOwner.getLifecycle().addObserver(this);
        recyclerView.getWidth();
    }

    @Override // com.oplus.aiunit.vision.ima
    public final void b(SidePaneState sidePaneState) {
        boolean z;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Boolean bool = null;
        kg8.e(this.c, "endAnimation: isResumed:" + f() + " newState=" + sidePaneState + " isAnimating=" + this.g, null);
        if (this.g) {
            this.g = false;
            for (ima ima : e()) {
                ima.b(sidePaneState);
            }
            int i = R$id.base_clip_to_padding;
            RecyclerView recyclerView = this.b;
            Object tag = recyclerView.getTag(i);
            if (tag instanceof Boolean) {
                bool = (Boolean) tag;
            }
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = true;
            }
            recyclerView.setClipToPadding(z);
            recyclerView.setPaddingRelative(recyclerView.getPaddingStart(), recyclerView.getPaddingTop(), this.e, recyclerView.getPaddingBottom());
            this.e = 0;
        }
    }

    @Override // com.oplus.aiunit.vision.ima
    public final boolean c(ilk ilk) {
        GridLayoutManager gridLayoutManager;
        boolean z;
        Intrinsics.checkNotNullParameter(ilk, "config");
        String str = this.c;
        kg8.e(str, "startAnimation:isAnimating=" + this.g + " isResumed:" + f() + " config=" + ilk + ' ', null);
        boolean z2 = false;
        if (f()) {
            SidePaneState sidePaneState = ilk.g;
            if (sidePaneState.isFlat()) {
                boolean z3 = this.g;
                RecyclerView recyclerView = this.b;
                if (!z3) {
                    recyclerView.setTag(R$id.base_clip_to_padding, Boolean.valueOf(recyclerView.getClipToPadding()));
                    recyclerView.setClipToPadding(false);
                    this.e = recyclerView.getPaddingEnd();
                    recyclerView.getWidth();
                    sidePaneState.isOpen();
                }
                this.f = ilk;
                int i = ilk.f5545a - ilk.b;
                if (recyclerView.getScrollState() == 2) {
                    recyclerView.stopScroll();
                    if (recyclerView.getScrollY() != 0) {
                        ViewNative.setScrollY(recyclerView, 0);
                    }
                }
                RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                if (itemAnimator != null) {
                    itemAnimator.endAnimations();
                }
                ilk ilk2 = this.f;
                int i2 = ilk2.c;
                if (i2 > 0) {
                    recyclerView.setPaddingRelative(recyclerView.getPaddingStart(), recyclerView.getPaddingTop(), (ilk2.f + i2) * i, recyclerView.getPaddingBottom());
                    this.d = recyclerView.getPaddingEnd() + this.e;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = (GridLayoutManager) layoutManager;
                } else {
                    gridLayoutManager = null;
                }
                if (gridLayoutManager != null) {
                    if (recyclerView.getAdapter() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        gridLayoutManager = null;
                    }
                    if (gridLayoutManager != null) {
                        int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
                        int findLastVisibleItemPosition = (gridLayoutManager.findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1 + this.f.b;
                        kg8.e(str, nx9.a("notifySidePaneStartAnimator: visibleStart=", findFirstVisibleItemPosition, " itemCount=", findLastVisibleItemPosition, "  "), null);
                        RecyclerView.Adapter adapter = recyclerView.getAdapter();
                        if (adapter != null) {
                            adapter.notifyItemRangeChanged(findFirstVisibleItemPosition, findLastVisibleItemPosition);
                        }
                        z2 = true;
                    }
                }
                this.g = z2;
                if (z2) {
                    for (ima ima : e()) {
                        ima.c(ilk);
                    }
                }
                return this.g;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ima
    public final void d(SidePaneState sidePaneState, float f) {
        float f2;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (this.g) {
            if (sidePaneState.isOpen()) {
                f2 = f;
            } else {
                f2 = ((float) 1) - f;
            }
            int i = this.e;
            int i2 = this.d;
            int i3 = ((int) (((float) (-i2)) * f2)) + i2 + i;
            RecyclerView recyclerView = this.b;
            recyclerView.setPaddingRelative(recyclerView.getPaddingStart(), recyclerView.getPaddingTop(), i3, recyclerView.getPaddingBottom());
            for (ima ima : e()) {
                ima.d(sidePaneState, f);
            }
        }
    }

    public final List<ima> e() {
        return (List) this.h.getValue();
    }

    public final boolean f() {
        return this.f13473a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
    }

    public final void g(ima ima) {
        if (ima != null) {
            e().remove(ima);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.f13473a.getLifecycle().removeObserver(this);
        e().clear();
    }
}
