package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.graphics.opengl.QuadTextureRenderer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CopyRender.kt */
@SourceDebugExtension({"SMAP\nCopyRender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyRender.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/renderer/CopyRender\n+ 2 ShaderProgram.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/program/ShaderProgramKt\n*L\n1#1,88:1\n166#2,7:89\n*S KotlinDebug\n*F\n+ 1 CopyRender.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/renderer/CopyRender\n*L\n56#1:89,7\n*E\n"})
/* loaded from: classes9.dex */
public final class iv4 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f5644a;
    public boolean d;
    public final oe8 b = new oe8();
    public final cf8 c = new cf8();
    public final Lazy e = LazyKt.lazy(new b(this));

    /* compiled from: CopyRender.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<w4k> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final w4k invoke() {
            return new w4k(this.$context, "pipeline/copy/vs_copy.glsl", "pipeline/copy/fs_copy.glsl");
        }
    }

    /* compiled from: CopyRender.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ iv4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(iv4 iv4) {
            super(0);
            this.this$0 = iv4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(((w4k) this.this$0.f5644a.getValue()).b(QuadTextureRenderer.uTexture));
        }
    }

    public iv4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5644a = LazyKt.lazy(new a(context));
    }
}
