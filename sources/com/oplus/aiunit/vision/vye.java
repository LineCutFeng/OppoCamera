package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetListItemAnimator;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetHeaderViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetHeaderViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/personpet/PersonPetAlbumSetHeaderViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,556:1\n1#2:557\n95#3,14:558\n*S KotlinDebug\n*F\n+ 1 PersonPetAlbumSetHeaderViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/personpet/PersonPetAlbumSetHeaderViewDataBinding\n*L\n503#1:558,14\n*E\n"})
/* loaded from: classes8.dex */
public final class vye extends ch0<uln> implements cbb, qbb {
    public static final /* synthetic */ int A = 0;
    public final PersonPetAlbumSetFragment g;
    public final Function0<Pair<Integer, Integer>> h;
    public final Function0<Unit> i;
    public final Function0<Unit> j;
    public final Function0<Unit> k;
    public boolean m;
    public Function1<? super Integer, Unit> o;
    public Function1<? super Boolean, Unit> p;
    public final PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1 s;
    public final zye t;
    public PersonPetAlbumSetHeaderView u;
    public boolean v;
    public Pair<Integer, Integer> z;
    public final Lazy l = LazyKt.lazy(eze.INSTANCE);
    public boolean n = true;
    public final ize q = new ize(this);
    public final Lazy r = LazyKt.lazy(new mze(this));
    public boolean w = true;
    public int x = -1;
    public int y = -1;

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ vye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vye vye) {
            super(0);
            this.this$0 = vye;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.s.X(true);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ vye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(vye vye) {
            super(0);
            this.this$0 = vye;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.s.X(false);
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f11479a;

        public c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f11479a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f11479a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f11479a;
        }

        public final int hashCode() {
            return this.f11479a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f11479a.invoke(obj);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public vye(com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment r3, com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment.e r4, com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment.f r5, com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment.g r6, com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment.h r7) {
        /*
            r2 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "getItemSize"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.content.Context r0 = r3.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r1 = 0
            r2.<init>(r0, r1)
            r2.g = r3
            r2.h = r4
            r2.i = r5
            r2.j = r6
            r2.k = r7
            com.oplus.aiunit.vision.eze r3 = com.oplus.aiunit.vision.eze.INSTANCE
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r2.l = r3
            r3 = 1
            r2.n = r3
            com.oplus.aiunit.vision.ize r5 = new com.oplus.aiunit.vision.ize
            r5.<init>(r2)
            r2.q = r5
            com.oplus.aiunit.vision.mze r5 = new com.oplus.aiunit.vision.mze
            r5.<init>(r2)
            kotlin.Lazy r5 = kotlin.LazyKt.lazy(r5)
            r2.r = r5
            android.content.Context r5 = r2.f4837a
            com.oplus.aiunit.vision.jlb r6 = new com.oplus.aiunit.vision.jlb
            r6.<init>()
            com.oplus.aiunit.vision.aze r7 = new com.oplus.aiunit.vision.aze
            r7.<init>(r5, r2)
            com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1 r5 = new com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1
            r5.<init>(r2, r6, r7)
            r5.n = r2
            r5.o = r2
            com.oplus.aiunit.vision.wye r6 = new com.oplus.aiunit.vision.wye
            r6.<init>(r2)
            r5.c = r6
            com.oplus.aiunit.vision.xye r6 = new com.oplus.aiunit.vision.xye
            r6.<init>(r2)
            r5.s = r6
            r2.s = r5
            com.oplus.aiunit.vision.zye r6 = new com.oplus.aiunit.vision.zye
            r6.<init>(r2, r5)
            r2.t = r6
            r2.w = r3
            r3 = -1
            r2.x = r3
            r2.y = r3
            android.content.Context r3 = r2.f4837a
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r5 = com.oplus.gallery.albumsetpage.R$layout.album_view_person_pet_set_header_layout
            r6 = 0
            android.view.View r3 = r3.inflate(r5, r1, r6)
            int r5 = com.oplus.gallery.albumsetpage.R$id.person_pet_set_header
            android.view.View r5 = r3.findViewById(r5)
            com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView r5 = (com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView) r5
            r2.u = r5
            java.lang.String r5 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            java.lang.String r5 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r5)
            r2.c = r3
            java.lang.Object r3 = r4.invoke()
            kotlin.Pair r3 = (kotlin.Pair) r3
            r2.z = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vye.<init>(com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment, com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$e, com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$f, com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$g, com.oplus.gallery.albumsetpage.personpet.ui.PersonPetAlbumSetFragment$h):void");
    }

    @Override // com.oplus.aiunit.vision.qbb
    public final boolean b(View view, int i, uln uln) {
        AlbumViewData albumViewData = (AlbumViewData) uln;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.m || i < 0) {
            return false;
        }
        fn0.c(null, null, null, null, null, "1", null, null, null, 991);
        v(true);
        Function1<? super Boolean, Unit> function1 = this.p;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        if (!y().isItemSelected(i)) {
            boolean unused = y().selectItem(i, true);
        }
        VibratorUtils.d(this.f4837a, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
        return true;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        return i();
    }

    @Override // com.oplus.aiunit.vision.cbb
    public final void o(int i, int i2, View view, uln uln) {
        AlbumViewData albumViewData = (AlbumViewData) uln;
        if (!this.m) {
            this.g.o(i, i2, view, albumViewData);
        } else if (albumViewData != null) {
            y().toggleItemSelection(albumViewData.getPosition());
        }
    }

    public final void v(boolean z) {
        this.n = z;
        if (z) {
            y().registerOnSelectionListener(this.q);
        }
        z(new a(this));
        y().enterSelectionMode();
    }

    public final void w() {
        this.n = false;
        z(new b(this));
        y().exitSelectionMode();
    }

    public final int x() {
        return y().C().size();
    }

    public final PersonPetGroupAlbumSetViewModel y() {
        return (PersonPetGroupAlbumSetViewModel) this.r.getValue();
    }

    public final void z(Function0<Unit> function0) {
        RecyclerView recyclerView;
        PersonPetAlbumSetListItemAnimator personPetAlbumSetListItemAnimator;
        boolean z;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = this.u;
        if (personPetAlbumSetHeaderView != null && (recyclerView = personPetAlbumSetHeaderView.getRecyclerView()) != null) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator instanceof PersonPetAlbumSetListItemAnimator) {
                personPetAlbumSetListItemAnimator = (PersonPetAlbumSetListItemAnimator) itemAnimator;
            } else {
                personPetAlbumSetListItemAnimator = null;
            }
            if (personPetAlbumSetListItemAnimator != null) {
                z = personPetAlbumSetListItemAnimator.isRunning();
            } else {
                z = false;
            }
            if (!z && !recyclerView.isComputingLayout()) {
                function0.invoke();
            } else if (z) {
                PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView2 = this.u;
                if (personPetAlbumSetHeaderView2 != null && (recyclerView3 = personPetAlbumSetHeaderView2.getRecyclerView()) != null) {
                    recyclerView3.postOnAnimation(new tye(0, function0));
                }
            } else {
                PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView3 = this.u;
                if (personPetAlbumSetHeaderView3 != null && (recyclerView2 = personPetAlbumSetHeaderView3.getRecyclerView()) != null) {
                    recyclerView2.post(new lzj(function0, 3));
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ch0
    public final void t(Drawable drawable) {
    }
}
