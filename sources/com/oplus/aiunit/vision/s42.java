package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapMaskContent.kt */
@SourceDebugExtension({"SMAP\nBitmapMaskContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapMaskContent.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/impl/BitmapMaskContent\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,127:1\n26#2:128\n51#3:129\n*S KotlinDebug\n*F\n+ 1 BitmapMaskContent.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/impl/BitmapMaskContent\n*L\n41#1:128\n87#1:129\n*E\n"})
/* loaded from: classes8.dex */
public final class s42 implements y9c {

    /* renamed from: a  reason: collision with root package name */
    public final vj9 f9753a;
    public final int b;
    public final asi c;
    public final Bitmap d;
    public final Map<String, Integer> e;
    public final String[] f;
    public final ReentrantReadWriteLock.ReadLock g;
    public final ReentrantReadWriteLock.WriteLock h;
    public final AtomicBoolean i = new AtomicBoolean(false);

    /* compiled from: BitmapMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ s42 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(s42 s42) {
            super(0);
            this.this$0 = s42;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            s42 s42 = this.this$0;
            return "[findIdByName] closed, maskContent=" + s42;
        }
    }

    /* compiled from: BitmapMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        final /* synthetic */ s42 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f, float f2, s42 s42) {
            super(0);
            this.$x = f;
            this.$y = f2;
            this.this$0 = s42;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float f = this.$x;
            float f2 = this.$y;
            s42 s42 = this.this$0;
            StringBuilder a2 = d0f.a("[findNameByCoordinate] closed, coordinate=(x=", f, ", y=", f2, "), name=null, maskContent=");
            a2.append(s42);
            return a2.toString();
        }
    }

    /* compiled from: BitmapMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        final /* synthetic */ s42 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, float f2, s42 s42) {
            super(0);
            this.$x = f;
            this.$y = f2;
            this.this$0 = s42;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float f = this.$x;
            float f2 = this.$y;
            s42 s42 = this.this$0;
            StringBuilder a2 = d0f.a("[findNameByCoordinate] coordinate(x=", f, ", y=", f2, ") exceed, name=null, maskContent=");
            a2.append(s42);
            return a2.toString();
        }
    }

    /* compiled from: BitmapMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f, float f2) {
            super(0);
            this.$x = f;
            this.$y = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float f = this.$x;
            float f2 = this.$y;
            return "[findNameByCoordinate] name=null, maskId=0, pos=(" + f + ", " + f2 + ")";
        }
    }

    /* compiled from: BitmapMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $maskId;
        final /* synthetic */ s42 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, s42 s42) {
            super(0);
            this.$maskId = i;
            this.this$0 = s42;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            int i = this.$maskId;
            s42 s42 = this.this$0;
            StringBuilder a2 = bl2.a("[findNameByCoordinate] maskId(", i, ") exceed ids range(0 until ", s42.f.length, "), name=null, maskContent=");
            a2.append(s42);
            return a2.toString();
        }
    }

    /* compiled from: BitmapMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $maskId;
        final /* synthetic */ String $this_apply;
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, int i, float f, float f2) {
            super(0);
            this.$this_apply = str;
            this.$maskId = i;
            this.$x = f;
            this.$y = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = this.$this_apply;
            int i = this.$maskId;
            float f = this.$x;
            float f2 = this.$y;
            StringBuilder b = xr4.b("[findNameByCoordinate] name=", str, ", maskId=", i, ", pos=(");
            b.append(f);
            b.append(", ");
            b.append(f2);
            b.append(")");
            return b.toString();
        }
    }

    public s42(vj9 vj9, int i, asi asi, Bitmap bitmap, LinkedHashMap linkedHashMap, String[] strArr) {
        Intrinsics.checkNotNullParameter(vj9, "gxResources");
        Intrinsics.checkNotNullParameter(asi, "maskTarget");
        Intrinsics.checkNotNullParameter(bitmap, "maskMap");
        Intrinsics.checkNotNullParameter(linkedHashMap, "nameToIdMapping");
        Intrinsics.checkNotNullParameter(strArr, "idToNameMapping");
        this.f9753a = vj9;
        this.b = i;
        this.c = asi;
        this.d = bitmap;
        this.e = linkedHashMap;
        this.f = strArr;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        this.g = readLock;
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        this.h = writeLock;
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final int B4() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final int Q1(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        ReentrantReadWriteLock.ReadLock readLock = this.g;
        readLock.lock();
        try {
            int i = 0;
            if (this.i.get()) {
                cj.d("BitmapMaskContent", null, new a(this), 2);
                return 0;
            }
            Integer num = this.e.get(str);
            if (num != null) {
                i = num.intValue();
            }
            return i;
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final String a3(float f2, float f3) {
        boolean z;
        boolean z2;
        ReentrantReadWriteLock.ReadLock readLock = this.g;
        readLock.lock();
        try {
            if (this.i.get()) {
                cj.d("BitmapMaskContent", null, new b(f2, f3, this), 2);
                return null;
            }
            int k = h19.k(f2);
            int k2 = h19.k(f3);
            boolean z3 = true;
            Bitmap bitmap = this.d;
            if (k < 0 || k >= bitmap.getWidth()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (k2 < 0 || k2 >= bitmap.getHeight()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    int alpha = Color.alpha(bitmap.getPixel(k, k2));
                    if (alpha == 0) {
                        cj.f("BitmapMaskContent", new d(f2, f3));
                        return null;
                    }
                    String[] strArr = this.f;
                    if (alpha < 0 || alpha >= strArr.length) {
                        z3 = false;
                    }
                    if (!z3) {
                        cj.d("BitmapMaskContent", null, new e(alpha, this), 2);
                        return null;
                    }
                    String str = strArr[alpha];
                    cj.f("BitmapMaskContent", new f(str, alpha, f2, f3));
                    return str;
                }
            }
            cj.f("BitmapMaskContent", new c(f2, f3, this));
            return null;
        } finally {
            readLock.unlock();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantReadWriteLock.WriteLock writeLock = this.h;
        writeLock.lock();
        try {
            if (this.i.compareAndSet(false, true)) {
                this.f9753a.u(this.c);
                this.d.recycle();
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final asi n1() {
        return this.c;
    }

    @Override // java.lang.Object
    public final String toString() {
        String arrays = Arrays.toString(this.f);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        boolean z = this.i.get();
        StringBuilder sb = new StringBuilder("MaskContent(maskToken=");
        sb.append(this.b);
        sb.append(", maskTarget=");
        sb.append(this.c);
        sb.append(", maskMap=");
        sb.append(this.d);
        sb.append(", nameToIdMapping=");
        sb.append(this.e);
        sb.append(", idToNameMapping=");
        sb.append(arrays);
        sb.append(", isClosed=");
        return c21.b(sb, z, ")");
    }
}
