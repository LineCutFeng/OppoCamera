package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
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

/* compiled from: TextOcrFuncFactory.kt */
/* loaded from: classes8.dex */
public final class gxl extends pl {
    public static final Set<Integer> f = SetsKt.setOf((Object[]) new Integer[]{3, 5, 6, 7, 8, 9, 10, 11, 13, 14, 16, 17, 20, 21, 22, 24, 25, 28, 29, 32, 34, 35});

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f4834a;
    public final Lazy b = LazyKt.lazy(e.INSTANCE);
    public final Lazy c = LazyKt.lazy(f.INSTANCE);
    public final Lazy d = LazyKt.lazy(new h(this));
    public boolean e;

    /* compiled from: TextOcrFuncFactory.kt */
    @SourceDebugExtension({"SMAP\nTextOcrFuncFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextOcrFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/TextOcrFuncFactory$TextOcrFuncTask\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,420:1\n29#2:421\n29#2:424\n29#2:426\n29#2:428\n29#2:430\n81#3:422\n81#3:425\n81#3:427\n81#3:429\n81#3:431\n1#4:423\n*S KotlinDebug\n*F\n+ 1 TextOcrFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/TextOcrFuncFactory$TextOcrFuncTask\n*L\n253#1:421\n293#1:424\n308#1:426\n320#1:428\n344#1:430\n253#1:422\n293#1:425\n308#1:427\n320#1:429\n344#1:431\n*E\n"})
    /* loaded from: classes8.dex */
    public final class a extends rl {
        public final qlc e;
        public final Bitmap f;
        public final String g = "TextOcrFuncTask";
        public final List<FuncItem> h;
        public final /* synthetic */ gxl i;

        /* compiled from: TextOcrFuncFactory.kt */
        /* renamed from: com.oplus.aiunit.vision.gxl$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0221a extends Lambda implements Function0<String> {
            final /* synthetic */ long $detectTime;
            final /* synthetic */ boolean $hasText;
            final /* synthetic */ o90 $ocrResult;
            final /* synthetic */ long $scanTotalTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0221a(long j, long j2, boolean z, o90 o90) {
                super(0);
                this.$scanTotalTime = j;
                this.$detectTime = j2;
                this.$hasText = z;
                this.$ocrResult = o90;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("onDetect. total:");
                sb.append(this.$scanTotalTime);
                sb.append(", detectTime:");
                sb.append(this.$detectTime);
                sb.append(", ocrTime=");
                mu7.b(this.$scanTotalTime, this.$detectTime, sb, ". hasText:");
                sb.append(this.$hasText);
                sb.append(", editable:");
                o90 o90 = this.$ocrResult;
                sb.append(o90 != null ? o90.c : null);
                return sb.toString();
            }
        }

        public a(gxl gxl, qlc qlc, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.i = gxl;
            this.e = qlc;
            this.f = bitmap;
            FuncItem.State state = FuncItem.State.UNDETECTED;
            Set<Integer> set = gxl.f;
            this.h = gxl.e(state, null);
        }

        @Override // com.oplus.aiunit.vision.s6f
        public final String a() {
            return this.g;
        }

        @Override // com.oplus.aiunit.vision.rl
        public final List<FuncItem> e() {
            return this.h;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x016b */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r8v3. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r4v9. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r4v12. Raw type applied. Possible types: T, java.lang.Object */
        /* JADX DEBUG: Type inference failed for r4v14. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r4v16. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r4v23. Raw type applied. Possible types: T, java.lang.Object */
        /* JADX DEBUG: Type inference failed for r4v25. Raw type applied. Possible types: T */
        /* JADX DEBUG: Type inference failed for r4v27. Raw type applied. Possible types: T */
        /* JADX WARN: Type inference failed for: r7v0 */
        /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable, android.util.Size] */
        /* JADX WARN: Type inference failed for: r15v2, types: [T, com.oplus.aiunit.vision.jtd] */
        /* JADX WARN: Type inference failed for: r4v21, types: [T, com.oplus.aiunit.vision.cq1, com.oplus.aiunit.vision.jtd] */
        /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r10v23, types: [com.oplus.aiunit.vision.orn] */
        /* JADX WARNING: Code restructure failed: missing block: B:71:0x0168, code lost:
            if (r9 == null) goto L_0x017e;
         */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // com.oplus.aiunit.vision.rl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.List<com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> g() {
            /*
            // Method dump skipped, instructions count: 925
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gxl.a.g():java.util.List");
        }
    }

    /* compiled from: TextOcrFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ o90 $ocrResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(o90 o90) {
            super(0);
            this.$ocrResult = o90;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getFromCache, isEditable:");
            o90 o90 = this.$ocrResult;
            Boolean bool = null;
            sb.append(o90 != null ? o90.c : null);
            sb.append(", containsText:");
            o90 o902 = this.$ocrResult;
            if (o902 != null) {
                bool = Boolean.valueOf(o902.b());
            }
            sb.append(bool);
            return sb.toString();
        }
    }

    /* compiled from: TextOcrFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSupport not text, mediaId:" + this.$mediaItem.F();
        }
    }

    /* compiled from: TextOcrFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSupport not scanned, mediaId:" + this.$mediaItem.F();
        }
    }

    /* compiled from: TextOcrFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_super_text_v2", false, 6));
        }
    }

    /* compiled from: TextOcrFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("get_translate_supported", false, 6));
        }
    }

    /* compiled from: TextOcrFuncFactory.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.factory.TextOcrFuncFactory$release$1", f = "TextOcrFuncFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ gxl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(gxl gxl, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = gxl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                gxl gxl = this.this$0;
                Set<Integer> set = gxl.f;
                ((com.oplus.gallery.business_lib.supertext.a) gxl.d.getValue()).j();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: TextOcrFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<com.oplus.gallery.business_lib.supertext.a> {
        final /* synthetic */ gxl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(gxl gxl) {
            super(0);
            this.this$0 = gxl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.business_lib.supertext.a invoke() {
            return new com.oplus.gallery.business_lib.supertext.a(gxl.d(this.this$0));
        }
    }

    public gxl(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.f4834a = photoViewModel;
    }

    public static final Context d(gxl gxl) {
        return gxl.f4834a.getContext();
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a9  */
    @Override // com.oplus.aiunit.vision.pl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> a(com.oplus.aiunit.vision.qlc r12) {
        /*
        // Method dump skipped, instructions count: 382
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gxl.a(com.oplus.aiunit.vision.qlc):java.util.List");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004f, code lost:
        if (r0 != false) goto L_0x0051;
     */
    @Override // com.oplus.aiunit.vision.pl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.rl b(android.graphics.Bitmap r7, com.oplus.aiunit.vision.qlc r8) {
        /*
            r6 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "get_super_text_v3_jump_ocr_scanner_supported"
            r1 = 0
            r2 = 6
            boolean r0 = com.oplus.aiunit.vision.bq4.e(r0, r1, r2)
            if (r0 != 0) goto L_0x0015
            goto L_0x0052
        L_0x0015:
            r2 = 32
            long r4 = r8.O(r2)
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r2 = 1
            if (r0 != 0) goto L_0x0021
            goto L_0x0051
        L_0x0021:
            com.oplus.aiunit.vision.oj5 r0 = com.oplus.aiunit.vision.oj5.o
            java.lang.String r0 = r0.e()
            if (r0 != 0) goto L_0x002a
            goto L_0x005d
        L_0x002a:
            com.oplus.aiunit.vision.fue r3 = r8.b
            if (r3 == 0) goto L_0x0033
            com.oplus.gallery.business_lib.model.data.base.MediaObject r3 = r3.f()
            goto L_0x0034
        L_0x0033:
            r3 = 0
        L_0x0034:
            int r4 = r8.G()
            if (r4 != r2) goto L_0x0052
            boolean r4 = r3 instanceof com.oplus.aiunit.vision.qwb
            if (r4 == 0) goto L_0x0052
            com.oplus.aiunit.vision.qwb r3 = (com.oplus.aiunit.vision.qwb) r3
            java.lang.String r3 = r3.w()
            if (r3 == 0) goto L_0x004e
            boolean r0 = kotlin.text.StringsKt.startsWith(r3, r0, r1)
            if (r0 != r2) goto L_0x004e
            r0 = r2
            goto L_0x004f
        L_0x004e:
            r0 = r1
        L_0x004f:
            if (r0 == 0) goto L_0x0052
        L_0x0051:
            r1 = r2
        L_0x0052:
            com.oplus.aiunit.vision.ixl r0 = new com.oplus.aiunit.vision.ixl
            r0.<init>(r1)
            java.lang.String r2 = "TextOcrFuncFactory"
            r3 = 3
            com.oplus.aiunit.vision.kg8.c(r2, r3, r0)
        L_0x005d:
            r6.e = r1
            com.oplus.aiunit.vision.gxl$a r0 = new com.oplus.aiunit.vision.gxl$a
            r0.<init>(r6, r8, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gxl.b(android.graphics.Bitmap, com.oplus.aiunit.vision.qlc):com.oplus.aiunit.vision.rl");
    }

    @Override // com.oplus.aiunit.vision.pl
    public final void c() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new g(this, null), 2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0057  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> e(com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State r7, com.oplus.aiunit.vision.o90 r8) {
        /*
            r6 = this;
            r0 = 4
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem[] r0 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem[r0]
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$n r1 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$n
            kotlin.Lazy r2 = r6.c
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0015
            r2 = r7
            goto L_0x0017
        L_0x0015:
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r2 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.UNSUPPORTED
        L_0x0017:
            r1.<init>(r2)
            r2 = 0
            r0[r2] = r1
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$i r1 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$i
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r3 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.UNSUPPORTED
            r4 = 1
            if (r7 != r3) goto L_0x0034
            if (r8 == 0) goto L_0x002e
            boolean r5 = r8.b()
            if (r5 != r4) goto L_0x002e
            r5 = r4
            goto L_0x002f
        L_0x002e:
            r5 = r2
        L_0x002f:
            if (r5 == 0) goto L_0x0034
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r5 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.SUPPORTED
            goto L_0x0035
        L_0x0034:
            r5 = r7
        L_0x0035:
            r1.<init>(r5, r8)
            r0[r4] = r1
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$m r8 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$m
            r8.<init>(r7)
            r1 = 2
            r0[r1] = r8
            r8 = 6
            java.lang.String r1 = "get_super_text_v3_jump_ocr_scanner_supported"
            boolean r8 = com.oplus.aiunit.vision.bq4.e(r1, r2, r8)
            if (r8 == 0) goto L_0x0057
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$j r8 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$j
            boolean r6 = r6.e
            if (r6 == 0) goto L_0x0053
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State r7 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem.State.SUPPORTED
        L_0x0053:
            r8.<init>(r7)
            goto L_0x005c
        L_0x0057:
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$j r8 = new com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$j
            r8.<init>(r3)
        L_0x005c:
            r6 = 3
            r0[r6] = r8
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gxl.e(com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State, com.oplus.aiunit.vision.o90):java.util.List");
    }
}
