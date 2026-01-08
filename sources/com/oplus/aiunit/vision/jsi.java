package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.tt4;
import com.oplus.gallery.business.contentloading.LayerType;
import com.oplus.gallery.business.contentloading.PresentType;
import com.oplus.gallery.business.renderer.SfImageRenderer;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentRendererFactory.kt */
/* loaded from: classes8.dex */
public final class jsi {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f6026a = LazyKt.lazy(c.INSTANCE);
    public final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ tt4 $contentRequirement;
        final /* synthetic */ LayerType $layerMultiplexing;
        final /* synthetic */ PresentType $presentRequirement;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PresentType presentType, LayerType layerType, tt4 tt4) {
            super(0);
            this.$presentRequirement = presentType;
            this.$layerMultiplexing = layerType;
            this.$contentRequirement = tt4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PresentType presentType = this.$presentRequirement;
            if (presentType == PresentType.OpenGL) {
                if (this.$layerMultiplexing == LayerType.IndependentLayer) {
                    throw new UnsupportedOperationException("Unsupported present requirement: OpenGL (missing GlImageRenderer(GLSurfaceView))");
                }
                throw new UnsupportedOperationException("Unsupported present requirement: OpenGL (missing GlImageRenderer(TextureView))");
            } else if (presentType == PresentType.Vulkan) {
                if (this.$layerMultiplexing == LayerType.IndependentLayer) {
                    throw new UnsupportedOperationException("Unsupported present requirement: Vulkan (missing VkImageRenderer(GLSurfaceView))");
                }
                throw new UnsupportedOperationException("Unsupported present requirement: Vulkan (missing VkImageRenderer(TextureView))");
            } else if (Intrinsics.areEqual(this.$contentRequirement, tt4.m.f10513a) && this.$layerMultiplexing == LayerType.MultiplexingLayer) {
                throw new UnsupportedOperationException("Unsupported present requirement: Video in MultiplexingLayer (missing SkVideoRenderer(TextureView))");
            }
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_auto_hdr_vision_brighten", false, 6));
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_hdr_vision_brighten", false, 6));
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGuessRenderer] contentRequirement is null";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGuessRenderer] contentRequirement is ContentType.Preview ,return null";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGuessRenderer] Unknown types not supported - LivePhotoRenderer(coverRenderer) is null";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGuessRenderer] Unknown types not supported - LivePhotoRenderer(videoRenderer) is null";
        }
    }

    public final zv5<View, Drawable> a(Context context, tt4 tt4, PresentType presentType, LayerType layerType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tt4, "contentRequirement");
        Intrinsics.checkNotNullParameter(presentType, "presentRequirement");
        Intrinsics.checkNotNullParameter(layerType, "layerMultiplexing");
        new a(presentType, layerType, tt4).invoke();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tt4, "contentRequirement");
        Intrinsics.checkNotNullParameter(presentType, "presentRequirement");
        Intrinsics.checkNotNullParameter(layerType, "layerMultiplexing");
        return b(context, tt4, null);
    }

    public final zv5<View, Drawable> b(Context context, tt4 tt4, tt4 tt42) {
        zv5<View, Drawable> zv5;
        boolean z;
        zv5 zv52;
        if (tt4 == null) {
            kg8.u("RendererFactory", null, d.INSTANCE, 2);
            return null;
        }
        if (Intrinsics.areEqual(tt4, tt4.j.f10510a)) {
            zv5 = new ek(context);
        } else if (Intrinsics.areEqual(tt4, tt4.i.f10509a)) {
            kg8.P("RendererFactory", null, e.INSTANCE, 2);
            zv5 = null;
        } else {
            boolean z2 = true;
            if (Intrinsics.areEqual(tt4, tt4.m.f10513a)) {
                z = true;
            } else {
                z = Intrinsics.areEqual(tt4, tt4.f.f10506a);
            }
            Lazy lazy = this.b;
            if (z) {
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    zv5 = new ek(context);
                } else if (((Boolean) this.f6026a.getValue()).booleanValue()) {
                    if (!(tt42 instanceof tt4.h) || !(tt4 instanceof tt4.f)) {
                        z2 = false;
                    }
                    zv5 = new hf2(context, false, z2, z2, 16);
                } else {
                    zv5 = new ek(context);
                }
            } else if (Intrinsics.areEqual(tt4, tt4.b.f10502a)) {
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    zv5 = new ek(context);
                } else {
                    zv5 = new hf2(context, true, false, false, 28);
                }
            } else if (Intrinsics.areEqual(tt4, tt4.l.f10512a)) {
                zv5 = new f9m(context);
            } else if (Intrinsics.areEqual(tt4, tt4.e.f10505a)) {
                zv5 = new lr9<>(new f9m(context));
            } else if (Intrinsics.areEqual(tt4, tt4.k.f10511a)) {
                if (h01.c()) {
                    zv5 = new ftk(context);
                } else {
                    zv5 = new SfImageRenderer(context);
                }
            } else if (Intrinsics.areEqual(tt4, tt4.d.f10504a)) {
                if (h01.c()) {
                    zv52 = new ftk(context);
                } else {
                    zv52 = new SfImageRenderer(context);
                }
                zv5 = new lr9<>(zv52);
            } else if (Intrinsics.areEqual(tt4, tt4.c.f10503a)) {
                zv5 = new lr9<>(new ftk(context));
            } else if (tt4 instanceof tt4.h) {
                tt4.h hVar = (tt4.h) tt4;
                zv5 b2 = b(context, hVar.f10508a, null);
                if (b2 == null) {
                    kg8.u("RendererFactory", null, f.INSTANCE, 2);
                    return null;
                }
                zv5<View, Drawable> b3 = b(context, hVar.b, tt4);
                if (b3 == null) {
                    kg8.u("RendererFactory", null, g.INSTANCE, 2);
                    return null;
                }
                zv5 = new OLiveRenderer(context, b2, b3);
            } else {
                zv5 = new ftk(context);
            }
        }
        if (zv5 instanceof zv5) {
            return zv5;
        }
        return null;
    }
}
