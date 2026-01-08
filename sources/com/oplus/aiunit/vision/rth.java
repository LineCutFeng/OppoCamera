package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewHdrImageSection;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: PreviewHdrImageSection.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewHdrImageSection$rotateGrayImage$1", f = "PreviewHdrImageSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPreviewHdrImageSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewHdrImageSection.kt\ncom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewHdrImageSection$rotateGrayImage$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,270:1\n1#2:271\n*E\n"})
/* loaded from: classes10.dex */
public final class rth extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PreviewHdrImageSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rth(PreviewHdrImageSection previewHdrImageSection, Continuation<? super rth> continuation) {
        super(2, continuation);
        this.this$0 = previewHdrImageSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        rth rth = new rth(this.this$0, continuation);
        rth.L$0 = obj;
        return rth;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        up9 up9;
        IHdrMetadataPack iHdrMetadataPack;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Job job = this.this$0.c.f;
            if (job != null) {
                Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new yr9(job, null), 1, null);
            }
            gr9 l = this.this$0.l();
            if (l == null) {
                kg8.o("PreviewLocalHdrSection", "[rotateGrayImage] error, because local hdr entry is null", null);
                return Unit.INSTANCE;
            }
            long currentTimeMillis = System.currentTimeMillis();
            up9 up92 = l.f4714a;
            if (up92 != null) {
                bitmap = up92.f10921a;
            } else {
                bitmap = null;
            }
            Bitmap B = w52.B(bitmap, l.f, Bitmap.Config.ALPHA_8, false);
            up9 up93 = l.f4714a;
            if (up93 == null || (iHdrMetadataPack = up93.b) == null) {
                up9 = null;
            } else {
                Intrinsics.checkNotNull(B);
                up9 = new up9(B, iHdrMetadataPack);
            }
            l.f4714a = up9;
            l.f = 0;
            xn.c(currentTimeMillis, new StringBuilder("[rotateGrayImage] cost time:"), "PreviewLocalHdrSection", null);
            this.this$0.d = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rth) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
