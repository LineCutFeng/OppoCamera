package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.view.animation.PathInterpolator;
import androidx.lifecycle.LifecycleKt;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.tfj;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.d;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class n extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* compiled from: PhotoPagerSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection$doCreateGalleryPhotoMotionCallback$13$1", f = "PhotoPagerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PhotoPagerSection.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.photopagersection.n$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0850a extends Lambda implements Function0<String> {
            public static final C0850a INSTANCE = new C0850a();

            public C0850a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "PhotoPagerSection.onScaleRotateBegin.setAction";
            }
        }

        /* compiled from: PhotoPagerSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                CpuFrequencyManager.a(CpuFrequencyManager.Action.TOUCH_BOOST, 500);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qi8.c(C0850a.INSTANCE, b.INSTANCE);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n(PhotoPagerSection photoPagerSection) {
        super(1);
        this.this$0 = photoPagerSection;
    }

    public final void invoke(int i) {
        String str;
        ly8 e;
        Function0<Float> function0;
        PhotoPager photoPager = null;
        sum.a("[onNotifyScaleRotateBegin] changeImmersionInteractive. slot:", i, "PhotoPagerSection", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(this.this$0.f13946a.d()), tfj.h(Dispatchers.INSTANCE), null, new a(null), 2, null);
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        PhotoItemViewData f = e7j.f(photoPagerSection.D().H());
        if (f != null && (str = f.c) != null) {
            Pair<String, Float> pair = photoPagerSection.W;
            if (!Intrinsics.areEqual(pair != null ? pair.getFirst() : null, str)) {
                PhotoPager photoPager2 = photoPagerSection.d;
                if (photoPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                } else {
                    photoPager = photoPager2;
                }
                d k = photoPager.k(i);
                if (k != null && (e = k.e()) != null && (function0 = e.d) != null) {
                    photoPagerSection.W = new Pair<>(str, Float.valueOf(Float.valueOf(function0.invoke().floatValue()).floatValue()));
                }
            }
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
