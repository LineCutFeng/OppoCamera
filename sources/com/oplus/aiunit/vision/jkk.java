package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.SidePaneWithAlbumAnimation;
import com.oplus.gallery.basebiz.sidepane.a;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShortcutAlbumSetViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nShortcutAlbumSetViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutAlbumSetViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/ShortcutAlbumSetViewDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n147#2,8:291\n262#2,2:300\n262#2,2:302\n1#3:299\n*S KotlinDebug\n*F\n+ 1 ShortcutAlbumSetViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/ShortcutAlbumSetViewDataBinding\n*L\n148#1:291,8\n177#1:300,2\n178#1:302,2\n*E\n"})
/* loaded from: classes8.dex */
public final class jkk extends gy1<qkk, BaseViewHolder<qkk>> implements com.oplus.gallery.basebiz.sidepane.a {
    public final n3c c;
    public final c9e<AlbumViewData> d;
    public COUITextView e;
    public COUITextView f;
    public COUIRecyclerView g;
    public ShortcutAlbumSetViewModel i;
    public SidePaneWithAlbumAnimation k;
    public Function0<? extends fma> l;
    public final ikk m;
    public final int h = -1;
    public final Lazy j = LazyKt.lazy(new hkk(this));

    /* compiled from: ShortcutAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $viewType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$viewType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreateViewHolder viewType:" + this.$viewType;
        }
    }

    /* compiled from: ShortcutAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $newState;
        final /* synthetic */ int $nextSpanCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SidePaneState sidePaneState, int i) {
            super(0);
            this.$newState = sidePaneState;
            this.$nextSpanCount = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart: newState=");
            sb.append(this.$newState);
            sb.append(" spanCount=");
            return cic.a(sb, this.$nextSpanCount, " equal, skip anim");
        }
    }

    /* compiled from: ShortcutAlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f5936a;

        public c(lkk lkk) {
            Intrinsics.checkNotNullParameter(lkk, "function");
            this.f5936a = lkk;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f5936a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f5936a;
        }

        public final int hashCode() {
            return this.f5936a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f5936a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jkk(Context context, n3c n3c, MainTabAlbumSetFragment.b.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(n3c, "onCallbackGetter");
        Intrinsics.checkNotNullParameter(aVar, "shortcutAlbumItemListener");
        this.c = n3c;
        this.d = aVar;
        this.m = new ikk(this, n3c, aVar);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        int i;
        int i2;
        RecyclerView.LayoutManager layoutManager2;
        GridLayoutManager gridLayoutManager2;
        int i3;
        int i4;
        View childAt;
        RecyclerView.LayoutManager layoutManager3;
        GridLayoutManager gridLayoutManager3;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (((LifecycleOwner) this.j.getValue()).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && sidePaneState.isFlat()) {
            COUIRecyclerView cOUIRecyclerView = this.g;
            fma fma = null;
            if (cOUIRecyclerView != null) {
                layoutManager = cOUIRecyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) layoutManager;
            } else {
                gridLayoutManager = null;
            }
            boolean z = true;
            if (gridLayoutManager != null) {
                i = gridLayoutManager.getSpanCount();
            } else {
                i = 1;
            }
            l99 k = this.m.k();
            if (k != null) {
                i2 = k.c;
            } else {
                COUIRecyclerView cOUIRecyclerView2 = this.g;
                if (cOUIRecyclerView2 != null) {
                    layoutManager3 = cOUIRecyclerView2.getLayoutManager();
                } else {
                    layoutManager3 = null;
                }
                if (layoutManager3 instanceof GridLayoutManager) {
                    gridLayoutManager3 = (GridLayoutManager) layoutManager3;
                } else {
                    gridLayoutManager3 = null;
                }
                if (gridLayoutManager3 != null) {
                    i2 = gridLayoutManager3.getSpanCount();
                } else {
                    i2 = 1;
                }
            }
            if (k == null || i != k.c) {
                z = false;
            }
            if (z) {
                kg8.c(d(), 3, new b(sidePaneState, i2));
                return;
            }
            SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.k;
            if (sidePaneWithAlbumAnimation != null) {
                COUIRecyclerView cOUIRecyclerView3 = this.g;
                if (cOUIRecyclerView3 != null) {
                    layoutManager2 = cOUIRecyclerView3.getLayoutManager();
                } else {
                    layoutManager2 = null;
                }
                if (layoutManager2 instanceof GridLayoutManager) {
                    gridLayoutManager2 = (GridLayoutManager) layoutManager2;
                } else {
                    gridLayoutManager2 = null;
                }
                if (gridLayoutManager2 == null || (childAt = gridLayoutManager2.getChildAt(0)) == null) {
                    i3 = 0;
                } else {
                    i3 = childAt.getWidth();
                }
                if (k != null) {
                    i4 = k.h;
                } else {
                    i4 = 0;
                }
                Function0<? extends fma> function0 = this.l;
                if (function0 != null) {
                    fma = (fma) function0.invoke();
                }
                sidePaneWithAlbumAnimation.c(new ilk(i, i2, i3, i4, hma.f(fma), this.f4837a.getResources().getDimensionPixelOffset(R$dimen.shortcut_view_layout_detail_gap_width), sidePaneState));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.k;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.b(sidePaneState);
        }
        if (!((LifecycleOwner) this.j.getValue()).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && sidePaneState.isFlat()) {
            this.m.k();
        }
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1<qkk, BaseViewHolder<qkk>> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder, int, com.oplus.aiunit.vision.uln] */
    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder<qkk> baseViewHolder, int i, qkk qkk) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "itemViewHolder");
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        a.C0639a.a(sidePaneState, sidePaneState2);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final BaseViewHolder<qkk> f(ViewGroup viewGroup, int i) {
        fma fma;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        kg8.c("ShortcutAlbumSetViewDataBinding", 3, new a(i));
        Lazy lazy = this.j;
        this.c.g.invoke().observe((LifecycleOwner) lazy.getValue(), new c(new lkk(this)));
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.album_group_shortcut_item, viewGroup, false);
        this.f = (COUITextView) inflate.findViewById(R$id.tv_title);
        this.e = (COUITextView) inflate.findViewById(R$id.tv_adjust);
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate.findViewById(R$id.shortcutLayout);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) inflate.findViewById(R$id.recycler_view);
        if (cOUIRecyclerView != null) {
            Intrinsics.checkNotNull(cOUIRecyclerView);
            this.m.c(cOUIRecyclerView);
            this.g = cOUIRecyclerView;
            Function0<? extends fma> function0 = this.l;
            fma fma2 = null;
            if (function0 != null) {
                fma = (fma) function0.invoke();
            } else {
                fma = null;
            }
            if (fma != null) {
                if (fma.c()) {
                    fma2 = fma;
                }
                if (fma2 != null) {
                    this.k = new SidePaneWithAlbumAnimation((LifecycleOwner) lazy.getValue(), cOUIRecyclerView);
                }
            }
        }
        COUITextView cOUITextView = this.e;
        if (cOUITextView != null) {
            cOUITextView.setOnClickListener(new fkk(this, 0));
        }
        Intrinsics.checkNotNull(inflate);
        return new BaseViewHolder<>(inflate, this);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.k;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.d(sidePaneState, f);
        }
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i) {
    }
}
