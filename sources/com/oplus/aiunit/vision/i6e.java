package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveVideoEditWatermarkConverter.kt */
@SourceDebugExtension({"SMAP\nOliveVideoEditWatermarkConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveVideoEditWatermarkConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/watermark/OliveVideoEditWatermarkConverter$addWatermarkToBitmap$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
/* loaded from: classes10.dex */
public final class i6e extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ Ref.ObjectRef<RectF> $displayRectF;
    final /* synthetic */ Function2<Bitmap, RectF, Unit> $resultBlock;
    final /* synthetic */ Ref.ObjectRef<IAvSink> $sink;
    final /* synthetic */ long $startTime;
    final /* synthetic */ c9a $this_apply;
    final /* synthetic */ c9a $watermarkSession;
    final /* synthetic */ o6e this$0;

    /* compiled from: OliveVideoEditWatermarkConverter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Ref.ObjectRef<RectF> $displayRectF;
        final /* synthetic */ int $height;
        final /* synthetic */ int $responseCode;
        final /* synthetic */ long $startTime;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, Bitmap bitmap, int i, int i2, Ref.ObjectRef<RectF> objectRef, int i3) {
            super(0);
            this.$startTime = j;
            this.$bitmap = bitmap;
            this.$width = i;
            this.$height = i2;
            this.$displayRectF = objectRef;
            this.$responseCode = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getWatermarkBitmap] parse time: ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ". outputBitmap: ");
            sb.append(this.$bitmap);
            sb.append(", size: [");
            sb.append(this.$width);
            sb.append(", ");
            sb.append(this.$height);
            sb.append("],displayRectF:");
            sb.append(this.$displayRectF.element);
            sb.append(" responseCode: ");
            sb.append(this.$responseCode);
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super android.graphics.RectF, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i6e(Ref.ObjectRef<IAvSink> objectRef, o6e o6e, c9a c9a, Function2<? super Bitmap, ? super RectF, Unit> function2, Ref.ObjectRef<RectF> objectRef2, long j, c9a c9a2) {
        super(4);
        this.$sink = objectRef;
        this.this$0 = o6e;
        this.$watermarkSession = c9a;
        this.$resultBlock = function2;
        this.$displayRectF = objectRef2;
        this.$startTime = j;
        this.$this_apply = c9a2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r11v14 */
    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("OliveVideoEditWatermarkConverter", 3, new a(this.$startTime, bitmap, i, i2, this.$displayRectF, i3));
        IAvSink iAvSink = this.$sink.element;
        if (iAvSink != null) {
            this.$this_apply.X().f12982a.d(IAvSink.AvSinkType.BITMAP, iAvSink);
        }
        o6e o6e = this.this$0;
        c9a c9a = this.$watermarkSession;
        if (c9a != null) {
            Context applicationContext = o6e.f7904a.getApplicationContext();
            Throwable th = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            z8a z8a = (z8a) (galleryApplication != 0 ? galleryApplication.a(z8a.class) : th);
            if (z8a != null) {
                try {
                    z8a.r2(c9a.m());
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        } else {
            o6e.getClass();
        }
        this.$resultBlock.invoke(bitmap, this.$displayRectF.element);
    }
}
