package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class x5e extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ w3e $oliveBean;
    final /* synthetic */ Function4<Bitmap, Bitmap, Object, Integer, Unit> $resultCallback;
    final /* synthetic */ long $timeMs;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$processingOptimizeBitmap$1$2", f = "OliveVM.kt", i = {}, l = {1798}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nOliveVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$processingOptimizeBitmap$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,2607:1\n1#2:2608\n29#3:2609\n81#4:2610\n*S KotlinDebug\n*F\n+ 1 OliveVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveVM$processingOptimizeBitmap$1$2\n*L\n1838#1:2609\n1838#1:2610\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ j0e $coverProcessingEngine;
        final /* synthetic */ Bitmap $inputBitmap;
        final /* synthetic */ w3e $oliveBean;
        final /* synthetic */ Function4<Bitmap, Bitmap, Object, Integer, Unit> $resultCallback;
        final /* synthetic */ long $timeMs;
        int label;
        final /* synthetic */ h this$0;

        /* compiled from: OliveVM.kt */
        /* renamed from: com.oplus.aiunit.vision.x5e$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0543a extends Lambda implements Function0<String> {
            public static final C0543a INSTANCE = new C0543a();

            public C0543a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[processingOptimizeBitmap] failed, for original CoverItem is not valid.";
            }
        }

        /* compiled from: OliveVM.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ w3e $oliveBean;
            final /* synthetic */ vod $originalCoverItem;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(w3e w3e, vod vod) {
                super(0);
                this.$oliveBean = w3e;
                this.$originalCoverItem = vod;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[processingOptimizeBitmap] slidingTimeMs: " + this.$oliveBean.f + ", originalCoverItem.timeMs: " + this.$originalCoverItem.b;
            }
        }

        /* compiled from: OliveVM.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ long $requestId;
            final /* synthetic */ h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(long j, h hVar) {
                super(0);
                this.$requestId = j;
                this.this$0 = hVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[processingOptimizeBitmap] requestId!=lastRequestId,requestId = " + this.$requestId + ", lastRequestId = " + this.this$0.s + ". ignore";
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function4<? super android.graphics.Bitmap, ? super android.graphics.Bitmap, java.lang.Object, ? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, Function4<? super Bitmap, ? super Bitmap, Object, ? super Integer, Unit> function4, w3e w3e, long j, j0e j0e, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$resultCallback = function4;
            this.$oliveBean = w3e;
            this.$timeMs = j;
            this.$coverProcessingEngine = j0e;
            this.$inputBitmap = bitmap;
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(Bitmap bitmap, h hVar, Function4 function4, long j, fme fme) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Bitmap bitmap2 = fme.f4208a;
            if (bitmap2 == null) {
                bitmap2 = bitmap;
            }
            Long l = hVar.s;
            if (l != null && l.longValue() == j) {
                Context context = zt4.f13129a;
                Throwable th = null;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(c7a.class);
                } else {
                    autoCloseable = null;
                }
                c7a c7a = (c7a) autoCloseable;
                if (c7a != null) {
                    try {
                        w52.I(bitmap2, c7a.j(), "Olive processingOptimizeBitmap ini colorSpace");
                        xk4.a(bitmap2);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                            AutoCloseableKt.closeFinally(c7a, th2);
                        }
                    }
                }
                UHdrMetadataPack uHdrMetadataPack = fme.c;
                if (uHdrMetadataPack != null) {
                    th = uHdrMetadataPack.getMetadata();
                }
                function4.invoke(bitmap2, fme.b, th == 1 ? 1 : 0, fme.d);
            } else {
                kg8.c("OliveVM", 3, new c(j, hVar));
            }
            if (!Intrinsics.areEqual(bitmap2, bitmap)) {
                bitmap.recycle();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$resultCallback, this.$oliveBean, this.$timeMs, this.$coverProcessingEngine, this.$inputBitmap, continuation);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0095, code lost:
            if (r3 != false) goto L_0x0099;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
            // Method dump skipped, instructions count: 259
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x5e.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function4<? super android.graphics.Bitmap, ? super android.graphics.Bitmap, java.lang.Object, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x5e(h hVar, Function4<? super Bitmap, ? super Bitmap, Object, ? super Integer, Unit> function4, w3e w3e, long j) {
        super(1);
        this.this$0 = hVar;
        this.$resultCallback = function4;
        this.$oliveBean = w3e;
        this.$timeMs = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        if (bitmap == null) {
            this.$resultCallback.invoke(null, null, null, null);
            return;
        }
        h hVar = this.this$0;
        j0e j0e = hVar.g;
        if (j0e == null) {
            this.$resultCallback.invoke(bitmap, null, null, null);
            kg8.l("OliveVM", 3, "[processingOptimizeBitmap] engine is null", null);
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(hVar, Dispatchers.getMain(), null, new a(this.this$0, this.$resultCallback, this.$oliveBean, this.$timeMs, j0e, bitmap, null), 2, null);
    }
}
