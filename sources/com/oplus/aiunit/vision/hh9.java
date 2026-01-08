package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* compiled from: GxDispensersImpl.kt */
@SourceDebugExtension({"SMAP\nGxDispensersImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxDispensersImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxDispensersImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,274:1\n1747#2,3:275\n1855#2,2:278\n1855#2,2:280\n1855#2,2:282\n1855#2,2:284\n1855#2,2:286\n1855#2,2:288\n1855#2,2:290\n1855#2,2:292\n*S KotlinDebug\n*F\n+ 1 GxDispensersImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxDispensersImpl\n*L\n172#1:275,3\n188#1:278,2\n189#1:280,2\n190#1:282,2\n191#1:284,2\n192#1:286,2\n193#1:288,2\n194#1:290,2\n195#1:292,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hh9 implements fh9 {

    /* renamed from: a  reason: collision with root package name */
    public final Map<Object, Exception> f5067a;
    public final Map<Object, Exception> b;
    public final Map<Object, Exception> c;
    public final Map<Object, Exception> d;
    public final Map<Object, Exception> e;
    public final Map<Object, Exception> f;
    public final Map<Object, Exception> g;
    public final Map<Object, Exception> h;
    public final h i = new h(this);
    public final b j = new b(this);
    public final c k = new c(this);
    public final f l = new f(this);
    public final k m = new k(this);
    public final g n = new g(this);
    public final e o = new e(this);
    public final d p = new d(this);

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static final String a(HardwareBuffer hardwareBuffer) {
            long j;
            boolean z;
            Object[] objArr = new Object[1];
            if (hardwareBuffer.isClosed()) {
                j = 0;
            } else {
                if (Build.VERSION.SDK_INT >= 34) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    j = gh9.a(hardwareBuffer);
                } else {
                    j = (long) hardwareBuffer.hashCode();
                }
            }
            objArr[0] = Long.valueOf(j);
            return gg8.b(objArr, 1, "0x%08X", "format(...)");
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends dn {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hh9 f5068a;

        public b(hh9 hh9) {
            this.f5068a = hh9;
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void c(b3b b3b, int... iArr) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            Intrinsics.checkNotNullParameter(iArr, "arguments");
            GLES20.glGenBuffers(1, b3b.f2203a, 0);
            hh9.b(Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, this.f5068a.b, Integer.valueOf(b3b.f2203a[0]), true);
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void d(b3b b3b) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            GLES20.glDeleteBuffers(1, b3b.f2203a, 0);
            hh9.c(Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, this.f5068a.b, Integer.valueOf(b3b.f2203a[0]), true);
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends dn {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hh9 f5069a;

        public c(hh9 hh9) {
            this.f5069a = hh9;
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void c(b3b b3b, int... iArr) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            Intrinsics.checkNotNullParameter(iArr, "arguments");
            GLES20.glGenFramebuffers(1, b3b.f2203a, 0);
            hh9.b("fbo", this.f5069a.c, Integer.valueOf(b3b.f2203a[0]), true);
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void d(b3b b3b) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            GLES20.glDeleteFramebuffers(1, b3b.f2203a, 0);
            hh9.c("fbo", this.f5069a.c, Integer.valueOf(b3b.f2203a[0]), true);
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hh9 f5070a;

        /* compiled from: GxDispensersImpl.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $format;
            final /* synthetic */ int $height;
            final /* synthetic */ int $layers;
            final /* synthetic */ String $strId;
            final /* synthetic */ long $usage;
            final /* synthetic */ int $width;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, int i, int i2, int i3, int i4, long j) {
                super(0);
                this.$strId = str;
                this.$width = i;
                this.$height = i2;
                this.$format = i3;
                this.$layers = i4;
                this.$usage = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                String str = this.$strId;
                int i = this.$width;
                int i2 = this.$height;
                int i3 = this.$format;
                int i4 = this.$layers;
                long j = this.$usage;
                StringBuilder b = xr4.b("[createHwBuffer] id=", str, ", width=", i, ", height=");
                u61.b(b, i2, ", format=", i3, ", layers=");
                b.append(i4);
                b.append(", usage=");
                b.append(j);
                return b.toString();
            }
        }

        public d(hh9 hh9) {
            this.f5070a = hh9;
        }

        public final HardwareBuffer a(int i, int i2, int i3, int i4, long j) {
            HardwareBuffer create = HardwareBuffer.create(i, i2, i3, i4, j);
            Intrinsics.checkNotNullExpressionValue(create, "create(...)");
            String a2 = a.a(create);
            cj.f("GxDispensersImpl", new a(a2, i, i2, i3, i4, j));
            hh9.b("hardwareBuffer(" + a2 + ")", this.f5070a.h, create, false);
            return create;
        }

        public final void b(Object obj) {
            HardwareBuffer hardwareBuffer = (HardwareBuffer) obj;
            Intrinsics.checkNotNullParameter(hardwareBuffer, "resource");
            String a2 = a.a(hardwareBuffer);
            cj.f("GxDispensersImpl", new ih9(a2));
            hardwareBuffer.close();
            hh9.c("hardwareBuffer(" + a2 + ")", this.f5070a.h, hardwareBuffer, false);
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends dn {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hh9 f5071a;

        public e(hh9 hh9) {
            this.f5071a = hh9;
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void c(b3b b3b, int... iArr) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            Intrinsics.checkNotNullParameter(iArr, "arguments");
            b3b.f2203a[0] = GLES20.glCreateProgram();
            hh9.b("program", this.f5071a.g, Integer.valueOf(b3b.f2203a[0]), true);
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void d(b3b b3b) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            GLES20.glDeleteProgram(b3b.f2203a[0]);
            hh9.c("program", this.f5071a.g, Integer.valueOf(b3b.f2203a[0]), true);
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class f extends dn {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hh9 f5072a;

        public f(hh9 hh9) {
            this.f5072a = hh9;
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void c(b3b b3b, int... iArr) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            Intrinsics.checkNotNullParameter(iArr, "arguments");
            GLES20.glGenRenderbuffers(1, b3b.f2203a, 0);
            hh9.b("rbo", this.f5072a.d, Integer.valueOf(b3b.f2203a[0]), true);
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void d(b3b b3b) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            GLES20.glDeleteRenderbuffers(1, b3b.f2203a, 0);
            hh9.c("rbo", this.f5072a.d, Integer.valueOf(b3b.f2203a[0]), true);
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class g extends dn {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hh9 f5073a;

        public g(hh9 hh9) {
            this.f5073a = hh9;
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void c(b3b b3b, int... iArr) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            Intrinsics.checkNotNullParameter(iArr, "arguments");
            b3b.f2203a[0] = GLES20.glCreateShader(iArr[0]);
            hh9.b("shader", this.f5073a.f, Integer.valueOf(b3b.f2203a[0]), true);
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void d(b3b b3b) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            GLES20.glDeleteShader(b3b.f2203a[0]);
            hh9.c("shader", this.f5073a.f, Integer.valueOf(b3b.f2203a[0]), true);
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class h extends dn {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hh9 f5074a;

        public h(hh9 hh9) {
            this.f5074a = hh9;
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void c(b3b b3b, int... iArr) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            Intrinsics.checkNotNullParameter(iArr, "arguments");
            GLES20.glGenTextures(1, b3b.f2203a, 0);
            hh9.b(Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, this.f5074a.f5067a, Integer.valueOf(b3b.f2203a[0]), true);
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void d(b3b b3b) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            GLES20.glDeleteTextures(1, b3b.f2203a, 0);
            hh9.c(Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, this.f5074a.f5067a, Integer.valueOf(b3b.f2203a[0]), true);
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Object $key;
        final /* synthetic */ String $name;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, Object obj) {
            super(0);
            this.$name = str;
            this.$key = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = this.$name;
            Object obj = this.$key;
            return "[tryAddRecord] Failed to add record " + str + "(" + obj + ")";
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Object $key;
        final /* synthetic */ String $name;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, Object obj) {
            super(0);
            this.$name = str;
            this.$key = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = this.$name;
            Object obj = this.$key;
            return "[tryAddRecord] Failed to remove record " + str + "(" + obj + ")";
        }
    }

    /* compiled from: GxDispensersImpl.kt */
    /* loaded from: classes8.dex */
    public static final class k extends dn {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hh9 f5075a;

        public k(hh9 hh9) {
            this.f5075a = hh9;
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void c(b3b b3b, int... iArr) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            Intrinsics.checkNotNullParameter(iArr, "arguments");
            GLES30.glGenVertexArrays(1, b3b.f2203a, 0);
            hh9.b("vao", this.f5075a.e, Integer.valueOf(b3b.f2203a[0]), true);
        }

        @Override // com.oplus.aiunit.vision.dn
        public final void d(b3b b3b) {
            Intrinsics.checkNotNullParameter(b3b, "accessor");
            GLES30.glDeleteVertexArrays(1, b3b.f2203a, 0);
            hh9.c("vao", this.f5075a.e, Integer.valueOf(b3b.f2203a[0]), true);
        }
    }

    static {
        new a();
    }

    public hh9() {
        Map<Object, Exception> synchronizedMap = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap, "synchronizedMap(...)");
        this.f5067a = synchronizedMap;
        Map<Object, Exception> synchronizedMap2 = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap2, "synchronizedMap(...)");
        this.b = synchronizedMap2;
        Map<Object, Exception> synchronizedMap3 = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap3, "synchronizedMap(...)");
        this.c = synchronizedMap3;
        Map<Object, Exception> synchronizedMap4 = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap4, "synchronizedMap(...)");
        this.d = synchronizedMap4;
        Map<Object, Exception> synchronizedMap5 = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap5, "synchronizedMap(...)");
        this.e = synchronizedMap5;
        Map<Object, Exception> synchronizedMap6 = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap6, "synchronizedMap(...)");
        this.f = synchronizedMap6;
        Map<Object, Exception> synchronizedMap7 = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap7, "synchronizedMap(...)");
        this.g = synchronizedMap7;
        Map<Object, Exception> synchronizedMap8 = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap8, "synchronizedMap(...)");
        this.h = synchronizedMap8;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(java.lang.String r2, java.util.Map r3, java.lang.Object r4, boolean r5) {
        /*
            if (r5 == 0) goto L_0x0014
            android.opengl.EGLContext r5 = android.opengl.EGL14.eglGetCurrentContext()
            java.lang.String r0 = "eglGetCurrentContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            boolean r5 = com.oplus.aiunit.vision.uk9.a(r5)
            if (r5 == 0) goto L_0x0012
            goto L_0x0014
        L_0x0012:
            r5 = 0
            goto L_0x0015
        L_0x0014:
            r5 = 1
        L_0x0015:
            if (r5 == 0) goto L_0x001c
            r2 = 0
            r3.put(r4, r2)
            goto L_0x0054
        L_0x001c:
            java.lang.Exception r3 = new java.lang.Exception
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r1 = "("
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = "-"
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = ")"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r3.<init>(r5)
            com.oplus.aiunit.vision.hh9$i r5 = new com.oplus.aiunit.vision.hh9$i
            r5.<init>(r2, r4)
            java.lang.String r2 = "GxDispensersImpl"
            com.oplus.aiunit.vision.cj.c(r2, r3, r5)
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hh9.b(java.lang.String, java.util.Map, java.lang.Object, boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(java.lang.String r2, java.util.Map r3, java.lang.Object r4, boolean r5) {
        /*
            if (r5 == 0) goto L_0x0014
            android.opengl.EGLContext r5 = android.opengl.EGL14.eglGetCurrentContext()
            java.lang.String r0 = "eglGetCurrentContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            boolean r5 = com.oplus.aiunit.vision.uk9.a(r5)
            if (r5 == 0) goto L_0x0012
            goto L_0x0014
        L_0x0012:
            r5 = 0
            goto L_0x0015
        L_0x0014:
            r5 = 1
        L_0x0015:
            if (r5 == 0) goto L_0x001b
            r3.remove(r4)
            goto L_0x0053
        L_0x001b:
            java.lang.Exception r3 = new java.lang.Exception
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r1 = "("
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = "-"
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = ")"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r3.<init>(r5)
            com.oplus.aiunit.vision.hh9$j r5 = new com.oplus.aiunit.vision.hh9$j
            r5.<init>(r2, r4)
            java.lang.String r2 = "GxDispensersImpl"
            com.oplus.aiunit.vision.cj.c(r2, r3, r5)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hh9.c(java.lang.String, java.util.Map, java.lang.Object, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.fh9
    public final c a() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.fh9
    public final b getBuffer() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.fh9
    public final d getHardwareBuffer() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.fh9
    public final String j() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean z = true;
        PrintWriter printWriter = new PrintWriter(byteArrayOutputStream, true, Charsets.UTF_8);
        Collection<Exception> values = this.f5067a.values();
        Collection<Exception> values2 = this.b.values();
        Collection<Exception> values3 = this.c.values();
        Collection<Exception> values4 = this.d.values();
        Collection<Exception> values5 = this.e.values();
        Collection<Exception> values6 = this.f.values();
        Collection<Exception> values7 = this.g.values();
        Collection<Exception> values8 = this.h.values();
        List<Collection> listOf = CollectionsKt.listOf((Object[]) new Collection[]{values, values2, values3, values4, values5, values6, values7, values8});
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            for (Collection collection : listOf) {
                if (!collection.isEmpty()) {
                    break;
                }
            }
        }
        z = false;
        int size = values.size();
        int size2 = values2.size();
        int size3 = values3.size();
        int size4 = values4.size();
        int size5 = values5.size();
        int size6 = values6.size();
        int size7 = values7.size();
        int size8 = values8.size();
        StringBuilder sb = new StringBuilder("GxDispensersImpl.dump(leaked=");
        sb.append(z);
        sb.append(", debug=false): textures=");
        sb.append(size);
        sb.append(", buffers=");
        u61.b(sb, size2, ", fbos=", size3, ", rbos=");
        u61.b(sb, size4, ", vaos=", size5, ", shaders=");
        u61.b(sb, size6, ", programs=", size7, ", hwBuffers=");
        sb.append(size8);
        printWriter.print(sb.toString());
        if (z) {
            printWriter.println();
            for (Exception exc : values) {
                if (exc != null) {
                    exc.printStackTrace(printWriter);
                }
            }
            for (Exception exc2 : values2) {
                if (exc2 != null) {
                    exc2.printStackTrace(printWriter);
                }
            }
            for (Exception exc3 : values3) {
                if (exc3 != null) {
                    exc3.printStackTrace(printWriter);
                }
            }
            for (Exception exc4 : values4) {
                if (exc4 != null) {
                    exc4.printStackTrace(printWriter);
                }
            }
            for (Exception exc5 : values5) {
                if (exc5 != null) {
                    exc5.printStackTrace(printWriter);
                }
            }
            for (Exception exc6 : values6) {
                if (exc6 != null) {
                    exc6.printStackTrace(printWriter);
                }
            }
            for (Exception exc7 : values7) {
                if (exc7 != null) {
                    exc7.printStackTrace(printWriter);
                }
            }
            for (Exception exc8 : values8) {
                if (exc8 != null) {
                    exc8.printStackTrace(printWriter);
                }
            }
        }
        printWriter.flush();
        String byteArrayOutputStream2 = byteArrayOutputStream.toString(Charsets.UTF_8);
        printWriter.close();
        Intrinsics.checkNotNullExpressionValue(byteArrayOutputStream2, "apply(...)");
        return byteArrayOutputStream2;
    }

    @Override // com.oplus.aiunit.vision.fh9
    public final h k() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.fh9
    public final k l() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.fh9
    public final g m() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.fh9
    public final f n() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.fh9
    public final e o() {
        return this.o;
    }
}
