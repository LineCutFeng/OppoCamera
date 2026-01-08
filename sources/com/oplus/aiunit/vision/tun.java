package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class tun extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ g this$0;

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bitmap $it;
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar, Bitmap bitmap) {
            super(0);
            this.this$0 = gVar;
            this.$it = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            pun pun;
            g gVar = this.this$0;
            int i = g.v0;
            xpa xpa = gVar.c;
            if (xpa == null || (pun = (pun) han.b(xpa, "WatermarkMasterVM/UiBean")) == null) {
                pun = new pun(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            }
            pun.b(WatermarkMasterUiBeanId.WATERMARK_CAMERA_GET_BITMAP);
            pun.u = this.$it;
            k8i<pun> k8i = this.this$0.l;
            if (k8i != null) {
                k8i.a(pun);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tun(g gVar) {
        super(1);
        this.this$0 = gVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "it");
        g gVar = this.this$0;
        fw4.a(gVar, new a(gVar, bitmap));
    }
}
