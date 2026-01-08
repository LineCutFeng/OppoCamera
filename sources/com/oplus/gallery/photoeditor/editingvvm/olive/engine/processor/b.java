package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.fa7;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.ga7;
import com.oplus.aiunit.vision.ha7;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lh0;
import com.oplus.aiunit.vision.mi;
import com.oplus.aiunit.vision.nob;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.sy5;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import java.io.File;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EnhancerProcessorImpl.kt */
@SourceDebugExtension({"SMAP\nEnhancerProcessorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnhancerProcessorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/EnhancerProcessorImpl\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n17#2,6:215\n17#2,6:222\n1#3:221\n*S KotlinDebug\n*F\n+ 1 EnhancerProcessorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/EnhancerProcessorImpl\n*L\n119#1:215,6\n160#1:222,6\n*E\n"})
/* loaded from: classes10.dex */
public final class b implements IProcessor {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f14867a;
    public final Lazy b = LazyKt.lazy(g.INSTANCE);
    public final Lazy c = LazyKt.lazy(d.INSTANCE);

    /* compiled from: EnhancerProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends IProcessor.a {

        /* renamed from: a  reason: collision with root package name */
        public final long f14868a;
        public final long b;
        public final Bitmap c;
        public final Bitmap d;
        public final Bitmap e;
        public final boolean f;
        public final float g;
        public final float h;
        public final int i;
        public final Bundle j = null;
        public final int[] k;
        public final int[] l;

        public a(long j, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, boolean z, float f, float f2, int i, int[] iArr, int[] iArr2) {
            long currentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(bitmap, "originalBitmap");
            Intrinsics.checkNotNullParameter(bitmap2, "inputBitmap");
            Intrinsics.checkNotNullParameter(bitmap3, "outputBitmap");
            this.f14868a = j;
            this.b = currentTimeMillis;
            this.c = bitmap;
            this.d = bitmap2;
            this.e = bitmap3;
            this.f = z;
            this.g = f;
            this.h = f2;
            this.i = i;
            this.k = iArr;
            this.l = iArr2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f14868a == aVar.f14868a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && this.f == aVar.f && Float.compare(this.g, aVar.g) == 0 && Float.compare(this.h, aVar.h) == 0 && this.i == aVar.i && Intrinsics.areEqual(this.j, aVar.j) && Intrinsics.areEqual(this.k, aVar.k) && Intrinsics.areEqual(this.l, aVar.l)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int a2 = l65.a(this.i, ym4.a(this.h, ym4.a(this.g, rd5.a(this.f, mi.a(this.e, mi.a(this.d, mi.a(this.c, u8b.a(this.b, Long.hashCode(this.f14868a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
            int i3 = 0;
            Bundle bundle = this.j;
            if (bundle == null) {
                i = 0;
            } else {
                i = bundle.hashCode();
            }
            int i4 = (a2 + i) * 31;
            int[] iArr = this.k;
            if (iArr == null) {
                i2 = 0;
            } else {
                i2 = Arrays.hashCode(iArr);
            }
            int i5 = (i4 + i2) * 31;
            int[] iArr2 = this.l;
            if (iArr2 != null) {
                i3 = Arrays.hashCode(iArr2);
            }
            return i5 + i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Params(id=");
            sb.append(this.f14868a);
            sb.append(", timestamp=");
            sb.append(this.b);
            sb.append(", originalBitmap=");
            sb.append(this.c);
            sb.append(", inputBitmap=");
            sb.append(this.d);
            sb.append(", outputBitmap=");
            sb.append(this.e);
            sb.append(", cameraMode=");
            sb.append(this.f);
            sb.append(", exposureTime=");
            sb.append(this.g);
            sb.append(", zoomValue=");
            sb.append(this.h);
            sb.append(", iso=");
            sb.append(this.i);
            sb.append(", extData=");
            sb.append(this.j);
            sb.append(", hlgDstGammaTable=");
            dl2.b(this.k, sb, ", srgbDstGammaTable=");
            sb.append(Arrays.toString(this.l));
            sb.append(')');
            return sb.toString();
        }
    }

    /* compiled from: EnhancerProcessorImpl.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.b$b  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0941b extends Lambda implements Function0<String> {
        public static final C0941b INSTANCE = new C0941b();

        public C0941b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelRequest] cancel fail";
        }
    }

    /* compiled from: EnhancerProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isCancelSuccess;
        final /* synthetic */ boolean $isCloseLibSuccess;
        final /* synthetic */ boolean $isUnInitSuccess;
        final /* synthetic */ long $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, boolean z2, boolean z3, long j) {
            super(0);
            this.$isCancelSuccess = z;
            this.$isUnInitSuccess = z2;
            this.$isCloseLibSuccess = z3;
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[close] isCancelSuccess = ");
            sb.append(this.$isCancelSuccess);
            sb.append(", isUnInitSuccess = ");
            sb.append(this.$isUnInitSuccess);
            sb.append(", isCloseLibSuccess = ");
            sb.append(this.$isCloseLibSuccess);
            sb.append(", consuming = ");
            return lh0.a(System.currentTimeMillis(), this.$start, sb, "ms");
        }
    }

    /* compiled from: EnhancerProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<nob> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nob invoke() {
            return new nob();
        }
    }

    /* compiled from: EnhancerProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] init fail";
        }
    }

    /* compiled from: EnhancerProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isSupport] result = " + this.$it;
        }
    }

    /* compiled from: EnhancerProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<tt7> {
        public static final g INSTANCE = new g();

        /* compiled from: EnhancerProcessorImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[downloadResourceDir] create fail";
            }
        }

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final tt7 invoke() {
            StringBuilder sb = new StringBuilder();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            sb.append(context.getFilesDir().getAbsolutePath());
            String str = tt7.c;
            tt7 tt7 = new tt7(fu.a(sb, str, "component", str, "OLiveCoverEnhancer"));
            if (!pv7.r(tt7)) {
                kg8.s("EnhancerProcessorImpl", 3, null, a.INSTANCE, 4);
            }
            return tt7;
        }
    }

    /* compiled from: EnhancerProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ long $costTime;
        final /* synthetic */ Ref.BooleanRef $isSuccess;
        final /* synthetic */ a $params;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Ref.BooleanRef booleanRef, long j, a aVar) {
            super(0);
            this.$isSuccess = booleanRef;
            this.$costTime = j;
            this.$params = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestProcess] process finish. isSuccess = " + this.$isSuccess.element + ", costTime = " + this.$costTime + "ms originalBitmap = " + this.$params.c + '[' + a42.r(this.$params.c) + "] inputBitmap = " + this.$params.d + '[' + a42.r(this.$params.d) + "] outputBitmap = " + this.$params.e + '[' + a42.r(this.$params.e) + ']';
        }
    }

    public b(boolean z) {
        this.f14867a = z;
    }

    public final boolean a(Integer num) {
        boolean z = true;
        if (c().f7684a.setParam(1) != 0) {
            z = false;
        }
        if (!z) {
            kg8.u("EnhancerProcessorImpl", null, C0941b.INSTANCE, 2);
        }
        return z;
    }

    public final nob c() {
        return (nob) this.c.getValue();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        boolean a2 = a(null);
        boolean z2 = false;
        if (c().f7684a.unInit() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (c().f7684a.closeLib() == 0) {
            z2 = true;
        }
        kg8.i("EnhancerProcessorImpl", new c(a2, z, z2, currentTimeMillis), 2);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final IProcessor.ProcessorType getType() {
        return IProcessor.ProcessorType.ENHANCER;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0123  */
    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean init() {
        /*
        // Method dump skipped, instructions count: 309
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.b.init():boolean");
    }

    public final boolean k() {
        c().getClass();
        boolean exists = new File("/odm/etc/camera/livephoto_coverenhancer/libs/libOPAlgoCamCoverEnhancer.so").exists();
        kg8.P("EnhancerProcessorImpl", null, new f(exists), 2);
        return exists;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    @WorkerThread
    public final void z6(IProcessor.a aVar, Function3<? super Long, ? super Bitmap, ? super Bundle, Unit> function3) {
        a aVar2;
        boolean z;
        Object obj;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(aVar, "requestParams");
        Intrinsics.checkNotNullParameter(function3, "responseCallback");
        if (aVar instanceof a) {
            aVar2 = (a) aVar;
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            long currentTimeMillis = System.currentTimeMillis();
            nob c2 = c();
            Bitmap bitmap = aVar2.d;
            boolean z2 = false;
            if (c2.f7684a.process(bitmap, bitmap, aVar2.e, aVar2.f, aVar2.g, aVar2.h, aVar2.i, this.f14867a, aVar2.k, aVar2.l) == 0) {
                z = true;
            } else {
                z = false;
            }
            booleanRef.element = z;
            kg8.c("EnhancerProcessorImpl", 3, new h(booleanRef, System.currentTimeMillis() - currentTimeMillis, aVar2));
            boolean z3 = booleanRef.element;
            Bitmap bitmap2 = aVar2.d;
            if (z3) {
                Bitmap bitmap3 = aVar2.c;
                if (bi8.f2380a) {
                    z2 = ((Boolean) ci8.Y0.getValue()).booleanValue();
                }
                Bitmap bitmap4 = aVar2.e;
                if (z2) {
                    kg8.s("EnhancerProcessorImpl", 3, null, fa7.INSTANCE, 4);
                    try {
                        Result.Companion companion = Result.Companion;
                        long currentTimeMillis2 = System.currentTimeMillis();
                        long currentTimeMillis3 = System.currentTimeMillis();
                        StringBuilder sb = new StringBuilder();
                        sb.append(currentTimeMillis2);
                        sb.append("_original_");
                        sb.append(bitmap3.getWidth());
                        sb.append('_');
                        sb.append(bitmap3.getHeight());
                        sb.append('_');
                        ColorSpace colorSpace = bitmap3.getColorSpace();
                        if (colorSpace != null) {
                            str = colorSpace.getName();
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        sb.append('_');
                        sb.append(bitmap3.getConfig());
                        sy5.a(bitmap3, sb.toString());
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(currentTimeMillis2);
                        sb2.append("_input_");
                        sb2.append(bitmap2.getWidth());
                        sb2.append('_');
                        sb2.append(bitmap2.getHeight());
                        sb2.append('_');
                        ColorSpace colorSpace2 = bitmap2.getColorSpace();
                        if (colorSpace2 != null) {
                            str2 = colorSpace2.getName();
                        } else {
                            str2 = null;
                        }
                        sb2.append(str2);
                        sb2.append('_');
                        sb2.append(bitmap2.getConfig());
                        sy5.a(bitmap2, sb2.toString());
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(currentTimeMillis2);
                        sb3.append("_output_");
                        sb3.append(bitmap4.getWidth());
                        sb3.append('_');
                        sb3.append(bitmap4.getHeight());
                        sb3.append('_');
                        ColorSpace colorSpace3 = bitmap4.getColorSpace();
                        if (colorSpace3 != null) {
                            str3 = colorSpace3.getName();
                        } else {
                            str3 = null;
                        }
                        sb3.append(str3);
                        sb3.append('_');
                        sb3.append(bitmap4.getConfig());
                        sy5.a(bitmap4, sb3.toString());
                        kg8.s("EnhancerProcessorImpl", 3, null, new ga7(System.currentTimeMillis() - currentTimeMillis3), 4);
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                    if (r0 != null) {
                        kg8.s("EnhancerProcessorImpl", 3, null, new ha7(r0), 4);
                    }
                }
                bitmap2 = bitmap4;
            }
            function3.invoke(Long.valueOf(aVar2.f14868a), bitmap2, aVar2.j);
        }
    }
}
