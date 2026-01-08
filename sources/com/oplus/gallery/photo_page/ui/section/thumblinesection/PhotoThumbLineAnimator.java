package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.aiunit.vision.ezg;
import com.oplus.aiunit.vision.fzg;
import com.oplus.aiunit.vision.gzg;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mim;
import com.oplus.aiunit.vision.n6f;
import com.oplus.aiunit.vision.vii;
import com.oplus.aiunit.vision.vm2;
import com.oplus.aiunit.vision.xzg;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoThumbLineAnimator.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineAnimator;", "Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoRecyclerItemAnimator;", "b", "c", "d", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoThumbLineAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoThumbLineAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineAnimator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,635:1\n1855#2,2:636\n766#2:638\n857#2,2:639\n1855#2,2:641\n1855#2,2:643\n1855#2,2:645\n766#2:647\n857#2,2:648\n1855#2,2:650\n1855#2,2:652\n*S KotlinDebug\n*F\n+ 1 PhotoThumbLineAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineAnimator\n*L\n288#1:636,2\n295#1:638\n295#1:639,2\n295#1:641,2\n318#1:643,2\n327#1:645,2\n451#1:647\n451#1:648,2\n454#1:650,2\n149#1:652,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoThumbLineAnimator extends PhotoRecyclerItemAnimator {
    public static final Lazy<COUISpringInterpolator> s = LazyKt.lazy(a.INSTANCE);
    public final RecyclerView l;
    public final Function0<Unit> m;
    public final Lazy n = LazyKt.lazy(p.INSTANCE);
    public final Lazy o = LazyKt.lazy(n.INSTANCE);
    public final Lazy p = LazyKt.lazy(o.INSTANCE);
    public boolean q = true;
    public boolean r;

    /* compiled from: PhotoThumbLineAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<COUISpringInterpolator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUISpringInterpolator invoke() {
            COUISpringInterpolator cOUISpringInterpolator = n6f.f7458a;
            return n6f.f7458a;
        }
    }

    /* compiled from: PhotoThumbLineAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class b {
    }

    /* compiled from: PhotoThumbLineAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView.ViewHolder f14493a;
        public final Rect b;
        public final Rect c;
        public final d d;
        public vii e;

        public c(RecyclerView.ViewHolder viewHolder, Rect rect, Rect rect2, d dVar) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(rect, "preInfo");
            Intrinsics.checkNotNullParameter(rect2, "postInfo");
            Intrinsics.checkNotNullParameter(dVar, "layoutor");
            this.f14493a = viewHolder;
            this.b = rect;
            this.c = rect2;
            this.d = dVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f14493a, cVar.f14493a) && Intrinsics.areEqual(this.b, cVar.b) && Intrinsics.areEqual(this.c, cVar.c) && Intrinsics.areEqual(this.d, cVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + vm2.a(this.c, vm2.a(this.b, this.f14493a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("position:");
            RecyclerView.ViewHolder viewHolder = this.f14493a;
            sb.append(viewHolder.getLayoutPosition());
            sb.append(", view:");
            sb.append(viewHolder.itemView.hashCode());
            sb.append(", preInfo:");
            sb.append(this.b);
            sb.append(", postInfo:");
            sb.append(this.c);
            return sb.toString();
        }
    }

    /* compiled from: PhotoThumbLineAnimator.kt */
    @SourceDebugExtension({"SMAP\nPhotoThumbLineAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoThumbLineAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineAnimator$SuppressedLayoutor\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,635:1\n84#2:636\n*S KotlinDebug\n*F\n+ 1 PhotoThumbLineAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineAnimator$SuppressedLayoutor\n*L\n594#1:636\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final View f14494a;
        public Rect b;
        public boolean c;
        public Function0<Unit> e;
        public final Rect d = new Rect();
        public final a f = new a(this);

        /* compiled from: PhotoThumbLineAnimator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<View, Unit> {
            final /* synthetic */ d this$0;

            /* compiled from: PhotoThumbLineAnimator.kt */
            /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineAnimator$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0854a extends Lambda implements Function0<String> {
                final /* synthetic */ d this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0854a(d dVar) {
                    super(0);
                    this.this$0 = dVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[SuppressedLayoutor] [preDrawAction] force view:" + this.this$0.f14494a.hashCode() + " layout by layoutBond";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar) {
                super(1);
                this.this$0 = dVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke(view);
                return Unit.INSTANCE;
            }

            public final void invoke(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                d dVar = this.this$0;
                if (dVar.c) {
                    Rect rect = dVar.b;
                    View view2 = dVar.f14494a;
                    if (Math.abs(view2.getLeft() - rect.left) > 2 || Math.abs(view2.getTop() - rect.top) > 2 || Math.abs(view2.getRight() - rect.right) > 2 || Math.abs(view2.getBottom() - rect.bottom) > 2) {
                        kg8.P("PhotoThumbLineAnimator", null, new C0854a(this.this$0), 2);
                        d dVar2 = this.this$0;
                        dVar2.d.set(dVar2.f14494a.getLeft(), this.this$0.f14494a.getTop(), this.this$0.f14494a.getRight(), this.this$0.f14494a.getBottom());
                        d dVar3 = this.this$0;
                        dVar3.a(dVar3.b);
                        Function0<Unit> function0 = this.this$0.e;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                }
                d dVar4 = this.this$0;
                if (dVar4.c) {
                    a aVar = dVar4.f;
                    View view3 = dVar4.f14494a;
                    OneShotPreDrawListener.add(view3, new gzg(aVar, view3));
                }
            }
        }

        public d(View view, Rect rect) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(rect, "layoutBond");
            this.f14494a = view;
            this.b = rect;
        }

        public final void a(Rect rect) {
            int i = rect.left;
            int i2 = rect.top;
            int i3 = rect.right;
            int i4 = rect.bottom;
            View view = this.f14494a;
            view.layout(i, i2, i3, i4);
            view.invalidate();
        }

        public final void b(boolean z) {
            StringBuilder sb = new StringBuilder("shouldSuppressLayout for view:");
            View view = this.f14494a;
            sb.append(view.hashCode());
            sb.append(", value:");
            sb.append(z);
            kg8.A("PhotoThumbLineAnimator", sb.toString());
            this.c = z;
            if (z) {
                OneShotPreDrawListener.add(view, new gzg(this.f, view));
            }
            if (!z) {
                Rect rect = this.d;
                if (!rect.isEmpty()) {
                    a(rect);
                    rect.setEmpty();
                }
            }
        }
    }

    static {
        new b();
    }

    public PhotoThumbLineAnimator(ThumbLineRecyclerView thumbLineRecyclerView, xzg xzg) {
        Intrinsics.checkNotNullParameter(thumbLineRecyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(xzg, "onAnimationEnd");
        this.l = thumbLineRecyclerView;
        this.m = xzg;
        setRemoveDuration(200);
        setMoveDuration(400);
        setChangeDuration(0);
        setSupportsChangeAnimations(false);
    }

    public static boolean i(RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        int abs = Math.abs(itemHolderInfo.right - itemHolderInfo.left);
        int abs2 = Math.abs(itemHolderInfo2.right - itemHolderInfo2.left);
        int abs3 = Math.abs(itemHolderInfo.top - itemHolderInfo.bottom);
        int abs4 = Math.abs(itemHolderInfo2.top - itemHolderInfo2.bottom);
        if (Math.abs(abs - abs2) > 2 || Math.abs(abs3 - abs4) > 2) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        super.animateAdd(viewHolder);
        return true;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator
    public final void animateAddImpl(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        View view = viewHolder.itemView;
        view.setPivotX(((float) view.getWidth()) / 2.0f);
        View view2 = viewHolder.itemView;
        view2.setPivotY(((float) view2.getHeight()) / 2.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.0f);
        cOUISpringForce.setResponse(0.3f);
        cOUISpringForce.setFinalPosition(1.0f);
        COUISpringAnimation startValue = new COUISpringAnimation(viewHolder.itemView, COUIDynamicAnimation.ALPHA).setStartVelocity(0.0f).setSpring(cOUISpringForce).setStartValue(0.0f);
        COUISpringForce cOUISpringForce2 = new COUISpringForce();
        cOUISpringForce2.setBounce(0.0f);
        cOUISpringForce2.setResponse(0.3f);
        cOUISpringForce2.setFinalPosition(1.0f);
        COUISpringAnimation startValue2 = new COUISpringAnimation(viewHolder.itemView, COUIDynamicAnimation.SCALE_X).setStartVelocity(0.0f).setSpring(cOUISpringForce2).setStartValue(0.6f);
        COUISpringAnimation startValue3 = new COUISpringAnimation(viewHolder.itemView, COUIDynamicAnimation.SCALE_Y).setStartVelocity(0.0f).setSpring(cOUISpringForce2).setStartValue(0.6f);
        PhotoRecyclerItemAnimator.d dVar = new PhotoRecyclerItemAnimator.d(this, viewHolder);
        this.h.add(viewHolder);
        mim mim = new mim();
        Intrinsics.checkNotNull(startValue);
        mim.b("alphaAnimation", startValue);
        Intrinsics.checkNotNull(startValue2);
        mim.b("scaleAnimationX", startValue2);
        Intrinsics.checkNotNull(startValue3);
        mim.b("scaleAnimationY", startValue3);
        mim.a(new e(this, viewHolder, dVar));
        mim.c();
        viewHolder.itemView.setVisibility(0);
        dVar.b.dispatchAddStarting(dVar.f14489a);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean animateAppearance(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(itemHolderInfo2, "postLayoutInfo");
        if (itemHolderInfo == null || !i(itemHolderInfo, itemHolderInfo2)) {
            return super.animateAppearance(viewHolder, itemHolderInfo, itemHolderInfo2);
        }
        d(viewHolder, itemHolderInfo, itemHolderInfo2);
        return true;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        if (Math.abs(i - i3) > 2 || Math.abs(i2 - i4) > 2) {
            viewHolder.itemView.animate().setInterpolator(s.getValue());
            return super.animateMove(viewHolder, i, i2, i3, i4);
        }
        dispatchMoveFinished(viewHolder);
        return false;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean animatePersistence(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(itemHolderInfo, "preInfo");
        Intrinsics.checkNotNullParameter(itemHolderInfo2, "postInfo");
        if (!i(itemHolderInfo, itemHolderInfo2)) {
            return super.animatePersistence(viewHolder, itemHolderInfo, itemHolderInfo2);
        }
        d(viewHolder, itemHolderInfo, itemHolderInfo2);
        return true;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        this.r = true;
        super.animateRemove(viewHolder);
        return true;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator
    public final void animateRemoveImpl(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        if (!this.q) {
            super.animateRemoveImpl(viewHolder);
            isRunning(new fzg(this));
            return;
        }
        View view = viewHolder.itemView;
        view.setPivotX(((float) view.getWidth()) / 2.0f);
        View view2 = viewHolder.itemView;
        view2.setPivotY(((float) view2.getHeight()) / 2.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.0f);
        cOUISpringForce.setResponse(0.25f);
        cOUISpringForce.setFinalPosition(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(viewHolder.itemView, COUIDynamicAnimation.ALPHA).setStartVelocity(0.0f).setSpring(cOUISpringForce);
        COUISpringForce cOUISpringForce2 = new COUISpringForce();
        cOUISpringForce2.setBounce(0.0f);
        cOUISpringForce2.setResponse(0.25f);
        cOUISpringForce2.setFinalPosition(0.6f);
        COUISpringAnimation spring2 = new COUISpringAnimation(viewHolder.itemView, COUIDynamicAnimation.SCALE_X).setStartVelocity(0.0f).setSpring(cOUISpringForce2);
        COUISpringAnimation spring3 = new COUISpringAnimation(viewHolder.itemView, COUIDynamicAnimation.SCALE_Y).setStartVelocity(0.0f).setSpring(cOUISpringForce2);
        PhotoRecyclerItemAnimator.e eVar = new PhotoRecyclerItemAnimator.e(this, viewHolder);
        this.j.add(viewHolder);
        mim mim = new mim();
        Intrinsics.checkNotNull(spring);
        mim.b("alphaAnimation", spring);
        Intrinsics.checkNotNull(spring2);
        mim.b("scaleAnimationX", spring2);
        Intrinsics.checkNotNull(spring3);
        mim.b("scaleAnimationY", spring3);
        mim.a(new f(this, viewHolder, eVar));
        mim.c();
        eVar.b.dispatchRemoveStarting(eVar.f14490a);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator
    public final void c(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        viewHolder.itemView.setVisibility(4);
        viewHolder.itemView.setAlpha(0.0f);
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder) {
        boolean z;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        RecyclerView.Adapter adapter = this.l.getAdapter();
        if (adapter == null || viewHolder.getItemViewType() != adapter.getItemViewType(viewHolder.getLayoutPosition())) {
            z = false;
        } else {
            z = true;
        }
        if (!super.canReuseUpdatedViewHolder(viewHolder) || !z) {
            return false;
        }
        return true;
    }

    public final void d(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        endAnimation(viewHolder);
        Rect rect = new Rect(itemHolderInfo.left, itemHolderInfo.top, itemHolderInfo.right, itemHolderInfo.bottom);
        Rect rect2 = new Rect(itemHolderInfo2.left, itemHolderInfo2.top, itemHolderInfo2.right, itemHolderInfo2.bottom);
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        d dVar = new d(view, rect);
        dVar.e = new i(this, viewHolder);
        c cVar = new c(viewHolder, rect, rect2, dVar);
        d dVar2 = cVar.d;
        dVar2.b(true);
        Rect rect3 = cVar.b;
        Intrinsics.checkNotNullParameter(rect3, "rect");
        dVar2.b = rect3;
        dVar2.a(rect3);
        h().add(cVar);
    }

    public final void e(RecyclerView.ViewHolder viewHolder, List<c> list) {
        List<c> list2;
        if (viewHolder == null) {
            list2 = CollectionsKt.toList(list);
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((c) obj).f14493a, viewHolder)) {
                    arrayList.add(obj);
                }
            }
            list2 = arrayList;
        }
        for (c cVar : list2) {
            d dVar = cVar.d;
            dVar.getClass();
            Rect rect = cVar.c;
            Intrinsics.checkNotNullParameter(rect, "rect");
            dVar.b = rect;
            dVar.a(rect);
            cVar.d.b(false);
            dispatchMoveFinished(cVar.f14493a);
            list.remove(cVar);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, MapController.ITEM_LAYER_TAG);
        e(viewHolder, h());
        for (List<c> list : g()) {
            e(viewHolder, list);
        }
        ArrayList<c> arrayList = new ArrayList();
        for (Object obj : f()) {
            if (Intrinsics.areEqual(((c) obj).f14493a, viewHolder)) {
                arrayList.add(obj);
            }
        }
        for (c cVar : arrayList) {
            vii vii = cVar.e;
            if (vii != null) {
                vii.d();
            }
            cVar.d.b(false);
            f().remove(cVar);
        }
        super.endAnimation(viewHolder);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        e(null, h());
        h().clear();
        for (List<c> list : g()) {
            e(null, list);
            list.clear();
        }
        g().clear();
        for (c cVar : CollectionsKt.toList(f())) {
            vii vii = cVar.e;
            if (vii != null) {
                vii.d();
            }
            cVar.d.b(false);
        }
        f().clear();
        super.endAnimations();
    }

    public final List<c> f() {
        return (List) this.o.getValue();
    }

    public final List<List<c>> g() {
        return (List) this.p.getValue();
    }

    public final List<c> h() {
        return (List) this.n.getValue();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        if (super.isRunning() || (!h().isEmpty()) || (!f().isEmpty()) || (!g().isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final void onAddFinished(RecyclerView.ViewHolder viewHolder) {
        View view;
        super.onAddFinished(viewHolder);
        if (viewHolder != null) {
            view = viewHolder.itemView;
        } else {
            view = null;
        }
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoRecyclerItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        super.runPendingAnimations();
        if (!h().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(h());
            g().add(arrayList);
            h().clear();
            ezg ezg = new ezg(0, arrayList, this);
            if (this.r) {
                ViewCompat.postOnAnimationDelayed(((c) arrayList.get(0)).f14493a.itemView, ezg, getRemoveDuration());
            } else {
                ezg.run();
            }
        }
        this.r = false;
    }

    /* compiled from: PhotoThumbLineAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class e implements mim.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoThumbLineAnimator f14495a;
        public final /* synthetic */ RecyclerView.ViewHolder b;
        public final /* synthetic */ PhotoRecyclerItemAnimator.d c;

        public e(PhotoThumbLineAnimator photoThumbLineAnimator, RecyclerView.ViewHolder viewHolder, PhotoRecyclerItemAnimator.d dVar) {
            this.f14495a = photoThumbLineAnimator;
            this.b = viewHolder;
            this.c = dVar;
        }

        @Override // com.oplus.aiunit.vision.mim.a
        public final void a() {
            PhotoThumbLineAnimator photoThumbLineAnimator = this.f14495a;
            photoThumbLineAnimator.h.remove(this.b);
            PhotoRecyclerItemAnimator.d dVar = this.c;
            RecyclerView.ViewHolder viewHolder = dVar.f14489a;
            View view = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            PhotoRecyclerItemAnimator photoRecyclerItemAnimator = dVar.b;
            photoRecyclerItemAnimator.getClass();
            PhotoRecyclerItemAnimator.a(view);
            photoRecyclerItemAnimator.dispatchAddFinished(viewHolder);
            photoRecyclerItemAnimator.h.remove(viewHolder);
            photoRecyclerItemAnimator.dispatchFinishedWhenDone();
            Lazy<COUISpringInterpolator> lazy = PhotoThumbLineAnimator.s;
            photoThumbLineAnimator.isRunning(new fzg(photoThumbLineAnimator));
        }

        @Override // com.oplus.aiunit.vision.mim.a
        public final void b() {
        }
    }

    /* compiled from: PhotoThumbLineAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class f implements mim.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoThumbLineAnimator f14496a;
        public final /* synthetic */ RecyclerView.ViewHolder b;
        public final /* synthetic */ PhotoRecyclerItemAnimator.e c;

        public f(PhotoThumbLineAnimator photoThumbLineAnimator, RecyclerView.ViewHolder viewHolder, PhotoRecyclerItemAnimator.e eVar) {
            this.f14496a = photoThumbLineAnimator;
            this.b = viewHolder;
            this.c = eVar;
        }

        @Override // com.oplus.aiunit.vision.mim.a
        public final void a() {
            PhotoThumbLineAnimator photoThumbLineAnimator = this.f14496a;
            photoThumbLineAnimator.j.remove(this.b);
            PhotoRecyclerItemAnimator.e eVar = this.c;
            RecyclerView.ViewHolder viewHolder = eVar.f14490a;
            View view = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            PhotoRecyclerItemAnimator photoRecyclerItemAnimator = eVar.b;
            photoRecyclerItemAnimator.getClass();
            PhotoRecyclerItemAnimator.a(view);
            photoRecyclerItemAnimator.dispatchRemoveFinished(viewHolder);
            photoRecyclerItemAnimator.j.remove(viewHolder);
            photoRecyclerItemAnimator.dispatchFinishedWhenDone();
            Lazy<COUISpringInterpolator> lazy = PhotoThumbLineAnimator.s;
            photoThumbLineAnimator.isRunning(new fzg(photoThumbLineAnimator));
        }

        @Override // com.oplus.aiunit.vision.mim.a
        public final void b() {
        }
    }
}
