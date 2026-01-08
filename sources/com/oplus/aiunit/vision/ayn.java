package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditUiBeanId;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkPersonalizedEditVM.kt */
/* loaded from: classes10.dex */
public final class ayn extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ vxn this$0;

    /* compiled from: WatermarkPersonalizedEditVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditVM$loadData$2$1", f = "WatermarkPersonalizedEditVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWatermarkPersonalizedEditVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkPersonalizedEditVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditVM$loadData$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2220:1\n1#2:2221\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $blurBitmap;
        int label;
        final /* synthetic */ vxn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, vxn vxn, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$blurBitmap = bitmap;
            this.this$0 = vxn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$blurBitmap, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            rxn rxn;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmap = this.$blurBitmap;
                if (bitmap != null) {
                    vxn vxn = this.this$0;
                    xpa xpa = vxn.c;
                    if (xpa == null || (rxn = (rxn) han.b(xpa, "WatermarkPersonalizedEditVM/UiBean")) == null) {
                        rxn = new rxn(null, 67108863);
                    }
                    rxn.e = bitmap;
                    rxn.a(WatermarkPersonalizedEditUiBeanId.INIT_COLORFUL_BG_BITMAP);
                    k8i<rxn> k8i = vxn.f;
                    if (k8i != null) {
                        k8i.a(rxn);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ayn(vxn vxn) {
        super(1);
        this.this$0 = vxn;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getMain(), null, new a(bitmap, this.this$0, null), 2, null);
    }
}
