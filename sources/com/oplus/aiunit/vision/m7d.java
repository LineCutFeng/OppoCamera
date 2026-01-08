package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: MosaicVM.kt */
/* loaded from: classes10.dex */
public final class m7d extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ Ref.ObjectRef<IAvSink> $avSink;
    final /* synthetic */ Function1<Bitmap, Unit> $block;
    final /* synthetic */ int $desiredHeight;
    final /* synthetic */ int $desiredWidth;
    final /* synthetic */ k7d this$0;

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[asyncFetchPreviewContent] skip, sensitiveDetector is released, recycle bitmap";
        }
    }

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[asyncFetchPreviewContent] skip, avSink changed when render, recycle bitmap";
        }
    }

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $desiredHeight;
        final /* synthetic */ int $desiredWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2, Bitmap bitmap) {
            super(0);
            this.$desiredWidth = i;
            this.$desiredHeight = i2;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[asyncFetchPreviewContent] success, desired=[");
            sb.append(this.$desiredWidth);
            sb.append(", ");
            sb.append(this.$desiredHeight);
            sb.append("], bitmap=[");
            mqa.a(this.$bitmap, sb, ", ");
            sb.append(this.$bitmap.getHeight());
            sb.append(']');
            return sb.toString();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m7d(k7d k7d, Ref.ObjectRef<IAvSink> objectRef, Function1<? super Bitmap, Unit> function1, int i, int i2) {
        super(4);
        this.this$0 = k7d;
        this.$avSink = objectRef;
        this.$block = function1;
        this.$desiredWidth = i;
        this.$desiredHeight = i2;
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
        k7d k7d = this.this$0;
        com.oplus.gallery.framework.abilities.editing.sink.c cVar = k7d.P;
        k7d.f9810a.b.K(IAvSink.AvSinkType.BITMAP, this.$avSink.element);
        if (this.this$0.x.h.get()) {
            kg8.c("MosaicVM", 3, a.INSTANCE);
            bitmap.recycle();
            this.$block.invoke(null);
        } else if (!this.this$0.C.compareAndSet(this.$avSink.element, null)) {
            kg8.c("MosaicVM", 3, b.INSTANCE);
            bitmap.recycle();
            this.$block.invoke(null);
        } else {
            kg8.c("MosaicVM", 3, new c(this.$desiredWidth, this.$desiredHeight, bitmap));
            this.$block.invoke(bitmap);
        }
    }
}
