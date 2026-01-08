package com.oplus.gallery.photo_page.ui.section.immersivedecoration.component;

import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.aiunit.vision.alf;
import com.oplus.aiunit.vision.amn;
import com.oplus.aiunit.vision.blf;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.clf;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.eca;
import com.oplus.aiunit.vision.exf;
import com.oplus.aiunit.vision.j7l;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lm2;
import com.oplus.aiunit.vision.ozl;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.xkf;
import com.oplus.aiunit.vision.xs7;
import com.oplus.aiunit.vision.ykf;
import com.oplus.aiunit.vision.zkf;
import com.oplus.aiunit.vision.zrf;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.ImmersiveDecorationSection;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoCropComponent.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/immersivedecoration/component/PhotoCropComponent;", "Lcom/oplus/aiunit/vision/eca;", "Landroidx/lifecycle/LifecycleOwner;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoCropComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCropComponent.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/component/PhotoCropComponent\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 6 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 7 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,423:1\n127#2:424\n53#3:425\n55#3:429\n50#4:426\n55#4:428\n107#5:427\n46#6,3:430\n262#7,2:433\n262#7,2:435\n*S KotlinDebug\n*F\n+ 1 PhotoCropComponent.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/component/PhotoCropComponent\n*L\n74#1:424\n207#1:425\n207#1:429\n207#1:426\n207#1:428\n207#1:427\n226#1:430,3\n237#1:433,2\n258#1:435,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoCropComponent implements eca, LifecycleOwner {
    public static final COUIEaseInterpolator k = new COUIEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f14378a;
    public AppCompatTextView c;
    public ViewPropertyAnimator d;
    public DynamicVisibility e;
    public xs7 g;
    public zrf h;
    public PhotoPagerSection.f j;
    public final Lazy b = LazyKt.lazy(b.INSTANCE);
    public final ozl f = new ozl(this, 2);
    public final xkf i = new xkf(this, 0);

    /* compiled from: PhotoCropComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoCropComponent this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoCropComponent photoCropComponent) {
            super(0);
            this.this$0 = photoCropComponent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[initComponent] isComponentSupported: ");
            PhotoCropComponent photoCropComponent = this.this$0;
            COUIEaseInterpolator cOUIEaseInterpolator = PhotoCropComponent.k;
            sb.append(photoCropComponent.j());
            return sb.toString();
        }
    }

    /* compiled from: PhotoCropComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_200m_edit", false, 6));
        }
    }

    /* compiled from: PhotoCropComponent.kt */
    /* loaded from: classes9.dex */
    public static final class d implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14381a;

        public d(clf clf) {
            Intrinsics.checkNotNullParameter(clf, "function");
            this.f14381a = clf;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14381a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14381a;
        }

        public final int hashCode() {
            return this.f14381a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14381a.invoke(obj);
        }
    }

    /* compiled from: PhotoCropComponent.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ DynamicVisibility $dynamicVisibility;
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(DynamicVisibility dynamicVisibility, String str) {
            super(0);
            this.$dynamicVisibility = dynamicVisibility;
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateVisibility] visibility: " + this.$dynamicVisibility + ", reason: " + this.$reason;
        }
    }

    /* compiled from: PhotoCropComponent.kt */
    @SourceDebugExtension({"SMAP\nPhotoCropComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCropComponent.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/component/PhotoCropComponent$updateVisibility$3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,423:1\n262#2,2:424\n*S KotlinDebug\n*F\n+ 1 PhotoCropComponent.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/component/PhotoCropComponent$updateVisibility$3\n*L\n245#1:424,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ AppCompatTextView $view;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AppCompatTextView appCompatTextView) {
            super(0);
            this.$view = appCompatTextView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$view.setVisibility(0);
        }
    }

    /* compiled from: PhotoCropComponent.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function0<Unit> $onUpdated;
        final /* synthetic */ PhotoCropComponent this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(PhotoCropComponent photoCropComponent, Function0<Unit> function0) {
            super(1);
            this.this$0 = photoCropComponent;
            this.$onUpdated = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            Handler handler;
            if (!z) {
                PhotoCropComponent photoCropComponent = this.this$0;
                COUIEaseInterpolator cOUIEaseInterpolator = PhotoCropComponent.k;
                AppCompatTextView appCompatTextView = photoCropComponent.c;
                if (!(appCompatTextView == null || (handler = appCompatTextView.getHandler()) == null)) {
                    handler.postDelayed(photoCropComponent.f, 3000);
                }
                this.$onUpdated.invoke();
            }
        }
    }

    /* compiled from: PhotoCropComponent.kt */
    @SourceDebugExtension({"SMAP\nPhotoCropComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCropComponent.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/component/PhotoCropComponent$updateVisibility$5\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,423:1\n262#2,2:424\n*S KotlinDebug\n*F\n+ 1 PhotoCropComponent.kt\ncom/oplus/gallery/photo_page/ui/section/immersivedecoration/component/PhotoCropComponent$updateVisibility$5\n*L\n268#1:424,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function0<Unit> $onUpdated;
        final /* synthetic */ AppCompatTextView $view;
        final /* synthetic */ PhotoCropComponent this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AppCompatTextView appCompatTextView, PhotoCropComponent photoCropComponent, Function0<Unit> function0) {
            super(1);
            this.$view = appCompatTextView;
            this.this$0 = photoCropComponent;
            this.$onUpdated = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (!z) {
                this.$view.setVisibility(8);
                PhotoCropComponent photoCropComponent = this.this$0;
                COUIEaseInterpolator cOUIEaseInterpolator = PhotoCropComponent.k;
                photoCropComponent.g();
                this.$onUpdated.invoke();
            }
        }
    }

    public PhotoCropComponent(cla<PhotoFragment, PhotoViewModel> cla) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.f14378a = cla;
    }

    public static final void e(PhotoCropComponent photoCropComponent, PhotoPagerSection.f fVar) {
        Float f2;
        PhotoPagerSection.f fVar2 = photoCropComponent.j;
        Float f3 = null;
        if (fVar2 != null) {
            f2 = Float.valueOf(fVar2.c);
        } else {
            f2 = null;
        }
        boolean areEqual = Intrinsics.areEqual(f2, fVar.c);
        PhotoPagerSection.f fVar3 = photoCropComponent.j;
        if (fVar3 != null) {
            f3 = Float.valueOf(fVar3.d);
        }
        boolean areEqual2 = Intrinsics.areEqual(f3, fVar.d);
        if (!areEqual || !areEqual2) {
            photoCropComponent.j = fVar;
            photoCropComponent.m("slot_transform_changed");
        }
    }

    @Override // com.oplus.aiunit.vision.eca
    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        kg8.c("PhotoCropComponent", 3, new a(this));
        if (j()) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(R$id.btn_photo_crop);
            if (appCompatTextView != null) {
                appCompatTextView.setOnClickListener(new lm2(this, 2));
                this.g = new xs7(appCompatTextView, 0);
                appCompatTextView.setOnTouchListener(this.i);
                n();
            } else {
                appCompatTextView = null;
            }
            this.c = appCompatTextView;
            u38.a(e7j.b(i().H()), this, new alf(this));
            u38.a(new Flow<zrf>(i().S().f.b) { // from class: com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent$subscribeStates$$inlined$map$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Flow f14379a;

                {
                    this.f14379a = r1;
                }

                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(final FlowCollector<? super zrf> flowCollector, Continuation continuation) {
                    Object collect = this.f14379a.collect(new FlowCollector() { // from class: com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent$subscribeStates$$inlined$map$1.2
                        /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                        /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent$subscribeStates$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L_0x0013
                                r0 = r6
                                com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent$subscribeStates$$inlined$map$1$2$1 r0 = (com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent$subscribeStates$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L_0x0013
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L_0x0018
                            L_0x0013:
                                com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent$subscribeStates$$inlined$map$1$2$1 r0 = new com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent$subscribeStates$$inlined$map$1$2$1
                                r0.<init>(r4, r6)
                            L_0x0018:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L_0x0031
                                if (r2 != r3) goto L_0x0029
                                kotlin.ResultKt.throwOnFailure(r6)
                                goto L_0x0043
                            L_0x0029:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L_0x0031:
                                kotlin.ResultKt.throwOnFailure(r6)
                                com.oplus.aiunit.vision.klg r5 = (com.oplus.aiunit.vision.klg) r5
                                com.oplus.aiunit.vision.zrf r5 = r5.e
                                r0.label = r3
                                kotlinx.coroutines.flow.FlowCollector r4 = r2
                                java.lang.Object r4 = r4.emit(r5, r0)
                                if (r4 != r1) goto L_0x0043
                                return r1
                            L_0x0043:
                                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent$subscribeStates$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }, continuation);
                    if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return collect;
                    }
                    return Unit.INSTANCE;
                }
            }, this, new blf(this));
            i().S().C.observe(this, new d(new clf(this)));
        }
    }

    @Override // com.oplus.aiunit.vision.eca
    public final void b() {
        m("decoration_show_met_condition");
        l();
    }

    @Override // com.oplus.aiunit.vision.eca
    public final void c() {
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.d = null;
        g();
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.eca
    public final void d(ImmersiveDecorationSection.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "onComponentHided");
        PhotoPagerSection h2 = h();
        if (h2 != null) {
            h2.C0(new Function1<PhotoPagerSection.f, Unit>(this) { // from class: com.oplus.aiunit.vision.dlf
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PhotoPagerSection.f fVar) {
                    invoke(fVar);
                    return Unit.INSTANCE;
                }

                public final void invoke(PhotoPagerSection.f fVar) {
                    Intrinsics.checkNotNullParameter(fVar, "p0");
                    PhotoCropComponent.e((PhotoCropComponent) this.receiver, fVar);
                }
            });
        }
        this.j = null;
        o(DynamicVisibility.HIDE, "decoration_hide", aVar);
    }

    public final void f(AppCompatTextView appCompatTextView, float f2, Function0 function0, Function1 function1) {
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator animate = appCompatTextView.animate();
        animate.setDuration(200);
        animate.setInterpolator(k);
        animate.alpha(f2);
        animate.setListener(new zkf(function0, function1));
        animate.start();
        this.d = animate;
    }

    public final void g() {
        Handler handler;
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView != null && (handler = appCompatTextView.getHandler()) != null) {
            handler.removeCallbacks(this.f);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f14378a.d();
    }

    public final PhotoPagerSection h() {
        return (PhotoPagerSection) this.f14378a.w1().getSections().a(PhotoPagerSection.class);
    }

    public final PhotoViewModel i() {
        return this.f14378a.B0();
    }

    public final boolean j() {
        com.oplus.gallery.photo_page.viewmodel.menucontrol.h value;
        Set<Integer> set;
        if (((Boolean) this.b.getValue()).booleanValue() && (value = i().J().q.getValue()) != null && (set = value.c) != null && set.contains(Integer.valueOf(R$id.action_edit))) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        PhotoItemViewData f2 = e7j.f(i().H());
        if (f2 != null && !f2.n() && !f2.l() && !exf.b(f2)) {
            return f2.k();
        }
        return false;
    }

    public final void l() {
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.e value = i().S().z.getValue();
        boolean z = false;
        if (value != null && !value.f14636a) {
            z = true;
        }
        if (z && k()) {
            this.j = null;
            PhotoPagerSection h2 = h();
            if (h2 != null) {
                h2.t0(new Function1<PhotoPagerSection.f, Unit>(this) { // from class: com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent.c
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PhotoPagerSection.f fVar) {
                        invoke(fVar);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(PhotoPagerSection.f fVar) {
                        Intrinsics.checkNotNullParameter(fVar, "p0");
                        PhotoCropComponent.e((PhotoCropComponent) this.receiver, fVar);
                    }
                });
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x007e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m(java.lang.String r14) {
        /*
            r13 = this;
            boolean r0 = r13.k()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r0 = r13.h()
            r1 = 0
            if (r0 == 0) goto L_0x007f
            android.view.animation.PathInterpolator r2 = com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.X
            int r2 = r0.W()
            com.oplus.gallery.photopager.d r0 = r0.e0(r2)
            r2 = 0
            if (r0 == 0) goto L_0x0020
            com.oplus.aiunit.vision.ly8 r0 = r0.e()
            goto L_0x0021
        L_0x0020:
            r0 = r2
        L_0x0021:
            java.lang.String r3 = "PhotoPagerSection"
            if (r0 != 0) goto L_0x002b
            java.lang.String r0 = "getOrLog: [isPhotoSlotScaled] provider is null."
            com.oplus.aiunit.vision.kg8.K(r3, r0, r2)
            goto L_0x002c
        L_0x002b:
            r2 = r0
        L_0x002c:
            r0 = 1
            if (r2 != 0) goto L_0x0030
            goto L_0x0045
        L_0x0030:
            com.oplus.aiunit.vision.ky8 r2 = r2.m
            com.oplus.aiunit.vision.hkh r4 = r2.h
            float r5 = r4.e
            com.oplus.aiunit.vision.hkh r2 = r2.j
            float r6 = r2.e
            float r5 = r5 - r6
            float r5 = java.lang.Math.abs(r5)
            r6 = 1110704128(0x42340000, float:45.0)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L_0x0047
        L_0x0045:
            r5 = r1
            goto L_0x007c
        L_0x0047:
            float r5 = r2.f5123a
            float r6 = r4.f5123a
            double r7 = (double) r5
            double r5 = (double) r6
            r9 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            double r5 = r5 * r9
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x0056
            r5 = r0
            goto L_0x0057
        L_0x0056:
            r5 = r1
        L_0x0057:
            float r6 = r2.b
            float r7 = r4.b
            double r11 = (double) r6
            double r6 = (double) r7
            double r6 = r6 * r9
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 < 0) goto L_0x0064
            r6 = r0
            goto L_0x0065
        L_0x0064:
            r6 = r1
        L_0x0065:
            if (r5 != 0) goto L_0x006c
            if (r6 == 0) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            r5 = r1
            goto L_0x006d
        L_0x006c:
            r5 = r0
        L_0x006d:
            boolean r6 = com.oplus.aiunit.vision.bi8.N()
            if (r6 == 0) goto L_0x007c
            com.oplus.aiunit.vision.oog r6 = new com.oplus.aiunit.vision.oog
            r6.<init>(r5, r4, r2)
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r3, r2, r6)
        L_0x007c:
            if (r5 != r0) goto L_0x007f
            r1 = r0
        L_0x007f:
            if (r1 != 0) goto L_0x0082
            return
        L_0x0082:
            com.oplus.gallery.photo_page.ui.DynamicVisibility r0 = com.oplus.gallery.photo_page.ui.DynamicVisibility.SHOW
            com.oplus.aiunit.vision.elf r1 = com.oplus.aiunit.vision.elf.INSTANCE
            r13.o(r0, r14, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent.m(java.lang.String):void");
    }

    public final void n() {
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView != null) {
            zrf zrf = i().S().f.b.getValue().e;
            if (!Intrinsics.areEqual(this.h, zrf)) {
                this.h = zrf;
                int color = appCompatTextView.getContext().getColor(zrf.f13111a);
                int color2 = appCompatTextView.getContext().getColor(zrf.d);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(color);
                gradientDrawable.setStroke(1, color2);
                amn.b(appCompatTextView);
                appCompatTextView.setBackground(gradientDrawable);
                ShadowUtils.clearShadow(appCompatTextView);
                int color3 = appCompatTextView.getContext().getColor(zrf.b);
                amn.b(appCompatTextView);
                amn.a(color3, appCompatTextView);
                appCompatTextView.setTextColor(appCompatTextView.getContext().getColor(zrf.c));
            }
        }
    }

    public final void o(DynamicVisibility dynamicVisibility, String str, Function0<Unit> function0) {
        Handler handler;
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView == null) {
            kg8.K("PhotoCropComponent", "getOrLog: updateVisibility.cropButton is null.", null);
            appCompatTextView = null;
        }
        if (appCompatTextView != null && dynamicVisibility != this.e) {
            this.e = dynamicVisibility;
            kg8.c("PhotoCropComponent", 3, new e(dynamicVisibility, str));
            if (j7l.a(dynamicVisibility)) {
                AppCompatTextView appCompatTextView2 = this.c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setClickable(true);
                }
                if (dynamicVisibility == DynamicVisibility.SHOW_IMMEDIATELY) {
                    appCompatTextView.setAlpha(1.0f);
                    appCompatTextView.setVisibility(0);
                    AppCompatTextView appCompatTextView3 = this.c;
                    if (!(appCompatTextView3 == null || (handler = appCompatTextView3.getHandler()) == null)) {
                        handler.postDelayed(this.f, 3000);
                    }
                    function0.invoke();
                    return;
                }
                f(appCompatTextView, 1.0f, new f(appCompatTextView), new g(this, function0));
                return;
            }
            g();
            AppCompatTextView appCompatTextView4 = this.c;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setClickable(false);
            }
            if (dynamicVisibility == DynamicVisibility.HIDE_IMMEDIATELY) {
                appCompatTextView.setVisibility(8);
                appCompatTextView.setAlpha(0.0f);
                g();
                function0.invoke();
                return;
            }
            f(appCompatTextView, 0.0f, ykf.INSTANCE, new h(appCompatTextView, this, function0));
        }
    }
}
