package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SingleGainRender.kt */
@SourceDebugExtension({"SMAP\nSingleGainRender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleGainRender.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/renderer/SingleGainRender\n+ 2 ShaderProgram.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/program/ShaderProgramKt\n*L\n1#1,81:1\n166#2,7:82\n*S KotlinDebug\n*F\n+ 1 SingleGainRender.kt\ncom/oplus/gallery/framework/editingability/pipeline/gl/renderer/SingleGainRender\n*L\n52#1:82,7\n*E\n"})
/* loaded from: classes9.dex */
public final class ask {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2063a;
    public boolean d;
    public final oe8 b = new oe8();
    public final cf8 c = new cf8();
    public final Lazy e = LazyKt.lazy(new b(this));

    /* compiled from: SingleGainRender.kt */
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
            return new w4k(this.$context, "pipeline/gray/vs_gain_single.glsl", "pipeline/gray/fs_gain_single.glsl");
        }
    }

    /* compiled from: SingleGainRender.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ ask this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ask ask) {
            super(0);
            this.this$0 = ask;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(((w4k) this.this$0.f2063a.getValue()).b("uGainmap"));
        }
    }

    public ask(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2063a = LazyKt.lazy(new a(context));
    }
}
