package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ConcurrentBitmapUtil.kt */
@SourceDebugExtension({"SMAP\nConcurrentBitmapUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentBitmapUtil.kt\ncom/oplus/gallery/foundation/util/graphic/ConcurrentBitmapUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,403:1\n1#2:404\n1855#3,2:405\n*S KotlinDebug\n*F\n+ 1 ConcurrentBitmapUtil.kt\ncom/oplus/gallery/foundation/util/graphic/ConcurrentBitmapUtil\n*L\n355#1:405,2\n*E\n"})
/* loaded from: classes9.dex */
public final class op4 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f8149a = LazyKt.lazy(c.INSTANCE);

    /* compiled from: ConcurrentBitmapUtil.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8150a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.RGB_565.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bitmap.Config.RGBA_F16.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Bitmap.Config.ARGB_4444.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f8150a = iArr;
        }
    }

    /* compiled from: ConcurrentBitmapUtil.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.util.graphic.ConcurrentBitmapUtil", f = "ConcurrentBitmapUtil.kt", i = {}, l = {355}, m = "drawBitmapInTiles", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return op4.b(null, null, null, null, this);
        }
    }

    /* compiled from: ConcurrentBitmapUtil.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<CoroutineDispatcher> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CoroutineDispatcher invoke() {
            return tfj.b(Dispatchers.INSTANCE).limitedParallelism(RangesKt.coerceAtLeast(Runtime.getRuntime().availableProcessors() - 2, 1));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0059  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(android.graphics.Bitmap r17, int r18, int r19, int r20, int r21, android.graphics.Matrix r22, boolean r23, kotlin.coroutines.Continuation r24) {
        /*
        // Method dump skipped, instructions count: 518
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.op4.a(android.graphics.Bitmap, int, int, int, int, android.graphics.Matrix, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0104  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(android.graphics.Canvas r22, android.graphics.Bitmap r23, android.graphics.Rect r24, android.graphics.Paint r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
        // Method dump skipped, instructions count: 287
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.op4.b(android.graphics.Canvas, android.graphics.Bitmap, android.graphics.Rect, android.graphics.Paint, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
