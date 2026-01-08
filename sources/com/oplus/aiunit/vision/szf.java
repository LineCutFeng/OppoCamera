package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SizeF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class szf extends Lambda implements Function1<isb, Unit> {
    final /* synthetic */ cv5 $dragOpts;
    final /* synthetic */ tkb $launchParams;
    final /* synthetic */ PointF $touchPoint;
    final /* synthetic */ PhotoLnSSection this$0;

    /* compiled from: PhotoLnSSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<av5, Unit> {
        final /* synthetic */ cv5 $dragOpts;
        final /* synthetic */ PointF $touchPoint;
        final /* synthetic */ PhotoLnSSection this$0;

        /* compiled from: PhotoLnSSection.kt */
        /* renamed from: com.oplus.aiunit.vision.szf$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0468a extends Lambda implements Function0<String> {
            final /* synthetic */ av5 $dragItem;
            final /* synthetic */ PhotoLnSSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0468a(av5 av5, PhotoLnSSection photoLnSSection) {
                super(0);
                this.$dragItem = av5;
                this.this$0 = photoLnSSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[startDragging] dragItem=");
                sb.append(this.$dragItem);
                sb.append(" (view == null)=");
                sb.append(this.this$0.v == null);
                return sb.toString();
            }
        }

        /* compiled from: PhotoLnSSection.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function1<qpb, Unit> {
            final /* synthetic */ av5 $dragItem;
            final /* synthetic */ View $dragView;
            final /* synthetic */ PhotoLnSSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(PhotoLnSSection photoLnSSection, View view, av5 av5) {
                super(1);
                this.this$0 = photoLnSSection;
                this.$dragView = view;
                this.$dragItem = av5;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(qpb qpb) {
                invoke(qpb);
                return Unit.INSTANCE;
            }

            public final void invoke(qpb qpb) {
                Intrinsics.checkNotNullParameter(qpb, "shadowBuilder");
                s6o.a();
                kg8.e("PhotoLnSSection", "[startDragging] onStarted", null);
                PhotoLnSSection photoLnSSection = this.this$0;
                View view = this.$dragView;
                av5 av5 = this.$dragItem;
                if (!photoLnSSection.n) {
                    photoLnSSection.n = true;
                    float f = av5.c;
                    Lazy lazy = photoLnSSection.h;
                    float floatValue = f > ((Number) lazy.getValue()).floatValue() ? ((Number) lazy.getValue()).floatValue() / f : 0.9f;
                    PointF pointF = av5.g;
                    float f2 = pointF.x;
                    PointF pointF2 = av5.f;
                    float f3 = f2 - pointF2.x;
                    float f4 = pointF.y - pointF2.y;
                    kg8.i("PhotoLnSSection", new pzf(floatValue, f), 2);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    ofFloat.setDuration(350L);
                    ofFloat.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f));
                    ofFloat.addUpdateListener(new rxf(floatValue, av5, f3, f4, qpb, view, photoLnSSection));
                    Intrinsics.checkNotNull(ofFloat);
                    ofFloat.addListener(new rzf());
                    ofFloat.start();
                    photoLnSSection.p = ofFloat;
                    return;
                }
                kg8.K("PhotoLnSSection", "[startDragAnimator], isDragging!", null);
            }
        }

        /* compiled from: PhotoLnSSection.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function1<qpb, Unit> {
            final /* synthetic */ View $dragView;
            final /* synthetic */ PhotoLnSSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(PhotoLnSSection photoLnSSection, View view) {
                super(1);
                this.this$0 = photoLnSSection;
                this.$dragView = view;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(qpb qpb) {
                invoke(qpb);
                return Unit.INSTANCE;
            }

            public final void invoke(qpb qpb) {
                Intrinsics.checkNotNullParameter(qpb, "shadowBuilder");
                PhotoLnSSection photoLnSSection = this.this$0;
                View view = this.$dragView;
                int i = PhotoLnSSection.F;
                photoLnSSection.getClass();
                kg8.e("PhotoLnSSection", "[startDropAnimator]", null);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.addUpdateListener(new qxf(qpb.c, qpb, view, qpb.f.getWidth(), qpb.f.getHeight()));
                ofFloat.start();
                photoLnSSection.q = ofFloat;
                PhotoLnSSection photoLnSSection2 = this.this$0;
                if (photoLnSSection2.o) {
                    photoLnSSection2.o = false;
                    PhotoLnSSection.b0(photoLnSSection2);
                }
            }
        }

        /* compiled from: PhotoLnSSection.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ View $dragView;
            final /* synthetic */ PhotoLnSSection this$0;

            /* compiled from: PhotoLnSSection.kt */
            /* renamed from: com.oplus.aiunit.vision.szf$a$e$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0469a extends Lambda implements Function0<String> {
                final /* synthetic */ boolean $it;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0469a(boolean z) {
                    super(0);
                    this.$it = z;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[startDragging] onEnded, drag result = " + this.$it;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(View view, PhotoLnSSection photoLnSSection) {
                super(1);
                this.$dragView = view;
                this.this$0 = photoLnSSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                kg8.i("PhotoLnSSection", new C0469a(z), 2);
                this.$dragView.setOnDragListener(null);
                PhotoLnSSection photoLnSSection = this.this$0;
                photoLnSSection.n = false;
                if (z) {
                    photoLnSSection.h0("drag finish");
                    this.this$0.g0().m("drag2", this.this$0.d0().a());
                    return;
                }
                photoLnSSection.d0().f11328a.f();
                this.this$0.l0();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoLnSSection photoLnSSection, cv5 cv5, PointF pointF) {
            super(1);
            this.this$0 = photoLnSSection;
            this.$dragOpts = cv5;
            this.$touchPoint = pointF;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(av5 av5) {
            invoke(av5);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
        public final void invoke(av5 av5) {
            Unit unit;
            Intrinsics.checkNotNullParameter(av5, "dragItem");
            kg8.i("PhotoLnSSection", new C0468a(av5, this.this$0), 2);
            View view = this.this$0.v;
            th = 0;
            View rootView = view != null ? view.getRootView() : th;
            if (rootView != null) {
                com.oplus.gallery.photo_page.viewmodel.liftandshift.b K = this.this$0.D().K();
                b bVar = new b(this.$dragOpts, this.this$0, this.$touchPoint, av5);
                c cVar = new c(this.this$0, rootView, av5);
                d dVar = new d(this.this$0, rootView);
                e eVar = new e(rootView, this.this$0);
                K.getClass();
                Intrinsics.checkNotNullParameter(rootView, "view");
                Intrinsics.checkNotNullParameter(av5, "dragItem");
                Intrinsics.checkNotNullParameter(bVar, "onPrepare");
                Intrinsics.checkNotNullParameter(cVar, "onStarted");
                Intrinsics.checkNotNullParameter(dVar, "onDrop");
                Intrinsics.checkNotNullParameter(eVar, "onEnded");
                Context applicationContext = K.c.getContext().getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                AutoCloseable a2 = galleryApplication != null ? galleryApplication.a(v8a.class) : th;
                try {
                    v8a v8a = (v8a) a2;
                    if (v8a != null) {
                        qpb qpb = new qpb(av5.f2101a, av5.e, av5.b);
                        qpb.g = new rw2(bVar, qpb);
                        v8a.N7(rootView, av5.f2101a.getWidth(), qpb, new f7n(CollectionsKt.listOf(av5.h), new i2g(av5)), new j2g(K, cVar, qpb), new k2g(dVar, qpb), new l2g(K, eVar));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = th;
                    }
                    if (unit == null) {
                        kg8.l("PhotoLnSViewModel", 3, "[startLnSDragAndDrop] dragAndDropAbility is null, prepare to drag failed!", th);
                    }
                    Unit unit2 = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }

        /* compiled from: PhotoLnSSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function1<qpb, Unit> {
            final /* synthetic */ av5 $dragItem;
            final /* synthetic */ cv5 $dragOpts;
            final /* synthetic */ PointF $touchPoint;
            final /* synthetic */ PhotoLnSSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(cv5 cv5, PhotoLnSSection photoLnSSection, PointF pointF, av5 av5) {
                super(1);
                this.$dragOpts = cv5;
                this.this$0 = photoLnSSection;
                this.$touchPoint = pointF;
                this.$dragItem = av5;
            }

            public final void invoke(qpb qpb) {
                PointF pointF;
                Intrinsics.checkNotNullParameter(qpb, "shadowBuilder");
                kg8.e("PhotoLnSSection", "[startDragging] onPrepare", null);
                arb.a((rqb) ((i4b) this.$dragOpts).f5342a);
                PhotoLnSSection photoLnSSection = this.this$0;
                PointF pointF2 = this.$touchPoint;
                av5 av5 = this.$dragItem;
                int i = PhotoLnSSection.F;
                jxf jxf = photoLnSSection.f0().h;
                if (jxf != null && (pointF = jxf.r) != null) {
                    av5.getClass();
                    Intrinsics.checkNotNullParameter(pointF, "<set-?>");
                    av5.g = pointF;
                    qpb.getClass();
                    RectF rectF = av5.d;
                    Intrinsics.checkNotNullParameter(rectF, "bitmapPositionOnScreen");
                    Intrinsics.checkNotNullParameter(pointF2, "downPos");
                    Intrinsics.checkNotNullParameter(pointF, "movePos");
                    float f = pointF.x - pointF2.x;
                    float f2 = pointF.y - pointF2.y;
                    qpb.e = new SizeF(Math.abs(f) + rectF.width(), Math.abs(f2) + rectF.height());
                    RectF rectF2 = new RectF(rectF.left + f, rectF.top + f2, rectF.right + f, rectF.bottom + f2);
                    RectF rectF3 = new RectF(rectF);
                    rectF3.union(rectF2);
                    float f3 = pointF.x;
                    float f4 = rectF3.left;
                    qpb.j = f3 - f4;
                    float f5 = pointF.y;
                    float f6 = rectF3.top;
                    qpb.k = f5 - f6;
                    qpb.h = pointF2.x - f4;
                    qpb.i = pointF2.y - f6;
                }
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(qpb qpb) {
                invoke(qpb);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public szf(PhotoLnSSection photoLnSSection, tkb tkb, PointF pointF, cv5 cv5) {
        super(1);
        this.this$0 = photoLnSSection;
        this.$launchParams = tkb;
        this.$touchPoint = pointF;
        this.$dragOpts = cv5;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(isb isb) {
        invoke(isb);
        return Unit.INSTANCE;
    }

    public final void invoke(isb isb) {
        Intrinsics.checkNotNullParameter(isb, "frameExtractor");
        b K = this.this$0.D().K();
        Matrix matrix = this.$launchParams.f10391a;
        PointF pointF = this.$touchPoint;
        List list = CollectionsKt.toList(this.this$0.d0().f11328a.f);
        a aVar = new a(this.this$0, this.$dragOpts, this.$touchPoint);
        K.getClass();
        Intrinsics.checkNotNullParameter(isb, "viewFrameExtractor");
        Intrinsics.checkNotNullParameter(matrix, "imageMatrix");
        Intrinsics.checkNotNullParameter(pointF, "touchPointF");
        Intrinsics.checkNotNullParameter(list, "selectedSubIndexes");
        Intrinsics.checkNotNullParameter(aVar, "onFinished");
        if (Intrinsics.areEqual(K.t.getValue(), Boolean.TRUE)) {
            kg8.G(3, "PhotoLnSViewModel", "[prepareDragAndDrop] repeat to drag, is dragging now!");
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(K, Dispatchers.getIO(), null, new b2g(K, list, isb, matrix, pointF, aVar, null), 2, null);
        }
    }
}
