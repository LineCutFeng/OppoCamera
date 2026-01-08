package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import java.util.List;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GooglePassScanFuncFactory.kt */
/* loaded from: classes8.dex */
public final class y79 extends pl {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12441a;
    public final Lazy b = LazyKt.lazy(c.INSTANCE);
    public final Lazy c = LazyKt.lazy(new b(this));

    /* compiled from: GooglePassScanFuncFactory.kt */
    /* loaded from: classes8.dex */
    public final class a extends rl {
        public final qlc e;
        public final Bitmap f;
        public final String g = "GooglePassScanFuncTask";
        public final List<FuncItem> h = CollectionsKt.listOf(new FuncItem.f(FuncItem.State.UNDETECTED));
        public final /* synthetic */ y79 i;

        /* compiled from: GooglePassScanFuncFactory.kt */
        /* renamed from: com.oplus.aiunit.vision.y79$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0583a extends Lambda implements Function0<String> {
            public static final C0583a INSTANCE = new C0583a();

            public C0583a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onDetect .";
            }
        }

        /* compiled from: GooglePassScanFuncFactory.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ long $time;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j) {
                super(0);
                this.$time = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return gg8.a(SystemClock.elapsedRealtime(), this.$time, new StringBuilder("onDetect, real time detect cost:"));
            }
        }

        public a(y79 y79, qlc qlc, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.i = y79;
            this.e = qlc;
            this.f = bitmap;
        }

        @Override // com.oplus.aiunit.vision.s6f
        public final String a() {
            return this.g;
        }

        @Override // com.oplus.aiunit.vision.rl
        public final List<FuncItem> e() {
            return this.h;
        }

        @Override // com.oplus.aiunit.vision.rl
        public final List<FuncItem> g() {
            FuncItem.f fVar;
            C0583a aVar = C0583a.INSTANCE;
            String str = this.g;
            kg8.c(str, 3, aVar);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            jba jba = (jba) this.i.c.getValue();
            if (jba == null) {
                return CollectionsKt.emptyList();
            }
            c89 q4 = jba.q4(this.f, this.e);
            if (q4 == null) {
                return CollectionsKt.emptyList();
            }
            if (q4.f2681a != null) {
                fVar = new FuncItem.f(FuncItem.State.SUPPORTED);
            } else {
                fVar = new FuncItem.f(FuncItem.State.UNSUPPORTED);
            }
            kg8.c(str, 3, new b(elapsedRealtime));
            return CollectionsKt.listOf(fVar);
        }
    }

    /* compiled from: GooglePassScanFuncFactory.kt */
    @SourceDebugExtension({"SMAP\nGooglePassScanFuncFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GooglePassScanFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/GooglePassScanFuncFactory$googlePassScanAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,125:1\n29#2:126\n81#3:127\n*S KotlinDebug\n*F\n+ 1 GooglePassScanFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/GooglePassScanFuncFactory$googlePassScanAbility$2\n*L\n52#1:126\n52#1:127\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<jba> {
        final /* synthetic */ y79 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(y79 y79) {
            super(0);
            this.this$0 = y79;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jba invoke() {
            Context applicationContext = this.this$0.f12441a.getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(jba.class);
            }
            return (jba) autoCloseable;
        }
    }

    /* compiled from: GooglePassScanFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_google_pass_scan", false, 4));
        }
    }

    /* compiled from: GooglePassScanFuncFactory.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.factory.GooglePassScanFuncFactory$release$1", f = "GooglePassScanFuncFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ y79 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(y79 y79, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = y79;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                jba jba = (jba) this.this$0.c.getValue();
                if (jba != null) {
                    jba.close();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public y79(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12441a = context;
    }

    @Override // com.oplus.aiunit.vision.pl
    public final List<FuncItem> a(qlc qlc) {
        FuncItem.f fVar;
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        sp4.f10029a.getClass();
        if (!sp4.a(qlc)) {
            kg8.c("GooglePassScanFuncFactory", 3, z79.INSTANCE);
            fVar = new FuncItem.f(FuncItem.State.UNSUPPORTED);
        } else if (!((Boolean) this.b.getValue()).booleanValue()) {
            kg8.c("GooglePassScanFuncFactory", 3, a89.INSTANCE);
            fVar = new FuncItem.f(FuncItem.State.UNSUPPORTED);
        } else {
            long u = (qlc.u() >> 46) & 2;
            if (u == 3 || u == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                fVar = new FuncItem.f(FuncItem.State.UNSUPPORTED);
            } else if (u == 2) {
                fVar = new FuncItem.f(FuncItem.State.SUPPORTED);
            } else {
                fVar = new FuncItem.f(FuncItem.State.UNDETECTED);
            }
            kg8.c("GooglePassScanFuncFactory", 3, new b89(fVar));
        }
        return CollectionsKt.listOf(fVar);
    }

    @Override // com.oplus.aiunit.vision.pl
    public final rl b(Bitmap bitmap, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new a(this, qlc, bitmap);
    }

    @Override // com.oplus.aiunit.vision.pl
    public final void c() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new d(this, null), 2, null);
    }
}
