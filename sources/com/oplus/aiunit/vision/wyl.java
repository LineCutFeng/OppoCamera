package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import android.opengl.GLES30;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import com.oplus.aiunit.vision.eri;
import com.oplus.aiunit.vision.fgi;
import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Texture.kt */
@SourceDebugExtension({"SMAP\nTexture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Texture.kt\ncom/oplus/gallery/foundation/opengl2/texture/Texture\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgramKt\n*L\n1#1,383:1\n1#2:384\n1#2:387\n520#3:385\n531#3:386\n*S KotlinDebug\n*F\n+ 1 Texture.kt\ncom/oplus/gallery/foundation/opengl2/texture/Texture\n*L\n222#1:387\n215#1:385\n222#1:386\n*E\n"})
/* loaded from: classes9.dex */
public abstract class wyl implements ioa, gna {

    /* renamed from: a  reason: collision with root package name */
    public final ovl f11910a;
    public final ColorSpace b;
    public final float c;
    public final boolean d;
    public final Lazy<fgi> e;
    public final AtomicInteger f;
    public ColorSpace g;
    public final int h;
    public final TexConfig i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public boolean n;
    public boolean o;

    /* compiled from: Texture.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ wyl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wyl wyl) {
            super(0);
            this.this$0 = wyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkCanUse: This texture has called recycle or reuse. Can no longer be used! " + this.this$0;
        }
    }

    /* compiled from: Texture.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<fgi> {
        final /* synthetic */ wyl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(wyl wyl) {
            super(0);
            this.this$0 = wyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fgi invoke() {
            fgi.a aVar = fgi.m;
            wyl wyl = this.this$0;
            ovl ovl = wyl.f11910a;
            boolean z = wyl.d;
            Intrinsics.checkNotNullParameter(ovl, "texKey");
            neb<ovl, fgi> neb = fgi.m.get();
            Intrinsics.checkNotNull(neb);
            fgi b = neb.b(ovl);
            if (z) {
                ArraySet<fgi> arraySet = fgi.n.get();
                Intrinsics.checkNotNull(arraySet);
                arraySet.add(b);
            }
            return b;
        }
    }

    /* compiled from: Texture.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "reuse: this texture has been recycled.";
        }
    }

    /* compiled from: Texture.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "reuse: this texture has been recycled.";
        }
    }

    /* compiled from: Texture.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ wyl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(wyl wyl) {
            super(0);
            this.this$0 = wyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "reuse: this texture's <markedCount> is " + this.this$0.f;
        }
    }

    public /* synthetic */ wyl(ovl ovl, ColorSpace colorSpace, float f, int i) {
        this(ovl, colorSpace, (i & 4) != 0 ? 1.0f : f, (i & 8) != 0);
    }

    private final void e() {
        if (!z()) {
            if (!bi8.f2380a) {
                kg8.m(getTag(), 3, new Throwable("This texture has called recycle or reuse. Can no longer be used!"), new a(this));
                return;
            }
            throw new IllegalStateException("This texture has called recycle or reuse. Can no longer be used! " + this);
        }
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final Bitmap A(float f, boolean z) {
        boolean z2;
        Bitmap bitmap;
        e();
        if (f == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = this.j;
        int i2 = this.k;
        if (!z2) {
            ifi ifi = new ifi(Math.max((int) (((float) i2) * f), 1), Math.max((int) (((float) i) * f), 1), this.g, this.i, this.c, this.h);
            ifi.load();
            ifi.i();
            Bitmap a2 = ioa.b.a(f(ifi), z, 1);
            ifi.a();
            return a2;
        }
        GLES20.glBindTexture(3553, getTextureId());
        TexConfig texConfig = this.i;
        int byteSize = texConfig.getByteSize();
        int i3 = i2 * i * byteSize;
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        int i4 = iArr[0];
        GLES20.glBindFramebuffer(36160, i4);
        GLES20.glFramebufferTexture2D(36160, 36064, this.h, getTextureId(), 0);
        GlUtil.a();
        if (z) {
            int[] iArr2 = new int[2];
            GLES20.glGenBuffers(2, iArr2, 0);
            Pair pair = new Pair(Integer.valueOf(iArr2[0]), Integer.valueOf(iArr2[1]));
            int intValue = ((Number) pair.component1()).intValue();
            int intValue2 = ((Number) pair.component2()).intValue();
            GLES20.glBindBuffer(35051, intValue);
            GLES20.glBufferData(35051, i3, null, 35045);
            GLES20.glPixelStorei(3333, byteSize);
            GLES30.glReadPixels(0, 0, this.k, this.j, ioa.a.a(ioa.a.b(texConfig)), ioa.a.c(texConfig), 0);
            GlUtil.a();
            GLES20.glBindBuffer(35051, intValue);
            GLES20.glBufferData(35051, i3, null, 35045);
            Buffer glMapBufferRange = GLES30.glMapBufferRange(35051, 0, i3, 1);
            GlUtil.a();
            GLES30.glUnmapBuffer(35051);
            bitmap = Bitmap.createBitmap(i2, i, gzl.a(texConfig), true, this.g);
            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
            bitmap.copyPixelsFromBuffer(glMapBufferRange);
            GLES20.glBindBuffer(35051, 0);
            GLES20.glDeleteBuffers(2, new int[]{intValue, intValue2}, 0);
        } else {
            ByteBuffer allocate = ByteBuffer.allocate(i3);
            GLES20.glPixelStorei(3333, byteSize);
            GLES20.glReadPixels(0, 0, this.k, this.j, ioa.a.a(ioa.a.b(texConfig)), ioa.a.c(texConfig), allocate);
            GlUtil.a();
            allocate.position(0);
            bitmap = Bitmap.createBitmap(i2, i, gzl.a(texConfig), true, this.g);
            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
            bitmap.copyPixelsFromBuffer(allocate);
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteFramebuffers(1, new int[]{i4}, 0);
        GlUtil.a();
        return bitmap;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void L() {
        this.f.incrementAndGet();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ioa O() {
        return new hnn(this);
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void V(int i) {
        this.e.getValue().V(i);
    }

    @Override // com.oplus.aiunit.vision.mka
    public void a() {
        if (!z()) {
            kg8.c(getTag(), 3, d.INSTANCE);
        } else if (this.f.get() > 0) {
            kg8.H(getTag(), 3, new e(this));
        } else {
            this.o = false;
            Lazy<fgi> lazy = this.e;
            if (lazy.isInitialized()) {
                lazy.getValue().a();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int c() {
        return this.m;
    }

    public void d(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("clamp", Float.valueOf(this.c));
        Lazy<fgi> lazy = this.e;
        if (lazy.isInitialized()) {
            map.put("realTexture", lazy.getValue());
        }
        map.put("colorSpace", this.b);
        map.put("displayColorSpace", this.g);
        map.put("byteSize", Integer.valueOf(this.m));
        map.put("hasUpload", Boolean.valueOf(this.n));
    }

    public final ioa f(ioa ioa) {
        e();
        load();
        wjd<eri> wjd = eri.c;
        eri a2 = eri.b.a();
        try {
            seb.a aVar = seb.d;
            pkd pkd = pkd.f;
            a2.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), this);
            a2.n(aVar.a(pkd, "outputTexture"), ioa);
            gsi.d.getClass();
            ((kv4) gsi.b.b(kv4.class)).f(a2, null);
            return (ioa) a2.m(aVar.a(pkd, "outputTexture"));
        } finally {
            a2.a();
        }
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace g() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final HardwareBuffer getBuffer() {
        return this.e.getValue().j;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getHeight() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final TexConfig getTexConfig() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getTextureId() {
        boolean z;
        Integer valueOf = Integer.valueOf(this.f11910a.f);
        if (valueOf.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return this.e.getValue().d;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int getWidth() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final float h() {
        return this.c;
    }

    public final void i() {
        this.e.getValue().b();
        GLES20.glFinish();
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final ColorSpace j() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final int l() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public void load() {
        if (!this.n) {
            this.e.getValue().load();
            this.n = true;
        }
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void p() {
        this.f.getAndUpdate(new uyl());
    }

    @Override // com.oplus.aiunit.vision.oja
    public void recycle() {
        if (!z()) {
            kg8.c(getTag(), 3, c.INSTANCE);
            return;
        }
        this.o = false;
        Lazy<fgi> lazy = this.e;
        if (lazy.isInitialized()) {
            lazy.getValue().recycle();
        }
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final void s(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "<set-?>");
        this.g = colorSpace;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getTag());
        sb.append('(');
        ArrayMap arrayMap = new ArrayMap();
        d(arrayMap);
        return q15.a(sb, CollectionsKt___CollectionsKt.joinToString$default(arrayMap.entrySet(), null, null, null, 0, null, null, 63, null), ')');
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final boolean z() {
        if (!this.o || !this.e.getValue().c) {
            return false;
        }
        return true;
    }

    public wyl(ovl ovl, ColorSpace colorSpace, float f, boolean z) {
        Intrinsics.checkNotNullParameter(ovl, "texKey");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        this.f11910a = ovl;
        this.b = colorSpace;
        this.c = f;
        this.d = z;
        this.e = LazyKt.lazy(new b(this));
        this.f = new AtomicInteger(0);
        this.g = colorSpace;
        this.h = ovl.e;
        TexConfig texConfig = ovl.d;
        this.i = texConfig;
        this.j = ovl.b;
        this.k = ovl.f8246a;
        this.l = ovl.c;
        this.m = texConfig.getByteSize();
        this.o = true;
    }

    @Override // com.oplus.aiunit.vision.ioa
    public final wyl k() {
        return this;
    }
}
