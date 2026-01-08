package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.View;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.plg;
import com.oplus.aiunit.vision.tjf;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.ui.PhotoExitExecutor;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.m;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.n;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.o;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.p;
import kotlin.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoPageTransitionAdapter.kt */
@SourceDebugExtension({"SMAP\nPhotoPageTransitionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPageTransitionAdapter.kt\ncom/oplus/gallery/photo_page/ui/transition/adapter/PhotoPageTransitionAdapter\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,328:1\n37#2,2:329\n*S KotlinDebug\n*F\n+ 1 PhotoPageTransitionAdapter.kt\ncom/oplus/gallery/photo_page/ui/transition/adapter/PhotoPageTransitionAdapter\n*L\n160#1:329,2\n*E\n"})
/* loaded from: classes9.dex */
public final class plg extends at1 {
    public final cla<PhotoFragment, PhotoViewModel> k;
    public Function0<Rect> l;
    public evh m;

    /* compiled from: PhotoPageTransitionAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<PhotoPageManagementViewModel.FirstFrameRenderingStatus, Unit> {
        final /* synthetic */ plg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(plg plg) {
            super(1);
            this.this$0 = plg;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus) {
            invoke(firstFrameRenderingStatus);
            return Unit.INSTANCE;
        }

        public final void invoke(PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus) {
            plg plg = this.this$0;
            PhotoPageManagementViewModel.FirstFrameRenderingStatus value = plg.E().S().O.getValue();
            boolean z = value != null && (value.isThumbnailReady() || value.isContentReady());
            if (z != plg.g) {
                plg.g = z;
                paa paa = plg.f2067a;
                if (paa != null) {
                    paa.a(z);
                }
            }
        }
    }

    /* compiled from: PhotoPageTransitionAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $itemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoItemViewData photoItemViewData) {
            super(0);
            this.$itemViewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFocusPagerThumbnail] focusPagerThumbnailDrawable viewData=" + this.$itemViewData;
        }
    }

    /* compiled from: PhotoPageTransitionAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $itemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoItemViewData photoItemViewData) {
            super(0);
            this.$itemViewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFocusPagerThumbnail] currentPreviewThumbnail viewData=" + this.$itemViewData;
        }
    }

    /* compiled from: PhotoPageTransitionAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ Function1<Drawable, Unit> $callback;
        final /* synthetic */ Drawable $defaultTransitionDrawable;
        final /* synthetic */ Ref.BooleanRef $finished;
        final /* synthetic */ Runnable $timeoutCallback;
        final /* synthetic */ plg this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.drawable.Drawable, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.BooleanRef booleanRef, plg plg, Runnable runnable, Function1<? super Drawable, Unit> function1, Drawable drawable) {
            super(1);
            this.$finished = booleanRef;
            this.this$0 = plg;
            this.$timeoutCallback = runnable;
            this.$callback = function1;
            this.$defaultTransitionDrawable = drawable;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            if (!this.$finished.element) {
                plg plg = this.this$0;
                Runnable runnable = this.$timeoutCallback;
                View view = plg.k.w1().getView();
                if (view != null) {
                    view.removeCallbacks(runnable);
                }
                Function1<Drawable, Unit> function1 = this.$callback;
                if (drawable == null) {
                    drawable = this.$defaultTransitionDrawable;
                }
                function1.invoke(drawable);
            }
        }
    }

    /* compiled from: PhotoPageTransitionAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $itemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoItemViewData photoItemViewData) {
            super(0);
            this.$itemViewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFocusPagerThumbnail] load drawable timeout, show default drawable, viewData=" + this.$itemViewData;
        }
    }

    /* compiled from: PhotoPageTransitionAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFocusPagerThumbnail] focusSlot is null, show default drawable. Maybe PhotoViewModel is not initialized";
        }
    }

    /* compiled from: PhotoPageTransitionAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class g implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f8556a;

        public g(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f8556a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f8556a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f8556a;
        }

        public final int hashCode() {
            return this.f8556a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f8556a.invoke(obj);
        }
    }

    public plg(cla<PhotoFragment, PhotoViewModel> cla) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.k = cla;
        E().S().O.observe(cla.w1(), new g(new a(this)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0052  */
    @Override // com.oplus.aiunit.vision.at1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.wy4 A(android.graphics.Rect r5) {
        /*
            r4 = this;
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r4.E()
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = com.oplus.aiunit.vision.e7j.f(r0)
            java.lang.String r1 = "PhotoPageTransitionAdapter"
            r2 = 0
            if (r0 != 0) goto L_0x0017
            java.lang.String r4 = "getFocusSlotCropRect. focusView is null. skip."
            com.oplus.aiunit.vision.kg8.e(r1, r4, r2)
            return r2
        L_0x0017:
            if (r5 == 0) goto L_0x003d
            boolean r3 = r5.isEmpty()
            if (r3 != 0) goto L_0x003d
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r4 = r4.E()
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r4 = r4.H()
            r4.getClass()
            com.oplus.aiunit.vision.qlc r4 = com.oplus.gallery.photo_page.viewmodel.dataloading.j.u(r0)
            if (r4 == 0) goto L_0x003d
            int r0 = r5.width()
            int r5 = r5.height()
            com.oplus.aiunit.vision.wy4 r4 = com.oplus.aiunit.vision.vlc.a(r0, r4, r5)
            goto L_0x003e
        L_0x003d:
            r4 = r2
        L_0x003e:
            if (r4 == 0) goto L_0x0052
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "getFocusSlotCropRect. Have found cropRect from mediaItem. cropRect="
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.kg8.e(r1, r5, r2)
            goto L_0x0057
        L_0x0052:
            java.lang.String r5 = "getFocusSlotCropRect. Can't found cropRect. Use default."
            com.oplus.aiunit.vision.kg8.K(r1, r5, r2)
        L_0x0057:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.plg.A(android.graphics.Rect):com.oplus.aiunit.vision.wy4");
    }

    @Override // com.oplus.aiunit.vision.at1
    public final int B() {
        ExtraMap extraMap;
        PhotoItemViewData f2 = e7j.f(E().H());
        if (f2 == null || (extraMap = f2.k) == null) {
            return 0;
        }
        return ExtraMap.getInt$default(extraMap, "thumbRotation", 0, 2, null);
    }

    public final PhotoViewModel E() {
        return this.k.B0();
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final boolean b() {
        PhotoPageManagementViewModel.FirstFrameRenderingStatus value = E().S().O.getValue();
        if (value == null || (!value.isThumbnailReady() && !value.isContentReady())) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final boolean d() {
        PhotoInputArgumentsViewModel.c value = E().J().n.getValue();
        if (value != null) {
            return value.x;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final void e() {
        PhotoExitExecutor.b((PhotoExitExecutor) this.k.w1().j0.getValue());
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final PhotoPageTransitionManager.b h() {
        return E().S().t.getValue();
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final xx0<Rect> i() {
        xx0<Rect> value = E().S().s.getValue();
        if (value == null) {
            Rect[] rectArr = new Rect[2];
            rectArr[0] = new Rect();
            Function0<Rect> function0 = this.l;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onGetConstraintRect");
                function0 = null;
            }
            rectArr[1] = function0.invoke();
            value = new xx0<>(0, 0, CollectionsKt.listOf((Object[]) rectArr).toArray(new Rect[0]), null, null, null, null, 0.0f, 0.0f, 0, 1016);
        }
        return value;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void j() {
        PhotoPageManagementViewModel S = E().S();
        S.L(S.u(true));
        qi8.b("notifyEnterTransitionStart", new n(S));
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c2  */
    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.o6f k(android.graphics.Rect r10) {
        /*
            r9 = this;
            com.oplus.aiunit.vision.o6f r0 = new com.oplus.aiunit.vision.o6f
            r0.<init>()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = r9.E()
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r1 = com.oplus.aiunit.vision.e7j.f(r1)
            java.lang.String r2 = "previewTransition"
            r3 = 0
            if (r1 == 0) goto L_0x0031
            com.oplus.aiunit.vision.wy4 r10 = r9.A(r10)
            com.oplus.aiunit.vision.evh r1 = r9.m
            if (r1 != 0) goto L_0x0023
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L_0x0024
        L_0x0023:
            r3 = r1
        L_0x0024:
            android.graphics.drawable.Drawable r1 = r3.d()
            int r9 = r9.B()
            r0.b(r1, r10, r9)
            goto L_0x00e3
        L_0x0031:
            kotlin.jvm.internal.Ref$IntRef r1 = new kotlin.jvm.internal.Ref$IntRef
            r1.<init>()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r4 = r9.E()
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r4 = r4.S()
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.fvm> r4 = r4.S
            java.lang.Object r4 = r4.getValue()
            com.oplus.aiunit.vision.fvm r4 = (com.oplus.aiunit.vision.fvm) r4
            java.lang.String r5 = ""
            if (r4 == 0) goto L_0x0064
            android.os.Bundle r4 = r4.d
            if (r4 == 0) goto L_0x0064
            java.lang.String r6 = "cropRectKey"
            java.lang.String r6 = r4.getString(r6)
            if (r6 != 0) goto L_0x0057
            goto L_0x005b
        L_0x0057:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r5 = r6
        L_0x005b:
            java.lang.String r6 = "thumbRotation"
            int r4 = r4.getInt(r6)
            r1.element = r4
        L_0x0064:
            if (r10 == 0) goto L_0x00b2
            com.oplus.aiunit.vision.yy4 r4 = com.oplus.aiunit.vision.yy4.a.b(r5)
            int r5 = r10.width()
            int r6 = r10.height()
            int r7 = r1.element
            com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio$b r8 = com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio.Companion
            r8.getClass()
            com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio r5 = com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio.b.b(r5, r6, r7)
            java.util.List<com.oplus.aiunit.vision.wy4> r4 = r4.f12764a
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x0085:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x009f
            java.lang.Object r6 = r4.next()
            r7 = r6
            com.oplus.aiunit.vision.wy4 r7 = (com.oplus.aiunit.vision.wy4) r7
            java.lang.String r7 = r7.f11904a
            java.lang.String r8 = r5.getTypeName()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto L_0x0085
            goto L_0x00a0
        L_0x009f:
            r6 = r3
        L_0x00a0:
            com.oplus.aiunit.vision.wy4 r6 = (com.oplus.aiunit.vision.wy4) r6
            if (r6 == 0) goto L_0x00b2
            int r4 = r6.c
            int r5 = r6.d
            android.graphics.Rect r7 = r6.b
            android.graphics.Rect r4 = com.oplus.aiunit.vision.w52.o(r4, r5, r7)
            r7.set(r4)
            goto L_0x00b3
        L_0x00b2:
            r6 = r3
        L_0x00b3:
            com.oplus.aiunit.vision.qlg r4 = new com.oplus.aiunit.vision.qlg
            r4.<init>(r6, r1)
            r5 = 2
            java.lang.String r7 = "PhotoPageTransitionAdapter"
            com.oplus.aiunit.vision.kg8.i(r7, r4, r5)
            com.oplus.aiunit.vision.evh r4 = r9.m
            if (r4 != 0) goto L_0x00c6
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r4 = r3
        L_0x00c6:
            android.graphics.drawable.Drawable r2 = r4.d()
            int r1 = r1.element
            r0.b(r2, r6, r1)
            com.oplus.aiunit.vision.cla<com.oplus.gallery.photo_page.ui.PhotoFragment, com.oplus.gallery.photo_page.viewmodel.PhotoViewModel> r1 = r9.k
            java.lang.Object r1 = r1.w1()
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            androidx.lifecycle.LifecycleCoroutineScope r1 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r1)
            com.oplus.aiunit.vision.tlg r2 = new com.oplus.aiunit.vision.tlg
            r2.<init>(r9, r10, r0, r3)
            r1.launchWhenStarted(r2)
        L_0x00e3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.plg.k(android.graphics.Rect):com.oplus.aiunit.vision.o6f");
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void l() {
        PhotoPageManagementViewModel S = E().S();
        S.L(S.u(false));
        qi8.b("notifyExitTransitionStart", new p(S));
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void m(boolean z) {
        PhotoPageManagementViewModel S = E().S();
        S.M(S.u(false));
        qi8.b("notifyExitTransitionEnd", new o(z, S));
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final String n() {
        tum value = this.k.B0().J().j.getValue();
        if (value != null) {
            return value.e;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final int p() {
        cla<PhotoFragment, PhotoViewModel> cla = this.k;
        int g2 = e7j.g(cla.B0().H());
        if (g2 != -1) {
            return g2;
        }
        PhotoInputArgumentsViewModel.DataSource value = cla.B0().J().f.getValue();
        if (value != null) {
            return value.d;
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final xx0<Color> q() {
        return E().S().r.getValue();
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void s(PhotoPageTransitionManager.TransitionType transitionType, PhotoPageTransitionManager.ExitTransitionFromType exitTransitionFromType, Rect rect, Rect rect2) {
        Context context;
        Display display;
        Intrinsics.checkNotNullParameter(transitionType, "suggestingTransitionType");
        Intrinsics.checkNotNullParameter(exitTransitionFromType, "exitTransitionFromType");
        int i = 0;
        if (!(E().J().u.getValue() == null || (context = this.k.w1().getContext()) == null || (display = context.getDisplay()) == null)) {
            i = display.getRotation();
        }
        PhotoPageManagementViewModel S = E().S();
        S.getClass();
        Intrinsics.checkNotNullParameter(transitionType, "suggestingTransitionType");
        Intrinsics.checkNotNullParameter(exitTransitionFromType, "exitTransitionFromType");
        Job unused = BuildersKt__Builders_commonKt.launch$default(S, tfj.i(Dispatchers.INSTANCE), null, new zjg(S, transitionType, rect, rect2, exitTransitionFromType, i, null), 2, null);
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void t() {
        PhotoPageManagementViewModel S = E().S();
        S.getClass();
        qi8.b("notifyEnterTransitionEnd", new m(S));
        S.M(S.u(true));
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void u(float f2) {
        boolean z;
        if (((Boolean) E().L().H.getValue()).booleanValue() && !E().L().O) {
            if (f2 >= 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                PhotoMenuControlViewModel L = E().L();
                L.getClass();
                kg8.c("PhotoMenuControlViewModel", 3, g5g.INSTANCE);
                L.O = true;
                MutableStateFlow<uwc> mutableStateFlow = L.P;
                mutableStateFlow.tryEmit(mutableStateFlow.getValue().a());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.at1, com.oplus.gallery.basebiz.transition.a
    public final void v(Function1<? super Drawable, Unit> function1) {
        Drawable drawable;
        String str;
        String str2;
        PhotoItemViewData photoItemViewData;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Drawable drawable2 = (Drawable) E().S().R.getValue();
        PhotoItemViewData f2 = e7j.f(E().H());
        Object obj = null;
        if (f2 != null) {
            PhotoInputArgumentsViewModel.f value = E().J().g.getValue();
            if (value != null) {
                drawable = value.e;
            } else {
                drawable = null;
            }
            PhotoInputArgumentsViewModel.f value2 = E().J().g.getValue();
            if (value2 != null) {
                str = value2.c;
            } else {
                str = null;
            }
            tjf.c value3 = E().E().o.getValue();
            if (value3 == null || (photoItemViewData = value3.f10379a) == null) {
                str2 = null;
            } else {
                str2 = photoItemViewData.c;
            }
            tjf.c value4 = E().E().o.getValue();
            if (value4 != null) {
                obj = value4.b;
            }
            if (obj != null && !(obj instanceof ColorDrawable)) {
                kg8.i("PhotoPageTransitionAdapter", new b(f2), 2);
                function1.invoke(obj);
            } else if (drawable == null || (drawable instanceof ColorDrawable) || !Intrinsics.areEqual(str, str2)) {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                nlg nlg = new Runnable(function1, drawable2, f2) { // from class: com.oplus.aiunit.vision.nlg
                    public final /* synthetic */ Function1 b;
                    public final /* synthetic */ Drawable c;
                    public final /* synthetic */ PhotoItemViewData d;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Ref.BooleanRef booleanRef2 = Ref.BooleanRef.this;
                        Intrinsics.checkNotNullParameter(booleanRef2, "$finished");
                        Function1 function12 = this.b;
                        Intrinsics.checkNotNullParameter(function12, "$callback");
                        Drawable drawable3 = this.c;
                        Intrinsics.checkNotNullParameter(drawable3, "$defaultTransitionDrawable");
                        PhotoItemViewData photoItemViewData2 = this.d;
                        Intrinsics.checkNotNullParameter(photoItemViewData2, "$itemViewData");
                        booleanRef2.element = true;
                        kg8.i("PhotoPageTransitionAdapter", new plg.e(photoItemViewData2), 2);
                        function12.invoke(drawable3);
                    }
                };
                View view = this.k.w1().getView();
                if (view != null) {
                    view.postDelayed(nlg, 500);
                }
                tjf.t(E().E(), f2, new etk.b(3), null, new tv5(new d(booleanRef, this, nlg, function1, drawable2), f2) { // from class: com.oplus.aiunit.vision.olg
                    public final /* synthetic */ Function1 b;
                    public final /* synthetic */ PhotoItemViewData c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // com.oplus.aiunit.vision.tv5
                    public final void a(Drawable drawable3) {
                        Unit unit;
                        Intrinsics.checkNotNullParameter(plg.this, "this$0");
                        Function1 function12 = this.b;
                        Intrinsics.checkNotNullParameter(function12, "$callback");
                        PhotoItemViewData photoItemViewData2 = this.c;
                        Intrinsics.checkNotNullParameter(photoItemViewData2, "$itemViewData");
                        if (drawable3 != null) {
                            function12.invoke(drawable3);
                            kg8.i("PhotoPageTransitionAdapter", new ulg(photoItemViewData2), 2);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            function12.invoke(null);
                            kg8.i("PhotoPageTransitionAdapter", new vlg(photoItemViewData2), 2);
                        }
                    }
                }, 28);
            } else {
                kg8.i("PhotoPageTransitionAdapter", new c(f2), 2);
                function1.invoke(drawable);
            }
            obj = Unit.INSTANCE;
        }
        if (obj == null) {
            function1.invoke(drawable2);
            kg8.i("PhotoPageTransitionAdapter", f.INSTANCE, 2);
        }
    }
}
