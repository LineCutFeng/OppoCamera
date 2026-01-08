package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.util.Size;
import androidx.opengl.EGLExt;
import androidx.opengl.EGLImageKHR;
import com.oplus.gallery.foundation.HwbPool;
import com.oplus.gallery.framework.editingability.pipeline.frame.BaseFrame;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TexturePool.kt */
@SourceDebugExtension({"SMAP\nTexturePool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TexturePool.kt\ncom/oplus/gallery/framework/editingability/pipeline/pool/TexturePool\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,366:1\n215#2,2:367\n215#2,2:385\n1011#3,2:369\n1855#3,2:372\n1855#3,2:381\n1855#3,2:383\n1#4:371\n372#5,7:374\n*S KotlinDebug\n*F\n+ 1 TexturePool.kt\ncom/oplus/gallery/framework/editingability/pipeline/pool/TexturePool\n*L\n112#1:367,2\n193#1:385,2\n117#1:369,2\n126#1:372,2\n186#1:381,2\n189#1:383,2\n155#1:374,7\n*E\n"})
/* loaded from: classes9.dex */
public final class izl {

    /* renamed from: a  reason: collision with root package name */
    public final z58 f5697a;
    public final ReentrantLock b;
    public final Condition c;
    public final Lazy d = LazyKt.lazy(b.INSTANCE);
    public final LinkedHashMap e = new LinkedHashMap();
    public final ConcurrentLinkedQueue f = new ConcurrentLinkedQueue();
    public long g;

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 TexturePool.kt\ncom/oplus/gallery/framework/editingability/pipeline/pool/TexturePool\n*L\n1#1,328:1\n117#2:329\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((l) t2).e), Long.valueOf(((l) t).e));
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<EGLDisplay> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final EGLDisplay invoke() {
            return EGL14.eglGetDisplay(0);
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $glErr;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$glErr = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "glGetError: errno=" + this.$glErr;
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ l $texture;
        final /* synthetic */ izl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(l lVar, izl izl) {
            super(0);
            this.$texture = lVar;
            this.this$0 = izl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("【glDeleteTextures】, texture release textureId = ");
            sb.append(this.$texture.f5698a);
            sb.append(", spaceUsage:");
            return tmc.a(sb, this.this$0.g, " M");
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ izl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(izl izl) {
            super(0);
            this.this$0 = izl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return tmc.a(new StringBuilder("[MemInfo] texture spaceUsage:"), this.this$0.g, " M");
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "mallocTexture, eglCreateImageFromHardwareBuffer imageKHR is null!";
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $availableItemMsg;
        final /* synthetic */ String $msg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2) {
            super(0);
            this.$msg = str;
            this.$availableItemMsg = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$msg + " availableTextures item availableItemMsg = \n" + this.$availableItemMsg;
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $inUseTexture;
        final /* synthetic */ String $msg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, String str2) {
            super(0);
            this.$msg = str;
            this.$inUseTexture = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$msg + " inUseTextures item inUseTexture = \n" + this.$inUseTexture;
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $msg;
        final /* synthetic */ izl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, izl izl) {
            super(0);
            this.$msg = str;
            this.this$0 = izl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.$msg);
            sb.append(" The memory size occupied by the texture after release totalMemory = ");
            return tmc.a(sb, this.this$0.g, " M");
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function1<l, CharSequence> {
        public static final j INSTANCE = new j();

        public j() {
            super(1);
        }

        public final CharSequence invoke(l lVar) {
            return "[textureId = " + lVar.f5698a + "] # [width = " + lVar.b + "] # [height = " + lVar.c + "] # [colorFormat = " + lVar.d + "]\n";
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function1<l, CharSequence> {
        public static final k INSTANCE = new k();

        public k() {
            super(1);
        }

        public final CharSequence invoke(l lVar) {
            return "[textureId = " + lVar.f5698a + "] # [width = " + lVar.b + "] # [height = " + lVar.c + "] # [colorFormat = " + lVar.d + "]\n";
        }
    }

    /* compiled from: TexturePool.kt */
    @SourceDebugExtension({"SMAP\nTexturePool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TexturePool.kt\ncom/oplus/gallery/framework/editingability/pipeline/pool/TexturePool$Texture\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class l {

        /* renamed from: a  reason: collision with root package name */
        public final int f5698a;
        public final int b;
        public final int c;
        public final BaseFrame.ColorFormat d;
        public long e;
        public final EGLDisplay f;
        public EGLImageKHR g = null;
        public HardwareBuffer h = null;

        public l(int i, int i2, int i3, BaseFrame.ColorFormat colorFormat, long j, EGLDisplay eGLDisplay) {
            Intrinsics.checkNotNullParameter(colorFormat, "colorFormat");
            Intrinsics.checkNotNullParameter(eGLDisplay, "eglDisplay");
            this.f5698a = i;
            this.b = i2;
            this.c = i3;
            this.d = colorFormat;
            this.e = j;
            this.f = eGLDisplay;
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(l.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.editingability.pipeline.pool.TexturePool.Texture");
            l lVar = (l) obj;
            if (this.f5698a == lVar.f5698a && this.b == lVar.b && this.c == lVar.c && this.d == lVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f5698a;
        }

        public final String toString() {
            return "Texture(id=" + this.f5698a + ", width=" + this.b + ", height=" + this.c + ", colorFormat=" + this.d + ", lastUsedTime=" + this.e + ", eglDisplay=" + this.f + ", imageKHR=" + this.g + ", hardwareBuffer=" + this.h + ')';
        }
    }

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class m {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5699a;

        static {
            int[] iArr = new int[BaseFrame.ColorFormat.values().length];
            try {
                iArr[BaseFrame.ColorFormat.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseFrame.ColorFormat.ARGB_F16.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BaseFrame.ColorFormat.RGBA_1010102.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BaseFrame.ColorFormat.ARGB_8888.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BaseFrame.ColorFormat.None.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f5699a = iArr;
        }
    }

    public izl(z58 z58) {
        Intrinsics.checkNotNullParameter(z58, "frameCacheStrategy");
        this.f5697a = z58;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.b = reentrantLock;
        this.c = reentrantLock.newCondition();
    }

    public static double a(int i2, int i3, BaseFrame.ColorFormat colorFormat) {
        int i4 = m.f5699a[colorFormat.ordinal()];
        int i5 = 1;
        if (i4 != 1) {
            if (i4 == 2) {
                i5 = 8;
            } else if (i4 != 3) {
                i5 = 4;
                if (!(i4 == 4 || i4 == 5)) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i5 = 10;
            }
        }
        return (((double) ((i2 * i3) * i5)) / 1024.0d) / 1024.0d;
    }

    public static void c() {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            f96.b(kg8.f6299a, "TexturePool", new c(glGetError));
        }
    }

    public final void b() {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = this.e;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.addAll((Queue) entry.getValue());
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new a());
        }
        z58 z58 = this.f5697a;
        List<l> drop = CollectionsKt.drop(arrayList, z58.b);
        double d2 = 0.0d;
        for (l lVar : CollectionsKt___CollectionsKt.subtract(arrayList, CollectionsKt.toSet(drop))) {
            d2 += a(lVar.b, lVar.c, lVar.d);
        }
        if (d2 > ((double) z58.c)) {
            drop = CollectionsKt.drop(arrayList, z58.b - 2);
        }
        for (l lVar2 : drop) {
            if (!this.f.contains(lVar2)) {
                Queue queue = (Queue) linkedHashMap.get(new Pair(new Size(lVar2.b, lVar2.c), lVar2.d));
                if (queue != null) {
                    queue.remove(lVar2);
                }
                kg8.b("TexturePool", 3, "checkAndCleanupExpiredTextures: delete texture = " + lVar2);
                d(lVar2);
            }
        }
    }

    public final void d(l lVar) {
        EGLImageKHR eGLImageKHR = lVar.g;
        if (eGLImageKHR != null) {
            EGLExt.Companion.eglDestroyImageKHR(lVar.f, eGLImageKHR);
        }
        lVar.g = null;
        HardwareBuffer hardwareBuffer = lVar.h;
        if (hardwareBuffer != null) {
            HwbPool.DEFAULT.reuse(hardwareBuffer);
        }
        lVar.h = null;
        GLES20.glDeleteTextures(1, new int[]{lVar.f5698a}, 0);
        c();
        this.g -= (long) a(lVar.b, lVar.c, lVar.d);
        if (bi8.t()) {
            f96.a(kg8.f6299a, "TAG_TEST", new d(lVar, this));
        }
    }

    public final void e() {
        if (bi8.t()) {
            f96.a(kg8.f6299a, "TAG_TEST", new e(this));
        }
    }

    public final void f(l lVar) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Unit unit;
        if (bi8.f2380a) {
            z = ((Boolean) ci8.N2.getValue()).booleanValue();
        } else {
            z = false;
        }
        BaseFrame.ColorFormat colorFormat = lVar.d;
        if (!z) {
            HwbPool hwbPool = HwbPool.DEFAULT;
            Intrinsics.checkNotNullParameter(colorFormat, "<this>");
            if (colorFormat == BaseFrame.ColorFormat.ALPHA_8) {
                i7 = 56;
            } else if (colorFormat == BaseFrame.ColorFormat.ARGB_8888) {
                i7 = 1;
            } else if (colorFormat == BaseFrame.ColorFormat.ARGB_F16) {
                i7 = 22;
            } else if (colorFormat == BaseFrame.ColorFormat.RGBA_1010102) {
                i7 = 43;
            } else {
                i7 = -1;
            }
            HardwareBuffer obtain = hwbPool.obtain(new r1a(lVar.b, lVar.c, i7));
            if (obtain != null) {
                EGLExt.Companion companion = EGLExt.Companion;
                EGLDisplay eGLDisplay = (EGLDisplay) this.d.getValue();
                Intrinsics.checkNotNullExpressionValue(eGLDisplay, "<get-display>(...)");
                EGLImageKHR eglCreateImageFromHardwareBuffer = companion.eglCreateImageFromHardwareBuffer(eGLDisplay, obtain);
                if (eglCreateImageFromHardwareBuffer != null) {
                    companion.glEGLImageTargetTexture2DOES(3553, eglCreateImageFromHardwareBuffer);
                    lVar.g = eglCreateImageFromHardwareBuffer;
                    lVar.h = obtain;
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.H("TexturePool", 5, f.INSTANCE);
                    hwbPool.reuse(obtain);
                }
            }
        }
        if (lVar.g == null) {
            int i8 = lVar.b;
            int i9 = lVar.c;
            int i10 = m.f5699a[colorFormat.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    i6 = 34842;
                    i5 = 5131;
                } else if (i10 != 3) {
                    i2 = 5121;
                    i4 = 6408;
                    i3 = 6408;
                } else {
                    i6 = 32857;
                    i5 = 33640;
                }
                i4 = i6;
                i2 = i5;
                i3 = 6408;
            } else {
                i4 = 33321;
                i2 = 5121;
                i3 = 6403;
            }
            GLES20.glTexImage2D(3553, 0, i4, i8, i9, 0, i3, i2, null);
            c();
        }
    }

    public final void g(String str) {
        if (bi8.t()) {
            String str2 = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.flatten(this.e.values()), ", ", null, null, 0, null, j.INSTANCE, 30, null);
            kg8 kg8 = kg8.f6299a;
            f96.a(kg8, "TAG_TEST", new g(str, str2));
            f96.a(kg8, "TAG_TEST", new h(str, CollectionsKt___CollectionsKt.joinToString$default(this.f, ", ", null, null, 0, null, k.INSTANCE, 30, null)));
            f96.a(kg8, "TAG_TEST", new i(str, this));
        }
    }
}
