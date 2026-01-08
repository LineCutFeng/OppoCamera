package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.ColorRes;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.eng;
import com.oplus.aiunit.vision.hzg;
import com.oplus.aiunit.vision.r1m;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.gallery.photopager.d;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PreviewMaskContract.kt */
@SourceDebugExtension({"SMAP\nPreviewMaskContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewMaskContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/preview/PreviewMaskContract\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,682:1\n1#2:683\n260#3:684\n260#3:685\n260#3:686\n262#3,2:687\n*S KotlinDebug\n*F\n+ 1 PreviewMaskContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/preview/PreviewMaskContract\n*L\n330#1:684\n341#1:685\n356#1:686\n391#1:687,2\n*E\n"})
/* loaded from: classes9.dex */
public final class xth extends cu4<hzg.a> {
    public final ImageView c;
    public final a d;
    public final Function0<Integer> e;
    public Drawable i;
    public boolean l;
    public boolean m;
    public Runnable n;
    public Job q;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int j = -1;
    public com.oplus.gallery.photo_page.viewmodel.pagemanagement.a k = a.h.b;
    public final Lazy o = LazyKt.lazy(euh.INSTANCE);
    public final b p = new b();
    public final buh r = new buh(this);
    public final tt3 s = new tt3(this, 1);
    public final dm2 t = new dm2(this, 2);

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a(int i);

        void b(b bVar);

        void c(int i, q qVar);

        void d(int i, c cVar);

        Drawable e(String str);

        d.c f(int i);

        void g(b bVar);

        MutableStateFlow h();

        void i(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar);
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public final class b implements d.AbstractC0976d {

        /* compiled from: PreviewMaskContract.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ d.c $newRenderingStatus;
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, d.c cVar) {
                super(0);
                this.$position = i;
                this.$newRenderingStatus = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onRenderingStatusChanged] position=" + this.$position + ", renderingStatus=" + this.$newRenderingStatus;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // com.oplus.gallery.photopager.d.AbstractC0976d
        public final void r(int i, Object obj, d.c cVar, d.c cVar2) {
            Intrinsics.checkNotNullParameter(cVar, "oldRenderingStatus");
            Intrinsics.checkNotNullParameter(cVar2, "newRenderingStatus");
            xth xth = xth.this;
            int i2 = xth.j;
            if (i == i2 && xth.p(i2)) {
                kg8.i("PreviewMaskContract", new a(i, cVar2), 2);
                xth.s(false);
            }
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public float f12264a = Float.NaN;
        public Size b = new Size(0, 0);
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isFocusContentRenderingReady]: default return true.";
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.thumblinesection.preview.PreviewMaskContract$onContract$1", f = "PreviewMaskContract.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ xth this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(xth xth, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = xth;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow h = this.this$0.d.h();
                buh buh = this.this$0.r;
                this.label = 1;
                if (u38.b(h, buh, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ xth this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(xth xth) {
            super(0);
            this.this$0 = xth;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearPreviewMask] ignore, not presenting, target=" + this.this$0.j + ", isThumbLineScrolling=" + this.this$0.o();
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ xth this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(xth xth) {
            super(0);
            this.this$0 = xth;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearPreviewMask] force, target=" + this.this$0.j;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ xth this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(xth xth) {
            super(0);
            this.this$0 = xth;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearPreviewMask] ignore, isThumbLineScrolling, target=" + this.this$0.j;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isTargetNotEqualsFocusPosition;
        final /* synthetic */ xth this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(xth xth, boolean z) {
            super(0);
            this.this$0 = xth;
            this.$isTargetNotEqualsFocusPosition = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearPreviewMask] ignore, no content, target=" + this.this$0.j + " , isTargetRenderingReady : " + this.this$0.n() + " , isTargetNotEqualsFocusPosition : " + this.$isTargetNotEqualsFocusPosition;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ int $focusPosition;
        final /* synthetic */ xth this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i, xth xth) {
            super(0);
            this.$focusPosition = i;
            this.this$0 = xth;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearPreviewMask] ignore, focus not equals target, focus=" + this.$focusPosition + ", target=" + this.this$0.j;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ xth this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(xth xth) {
            super(0);
            this.this$0 = xth;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearPreviewMask] ignore, isTargetRenderingNotReady, target=" + this.this$0.j;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ xth this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(xth xth) {
            super(0);
            this.this$0 = xth;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearPreviewMask] disappear, target=" + this.this$0.j;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.pagemanagement.a $operation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar) {
            super(0);
            this.$operation = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updatePhotoFreezeStatus] operation=" + this.$operation;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updatePreviewMaskContent] setup, drawable, position=" + this.$position;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updatePreviewMaskContent] ignore, loading, position=" + this.$position;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updatePreviewMaskContent] delay, last not loaded, position=" + this.$position;
        }
    }

    /* compiled from: PreviewMaskContract.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ int $position;
        final /* synthetic */ xth this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(xth xth, int i) {
            super(1);
            this.this$0 = xth;
            this.$position = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            this.this$0.q(this.$position, drawable);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xth(ImageView imageView, PhotoThumbLineSection.f fVar, @ColorRes vzg vzg) {
        super("contract_id_photo_preview");
        Intrinsics.checkNotNullParameter("contract_id_photo_preview", "id");
        Intrinsics.checkNotNullParameter(imageView, "previewMaskView");
        Intrinsics.checkNotNullParameter(fVar, "thumbLinePreviewMaskCollaborator");
        Intrinsics.checkNotNullParameter(vzg, "photoPageBackgroundGetter");
        this.c = imageView;
        this.d = fVar;
        this.e = vzg;
    }

    public static boolean p(int i2) {
        if (i2 != -1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final List<String> b() {
        return CollectionsKt.listOf((Object[]) new String[]{"contract_id_thumb_line", "contract_id_photo_pager"});
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void d() {
        this.d.g(this.p);
        this.q = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain().getImmediate(), null, new e(this, null), 2, null);
        this.c.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.wth
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                xth xth = xth.this;
                Intrinsics.checkNotNullParameter(xth, "this$0");
                int action = motionEvent.getAction();
                if (action == 0) {
                    xth.h(hzg.b.g.f5296a);
                } else if (action == 2) {
                    xth.getClass();
                    kg8.i("PreviewMaskContract", new fuh(xth), 2);
                    if (xth.l() && !xth.m() && !xth.o()) {
                        xth.s(true);
                    }
                }
                return true;
            }
        });
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void e(hzg.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, NotificationCompat.CATEGORY_EVENT);
        kg8.i("PreviewMaskContract", new cuh(bVar), 2);
        if (bVar instanceof hzg.b.C0242b) {
            hzg.b.C0242b bVar2 = (hzg.b.C0242b) bVar;
            int i2 = bVar2.f5291a;
            Drawable e2 = this.d.e(bVar2.b);
            if (e2 == null) {
                kg8.P("PreviewMaskContract", null, duh.INSTANCE, 2);
                return;
            }
            this.l = false;
            r(e2, true, false, bVar2.f5291a);
        } else if (bVar instanceof hzg.b.e) {
            this.l = true;
            r(null, true, true, ((hzg.b.e) bVar).b);
        } else if (bVar instanceof hzg.b.f) {
            this.j = ((hzg.b.f) bVar).f5295a;
        } else if (bVar instanceof hzg.b.d) {
            this.l = false;
            s(false);
        } else if (bVar instanceof hzg.b.a) {
            if (!this.l && !m()) {
                r(null, false, true, ((hzg.b.a) bVar).b);
            }
        } else if ((bVar instanceof hzg.b.h) && Intrinsics.areEqual(((hzg.b.h) bVar).f5297a, "contract_id_thumb_line")) {
            this.l = false;
            s(false);
        }
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void g() {
        this.d.b(this.p);
        Job job = this.q;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.q = null;
        this.c.setOnTouchListener(null);
    }

    public final void j() {
        boolean z;
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar;
        w(-1, null);
        if (this.c.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            aVar = a.e.b.c(a.f.b);
        } else {
            aVar = a.h.b;
        }
        u(aVar);
        this.m = false;
    }

    public final c k() {
        return (c) this.o.getValue();
    }

    public final boolean l() {
        r1m.d dVar;
        int i2;
        lu4<CS> lu4 = this.b;
        r1m.d dVar2 = null;
        if (lu4 != 0) {
            dVar = (r1m.d) lu4.a("contract_id_thumb_line");
        } else {
            dVar = null;
        }
        int i3 = -1;
        if (dVar != null) {
            i2 = dVar.f9245a;
        } else {
            i2 = -1;
        }
        if (p(i2)) {
            lu4<CS> lu42 = this.b;
            if (lu42 != 0) {
                dVar2 = (r1m.d) lu42.a("contract_id_thumb_line");
            }
            if (dVar2 != null) {
                i3 = dVar2.f9245a;
            }
            d.c f2 = this.d.f(i3);
            if (f2.a(d.c.b.b) || f2.a(d.c.C0975d.b)) {
                return true;
            }
            return false;
        }
        kg8.i("PreviewMaskContract", d.INSTANCE, 2);
        return true;
    }

    public final boolean m() {
        eng.a aVar;
        lu4<CS> lu4 = this.b;
        if (lu4 != 0) {
            aVar = (eng.a) lu4.a("contract_id_photo_pager");
        } else {
            aVar = null;
        }
        if (aVar == null || aVar.d == 0) {
            return false;
        }
        return true;
    }

    public final boolean n() {
        if (p(this.j)) {
            d.c f2 = this.d.f(this.j);
            if (!f2.a(d.c.b.b) && !f2.a(d.c.C0975d.b)) {
                return false;
            }
        }
        return true;
    }

    public final boolean o() {
        r1m.d dVar;
        lu4<CS> lu4 = this.b;
        if (lu4 != 0) {
            dVar = (r1m.d) lu4.a("contract_id_thumb_line");
        } else {
            dVar = null;
        }
        if (dVar == null || dVar.c == 0) {
            return false;
        }
        return true;
    }

    public final void q(int i2, Drawable drawable) {
        ImageView.ScaleType scaleType;
        float f2;
        int i3 = this.f;
        a aVar = this.d;
        if (i2 != i3) {
            aVar.a(i2);
            return;
        }
        if (drawable != null || i2 == -1) {
            t();
            ImageView imageView = this.c;
            imageView.getRootView().postOnAnimationDelayed(this.s, 2000);
            imageView.getRootView().postOnAnimationDelayed(this.t, 1000);
            imageView.setBackgroundResource(this.e.invoke().intValue());
            imageView.setImageDrawable(drawable);
            c k2 = k();
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (!(width == k2.b.getWidth() && height == k2.b.getHeight())) {
                k2.b = new Size(width, height);
            }
            k().f12264a = Float.NaN;
            aVar.d(i2, k());
            if (Float.isNaN(k().f12264a)) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            } else {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            }
            imageView.setScaleType(scaleType);
            c k3 = k();
            float f3 = 1.0f;
            if (Float.isNaN(k3.f12264a)) {
                f2 = 1.0f;
            } else {
                f2 = k3.f12264a;
            }
            imageView.setScaleX(f2);
            c k4 = k();
            if (!Float.isNaN(k4.f12264a)) {
                f3 = k4.f12264a;
            }
            imageView.setScaleY(f3);
            int i4 = this.h;
            if (i4 != i2) {
                aVar.a(i4);
            }
            this.h = i2;
            this.i = drawable;
        }
        this.f = -1;
        if (p(this.g)) {
            int i5 = this.g;
            this.g = -1;
            v(i5, null);
            return;
        }
        s(false);
    }

    public final void r(Drawable drawable, boolean z, boolean z2, int i2) {
        boolean z3;
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar;
        if (!o() || this.j == i2) {
            z3 = true;
        } else {
            z3 = false;
        }
        kg8.i("PreviewMaskContract", new guh(z, this, i2, z3), 2);
        if (z || !z3) {
            w(i2, drawable);
            if (z2) {
                boolean z4 = this.l;
                a.b bVar = a.b.b;
                a.d dVar = a.d.b;
                a.i iVar = a.i.b;
                if (z4) {
                    aVar = iVar.b(a.g.b).b(dVar).b(bVar);
                } else {
                    aVar = iVar.b(dVar).b(bVar);
                }
            } else {
                aVar = a.h.b;
            }
            u(aVar);
            this.m = true;
        }
    }

    public final void s(boolean z) {
        r1m.d dVar;
        int i2;
        boolean z2;
        boolean z3 = this.m;
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar = a.h.b;
        if (!z3) {
            kg8.i("PreviewMaskContract", new f(this), 2);
            if (o()) {
                aVar = a.i.b.b(a.d.b).b(a.b.b);
            }
            u(aVar);
        } else if (z) {
            kg8.i("PreviewMaskContract", new g(this), 2);
            j();
        } else if (o()) {
            kg8.i("PreviewMaskContract", new h(this), 2);
        } else {
            lu4<CS> lu4 = this.b;
            if (lu4 != 0) {
                dVar = (r1m.d) lu4.a("contract_id_thumb_line");
            } else {
                dVar = null;
            }
            if (dVar != null) {
                i2 = dVar.f9245a;
            } else {
                i2 = -1;
            }
            boolean z4 = true;
            if (!p(i2) || !p(this.j) || i2 == this.j) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (p(this.h) || (n() && !z2)) {
                a.f fVar = a.f.b;
                a.e eVar = a.e.b;
                ImageView imageView = this.c;
                if (z2) {
                    kg8.i("PreviewMaskContract", new j(i2, this), 2);
                    if (imageView.getVisibility() != 0) {
                        z4 = false;
                    }
                    if (z4) {
                        aVar = eVar.c(fVar);
                    }
                    u(aVar);
                } else if (!n()) {
                    kg8.i("PreviewMaskContract", new k(this), 2);
                    if (imageView.getVisibility() != 0) {
                        z4 = false;
                    }
                    if (z4) {
                        aVar = eVar.c(fVar);
                    }
                    u(aVar);
                } else {
                    kg8.i("PreviewMaskContract", new l(this), 2);
                    j();
                }
            } else {
                kg8.i("PreviewMaskContract", new i(this, z2), 2);
            }
        }
    }

    public final void t() {
        ImageView imageView = this.c;
        imageView.getRootView().removeCallbacks(this.s);
        imageView.getRootView().removeCallbacks(this.t);
    }

    public final void u(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar) {
        if (!Intrinsics.areEqual(this.k, aVar)) {
            kg8.i("PreviewMaskContract", new m(aVar), 2);
            this.d.i(aVar);
            this.k = aVar;
        }
    }

    public final void v(int i2, Drawable drawable) {
        int i3 = this.f;
        boolean p2 = p(i2);
        a aVar = this.d;
        if (!p2) {
            t();
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = null;
            if (p(i3)) {
                aVar.a(i3);
            }
        } else if (drawable != null) {
            this.g = -1;
            this.f = -1;
            if (p(i3)) {
                aVar.a(i3);
            }
            kg8.i("PreviewMaskContract", new n(i2), 2);
            this.f = i2;
            q(i2, drawable);
        } else {
            int i4 = this.f;
            if (i4 == i2) {
                kg8.i("PreviewMaskContract", new o(i2), 2);
            } else if (p(i4)) {
                this.g = i2;
                kg8.i("PreviewMaskContract", new p(i2), 2);
            } else {
                this.f = i2;
                this.g = -1;
                t();
                ImageView imageView = this.c;
                imageView.getRootView().postOnAnimationDelayed(this.s, 2000);
                imageView.getRootView().postOnAnimationDelayed(this.t, 1000);
                aVar.c(i2, new q(this, i2));
            }
        }
    }

    public final void w(int i2, Drawable drawable) {
        ImageView imageView = this.c;
        imageView.getRootView().removeCallbacks(this.n);
        this.n = null;
        this.j = i2;
        if (p(i2)) {
            imageView.setVisibility(0);
        } else {
            this.n = new yth(this, this.h, this.i);
            imageView.getRootView().postOnAnimationDelayed(this.n, 100);
        }
        v(i2, drawable);
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void f() {
    }
}
