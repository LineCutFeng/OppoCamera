package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public final class eh5 extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ Continuation<Bitmap> $continuation;
    final /* synthetic */ Ref.ObjectRef<com.oplus.gallery.framework.abilities.editing.sink.a> $stackTopBitmapSink;
    final /* synthetic */ long $startTime;
    final /* synthetic */ vg5 this$0;

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $responseCode;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, long j) {
            super(0);
            this.$responseCode = i;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[requestStackTopBitmap] responseCode = ");
            sb.append(this.$responseCode);
            sb.append("  cost time = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.coroutines.Continuation<? super android.graphics.Bitmap> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eh5(Ref.ObjectRef<com.oplus.gallery.framework.abilities.editing.sink.a> objectRef, Continuation<? super Bitmap> continuation, long j, vg5 vg5) {
        super(4);
        this.$stackTopBitmapSink = objectRef;
        this.$continuation = continuation;
        this.$startTime = j;
        this.this$0 = vg5;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("DetectingVM", 3, new a(i3, this.$startTime));
        Ref.ObjectRef<com.oplus.gallery.framework.abilities.editing.sink.a> objectRef = this.$stackTopBitmapSink;
        com.oplus.gallery.framework.abilities.editing.sink.a aVar = objectRef.element;
        if (aVar != null) {
            this.this$0.f9810a.b.K(IAvSink.AvSinkType.BITMAP, aVar);
            objectRef.element = null;
        }
        this.$continuation.resumeWith(Result.m99constructorimpl(bitmap));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
