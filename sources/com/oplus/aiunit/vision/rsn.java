package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;

/* compiled from: WatermarkInfoEditorUtil.kt */
@SourceDebugExtension({"SMAP\nWatermarkInfoEditorUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkInfoEditorUtil.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/utils/WatermarkInfoEditorUtil$getWatermarkBitmap$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,472:1\n1#2:473\n*E\n"})
/* loaded from: classes10.dex */
public final class rsn extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ CancellableContinuation<Bitmap> $continuation;
    final /* synthetic */ c9a $session;
    final /* synthetic */ Ref.ObjectRef<IAvSink> $sink;
    final /* synthetic */ long $startTime;

    /* compiled from: WatermarkInfoEditorUtil.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $height;
        final /* synthetic */ int $responseCode;
        final /* synthetic */ long $startTime;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, Bitmap bitmap, int i, int i2, int i3) {
            super(0);
            this.$startTime = j;
            this.$bitmap = bitmap;
            this.$width = i;
            this.$height = i2;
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
            sb.append("], responseCode: ");
            sb.append(this.$responseCode);
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super android.graphics.Bitmap> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rsn(CancellableContinuation<? super Bitmap> cancellableContinuation, Ref.ObjectRef<IAvSink> objectRef, long j, c9a c9a) {
        super(4);
        this.$continuation = cancellableContinuation;
        this.$sink = objectRef;
        this.$startTime = j;
        this.$session = c9a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("WatermarkInfoEditorUtil", 3, new a(this.$startTime, bitmap, i, i2, i3));
        if (this.$continuation.isActive()) {
            this.$continuation.resumeWith(Result.m99constructorimpl(bitmap));
            IAvSink iAvSink = this.$sink.element;
            if (iAvSink != null) {
                this.$session.X().f12982a.d(IAvSink.AvSinkType.BITMAP, iAvSink);
            }
        }
    }
}
