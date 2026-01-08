package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.util.SavePdfResult;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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

/* compiled from: PhotoToPdfOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.PhotoToPdfOperation$doPdfCreator$1", f = "PhotoToPdfOperation.kt", i = {0}, l = {168}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class g1h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $pdfPath;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ i1h this$0;

    /* compiled from: PhotoToPdfOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<SavePdfResult, Integer, Unit> {
        final /* synthetic */ String $pdfPath;
        final /* synthetic */ i1h this$0;

        /* compiled from: PhotoToPdfOperation.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.PhotoToPdfOperation$doPdfCreator$1$1$1", f = "PhotoToPdfOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nPhotoToPdfOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoToPdfOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/PhotoToPdfOperation$doPdfCreator$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n1#2:252\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.g1h$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0198a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ SavePdfResult $msg;
            final /* synthetic */ String $pdfPath;
            final /* synthetic */ int $progress;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ i1h this$0;

            /* compiled from: PhotoToPdfOperation.kt */
            /* renamed from: com.oplus.aiunit.vision.g1h$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0199a extends Lambda implements Function0<String> {
                public static final C0199a INSTANCE = new C0199a();

                public C0199a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[doPdfCreator], start failed, context is null";
                }
            }

            /* compiled from: PhotoToPdfOperation.kt */
            @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.PhotoToPdfOperation$doPdfCreator$1$1$1$4", f = "PhotoToPdfOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.g1h$a$a$b */
            /* loaded from: classes8.dex */
            public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $pdfPath;
                int label;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(String str, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.$pdfPath = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.$pdfPath, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        MediaStoreScannerHelper.f(context, this.$pdfPath, -1);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* compiled from: PhotoToPdfOperation.kt */
            /* renamed from: com.oplus.aiunit.vision.g1h$a$a$c */
            /* loaded from: classes8.dex */
            public static final class c implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                public final int f4391a;
                public final /* synthetic */ i1h b;
                public final /* synthetic */ Ref.IntRef c;

                public c(int i, i1h i1h, Ref.IntRef intRef) {
                    this.b = i1h;
                    this.c = intRef;
                    this.f4391a = (9900 - i) / i1h.j.size();
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Ref.IntRef intRef = this.c;
                    int i = intRef.element + this.f4391a;
                    intRef.element = i;
                    i1h i1h = this.b;
                    if (i < 9900) {
                        h6i h6i = i1h.n;
                        if (h6i != null) {
                            h6i.o(i);
                        }
                        Handler handler = i1h.l;
                        if (handler != null) {
                            handler.postDelayed(this, 300);
                            return;
                        }
                        return;
                    }
                    h6i h6i2 = i1h.n;
                    if (h6i2 != null) {
                        h6i2.o(10000);
                    }
                    Handler handler2 = i1h.l;
                    if (handler2 != null) {
                        handler2.removeCallbacks(this);
                    }
                }
            }

            /* compiled from: PhotoToPdfOperation.kt */
            /* renamed from: com.oplus.aiunit.vision.g1h$a$a$d */
            /* loaded from: classes8.dex */
            public /* synthetic */ class d {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f4392a;

                static {
                    int[] iArr = new int[SavePdfResult.values().length];
                    try {
                        iArr[SavePdfResult.DEFAULT.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[SavePdfResult.LOADING.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[SavePdfResult.WRITE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[SavePdfResult.ERROR.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f4392a = iArr;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0198a(SavePdfResult savePdfResult, i1h i1h, int i, String str, Continuation<? super C0198a> continuation) {
                super(2, continuation);
                this.$msg = savePdfResult;
                this.this$0 = i1h;
                this.$progress = i;
                this.$pdfPath = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0198a aVar = new C0198a(this.$msg, this.this$0, this.$progress, this.$pdfPath, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Unit unit;
                Context context;
                Boolean bool;
                Boolean bool2;
                boolean z;
                Handler handler;
                h6i h6i;
                Handler handler2;
                Context context2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    int i = d.f4392a[this.$msg.ordinal()];
                    if (i == 1) {
                        i1h i1h = this.this$0;
                        Runnable runnable = i1h.m;
                        if (!(runnable == null || (handler = i1h.l) == null)) {
                            handler.removeCallbacks(runnable);
                        }
                        h6i h6i2 = this.this$0.n;
                        if (h6i2 != null) {
                            h6i2.o(this.$progress);
                        }
                        WeakReference<Context> weakReference = this.this$0.i;
                        if (weakReference == null || (context = weakReference.get()) == null) {
                            unit = null;
                        } else {
                            String str = this.$pdfPath;
                            new z5o();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(str, "filePath");
                            Intrinsics.checkNotNullParameter("application/pdf", "mimeType");
                            GalleryFileProvider.a aVar = GalleryFileProvider.Companion;
                            tt7 tt7 = new tt7(str);
                            aVar.getClass();
                            Uri b2 = GalleryFileProvider.a.b(context, tt7);
                            try {
                                Result.Companion companion = Result.Companion;
                                Boolean bool3 = (Boolean) voe.d("andes.oplus.documentsreader", "support_preview");
                                kg8.K("WpsStarter", "startDocumentsReader， supportPreview is " + bool3, null);
                                if (Intrinsics.areEqual(bool3, Boolean.TRUE)) {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setClassName("andes.oplus.documentsreader", "com.yozo.DispatchActivity");
                                    intent.addFlags(268435456);
                                    intent.setType("application/pdf");
                                    intent.putExtra("File_Path", str);
                                    intent.setFlags(1);
                                    context.startActivity(intent);
                                    z = true;
                                } else {
                                    z = false;
                                }
                                bool = Result.m99constructorimpl(Boolean.valueOf(z));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                bool = Result.m99constructorimpl(ResultKt.createFailure(th));
                            }
                            Throwable r4 = Result.m102exceptionOrNullimpl(bool);
                            if (r4 != null) {
                                kg8.o("WpsStarter", "startDocumentsReader, startActivity fail", r4);
                            }
                            Boolean bool4 = Boolean.FALSE;
                            if (Result.m105isFailureimpl(bool)) {
                                bool = bool4;
                            }
                            if (((Boolean) bool).booleanValue()) {
                                kg8.e("WpsStarter", "use DocumentsReader", null);
                            } else if (z5o.a(context, b2, "application/pdf")) {
                                kg8.e("WpsStarter", "use Wps", null);
                            } else {
                                try {
                                    Intent intent2 = new Intent("android.intent.action.VIEW");
                                    intent2.addCategory("android.intent.category.DEFAULT");
                                    intent2.addFlags(268435456);
                                    intent2.setDataAndType(b2, "application/pdf");
                                    intent2.setFlags(1);
                                    context.startActivity(intent2);
                                    bool2 = Result.m99constructorimpl(Boolean.TRUE);
                                } catch (Throwable th2) {
                                    Result.Companion companion3 = Result.Companion;
                                    bool2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                                }
                                Throwable r42 = Result.m102exceptionOrNullimpl(bool2);
                                if (r42 != null) {
                                    kg8.K("WpsStarter", "startDefault, startActivity fail", r42);
                                }
                                Boolean bool5 = Boolean.FALSE;
                                if (Result.m105isFailureimpl(bool2)) {
                                    bool2 = bool5;
                                }
                                if (((Boolean) bool2).booleanValue()) {
                                    kg8.e("WpsStarter", "use Default", null);
                                }
                            }
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null) {
                            kg8.s("MenuOperation", 3, null, C0199a.INSTANCE, 4);
                        }
                        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(this.$pdfPath, null), 2, null);
                        gxc.m(this.this$0, "result_success", null, null, false, 14);
                    } else if (i == 2) {
                        int i2 = this.$progress;
                        if (i2 <= 7000 && (h6i = this.this$0.n) != null) {
                            h6i.o(i2);
                        }
                    } else if (i == 3) {
                        Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = this.$progress;
                        this.this$0.l = new Handler(Looper.getMainLooper());
                        i1h i1h2 = this.this$0;
                        i1h2.m = new c(this.$progress, i1h2, intRef);
                        i1h i1h3 = this.this$0;
                        Runnable runnable2 = i1h3.m;
                        if (!(runnable2 == null || (handler2 = i1h3.l) == null)) {
                            Boxing.boxBoolean(handler2.postDelayed(runnable2, 300));
                        }
                    } else if (i == 4) {
                        WeakReference<Context> weakReference2 = this.this$0.i;
                        if (!(weakReference2 == null || (context2 = weakReference2.get()) == null)) {
                            Toast.makeText(context2, context2.getString(R$string.base_convert_photo_to_pdf_fail), 0).show();
                        }
                        gxc.m(this.this$0, "result_failed_unknown", null, null, false, 14);
                        this.this$0.cancel();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0198a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(i1h i1h, String str) {
            super(2);
            this.this$0 = i1h;
            this.$pdfPath = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(SavePdfResult savePdfResult, Integer num) {
            invoke(savePdfResult, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SavePdfResult savePdfResult, int i) {
            Intrinsics.checkNotNullParameter(savePdfResult, NotificationCompat.CATEGORY_MESSAGE);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new C0198a(savePdfResult, this.this$0, i, this.$pdfPath, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g1h(i1h i1h, String str, Continuation<? super g1h> continuation) {
        super(2, continuation);
        this.this$0 = i1h;
        this.$pdfPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        g1h g1h = new g1h(this.this$0, this.$pdfPath, continuation);
        g1h.L$0 = obj;
        return g1h;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x009c, code lost:
        if (((java.io.File) r11) == null) goto L_0x009e;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x001d
            if (r1 != r2) goto L_0x0015
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x009a
        L_0x0015:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x001d:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
            com.oplus.aiunit.vision.i1h r1 = r10.this$0
            com.oplus.aiunit.vision.h6i r1 = r1.n
            r4 = 0
            if (r1 == 0) goto L_0x002e
            r1.o(r4)
        L_0x002e:
            com.oplus.aiunit.vision.i1h r1 = r10.this$0
            java.lang.ref.WeakReference<android.content.Context> r1 = r1.i
            if (r1 == 0) goto L_0x003b
            java.lang.Object r1 = r1.get()
            android.content.Context r1 = (android.content.Context) r1
            goto L_0x003c
        L_0x003b:
            r1 = r3
        L_0x003c:
            boolean r5 = r1 instanceof android.app.Activity
            if (r5 == 0) goto L_0x0043
            android.app.Activity r1 = (android.app.Activity) r1
            goto L_0x0044
        L_0x0043:
            r1 = r3
        L_0x0044:
            if (r1 == 0) goto L_0x0053
            boolean r5 = r1.isFinishing()
            if (r5 != 0) goto L_0x0053
            boolean r1 = r1.isDestroyed()
            if (r1 != 0) goto L_0x0053
            r4 = r2
        L_0x0053:
            if (r4 == 0) goto L_0x005e
            com.oplus.aiunit.vision.i1h r1 = r10.this$0
            com.oplus.aiunit.vision.h6i r1 = r1.n
            if (r1 == 0) goto L_0x005e
            r1.k()
        L_0x005e:
            com.oplus.aiunit.vision.i1h r1 = r10.this$0
            com.oplus.aiunit.vision.jve r4 = new com.oplus.aiunit.vision.jve
            com.oplus.aiunit.vision.tt7 r5 = new com.oplus.aiunit.vision.tt7
            java.lang.String r6 = r10.$pdfPath
            r5.<init>(r6)
            java.io.File r5 = r5.b
            java.lang.String r6 = "getFile(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            com.oplus.aiunit.vision.i1h r6 = r10.this$0
            java.util.List<java.lang.String> r6 = r6.j
            r4.<init>(r5, r6)
            r1.o = r4
            com.oplus.aiunit.vision.i1h r1 = r10.this$0
            com.oplus.aiunit.vision.jve r4 = r1.o
            if (r4 == 0) goto L_0x009e
            com.oplus.aiunit.vision.g1h$a r5 = new com.oplus.aiunit.vision.g1h$a
            java.lang.String r6 = r10.$pdfPath
            r5.<init>(r1, r6)
            r10.L$0 = r11
            r10.label = r2
            kotlinx.coroutines.CoroutineDispatcher r11 = kotlinx.coroutines.Dispatchers.getIO()
            com.oplus.aiunit.vision.hve r1 = new com.oplus.aiunit.vision.hve
            r1.<init>(r4, r5, r3)
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r11, r1, r10)
            if (r11 != r0) goto L_0x009a
            return r0
        L_0x009a:
            java.io.File r11 = (java.io.File) r11
            if (r11 != 0) goto L_0x00b4
        L_0x009e:
            com.oplus.aiunit.vision.i1h r4 = r10.this$0
            java.lang.String r11 = "MenuOperation"
            java.lang.String r0 = "doPdfCreator: file is null"
            com.oplus.aiunit.vision.kg8.o(r11, r0, r3)
            java.lang.String r5 = "result_error_no_data"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 14
            com.oplus.aiunit.vision.gxc.m(r4, r5, r6, r7, r8, r9)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x00b4:
            com.oplus.aiunit.vision.i1h r10 = r10.this$0
            com.oplus.aiunit.vision.h6i r10 = r10.n
            if (r10 == 0) goto L_0x00bd
            r10.b()
        L_0x00bd:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g1h.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((g1h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
