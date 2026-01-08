package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tii;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RegionMaskContent.kt */
@SourceDebugExtension({"SMAP\nRegionMaskContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionMaskContent.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/impl/RegionMaskContent\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,131:1\n26#2:132\n26#2:133\n*S KotlinDebug\n*F\n+ 1 RegionMaskContent.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/impl/RegionMaskContent\n*L\n26#1:132\n28#1:133\n*E\n"})
/* loaded from: classes8.dex */
public final class mni implements y9c {

    /* renamed from: a  reason: collision with root package name */
    public final vj9 f7250a;
    public final int b;
    public final asi c;
    public final int d;
    public final tii e;
    public final tii[] f;
    public final Map<String, Integer> g;
    public final String[] h;
    public final ReentrantReadWriteLock.ReadLock i;
    public final ReentrantReadWriteLock.WriteLock j;
    public final AtomicBoolean k = new AtomicBoolean(false);

    /* compiled from: RegionMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ mni this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mni mni) {
            super(0);
            this.this$0 = mni;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            mni mni = this.this$0;
            return "[findIdByName] closed, maskContent=" + mni;
        }
    }

    /* compiled from: RegionMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        final /* synthetic */ mni this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f, float f2, mni mni) {
            super(0);
            this.$x = f;
            this.$y = f2;
            this.this$0 = mni;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float f = this.$x;
            float f2 = this.$y;
            mni mni = this.this$0;
            StringBuilder a2 = d0f.a("[findNameByCoordinate] closed, coordinate=(x=", f, ", y=", f2, "), name=null, maskContent=");
            a2.append(mni);
            return a2.toString();
        }
    }

    /* compiled from: RegionMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        final /* synthetic */ mni this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, float f2, mni mni) {
            super(0);
            this.$x = f;
            this.$y = f2;
            this.this$0 = mni;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float f = this.$x;
            float f2 = this.$y;
            mni mni = this.this$0;
            StringBuilder a2 = d0f.a("[findNameByCoordinate] empty maskRegion, coordinate=(x=", f, ", y=", f2, "), name=null, maskContent=");
            a2.append(mni);
            return a2.toString();
        }
    }

    /* compiled from: RegionMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        final /* synthetic */ mni this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f, float f2, mni mni) {
            super(0);
            this.$x = f;
            this.$y = f2;
            this.this$0 = mni;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float f = this.$x;
            float f2 = this.$y;
            mni mni = this.this$0;
            StringBuilder a2 = d0f.a("[findNameByCoordinate] coordinate(x=", f, ", y=", f2, ") exceed, name=null, maskContent=");
            a2.append(mni);
            return a2.toString();
        }
    }

    /* compiled from: RegionMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f, float f2) {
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

    /* compiled from: RegionMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $maskId;
        final /* synthetic */ mni this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.IntRef intRef, mni mni) {
            super(0);
            this.$maskId = intRef;
            this.this$0 = mni;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            int i = this.$maskId.element;
            mni mni = this.this$0;
            StringBuilder a2 = bl2.a("[findNameByCoordinate] maskId(", i, ") exceed ids range(0 until ", mni.h.length, "), name=null, maskContent=");
            a2.append(mni);
            return a2.toString();
        }
    }

    /* compiled from: RegionMaskContent.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $maskId;
        final /* synthetic */ String $this_apply;
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Ref.IntRef intRef, float f, float f2) {
            super(0);
            this.$this_apply = str;
            this.$maskId = intRef;
            this.$x = f;
            this.$y = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = this.$this_apply;
            int i = this.$maskId.element;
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

    public mni(vj9 vj9, int i, asi asi, int i2, tii tii, tii[] tiiArr, LinkedHashMap linkedHashMap, String[] strArr) {
        Intrinsics.checkNotNullParameter(vj9, "gxResources");
        Intrinsics.checkNotNullParameter(asi, "maskTarget");
        Intrinsics.checkNotNullParameter(tii, "maskRegion");
        Intrinsics.checkNotNullParameter(tiiArr, "idToRegionMapping");
        Intrinsics.checkNotNullParameter(linkedHashMap, "nameToIdMapping");
        Intrinsics.checkNotNullParameter(strArr, "idToNameMapping");
        this.f7250a = vj9;
        this.b = i;
        this.c = asi;
        this.d = i2;
        this.e = tii;
        this.f = tiiArr;
        this.g = linkedHashMap;
        this.h = strArr;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        this.i = readLock;
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        this.j = writeLock;
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final int B4() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.y9c
    public final int Q1(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        ReentrantReadWriteLock.ReadLock readLock = this.i;
        readLock.lock();
        try {
            int i = 0;
            if (this.k.get()) {
                cj.d("RegionMaskContent", null, new a(this), 2);
                return 0;
            }
            Integer num = this.g.get(str);
            if (num != null) {
                i = num.intValue();
            }
            return i;
        } finally {
            readLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x009d A[Catch: all -> 0x00e1, LOOP:0: B:29:0x006e->B:48:0x009d, LOOP_END, TryCatch #0 {all -> 0x00e1, blocks: (B:3:0x0009, B:6:0x0015, B:9:0x0021, B:11:0x0027, B:14:0x0033, B:16:0x003f, B:22:0x0050, B:28:0x0061, B:31:0x0071, B:33:0x0075, B:35:0x007d, B:37:0x0083, B:39:0x0089, B:47:0x009a, B:48:0x009d, B:49:0x00a0, B:51:0x00a4, B:56:0x00b4, B:61:0x00bb, B:64:0x00c7, B:67:0x00d5), top: B:73:0x0009 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x009a A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.y9c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a3(float r12, float r13) {
        /*
        // Method dump skipped, instructions count: 230
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mni.a3(float, float):java.lang.String");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        tii[] tiiArr = this.f;
        ReentrantReadWriteLock.WriteLock writeLock = this.j;
        writeLock.lock();
        try {
            if (this.k.compareAndSet(false, true)) {
                this.f7250a.u(this.c);
                int length = tiiArr.length;
                for (int i = 0; i < length; i++) {
                    tii tii = tiiArr[i];
                    if (tii != null) {
                        LinkedList linkedList = tii.d;
                        tii.b.e(tii);
                    }
                    tiiArr[i] = null;
                }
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
        String arrays2 = Arrays.toString(this.h);
        Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
        boolean z = this.k.get();
        return "RegionMaskContent(maskToken=" + this.b + ", maskTarget=" + this.c + ", maxMaskId=" + this.d + ", maskRegion=" + this.e + ", nameToIdMapping=" + this.g + ", idToRegionMapping=" + arrays + ", idToNameMapping=" + arrays2 + ", isClosed=" + z + ")";
    }
}
