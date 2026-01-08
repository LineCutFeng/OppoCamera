package com.oplus.gallery.business_lib.ui.fragment;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.nol;
import com.oplus.aiunit.vision.xqk;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseAlbumFragment.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$synergyItemTouchListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class BaseAlbumFragment$synergyItemTouchListener$1 implements RecyclerView.OnItemTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final nol f13695a;
    public final /* synthetic */ BaseAlbumFragment b;

    /* compiled from: BaseAlbumFragment.kt */
    @SourceDebugExtension({"SMAP\nBaseAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$synergyItemTouchListener$1$touchInterceptor$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2964:1\n1#2:2965\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<Float, Float, Set<? extends fue>> {
        final /* synthetic */ BaseAlbumFragment this$0;

        /* compiled from: BaseAlbumFragment.kt */
        /* renamed from: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$synergyItemTouchListener$1$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0691a extends Lambda implements Function0<String> {
            final /* synthetic */ fue $path;
            final /* synthetic */ Ref.IntRef $position;
            final /* synthetic */ BaseAlbumFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0691a(Ref.IntRef intRef, BaseAlbumFragment baseAlbumFragment, fue fue) {
                super(0);
                this.$position = intRef;
                this.this$0 = baseAlbumFragment;
                this.$path = fue;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "synergyTouch. pos:" + this.$position.element + ",selectionMode=" + this.this$0.n0 + ",path=" + this.$path;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseAlbumFragment baseAlbumFragment) {
            super(2);
            this.this$0 = baseAlbumFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Set<? extends fue> invoke(Float f, Float f2) {
            return invoke(f.floatValue(), f2.floatValue());
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0061  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0075  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.Set<com.oplus.aiunit.vision.fue> invoke(float r4, float r5) {
            /*
                r3 = this;
                kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef
                r0.<init>()
                com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r1 = r3.this$0
                androidx.recyclerview.widget.RecyclerView r1 = r1.j0
                r2 = 0
                if (r1 == 0) goto L_0x0029
                android.view.View r4 = r1.findChildViewUnder(r4, r5)
                if (r4 == 0) goto L_0x0029
                com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r5 = r3.this$0
                androidx.recyclerview.widget.RecyclerView r5 = r5.j0
                if (r5 == 0) goto L_0x0021
                int r4 = r5.getChildAdapterPosition(r4)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                goto L_0x0022
            L_0x0021:
                r4 = r2
            L_0x0022:
                if (r4 == 0) goto L_0x0029
                int r4 = r4.intValue()
                goto L_0x002a
            L_0x0029:
                r4 = -1
            L_0x002a:
                r0.element = r4
                com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r5 = r3.this$0
                com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter r5 = r5.O3()
                int r5 = r5.F()
                int r4 = r4 - r5
                r0.element = r4
                com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r5 = r3.this$0
                com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r5 = r5.k0
                if (r5 == 0) goto L_0x0049
                java.lang.Object r4 = r5.getCacheData(r4)
                com.oplus.aiunit.vision.qlc r4 = (com.oplus.aiunit.vision.qlc) r4
                if (r4 == 0) goto L_0x0049
                com.oplus.aiunit.vision.fue r2 = r4.b
            L_0x0049:
                com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$synergyItemTouchListener$1$a$a r4 = new com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$synergyItemTouchListener$1$a$a
                com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r5 = r3.this$0
                r4.<init>(r0, r5, r2)
                java.lang.String r5 = "AlbumFragment"
                r1 = 3
                com.oplus.aiunit.vision.kg8.c(r5, r1, r4)
                java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
                r4.<init>()
                com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r5 = r3.this$0
                boolean r1 = r5.n0
                if (r1 == 0) goto L_0x0075
                int r0 = r0.element
                r1 = 1
                r5.t4(r0, r1)
                com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment r3 = r3.this$0
                com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r3 = r3.k0
                if (r3 == 0) goto L_0x007a
                java.util.Set r3 = r3.getSelectedItems()
                r4.addAll(r3)
                goto L_0x007a
            L_0x0075:
                if (r2 == 0) goto L_0x007a
                r4.add(r2)
            L_0x007a:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$synergyItemTouchListener$1.a.invoke(float, float):java.util.Set");
        }
    }

    public BaseAlbumFragment$synergyItemTouchListener$1(BaseAlbumFragment baseAlbumFragment) {
        this.b = baseAlbumFragment;
        this.f13695a = new nol(new a(baseAlbumFragment));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        xqk xqk;
        Intrinsics.checkNotNullParameter(recyclerView, "rv");
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        boolean a2 = this.f13695a.a(motionEvent);
        if (a2 && (xqk = this.b.o0) != null) {
            xqk.l();
        }
        return a2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(recyclerView, "rv");
        Intrinsics.checkNotNullParameter(motionEvent, "e");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onRequestDisallowInterceptTouchEvent(boolean z) {
    }
}
