package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxPresentationManager.kt */
/* loaded from: classes8.dex */
public final class r34 extends Lambda implements Function3<xj9, oi9, si9, Unit> {
    final /* synthetic */ zri $contentTarget;
    final /* synthetic */ Function3<ImageRenderingScope, oi9, si9, Unit> $renderingScope;
    final /* synthetic */ j34 this$0;

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<ImageRenderingScope, Unit> {
        final /* synthetic */ si9 $bufferDesc;
        final /* synthetic */ oi9 $frameBuffer;
        final /* synthetic */ Function3<ImageRenderingScope, oi9, si9, Unit> $renderingScope;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function3<? super com.oplus.gallery.cobox.technologies.ImageRenderingScope, ? super com.oplus.aiunit.vision.oi9, ? super com.oplus.aiunit.vision.si9, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function3<? super ImageRenderingScope, ? super oi9, ? super si9, Unit> function3, oi9 oi9, si9 si9) {
            super(1);
            this.$renderingScope = function3;
            this.$frameBuffer = oi9;
            this.$bufferDesc = si9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageRenderingScope imageRenderingScope) {
            invoke(imageRenderingScope);
            return Unit.INSTANCE;
        }

        public final void invoke(ImageRenderingScope imageRenderingScope) {
            Intrinsics.checkNotNullParameter(imageRenderingScope, "$this$withRendering");
            this.$renderingScope.invoke(imageRenderingScope, this.$frameBuffer, this.$bufferDesc);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function3<? super com.oplus.gallery.cobox.technologies.ImageRenderingScope, ? super com.oplus.aiunit.vision.oi9, ? super com.oplus.aiunit.vision.si9, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r34(j34 j34, zri zri, Function3<? super ImageRenderingScope, ? super oi9, ? super si9, Unit> function3) {
        super(3);
        this.this$0 = j34;
        this.$contentTarget = zri;
        this.$renderingScope = function3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(xj9 xj9, oi9 oi9, si9 si9) {
        invoke(xj9, oi9, si9);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x008e, code lost:
        if (com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.b(r10) != false) goto L_0x0090;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.xj9 r10, com.oplus.aiunit.vision.oi9 r11, com.oplus.aiunit.vision.si9 r12) {
        /*
        // Method dump skipped, instructions count: 273
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r34.invoke(com.oplus.aiunit.vision.xj9, com.oplus.aiunit.vision.oi9, com.oplus.aiunit.vision.si9):void");
    }
}
