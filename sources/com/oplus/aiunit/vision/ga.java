package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.client.ImageInteractiveSegClient;
import com.oplus.aiunit.eraser.client.IntelligentRepeatMattingClient;
import com.oplus.aiunit.eraser.client.PasserbyRecognitionClient;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.a37;
import com.oplus.aiunit.vision.client.ImplicitWaterMaskClient;
import com.oplus.aiunit.vision.client.MaskContOurClient;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.result.picture.ImplicitWaterMaskItem;
import com.oplus.aiunit.vision.y27;
import com.oplus.gallery.foundation.util.brandconfig.ProductBrand;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AIEliminateEngine.kt */
/* loaded from: classes10.dex */
public final class ga implements l9a, CoroutineScope, g9a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4485a;
    public final g9a b;
    public final /* synthetic */ lb c;
    public final Lazy d = LazyKt.lazy(new ha(this));
    public final Lazy e = LazyKt.lazy(new ka(this));

    /* compiled from: AIEliminateEngine.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4486a;

        static {
            int[] iArr = new int[EliminateType.values().length];
            try {
                iArr[EliminateType.AI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EliminateType.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EliminateType.PASSERBY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4486a = iArr;
        }
    }

    /* compiled from: AIEliminateEngine.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.engine.ai.AIEliminateEngine$init$1", f = "AIEliminateEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ga this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ga gaVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = gaVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                long currentTimeMillis = System.currentTimeMillis();
                AILog.init(this.this$0.f4485a, bi8.f2380a);
                o07 j = this.this$0.j();
                ((pre) j.b.getValue()).getClass();
                bnk bnk = (bnk) j.c.getValue();
                Context context = j.f7856a;
                synchronized (bnk) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Result.Companion companion = Result.Companion;
                    long currentTimeMillis2 = System.currentTimeMillis();
                    IntelligentRepeatMattingClient intelligentRepeatMattingClient = new IntelligentRepeatMattingClient(context);
                    bnk.f2446a = intelligentRepeatMattingClient;
                    intelligentRepeatMattingClient.initSync();
                    StringBuilder sb = new StringBuilder("[init] cost time:");
                    kg8 kg8 = kg8.f6299a;
                    sb.append(System.currentTimeMillis() - currentTimeMillis2);
                    sb.append("ms");
                    kg8.e("SignificanceSegmentClient", sb.toString(), null);
                    Throwable r0 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(intelligentRepeatMattingClient));
                    if (r0 != null) {
                        kg8.o("SignificanceSegmentClient", "[init] error", r0);
                    }
                }
                bu4 bu4 = (bu4) j.e.getValue();
                Context context2 = j.f7856a;
                bu4.getClass();
                Intrinsics.checkNotNullParameter(context2, "context");
                bu4.f2523a = new MaskContOurClient(context2);
                q07 q07 = (q07) j.f.getValue();
                q07.getClass();
                try {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    q07.b.init();
                    StringBuilder sb2 = new StringBuilder("[init] cost time:");
                    kg8 kg82 = kg8.f6299a;
                    sb2.append(System.currentTimeMillis() - currentTimeMillis3);
                    sb2.append("ms");
                    kg8.e("EliminateCompleteClient", sb2.toString(), null);
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r12 = Result.m102exceptionOrNullimpl(obj2);
                if (r12 != null) {
                    kg8.o("EliminateCompleteClient", "[init] error", r12);
                }
                v57 v57 = (v57) j.g.getValue();
                Context context3 = j.f7856a;
                v57.getClass();
                Intrinsics.checkNotNullParameter(context3, "context");
                try {
                    long currentTimeMillis4 = System.currentTimeMillis();
                    ImplicitWaterMaskClient implicitWaterMaskClient = new ImplicitWaterMaskClient(context3);
                    v57.f11104a = implicitWaterMaskClient;
                    StringBuilder sb3 = new StringBuilder("[init] cost time:");
                    kg8 kg83 = kg8.f6299a;
                    sb3.append(System.currentTimeMillis() - currentTimeMillis4);
                    sb3.append("ms");
                    kg8.e("EliminateWatermarkClient", sb3.toString(), null);
                    obj3 = Result.m99constructorimpl(implicitWaterMaskClient);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    obj3 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable r11 = Result.m102exceptionOrNullimpl(obj3);
                if (r11 != null) {
                    kg8.o("EliminateWatermarkClient", "[init] error", r11);
                }
                StringBuilder sb4 = new StringBuilder("[init] cost time:");
                kg8 kg84 = kg8.f6299a;
                wy5.a(currentTimeMillis, sb4, "ms", "AIEliminateEngine", null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIEliminateEngine.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.engine.ai.AIEliminateEngine$release$1", f = "AIEliminateEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ga this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ga gaVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = gaVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                o07 j = this.this$0.j();
                ((pre) j.b.getValue()).b.destroy();
                bnk bnk = (bnk) j.c.getValue();
                synchronized (bnk) {
                    IntelligentRepeatMattingClient intelligentRepeatMattingClient = bnk.f2446a;
                    if (intelligentRepeatMattingClient != null) {
                        intelligentRepeatMattingClient.destroy();
                    }
                }
                ((ImageInteractiveSegClient) ((u7b) j.d.getValue()).b.getValue()).destroy();
                MaskContOurClient maskContOurClient = ((bu4) j.e.getValue()).f2523a;
                if (maskContOurClient != null) {
                    maskContOurClient.destroy();
                }
                ((q07) j.f.getValue()).b.destroy();
                ImplicitWaterMaskClient implicitWaterMaskClient = ((v57) j.g.getValue()).f11104a;
                if (implicitWaterMaskClient != null) {
                    implicitWaterMaskClient.stop();
                }
                ((PasserbyRecognitionClient) ((ste) j.h.getValue()).b.getValue()).stopAndClear();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ga(Context context, stl stl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stl, "glScope");
        this.f4485a = context;
        this.b = stl;
        this.c = new lb(stl);
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final n9a a(yyl yyl, Bitmap bitmap, EliminateType eliminateType, t17 t17, y27.c cVar) {
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(eliminateType, "eliminateType");
        Intrinsics.checkNotNullParameter(t17, "optionsParams");
        Intrinsics.checkNotNullParameter(cVar, "eliminateListener");
        d27 d27 = new d27(yyl, bitmap, t17.c, t17.f10173a, t17.b, t17.d, t17.e);
        int i = a.f4486a[eliminateType.ordinal()];
        g9a g9a = this.b;
        if (i != 1) {
            int i2 = 2;
            if (i == 2) {
                y37.c = 0;
                return new t5c(g9a, j(), d27, cVar);
            } else if (i == 3) {
                qlc qlc = y37.f12385a;
                if (!t17.e) {
                    i2 = 3;
                }
                y37.c = i2;
                return new tte(g9a, j(), d27, cVar);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            y37.c = 1;
            return new kb(g9a, j(), d27, cVar);
        }
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final void b(Bitmap bitmap, sqj sqj, a37.a aVar) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(sqj, "segmentResult");
        Intrinsics.checkNotNullParameter(aVar, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        kg8.e("AIEliminateEngine", "[detectPasserby] start", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, u1a.a(Dispatchers.INSTANCE), null, new ia(sqj, this, bitmap, aVar, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final vkb d(Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(bitmap, "originBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "selectedMask");
        return ((ay6) this.e.getValue()).a(bitmap, bitmap2, true);
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final boolean e(u17 u17, EliminateType eliminateType) {
        Intrinsics.checkNotNullParameter(u17, "eliminatePath");
        Intrinsics.checkNotNullParameter(eliminateType, "eliminateType");
        int i = a.f4486a[eliminateType.ordinal()];
        if (i == 1 || i == 2) {
            if (u17.b() > 1) {
                return true;
            }
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        } else if (u17.b() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final boolean f() {
        boolean z;
        boolean z2;
        if (AISettings.getDetectData$default(((pre) j().b.getValue()).f8634a, "aigc_segmentation", null, 4, null).getRunType() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        if (AISettings.getDetectData$default(((q07) j().f.getValue()).f8768a, "aigc_sdinpainting", null, 4, null).getRunType() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.g9a
    public final <T> na1.a<T> g(re8.a<T> aVar, na1.c<T> cVar) {
        Intrinsics.checkNotNullParameter(aVar, "job");
        return this.c.g(aVar, cVar);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.c.b;
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final Bitmap h(Bitmap bitmap) {
        Object obj;
        ImplicitWaterMaskClient implicitWaterMaskClient;
        String str;
        ColorSpace colorSpace;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        v57 v57 = (v57) j().g.getValue();
        v57.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "image");
        Bitmap bitmap2 = null;
        kg8.e("EliminateWatermarkClient", "[generateWatermarkBitmap] start, colorSpace:" + bitmap.getColorSpace(), null);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            implicitWaterMaskClient = v57.f11104a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (implicitWaterMaskClient == null) {
            kg8.o("EliminateWatermarkClient", "[generateWatermarkBitmap] waterMaskDetector is null, check whether init() is called", null);
            return null;
        }
        String i = bq4.i("product_brand", null);
        if (Intrinsics.areEqual(i, ProductBrand.ONEPLUS_BRAND.getBrand())) {
            str = "小布 AI";
        } else {
            if (!Intrinsics.areEqual(i, ProductBrand.OPPO_BRAND.getBrand()) && Intrinsics.areEqual(i, ProductBrand.REALME_BRAND.getBrand())) {
                str = "NEXT AI";
            }
            str = "OPPO AI";
        }
        Bitmap process = implicitWaterMaskClient.process(bitmap, new ImplicitWaterMaskItem(str, "0", "0", String.valueOf(bitmap.getWidth()), String.valueOf(bitmap.getHeight())));
        StringBuilder sb = new StringBuilder("[generateWatermarkBitmap] end, cost time:");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append("ms, colorSpace:");
        if (process != null) {
            colorSpace = process.getColorSpace();
        } else {
            colorSpace = null;
        }
        sb.append(colorSpace);
        kg8.e("EliminateWatermarkClient", sb.toString(), null);
        obj = Result.m99constructorimpl(process);
        Throwable r13 = Result.m102exceptionOrNullimpl(obj);
        if (r13 != null) {
            kg8.o("EliminateWatermarkClient", "[generateWatermarkBitmap] error", r13);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bitmap2 = obj;
        }
        return bitmap2;
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final Job i(Bitmap bitmap, n37 n37) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(n37, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        return BuildersKt__Builders_commonKt.launch$default(this, u1a.a(Dispatchers.INSTANCE), null, new ja(n37, this, bitmap, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final void init() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, u1a.a(Dispatchers.INSTANCE), null, new b(this, null), 2, null);
    }

    public final o07 j() {
        return (o07) this.d.getValue();
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final void release() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, u1a.b(Dispatchers.INSTANCE), null, new c(this, null), 2, null);
    }
}
