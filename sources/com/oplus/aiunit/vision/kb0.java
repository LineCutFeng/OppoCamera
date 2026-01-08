package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdVM.kt */
/* loaded from: classes10.dex */
public final class kb0 extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ hb0 this$0;

    /* compiled from: AihdVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkAndExecute] error, can't not previewBitmap";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kb0(hb0 hb0) {
        super(1);
        this.this$0 = hb0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        if (bitmap == null) {
            k8i<eb0> k8i = this.this$0.i;
            if (k8i != null) {
                k8i.a(new eb0(AihdStatus.STATUS_FAIL, 4, null, "previewBitmap is null", 0, this.this$0.m, 41));
            }
            hb0.o(this.this$0, AihdStatus.STATUS_FAIL);
            kg8.s("AihdVM", 3, null, a.INSTANCE, 4);
            return;
        }
        hb0 hb0 = this.this$0;
        hb0.getClass();
        kg8.c("AihdVM", 3, nb0.INSTANCE);
        long currentTimeMillis = System.currentTimeMillis();
        int i = wp4.b.d;
        com.oplus.gallery.framework.abilities.editing.sink.a aVar = new com.oplus.gallery.framework.abilities.editing.sink.a(i, i, new ob0(hb0, currentTimeMillis));
        hb0.f9810a.b.c(IAvSink.AvSinkType.BITMAP, aVar);
        hb0.h = aVar;
    }
}
