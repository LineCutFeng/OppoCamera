package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.graphics.Rect;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.w42;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TileTask.kt */
@SourceDebugExtension({"SMAP\nTileTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileTask.kt\ncom/oplus/gallery/business/contentloading/loader/tile/TileTask\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,114:1\n29#2:115\n81#3:116\n*S KotlinDebug\n*F\n+ 1 TileTask.kt\ncom/oplus/gallery/business/contentloading/loader/tile/TileTask\n*L\n91#1:115\n91#1:116\n*E\n"})
/* loaded from: classes8.dex */
public final class a9m extends r42 implements ecb<Bitmap> {
    public final Context d;
    public final n7m e;
    public final fue f;
    public final w42.b g;
    public final CoroutineScope h;
    public final t5o i;
    public final n8m j;
    public qja k;

    /* compiled from: TileTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.contentloading.loader.tile.TileTask$onLoadComplete$1", f = "TileTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        int label;
        final /* synthetic */ a9m this$0;

        /* compiled from: TileTask.kt */
        /* renamed from: com.oplus.aiunit.vision.a9m$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0083a extends Lambda implements Function0<String> {
            public static final C0083a INSTANCE = new C0083a();

            public C0083a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "TileTask.onLoadComplete";
            }
        }

        /* compiled from: TileTask.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ a9m this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(a9m a9m, Bitmap bitmap) {
                super(0);
                this.this$0 = a9m;
                this.$bitmap = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                if (!(this.this$0.f9270a == 4)) {
                    n8m n8m = this.this$0.j;
                    Bitmap bitmap = this.$bitmap;
                    if (!Intrinsics.areEqual(n8m.f, bitmap)) {
                        n8m.f = bitmap;
                        Function2<? super Rect, ? super Integer, Unit> function2 = n8m.e;
                        if (function2 != null) {
                            function2.invoke(n8m.f7491a, Integer.valueOf(n8m.b));
                        }
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(a9m a9m, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = a9m;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$bitmap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qi8.c(C0083a.INSTANCE, new b(this.this$0, this.$bitmap));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a9m(Context context, qja qja, n7m n7m, fue fue, w42.b bVar, CoroutineScope coroutineScope, t5o t5o, n8m n8m) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(n7m, "tileDecoder");
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(bVar, "tileBitmapPool");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(n8m, "tileHolder");
        this.d = context;
        this.e = n7m;
        this.f = fue;
        this.g = bVar;
        this.h = coroutineScope;
        this.i = t5o;
        this.j = n8m;
        this.k = qja;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, android.graphics.Bitmap, com.oplus.aiunit.vision.cy2] */
    @Override // com.oplus.aiunit.vision.ecb
    public final Bitmap e(fcb fcb) {
        Bitmap bitmap;
        qja qja;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        th = 0;
        if (this.k == null) {
            qlc i = fwb.i(this.f, false, false);
            if (i != null) {
                intRef.element = i.F();
                sxi b = txi.b(i);
                if (b != null) {
                    Context applicationContext = this.d.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(dka.class);
                    } else {
                        autoCloseable = th;
                    }
                    dka dka = (dka) autoCloseable;
                    if (dka != null) {
                        try {
                            qja = dka.a.c(dka, b, th, 14);
                            this.k = qja;
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                                AutoCloseableKt.closeFinally(dka, th);
                            }
                        }
                    }
                }
            }
            qja = th;
            this.k = qja;
            Unit unit = Unit.INSTANCE;
        }
        qja qja2 = this.k;
        if (qja2 != null && (bitmap = (Bitmap) qi8.c(new y8m(intRef, this), new z8m(this, qja2))) != null) {
            return bitmap;
        }
        kg8.e("TileTask", "call result null, get regionDecoder fail!", th);
        return th;
    }

    @Override // com.oplus.aiunit.vision.r42
    public final void i(Bitmap bitmap) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.h, tfj.i(Dispatchers.INSTANCE), null, new a(this, bitmap, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.r42
    public final void k(Bitmap bitmap) {
        Bitmap bitmap2;
        if (bitmap != null) {
            boolean c = h01.c();
            w42.b bVar = this.g;
            if (c) {
                Gainmap h = a42.h(bitmap);
                if (h != null) {
                    bitmap2 = h.getGainmapContents();
                } else {
                    bitmap2 = null;
                }
                bVar.e(bitmap2);
                bitmap.setGainmap(null);
            }
            bVar.e(bitmap);
        }
        this.k = null;
    }

    @Override // com.oplus.aiunit.vision.r42
    public final o5o n(wd8 wd8) {
        return this.i.i(this, wd8);
    }

    @Override // com.oplus.aiunit.vision.r42
    public final String toString() {
        return super.toString() + ", " + this.e;
    }
}
