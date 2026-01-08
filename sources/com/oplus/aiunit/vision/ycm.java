package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.io.FileOutputStream;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimelinePreLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelinePreLoader$saveProLoadBitmapToCache$1", f = "TimelinePreLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ycm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ String $fileDisPlayName;
    int label;

    /* compiled from: TimelinePreLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $fileDisPlayName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Bitmap bitmap) {
            super(0);
            this.$fileDisPlayName = str;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Lazy lazy = rcm.f9373a;
            tt7 tt7 = new tt7((String) rcm.f9373a.getValue());
            th = null;
            if (!tt7.e()) {
                kg8.e("TimelinePreLoader", "saveProLoadBitmapToCache: create dir", th);
                if (!tt7.w()) {
                    kg8.o("TimelinePreLoader", "saveProLoadBitmapToCache: failed to mkdir!", th);
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new tt7(tt7.b, this.$fileDisPlayName).f());
            Bitmap bitmap = this.$bitmap;
            if (bitmap != null) {
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ycm(String str, Bitmap bitmap, Continuation<? super ycm> continuation) {
        super(2, continuation);
        this.$fileDisPlayName = str;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ycm(this.$fileDisPlayName, this.$bitmap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("saveProLoadBitmapToCache", new a(this.$fileDisPlayName, this.$bitmap));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ycm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
