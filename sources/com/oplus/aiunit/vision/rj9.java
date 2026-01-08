package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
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
import kotlin.math.MathKt;

/* compiled from: GxReadMaskContent.kt */
@SourceDebugExtension({"SMAP\nGxReadMaskContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxReadMaskContent.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/impl/GxReadMaskContent\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,168:1\n26#2:169\n*S KotlinDebug\n*F\n+ 1 GxReadMaskContent.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/impl/GxReadMaskContent\n*L\n54#1:169\n*E\n"})
/* loaded from: classes8.dex */
public final class rj9 implements y9c {

    /* renamed from: a  reason: collision with root package name */
    public final TaskManager f9506a;
    public final vj9 b;
    public final int c;
    public final asi d;
    public final vyl e;
    public final Map<String, Integer> f;
    public final String[] g;
    public final ReentrantReadWriteLock.ReadLock h;
    public final ReentrantReadWriteLock.WriteLock i;
    public final AtomicBoolean j = new AtomicBoolean(false);

    /* compiled from: GxReadMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ rj9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rj9 rj9) {
            super(0);
            this.this$0 = rj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            rj9 rj9 = this.this$0;
            return "[findIdByName] closed, maskContent=" + rj9;
        }
    }

    /* compiled from: GxReadMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "findNameByCoordinate";
        }
    }

    /* compiled from: GxReadMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        final /* synthetic */ rj9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, float f2, rj9 rj9) {
            super(0);
            this.$x = f;
            this.$y = f2;
            this.this$0 = rj9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float f = this.$x;
            float f2 = this.$y;
            rj9 rj9 = this.this$0;
            StringBuilder a2 = d0f.a("[findNameByCoordinate] closed, coordinate=(x=", f, ", y=", f2, "), name=null, maskContent=");
            a2.append(rj9);
            return a2.toString();
        }
    }

    /* compiled from: GxReadMaskContent.kt */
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

    /* compiled from: GxReadMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $maskId;
        final /* synthetic */ String $this_apply;
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, int i, float f, float f2) {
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

    /* compiled from: GxReadMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ int $offsetX;
        final /* synthetic */ int $offsetY;
        final /* synthetic */ rj9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(rj9 rj9, int i, int i2) {
            super(0);
            this.this$0 = rj9;
            this.$offsetX = i;
            this.$offsetY = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            rj9 rj9 = this.this$0;
            return Integer.valueOf(rj9.b.p(this.$offsetX, this.$offsetY, rj9.e));
        }
    }

    public rj9(TaskManager taskManager, vj9 vj9, int i, asi asi, vyl vyl, LinkedHashMap linkedHashMap, String[] strArr) {
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        Intrinsics.checkNotNullParameter(vj9, "gxResources");
        Intrinsics.checkNotNullParameter(asi, "maskTarget");
        Intrinsics.checkNotNullParameter(vyl, "image");
        Intrinsics.checkNotNullParameter(linkedHashMap, "nameToIdMapping");
        Intrinsics.checkNotNullParameter(strArr, "idToNameMapping");
        this.f9506a = taskManager;
        this.b = vj9;
        this.c = i;
        this.d = asi;
        this.e = vyl;
        this.f = linkedHashMap;
        this.g = strArr;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        this.h = readLock;
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        this.i = writeLock;
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final int B4() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final int Q1(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        ReentrantReadWriteLock.ReadLock readLock = this.h;
        readLock.lock();
        try {
            int i = 0;
            if (this.j.get()) {
                cj.d("GxReadMaskContent", null, new a(this), 2);
                return 0;
            }
            Integer num = this.f.get(str);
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
        Integer num;
        ReentrantReadWriteLock.ReadLock readLock = this.h;
        readLock.lock();
        try {
            cj.a("GxReadMaskContent", b.INSTANCE);
            if (this.j.get()) {
                cj.d("GxReadMaskContent", null, new c(f2, f3, this), 2);
                return null;
            }
            int roundToInt = MathKt.roundToInt(f2);
            int roundToInt2 = MathKt.roundToInt(f3);
            TaskManager taskManager = this.f9506a;
            TaskManager.Pipe pipe = TaskManager.Pipe.Rendering;
            f fVar = new f(this, roundToInt, roundToInt2);
            boolean z = true;
            rd8 G0 = taskManager.G0(pipe, true, fVar);
            if (G0 == null || (num = (Integer) G0.a()) == null) {
                return null;
            }
            int alpha = Color.alpha(num.intValue());
            if (alpha == 0) {
                cj.f("GxReadMaskContent", new d(f2, f3));
                return null;
            }
            String[] strArr = this.g;
            if (alpha < 0 || alpha >= strArr.length) {
                z = false;
            }
            if (!z) {
                return null;
            }
            String str = strArr[alpha];
            cj.f("GxReadMaskContent", new e(str, alpha, f2, f3));
            return str;
        } finally {
            readLock.unlock();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantReadWriteLock.WriteLock writeLock = this.i;
        writeLock.lock();
        try {
            if (this.j.compareAndSet(false, true)) {
                this.b.u(this.d);
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final asi n1() {
        return this.d;
    }

    @Override // java.lang.Object
    public final String toString() {
        String arrays = Arrays.toString(this.g);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        boolean z = this.j.get();
        StringBuilder sb = new StringBuilder("GxReadMaskContent(maskToken=");
        sb.append(this.c);
        sb.append(", maskTarget=");
        sb.append(this.d);
        sb.append(", idToNameMapping=");
        sb.append(arrays);
        sb.append(", isClosed=");
        return c21.b(sb, z, ")");
    }
}
