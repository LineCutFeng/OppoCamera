package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifConvertEngine.kt */
@SourceDebugExtension({"SMAP\nGifConvertEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifConvertEngine.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/common/GifConvertEngine\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,218:1\n37#2,2:219\n37#2,2:221\n*S KotlinDebug\n*F\n+ 1 GifConvertEngine.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/common/GifConvertEngine\n*L\n143#1:219,2\n155#1:221,2\n*E\n"})
/* loaded from: classes10.dex */
public final class d19 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3080a;
    public final String b;
    public final float c;
    public final boolean d;
    public final e39 e;
    public final e19 f;
    public final WeakReference<e39> g;
    public final LinkedBlockingQueue<Bitmap> h = new LinkedBlockingQueue<>(5);
    public int i;
    public volatile boolean j;

    /* compiled from: GifConvertEngine.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifConvertEngine", f = "GifConvertEngine.kt", i = {0, 0}, l = {127}, m = "convertBitmapListToGif$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease", n = {"this", "gifSynthesisStartTime"}, s = {"L$0", "J$0"})
    /* loaded from: classes10.dex */
    public static final class a extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ d19 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d19 d19, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = d19;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.a(this);
        }
    }

    /* compiled from: GifConvertEngine.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ d19 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(d19 d19) {
            super(0);
            this.this$0 = d19;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertBitmapListToGif] enableDither = " + this.this$0.d;
        }
    }

    /* compiled from: GifConvertEngine.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ float $costTimeSecond;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f) {
            super(0);
            this.$costTimeSecond = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertBitmapListToGif] successConvertCount == totalSize finishBitmapEncode  costTimeSecond = " + this.$costTimeSecond;
        }
    }

    /* compiled from: GifConvertEngine.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convertBitmapListToGif] encodeOneBitmap error";
        }
    }

    public d19(int i, String str, float f, boolean z, e39 e39) {
        Intrinsics.checkNotNullParameter(str, "outputFile");
        Intrinsics.checkNotNullParameter(e39, "gifSynthesisListener");
        this.f3080a = i;
        this.b = str;
        this.c = f;
        this.d = z;
        this.e = e39;
        this.f = new e19(str, f, z);
        this.g = new WeakReference<>(e39);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:37|(1:44)(1:(4:43|55|56|(4:58|(1:60)|61|(5:82|63|(1:65)|66|67)(1:87))(5:83|68|(1:70)|71|72)))|75|45|c0|49|52|56|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00cf, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00d0, code lost:
        com.oplus.aiunit.vision.df1.a(r2, new java.lang.StringBuilder("encodeOneBitmap exception:"), "TBL_GifConverter");
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0157 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
        // Method dump skipped, instructions count: 400
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.d19.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
