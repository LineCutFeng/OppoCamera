package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.d4a;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVideoEditWatermarkConverter.kt */
@SourceDebugExtension({"SMAP\nOliveVideoEditWatermarkConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVideoEditWatermarkConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/watermark/OliveVideoEditWatermarkConverter$addWatermarkToBitmap$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
/* loaded from: classes10.dex */
public final class k6e extends Lambda implements Function1<b4a, Unit> {
    final /* synthetic */ IAvAsset $asset;
    final /* synthetic */ Ref.ObjectRef<RectF> $displayRectF;
    final /* synthetic */ AvEffect $effect;
    final /* synthetic */ Function1<e4a, Unit> $effectUsageScope;
    final /* synthetic */ Ref.ObjectRef<IAvSink> $sink;
    final /* synthetic */ long $startTime;
    final /* synthetic */ c9a $this_apply;
    final /* synthetic */ IAvTrack $track;

    /* compiled from: OliveVideoEditWatermarkConverter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ Object $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, Object obj) {
            super(0);
            this.$startTime = j;
            this.$value = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getImageDisplayRectF] parse time: ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ". value: ");
            sb.append(this.$value);
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.e4a, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k6e(c9a c9a, IAvTrack iAvTrack, IAvAsset iAvAsset, AvEffect avEffect, Function1<? super e4a, Unit> function1, Ref.ObjectRef<IAvSink> objectRef, Ref.ObjectRef<RectF> objectRef2, long j) {
        super(1);
        this.$this_apply = c9a;
        this.$track = iAvTrack;
        this.$asset = iAvAsset;
        this.$effect = avEffect;
        this.$effectUsageScope = function1;
        this.$sink = objectRef;
        this.$displayRectF = objectRef2;
        this.$startTime = j;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, long j, d4a d4a, String str, Object obj) {
        Intrinsics.checkNotNullParameter(objectRef, "$observer");
        Intrinsics.checkNotNullParameter(objectRef2, "$displayRectF");
        Intrinsics.checkNotNullParameter(d4a, "$usage");
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        kg8.c("OliveVideoEditWatermarkConverter", 3, new a(j, obj));
        d4a.a aVar = (d4a.a) objectRef.element;
        if (aVar != null) {
            d4a.h(Const.KEY_WATERMARK_AI_MASTER_IMAGE_DISPLAY_RECT, aVar);
        }
        if (obj instanceof RectF) {
            objectRef2.element = obj;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
        invoke(b4a);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v5, resolved type: com.oplus.aiunit.vision.fh1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.oplus.aiunit.vision.j6e, com.oplus.aiunit.vision.d4a$a] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.b4a r15) {
        /*
            r14 = this;
            java.lang.String r0 = "$this$withRenderingOnce"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.oplus.aiunit.vision.c9a r15 = r14.$this_apply
            com.oplus.aiunit.vision.bh1 r15 = r15.a()
            com.oplus.gallery.framework.abilities.editing.track.IAvTrack r0 = r14.$track
            com.oplus.gallery.framework.abilities.editing.asset.IAvAsset r1 = r14.$asset
            com.oplus.aiunit.vision.a4a r3 = com.oplus.aiunit.vision.b4a.a.a(r15, r0, r1)
            com.oplus.aiunit.vision.c9a r15 = r14.$this_apply
            com.oplus.aiunit.vision.bh1 r2 = r15.a()
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect r4 = r14.$effect
            r5 = 0
            kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.e4a, kotlin.Unit> r6 = r14.$effectUsageScope
            r7 = 12
            com.oplus.aiunit.vision.d4a r15 = com.oplus.aiunit.vision.b4a.a.c(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.internal.Ref$ObjectRef<android.graphics.RectF> r10 = r14.$displayRectF
            long r11 = r14.$startTime
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            com.oplus.aiunit.vision.j6e r1 = new com.oplus.aiunit.vision.j6e
            r8 = r1
            r9 = r0
            r13 = r15
            r8.<init>(r10, r11, r13)
            r0.element = r1
            java.lang.String r0 = "key_ai_master_image_display_rect"
            com.oplus.aiunit.vision.fh1 r15 = (com.oplus.aiunit.vision.fh1) r15
            r15.e(r0, r1)
            com.oplus.aiunit.vision.c9a r15 = r14.$this_apply
            com.oplus.aiunit.vision.zg1 r15 = r15.X()
            com.oplus.aiunit.vision.ai1 r15 = r15.f12982a
            kotlin.jvm.internal.Ref$ObjectRef<com.oplus.gallery.framework.abilities.editing.sink.IAvSink> r0 = r14.$sink
            T r0 = r0.element
            com.oplus.gallery.framework.abilities.editing.sink.a r0 = (com.oplus.gallery.framework.abilities.editing.sink.a) r0
            r0.getClass()
            com.oplus.gallery.framework.abilities.editing.sink.IAvSink$AvSinkType r0 = com.oplus.gallery.framework.abilities.editing.sink.IAvSink.AvSinkType.BITMAP
            kotlin.jvm.internal.Ref$ObjectRef<com.oplus.gallery.framework.abilities.editing.sink.IAvSink> r14 = r14.$sink
            T r14 = r14.element
            com.oplus.gallery.framework.abilities.editing.sink.IAvSink r14 = (com.oplus.gallery.framework.abilities.editing.sink.IAvSink) r14
            r15.b(r0, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k6e.invoke(com.oplus.aiunit.vision.b4a):void");
    }
}
