package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PipelineTexture.kt */
/* loaded from: classes10.dex */
public final class yah extends ara implements wja {
    public final int q;
    public final IAvSink.c r;
    public final String s = "PipelineTexture";

    /* compiled from: PipelineTexture.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $textureId;
        final /* synthetic */ yah this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yah yah, int i) {
            super(0);
            this.this$0 = yah;
            this.$textureId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] requestCode = " + this.this$0.q + ", textureId = " + this.$textureId;
        }
    }

    /* compiled from: PipelineTexture.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ yah this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(yah yah) {
            super(0);
            this.this$0 = yah;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "reuse: this texture's <markedCount> is " + this.this$0.f;
        }
    }

    /* compiled from: PipelineTexture.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ yah this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(yah yah) {
            super(0);
            this.this$0 = yah;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reuse] requestCode = " + this.this$0.q + ", textureId = " + this.this$0.getTextureId();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yah(int i, int i2, int i3, TexConfig texConfig, ColorSpace colorSpace, int i4, IAvSink.c cVar) {
        super(i, i2, i3, texConfig, colorSpace, 1.0f, 3553, false);
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        Intrinsics.checkNotNullParameter(cVar, "frameRecycle");
        this.q = i4;
        this.r = cVar;
        kg8.c("PipelineTexture", 3, new a(this, i));
    }

    @Override // com.oplus.aiunit.vision.wyl, com.oplus.aiunit.vision.mka
    public final void a() {
        if (this.f.get() > 0) {
            kg8.H(this.s, 3, new b(this));
            return;
        }
        kg8.c("PipelineTexture", 3, new c(this));
        IAvSink.c.a.a(this.r, this.q, getTextureId());
        this.e.getValue().c = false;
    }

    @Override // com.oplus.aiunit.vision.wja
    public final int b() {
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.wyl
    public final void d(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.put("requestCode", Integer.valueOf(this.q));
    }

    @Override // com.oplus.aiunit.vision.ara, com.oplus.aiunit.vision.gna
    public final String getTag() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.wyl, com.oplus.aiunit.vision.oja
    public final void recycle() {
        a();
    }
}
