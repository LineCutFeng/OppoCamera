package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.dka;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.graphics.StyleData;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseThumbnailTask.kt */
@SourceDebugExtension({"SMAP\nBaseThumbnailTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseThumbnailTask.kt\ncom/oplus/gallery/basebiz/task/BaseThumbnailTask\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n29#2:174\n81#3:175\n1#4:176\n*S KotlinDebug\n*F\n+ 1 BaseThumbnailTask.kt\ncom/oplus/gallery/basebiz/task/BaseThumbnailTask\n*L\n143#1:174\n143#1:175\n*E\n"})
/* loaded from: classes8.dex */
public abstract class ax1 implements IThumbTask, k5a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2126a;
    public StyleData b;
    public Function1<? super Drawable, Unit> e;
    public Bitmap f;
    public Drawable g;
    public Drawable h;
    public boolean j;
    public final /* synthetic */ cy2 c = new cy2();
    public final zw1 d = new zw1(this);
    public Function1<? super ax1, Unit> i = a.INSTANCE;
    public boolean k = true;

    /* compiled from: BaseThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<ax1, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(ax1 ax1) {
            Intrinsics.checkNotNullParameter(ax1, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ax1 ax1) {
            invoke(ax1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: BaseThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadThumbnail, fail to create ResourceKey";
        }
    }

    /* compiled from: BaseThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadThumbnail, fail to load resourcing ability";
        }
    }

    /* compiled from: BaseThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLoadComplete: result is null.";
        }
    }

    /* compiled from: BaseThumbnailTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.task.BaseThumbnailTask$onLoadComplete$2", f = "BaseThumbnailTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Drawable $result;
        int label;
        final /* synthetic */ ax1 this$0;

        /* compiled from: BaseThumbnailTask.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onLoadComplete: task is canceled.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ax1 ax1, Drawable drawable, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = ax1;
            this.$result = drawable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, this.$result, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ax1 ax1 = this.this$0;
                ax1.h = this.$result;
                Function1<? super Drawable, Unit> function1 = ax1.e;
                if (function1 != null) {
                    function1.invoke(ax1.d());
                }
                ax1 ax12 = this.this$0;
                ax12.g = null;
                if (ax12.isCancelled()) {
                    kg8.c("BaseThumbnailTask", 3, a.INSTANCE);
                    return Unit.INSTANCE;
                }
                ax1 ax13 = this.this$0;
                if (ax13.j) {
                    ax13.g = ax13.d();
                    ax1 ax14 = this.this$0;
                    ax14.i.invoke(ax14);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ax1(Context context, StyleData styleData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        this.f2126a = context;
        this.b = styleData;
    }

    public void a() {
        this.c.a();
    }

    @Override // com.oplus.aiunit.vision.k5a
    public final void c(gga gga) {
        this.c.c(gga);
    }

    public final Drawable d() {
        Drawable drawable = this.h;
        if (drawable == null) {
            return this.g;
        }
        return drawable;
    }

    public final pxa<Bitmap> e(qlc qlc, StyleData styleData) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        Context applicationContext = this.f2126a.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        } else {
            autoCloseable = null;
        }
        dka dka = (dka) autoCloseable;
        if (dka != null) {
            sxi b2 = txi.b(qlc);
            if (b2 != null) {
                rxi rxi = new rxi(styleData.getInt(StyleData.KEY_THUMB_SIZE_TYPE, m6m.d(0)), 0, 0, 0.0f, null, null, null, null, this.j, false, 3582);
                if (!this.j) {
                    rxi.m = 100;
                    rxi.n = 100;
                }
                rxi.p = this.k;
                rxi.q = styleData.getBoolean(StyleData.KEY_THUMB_NEED_GAINMAP, true);
                Unit unit = Unit.INSTANCE;
                return dka.a.a(dka, b2, rxi, this, 8);
            }
            kg8.s("BaseThumbnailTask", 3, null, b.INSTANCE, 4);
        } else {
            kg8.s("BaseThumbnailTask", 3, null, c.INSTANCE, 4);
        }
        return null;
    }

    public abstract Drawable f(Bitmap bitmap);

    public abstract Bitmap g();

    public final void h(Drawable drawable) {
        if (drawable == null) {
            kg8.c("BaseThumbnailTask", 3, d.INSTANCE);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain().getImmediate(), null, new e(this, drawable, null), 2, null);
        }
    }

    public final void i() {
        this.h = null;
        w42.g(this.f);
        this.f = null;
        this.e = null;
    }

    @Override // com.oplus.aiunit.vision.k5a
    public final boolean isCancelled() {
        return this.c.isCancelled();
    }
}
