package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.lkf;
import com.oplus.aiunit.vision.pjf;
import com.oplus.aiunit.vision.q91;
import com.oplus.aiunit.vision.tt4;
import com.oplus.aiunit.vision.vz5;
import com.oplus.aiunit.vision.xy5;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import java.lang.ref.WeakReference;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoContentLoadingViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoContentLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContentLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/contentloading/PhotoContentLoadingViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,869:1\n1#2:870\n*E\n"})
/* loaded from: classes7.dex */
public final class tjf extends lyg {
    public static final ColorDrawable u = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
    public static final Lazy<Integer> v = LazyKt.lazy(a.INSTANCE);
    public final PhotoViewModel c;
    public final Function1<Integer, qlc> d;
    public final iwh e;
    public final CoroutineScope f;
    public final CoroutineScope g;
    public final WeakReference<PhotoViewModel> m;
    public boolean n;
    public HandlerThread p;
    public Handler q;
    public e r;
    public boolean s;
    public final int h = 1024;
    public final int i = 128;
    public final Lazy j = LazyKt.lazy(new mkf(this));
    public final Lazy k = LazyKt.lazy(new wjf(this));
    public final Lazy l = LazyKt.lazy(ekf.INSTANCE);
    public final MutableLiveData<c> o = new MutableLiveData<>();
    public final Lazy t = LazyKt.lazy(new lkf(this));

    /* compiled from: PhotoContentLoadingViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoContentLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContentLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/contentloading/PhotoContentLoadingViewModel$Companion$photoTilePadding$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,869:1\n1#2:870\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Integer valueOf = Integer.valueOf(bi8.f2380a ? ((Number) ci8.f0.getValue()).intValue() : -1);
            int i = 0;
            if (!(valueOf.intValue() >= 0)) {
                valueOf = null;
            }
            if (valueOf != null) {
                i = valueOf.intValue();
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b {
        public static final int a() {
            ColorDrawable colorDrawable = tjf.u;
            return tjf.v.getValue().intValue();
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c {

        /* renamed from: a */
        public final PhotoItemViewData f10379a;
        public final Drawable b;

        public c(PhotoItemViewData photoItemViewData, Drawable drawable) {
            Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
            this.f10379a = photoItemViewData;
            this.b = drawable;
        }

        public final Drawable a() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f10379a, cVar.f10379a) && Intrinsics.areEqual(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f10379a.hashCode() * 31;
            Drawable drawable = this.b;
            if (drawable == null) {
                i = 0;
            } else {
                i = drawable.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            return "FocusThumbnail(viewData=" + this.f10379a + ", thumbnail=" + this.b + ')';
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class d implements xy5.b {

        /* renamed from: a */
        public final Function0<Handler> f10380a;

        /* compiled from: PhotoContentLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[HandlerWorkScheduler] Failed to unschedule work - handler is null";
            }
        }

        public d(lkf.a aVar) {
            this.f10380a = aVar;
        }

        @Override // com.oplus.aiunit.vision.xy5.b
        public final void a(Runnable runnable) {
            Unit unit;
            Handler invoke;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            Function0<Handler> function0 = this.f10380a;
            if (function0 == null || (invoke = function0.invoke()) == null) {
                unit = null;
            } else {
                invoke.removeCallbacks(runnable);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.s("PhotoContentLoadingViewModel", 3, null, a.INSTANCE, 4);
            }
        }

        @Override // com.oplus.aiunit.vision.xy5.b
        public final void b(vz5.f fVar) {
            Handler invoke;
            Intrinsics.checkNotNullParameter(fVar, "runnable");
            Function0<Handler> function0 = this.f10380a;
            if (function0 == null || (invoke = function0.invoke()) == null) {
                kg8.s("PhotoContentLoadingViewModel", 3, null, ujf.INSTANCE, 4);
            } else {
                invoke.post(fVar);
            }
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class e {

        /* renamed from: a */
        public final int f10381a;
        public final int b;

        public e() {
            this(-1, -1);
        }

        public final boolean equals(Object obj) {
            e eVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && this.f10381a == (eVar = (e) obj).f10381a && this.b == eVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f10381a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SpecialThumbnailLoadRequester(mediaId=");
            sb.append(this.f10381a);
            sb.append(", targetLongSize=");
            return kj1.a(sb, this.b, ')');
        }

        public e(int i, int i2) {
            this.f10381a = i;
            this.b = i2;
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public final class f implements q91.b {

        /* compiled from: PhotoContentLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function3<pjf.e, Boolean, xy5.a, Unit> {
            final /* synthetic */ q91.f $scheduleRecord;

            /* compiled from: PhotoContentLoadingViewModel.kt */
            /* renamed from: com.oplus.aiunit.vision.tjf$f$a$a */
            /* loaded from: classes7.dex */
            public /* synthetic */ class C0475a extends FunctionReferenceImpl implements Function0<Unit> {
                public C0475a(Object obj) {
                    super(0, obj, xy5.a.class, "reply", "reply()V", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    ((xy5.a) this.receiver).a();
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(q91.f fVar) {
                super(3);
                this.$scheduleRecord = fVar;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(pjf.e eVar, Boolean bool, xy5.a aVar) {
                invoke(eVar, bool.booleanValue(), aVar);
                return Unit.INSTANCE;
            }

            public final void invoke(pjf.e eVar, boolean z, xy5.a aVar) {
                Intrinsics.checkNotNullParameter(eVar, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(aVar, "taskReply");
                this.$scheduleRecord.d.invoke(new C0475a(aVar));
            }
        }

        /* compiled from: PhotoContentLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class b extends Lambda implements Function1<pjf.e, Unit> {
            final /* synthetic */ q91.f $scheduleRecord;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(q91.f fVar) {
                super(1);
                this.$scheduleRecord = fVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(pjf.e eVar) {
                invoke(eVar);
                return Unit.INSTANCE;
            }

            public final void invoke(pjf.e eVar) {
                Intrinsics.checkNotNullParameter(eVar, "it");
                this.$scheduleRecord.e.invoke();
            }
        }

        public f() {
            tjf.this = r1;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r7v8, resolved type: java.util.TreeSet<com.oplus.aiunit.vision.vz5$f<DATA extends java.lang.Comparable<? super DATA>>> */
        /* JADX DEBUG: Multi-variable search result rejected for r7v10, resolved type: java.util.TreeSet<com.oplus.aiunit.vision.vz5$f<DATA extends java.lang.Comparable<? super DATA>>> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.q91.b
        public final void a(q91.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "scheduleRecord");
            pjf pjf = (pjf) tjf.this.t.getValue();
            PhotoItemViewData photoItemViewData = fVar.f8872a;
            String str = photoItemViewData.c;
            int i = photoItemViewData.b;
            int i2 = fVar.b;
            tt4 tt4 = fVar.c;
            pjf.getClass();
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(tt4, "contentType");
            pjf.e eVar = new pjf.e(pjf, str, i, i2, tt4);
            Intrinsics.checkNotNullParameter(eVar, "taskData");
            Long l = (Long) pjf.f12320a.remove(eVar.f12323a);
            if (l != null) {
                vz5<TD> vz5 = pjf.b;
                long longValue = l.longValue();
                synchronized (vz5) {
                    if (!vz5.a(vz5.g, longValue, zz5.INSTANCE)) {
                        if (!vz5.a(vz5.h, longValue, new yz5(vz5.b))) {
                        }
                    }
                }
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r10v10, resolved type: java.util.TreeSet<com.oplus.aiunit.vision.vz5$f<DATA extends java.lang.Comparable<? super DATA>>> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.q91.b
        public final void b(q91.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "scheduleRecord");
            pjf.d dVar = new pjf.d();
            a aVar = new a(fVar);
            Intrinsics.checkNotNullParameter(aVar, "replyTask");
            dVar.f12321a = aVar;
            b bVar = new b(fVar);
            Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
            dVar.c = bVar;
            Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type com.oplus.gallery.photo_page.viewmodel.contentloading.PhotoContentLoadingRateLimiter.PhotoContentLoadingTask");
            pjf pjf = (pjf) tjf.this.t.getValue();
            PhotoItemViewData photoItemViewData = fVar.f8872a;
            String str = photoItemViewData.c;
            int i = photoItemViewData.b;
            int i2 = fVar.b;
            tt4 tt4 = fVar.c;
            pjf.getClass();
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(tt4, "contentType");
            Intrinsics.checkNotNullParameter(dVar, "task");
            pjf.e eVar = new pjf.e(pjf, str, i, i2, tt4);
            Intrinsics.checkNotNullParameter(eVar, "taskData");
            dVar.b = eVar;
            if (i == pjf.c.b && i2 == 3) {
                vz5<TD> vz5 = pjf.b;
                synchronized (vz5) {
                    kg8.c("DynamicPriorityRateLimiter", 3, d06.INSTANCE);
                    vz5.d = true;
                }
            }
            if (!pjf.e) {
                pjf.e = true;
                pjf.f.postDelayed(pjf.g, 200);
            }
            Intrinsics.checkNotNullParameter(eVar, "taskData");
            Intrinsics.checkNotNullParameter(dVar, "task");
            vz5.e eVar2 = new vz5.e(eVar);
            zy5 zy5 = new zy5(dVar, eVar);
            Intrinsics.checkNotNullParameter(zy5, "replyTask");
            eVar2.b = zy5;
            az5 az5 = new az5(dVar, eVar);
            Intrinsics.checkNotNullParameter(az5, Constants.METHOD_CALLBACK);
            eVar2.d = az5;
            bz5 bz5 = new bz5(eVar, dVar);
            Intrinsics.checkNotNullParameter(bz5, Constants.METHOD_CALLBACK);
            eVar2.f = bz5;
            cz5 cz5 = new cz5(pjf, eVar, dVar);
            Intrinsics.checkNotNullParameter(cz5, Constants.METHOD_CALLBACK);
            eVar2.e = cz5;
            pjf.f12320a.put(eVar.f12323a, Long.valueOf(eVar2.a()));
            vz5<TD> vz52 = pjf.b;
            synchronized (vz52) {
                Intrinsics.checkNotNullParameter(eVar2, "task");
                vz52.f.incrementAndGet();
                vz52.g.add(new vz5.f(eVar2, new vz5.g(eVar2, new b06(vz52))));
                vz52.c();
                eVar2.a();
            }
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ PhotoItemViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(etk etk, tt4 tt4, PhotoItemViewData photoItemViewData) {
            super(0);
            this.$sizeType = etk;
            this.$contentType = tt4;
            this.$viewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[releaseLoadedDrawable] sizeType=" + this.$sizeType + ", contentType=" + this.$contentType + ", viewData=" + this.$viewData;
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class h implements Observer, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ Function1 f10383a;

        public h(kkf kkf) {
            Intrinsics.checkNotNullParameter(kkf, "function");
            this.f10383a = kkf;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f10383a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10383a;
        }

        public final int hashCode() {
            return this.f10383a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10383a.invoke(obj);
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class i extends Lambda implements Function0<Object> {
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ tv5 $drawableCallback;
        final /* synthetic */ etb $loaderOptions;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ boolean $tryLoadFromCache;
        final /* synthetic */ PhotoItemViewData $viewData;
        final /* synthetic */ tjf this$0;

        /* compiled from: PhotoContentLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ tt4 $guessedContentType;
            final /* synthetic */ etk $sizeType;
            final /* synthetic */ PhotoItemViewData $viewData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(etk etk, tt4 tt4, PhotoItemViewData photoItemViewData) {
                super(0);
                this.$sizeType = etk;
                this.$guessedContentType = tt4;
                this.$viewData = photoItemViewData;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[startLoadContent] sizeType=" + this.$sizeType + ", contentType=" + this.$guessedContentType + ", viewData=" + this.$viewData;
            }
        }

        /* compiled from: PhotoContentLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ Drawable $drawable;
            final /* synthetic */ tv5 $drawableCallback;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(tv5 tv5, Drawable drawable) {
                super(0);
                this.$drawableCallback = tv5;
                this.$drawable = drawable;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$drawableCallback.a(this.$drawable);
            }
        }

        /* compiled from: PhotoContentLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class c extends Lambda implements Function0<Unit> {
            final /* synthetic */ tv5 $drawableCallback;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(tv5 tv5) {
                super(0);
                this.$drawableCallback = tv5;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$drawableCallback.a(null);
            }
        }

        /* compiled from: PhotoContentLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class d extends Lambda implements Function0<Unit> {
            final /* synthetic */ Drawable $drawable;
            final /* synthetic */ tv5 $drawableCallback;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(tv5 tv5, Drawable drawable) {
                super(0);
                this.$drawableCallback = tv5;
                this.$drawable = drawable;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$drawableCallback.a(this.$drawable);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(tt4 tt4, tjf tjf, PhotoItemViewData photoItemViewData, etk etk, etb etb, boolean z, tv5 tv5) {
            super(0);
            this.$contentType = tt4;
            this.this$0 = tjf;
            this.$viewData = photoItemViewData;
            this.$sizeType = etk;
            this.$loaderOptions = etb;
            this.$tryLoadFromCache = z;
            this.$drawableCallback = tv5;
        }

        public static final void invoke$lambda$1$lambda$0(etk etk, tt4 tt4, tv5 tv5, Drawable drawable) {
            Intrinsics.checkNotNullParameter(etk, "$sizeType");
            Intrinsics.checkNotNullParameter(tv5, "$drawableCallback");
            qi8.b("contentLoaded.sizeType=" + etk + ",contentType:" + tt4, new b(tv5, drawable));
        }

        public static final void invoke$lambda$3(etk etk, tt4 tt4, tv5 tv5, Drawable drawable) {
            Intrinsics.checkNotNullParameter(etk, "$sizeType");
            Intrinsics.checkNotNullParameter(tv5, "$drawableCallback");
            qi8.b("contentLoaded.sizeType=" + etk + ",contentType:" + tt4, new d(tv5, drawable));
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            if (this.$contentType == null) {
                tjf tjf = this.this$0;
                PhotoItemViewData photoItemViewData = this.$viewData;
                ColorDrawable colorDrawable = tjf.u;
                tt4 m = tjf.m(photoItemViewData);
                if (m != null) {
                    tjf tjf2 = this.this$0;
                    PhotoItemViewData photoItemViewData2 = this.$viewData;
                    etk etk = this.$sizeType;
                    etb etb = this.$loaderOptions;
                    boolean z = this.$tryLoadFromCache;
                    tt4 tt4 = this.$contentType;
                    tv5 tv5 = this.$drawableCallback;
                    kg8.c("PhotoContentLoadingViewModel", 3, new a(etk, m, photoItemViewData2));
                    tjf2.i().c(photoItemViewData2, etk, m, etb, z, new gkf(etk, tt4, tv5));
                    return m;
                }
                tjf tjf3 = this.this$0;
                PhotoItemViewData photoItemViewData3 = this.$viewData;
                etk etk2 = this.$sizeType;
                tt4 tt42 = this.$contentType;
                tv5 tv52 = this.$drawableCallback;
                kg8.G(3, "PhotoContentLoadingViewModel", "startLoadContent contentType is null for viewData=" + photoItemViewData3);
                qi8.b("contentLoaded.sizeType=" + etk2 + ",contentType:" + tt42, new c(tv52));
                return tjf3;
            }
            tjf tjf4 = this.this$0;
            ColorDrawable colorDrawable2 = tjf.u;
            ls4 i = tjf4.i();
            PhotoItemViewData photoItemViewData4 = this.$viewData;
            etk etk3 = this.$sizeType;
            tt4 tt43 = this.$contentType;
            i.c(photoItemViewData4, etk3, tt43, this.$loaderOptions, this.$tryLoadFromCache, new hkf(etk3, tt43, this.$drawableCallback));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ PhotoItemViewData $viewData;
        final /* synthetic */ tjf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(tjf tjf, PhotoItemViewData photoItemViewData, Drawable drawable) {
            super(0);
            this.this$0 = tjf;
            this.$viewData = photoItemViewData;
            this.$drawable = drawable;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryUpdateFocusThumbnail] focusSlot=" + e7j.g(this.this$0.c.H()) + ", viewData=" + this.$viewData + ", drawable=" + this.$drawable;
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ e $requester;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(e eVar) {
            super(0);
            this.$requester = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateSpecialThumbnailLoadRequester] requester: " + this.$requester;
        }
    }

    static {
        new b();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tjf(PhotoViewModel photoViewModel, d3g d3g, iwh iwh, CoroutineScope coroutineScope, CoroutineScope coroutineScope2) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(coroutineScope2, "queueWorkScope");
        this.c = photoViewModel;
        this.d = d3g;
        this.e = iwh;
        this.f = coroutineScope;
        this.g = coroutineScope2;
        this.m = new WeakReference<>(photoViewModel);
    }

    public static final void h(tjf tjf, jj5 jj5) {
        PhotoItemViewData photoItemViewData;
        boolean z;
        boolean z2;
        etb etb;
        boolean z3 = false;
        tjf.n = false;
        if (jj5 != null && (photoItemViewData = jj5.b) != null && jj5.a()) {
            PhotoViewModel photoViewModel = tjf.c;
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.a value = photoViewModel.S().T.getValue();
            if (value != null) {
                z = value.a(a.j.b);
            } else {
                z = false;
            }
            if (z) {
                tjf.n = true;
                tjf.u(photoItemViewData, null);
                return;
            }
            qi8.d("PhotoContentLoadingViewModel.startLoadContent");
            tpm tpm = new tpm(new pkf(tjf));
            int i2 = photoItemViewData.d;
            int n = tjf.n(i2);
            if (photoItemViewData.a() == PhotoItemViewData.ContentQuality.LOW) {
                z2 = true;
            } else {
                z2 = false;
            }
            PhotoInputArgumentsViewModel.c value2 = photoViewModel.J().n.getValue();
            if (value2 != null && value2.H) {
                z3 = true;
            }
            boolean o = photoViewModel.C().o(i2);
            if (!z2 || z3) {
                etb = new etb(tpm, o, 1);
            } else {
                etb = new etb(15.0f, tpm, o);
            }
            kg8.c("PhotoContentLoadingViewModel", 3, new nkf(etb));
            t(tjf, photoItemViewData, new etk.b(4, n), etb, new tv5(photoItemViewData) { // from class: com.oplus.aiunit.vision.sjf
                public final /* synthetic */ PhotoItemViewData b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.tv5
                public final void a(Drawable drawable) {
                    tjf tjf2 = tjf.this;
                    Intrinsics.checkNotNullParameter(tjf2, "this$0");
                    PhotoItemViewData photoItemViewData2 = this.b;
                    Intrinsics.checkNotNullParameter(photoItemViewData2, "$focusViewData");
                    qi8.b("PhotoContentLoadingViewModel.tryUpdateFocusThumbnail", new okf(tjf2, photoItemViewData2, drawable));
                }
            }, 16);
            qi8.g();
        }
    }

    public static /* synthetic */ void t(tjf tjf, PhotoItemViewData photoItemViewData, etk etk, etb etb, tv5 tv5, int i2) {
        if ((i2 & 8) != 0) {
            etb = null;
        }
        tjf.r(photoItemViewData, etk, null, etb, false, tv5);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new jkf(this, null), 2, null);
        this.c.S().T.observeForever(new h(new kkf(this)));
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, tfj.b(Dispatchers.INSTANCE), null, new akf(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        super.d();
        i().release();
        o().d();
    }

    public final ls4 i() {
        return (ls4) this.k.getValue();
    }

    public final MutableLiveData j() {
        return this.o;
    }

    public final tt4 m(PhotoItemViewData photoItemViewData) {
        boolean z;
        boolean z2;
        String string = photoItemViewData.k.getString("mimeType", "*/*");
        ExtraMap extraMap = photoItemViewData.k;
        String string2 = extraMap.getString("codecType", "");
        if (ExtraMap.getLong$default(photoItemViewData.k, "mediaIconType", 0, 2, null) == 10) {
            z = true;
        } else {
            z = false;
        }
        Bundle bundle = photoItemViewData.l;
        boolean z3 = bundle.getBoolean("result_key_is_fast_capture_temporary");
        long j2 = bundle.getLong("key_tag_flags");
        long j3 = bundle.getLong("key_ext_tag_flags");
        boolean z4 = bundle.getBoolean("key_shared_file", false);
        boolean d2 = xlc.d(ExtraMap.getInt$default(extraMap, "width", 0, 2, null), ExtraMap.getInt$default(extraMap, "height", 0, 2, null), ExtraMap.getLong$default(photoItemViewData.k, "fileSize", 0, 2, null));
        if (z4) {
            z2 = true;
        } else {
            z2 = false;
        }
        return p(string, string2, z, z3, j2, j3, d2, z2);
    }

    public final int n(int i2) {
        int b2 = m6m.b();
        e eVar = this.r;
        if (eVar == null || i2 != eVar.f10381a) {
            return b2;
        }
        return (eVar.b << 6) | 10;
    }

    public final d9m o() {
        return (d9m) this.j.getValue();
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        String str;
        if (this.p == null) {
            HandlerThread a2 = de3.a("PhotoContent");
            this.q = new Handler(a2.getLooper());
            this.p = a2;
        }
        PhotoInputArgumentsViewModel.DataSource value = this.c.J().f.getValue();
        if (value != null && (str = value.c) != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new ckf(this, str, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        Handler handler = this.q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.q = null;
        HandlerThread handlerThread = this.p;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.p = null;
    }

    @VisibleForTesting(otherwise = 2)
    public final tt4 p(String str, String str2, boolean z, boolean z2, long j2, long j3, boolean z3, boolean z4) {
        boolean z5;
        boolean z6;
        tt4 tt4;
        boolean z7;
        tt4 tt42;
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intrinsics.checkNotNullParameter(str2, "codecType");
        PhotoViewModel photoViewModel = this.c;
        PhotoOliveViewModel M = photoViewModel.M();
        M.getClass();
        Intrinsics.checkNotNullParameter(str, "mimeType");
        boolean z8 = true;
        if ((j2 & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) == NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!((Boolean) M.y.getValue()).booleanValue() || !z5 || !t0d.k(str)) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6) {
            tt4 p = p(str, str2, z, z2, NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS ^ j2, j3, z3, z4);
            if (j3 == -1) {
                tt42 = tt4.m.f10513a;
            } else if ((j3 & 256) == 256) {
                tt42 = tt4.b.f10502a;
            } else if ((j3 & 128) == 128) {
                tt42 = tt4.f.f10506a;
            } else {
                tt42 = tt4.m.f10513a;
            }
            tt4 = new tt4.h(p, tt42);
        } else if (Intrinsics.areEqual(str2, "video/dolby-vision") && photoViewModel.C().q()) {
            tt4 = tt4.b.f10502a;
        } else if (z2) {
            tt4 = tt4.i.f10509a;
        } else if (t0d.j(str)) {
            PhotoInputArgumentsViewModel.c value = photoViewModel.J().n.getValue();
            if (value != null) {
                z7 = value.c;
            } else {
                z7 = false;
            }
            if (!z7 || !z) {
                tt4 = nt4.a(str);
            } else {
                tt4 = tt4.k.f10511a;
            }
        } else if (z4 && t0d.n(str)) {
            tt4 = tt4.j.f10510a;
        } else if (t0d.n(str)) {
            tt4 = nt4.a(str);
        } else {
            tt4 = null;
        }
        i9f C = photoViewModel.C();
        if ((!C.t() || !ehc.i(j2, 262144)) && (!C.v() || (!ehc.i(j2, 2097152) && !ehc.i(j2, 536870912)))) {
            z8 = false;
        }
        if (z8) {
            if (Intrinsics.areEqual(tt4, tt4.l.f10512a)) {
                tt4 = tt4.e.f10505a;
            } else if (Intrinsics.areEqual(tt4, tt4.k.f10511a)) {
                tt4 = tt4.d.f10504a;
            } else if (Intrinsics.areEqual(tt4, tt4.g.f10507a)) {
                tt4 = tt4.c.f10503a;
            }
        }
        if (!z3) {
            return tt4;
        }
        if (Intrinsics.areEqual(tt4, tt4.l.f10512a)) {
            kg8.c("PhotoContentLoadingViewModel", 3, xjf.INSTANCE);
            return tt4.g.f10507a;
        } else if (!Intrinsics.areEqual(tt4, tt4.e.f10505a)) {
            return tt4;
        } else {
            kg8.c("PhotoContentLoadingViewModel", 3, yjf.INSTANCE);
            return tt4.c.f10503a;
        }
    }

    @UiThread
    public final void q(PhotoItemViewData photoItemViewData, etk etk) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(etk, "sizeType");
        tt4 m = m(photoItemViewData);
        if (m != null) {
            kg8.c("PhotoContentLoadingViewModel", 3, new g(etk, m, photoItemViewData));
            i().a(photoItemViewData, etk.b(), m);
        }
    }

    @SuppressLint({"VisibleForTests"})
    @UiThread
    public final void r(PhotoItemViewData photoItemViewData, etk etk, tt4 tt4, etb etb, boolean z, tv5 tv5) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(etk, "sizeType");
        Intrinsics.checkNotNullParameter(tv5, "drawableCallback");
        qi8.b("loadContent.sizeType=" + etk + ",contentType:" + tt4, new i(tt4, this, photoItemViewData, etk, etb, z, tv5));
    }

    public final void u(PhotoItemViewData photoItemViewData, Drawable drawable) {
        String str;
        kg8.c("PhotoContentLoadingViewModel", 3, new j(this, photoItemViewData, drawable));
        String str2 = photoItemViewData.c;
        PhotoItemViewData f2 = e7j.f(this.c.H());
        if (f2 != null) {
            str = f2.c;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str2, str)) {
            q(photoItemViewData, new etk.b(4));
        } else if (drawable == null) {
            ColorDrawable colorDrawable = u;
            colorDrawable.setBounds(0, 0, photoItemViewData.g(), photoItemViewData.c());
            v(new c(photoItemViewData, colorDrawable));
        } else {
            v(new c(photoItemViewData, drawable));
        }
    }

    public final void v(c cVar) {
        PhotoItemViewData photoItemViewData;
        PhotoItemViewData f2;
        qi8.d("PhotoContentLoadingViewModel.updateFocusThumbnail");
        MutableLiveData<c> mutableLiveData = this.o;
        c value = mutableLiveData.getValue();
        if (!(value == null || (photoItemViewData = value.f10379a) == null || (f2 = e7j.f(this.c.H())) == null)) {
            if (!Intrinsics.areEqual(photoItemViewData.c, f2.c)) {
                q(photoItemViewData, new etk.b(4));
            }
            kg8.c("PhotoContentLoadingViewModel", 3, new dkf(this, photoItemViewData, f2));
        }
        bd2.f(mutableLiveData, cVar);
        qi8.g();
    }

    public final void w(e eVar) {
        kg8.c("PhotoContentLoadingViewModel", 3, new k(eVar));
        this.r = eVar;
    }
}
