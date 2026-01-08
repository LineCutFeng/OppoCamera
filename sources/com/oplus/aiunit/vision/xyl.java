package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.util.ArraySet;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.hgi;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Texture.kt */
@SourceDebugExtension({"SMAP\nTexture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Texture.kt\ncom/oplus/tbluniformeditor/common/opengl2/texture/Texture\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GlProgram.kt\ncom/oplus/tbluniformeditor/common/opengl2/program/GlProgramKt\n*L\n1#1,358:1\n1#2:359\n1#2:362\n518#3:360\n529#3:361\n*S KotlinDebug\n*F\n+ 1 Texture.kt\ncom/oplus/tbluniformeditor/common/opengl2/texture/Texture\n*L\n201#1:362\n194#1:360\n201#1:361\n*E\n"})
/* loaded from: classes12.dex */
public abstract class xyl implements joa, fna {

    /* renamed from: a  reason: collision with root package name */
    public final nvl f12329a;
    public final ColorSpace b;
    public final float c;
    public final boolean d;
    public final Lazy<hgi> e = LazyKt.lazy(new a(this));
    public final AtomicInteger f = new AtomicInteger(0);
    public final ColorSpace g;
    public final int h;
    public final TexConfig i;
    public final int j;
    public final int k;
    public final int l;
    public boolean m;

    /* compiled from: Texture.kt */
    /* loaded from: classes12.dex */
    public static final class a extends Lambda implements Function0<hgi> {
        final /* synthetic */ xyl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xyl xyl) {
            super(0);
            this.this$0 = xyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final hgi invoke() {
            hgi.a aVar = hgi.i;
            xyl xyl = this.this$0;
            nvl nvl = xyl.f12329a;
            boolean z = xyl.d;
            Intrinsics.checkNotNullParameter(nvl, "texKey");
            meb<nvl, hgi> meb = hgi.i.get();
            Intrinsics.checkNotNull(meb);
            hgi a2 = meb.a(nvl);
            Intrinsics.checkNotNull(a2);
            hgi hgi = a2;
            if (z) {
                ArraySet<hgi> arraySet = hgi.j.get();
                Intrinsics.checkNotNull(arraySet);
                arraySet.add(hgi);
            }
            return hgi;
        }
    }

    public xyl(nvl nvl, ColorSpace colorSpace, float f, boolean z) {
        Intrinsics.checkNotNullParameter(nvl, "texKey");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        this.f12329a = nvl;
        this.b = colorSpace;
        this.c = f;
        this.d = z;
        this.g = colorSpace;
        this.h = nvl.d;
        TexConfig texConfig = nvl.c;
        this.i = texConfig;
        this.j = nvl.b;
        this.k = nvl.f7795a;
        this.l = texConfig.getByteSize();
    }

    @Override // com.oplus.aiunit.vision.lka
    public void a() {
        AtomicInteger atomicInteger = this.f;
        if (atomicInteger.get() > 0) {
            String tag = getTag();
            cj0.m(tag, "reuse: this texture's <markedCount> is " + atomicInteger, null);
            return;
        }
        Lazy<hgi> lazy = this.e;
        if (lazy.isInitialized()) {
            lazy.getValue().a();
        }
    }

    @Override // com.oplus.aiunit.vision.joa
    public void b(boolean z) {
        if (!this.m) {
            this.e.getValue().b(true);
            this.m = true;
        }
    }

    @Override // com.oplus.aiunit.vision.joa
    public final void c() {
        this.e.getValue().c();
    }

    @Override // com.oplus.aiunit.vision.joa
    public final ColorSpace g() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getHeight() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final TexConfig getTexConfig() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int getTextureId() {
        boolean z;
        Integer valueOf = Integer.valueOf(this.f12329a.e);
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

    @Override // com.oplus.aiunit.vision.joa
    public final int getWidth() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final float h() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.joa
    public final int l() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.nja
    public void recycle() {
        Lazy<hgi> lazy = this.e;
        if (lazy.isInitialized()) {
            lazy.getValue().recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getTag());
        sb.append('(');
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("clamp", Float.valueOf(this.c));
        Lazy<hgi> lazy = this.e;
        if (lazy.isInitialized()) {
            arrayMap.put("realTexture", lazy.getValue());
        }
        arrayMap.put("colorSpace", this.b);
        arrayMap.put("displayColorSpace", this.g);
        arrayMap.put("byteSize", Integer.valueOf(this.l));
        arrayMap.put("hasUpload", Boolean.valueOf(this.m));
        return q15.a(sb, CollectionsKt___CollectionsKt.joinToString$default(arrayMap.entrySet(), null, null, null, 0, null, null, 63, null), ')');
    }
}
