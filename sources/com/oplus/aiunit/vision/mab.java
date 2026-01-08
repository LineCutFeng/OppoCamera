package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.d;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: IpuRecoverManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.ipu.IpuRecoverManager$getRemoveWatermarkSrcImageInfo$2", f = "IpuRecoverManager.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DTS}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nIpuRecoverManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuRecoverManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ipu/IpuRecoverManager$getRemoveWatermarkSrcImageInfo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,277:1\n1#2:278\n766#3:279\n857#3,2:280\n*S KotlinDebug\n*F\n+ 1 IpuRecoverManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ipu/IpuRecoverManager$getRemoveWatermarkSrcImageInfo$2\n*L\n136#1:279\n136#1:280,2\n*E\n"})
/* loaded from: classes10.dex */
public final class mab extends SuspendLambda implements Function2<ProducerScope<? super f.b>, Continuation<? super Unit>, Object> {
    final /* synthetic */ EditingVM $editingVM;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ oab this$0;

    /* compiled from: IpuRecoverManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function3<Bitmap, rba, Integer, Unit> {
        final /* synthetic */ ProducerScope<f.b> $$this$callbackFlow;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super com.oplus.gallery.photoeditor.editingvvm.operating.f$b> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ProducerScope<? super f.b> producerScope) {
            super(3);
            this.$$this$callbackFlow = producerScope;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba, Integer num) {
            invoke(bitmap, rba, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, rba rba, int i) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            ChannelResult.m1603isSuccessimpl(this.$$this$callbackFlow.mo1583trySendJP2dKIU(new f.b(bitmap, rba, i)));
            SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
        }
    }

    /* compiled from: IpuRecoverManager.kt */
    @SourceDebugExtension({"SMAP\nIpuRecoverManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuRecoverManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ipu/IpuRecoverManager$getRemoveWatermarkSrcImageInfo$2$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,277:1\n1#2:278\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ EditingVM $editingVM;
        final /* synthetic */ oab this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(oab oab, EditingVM editingVM) {
            super(0);
            this.this$0 = oab;
            this.$editingVM = editingVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d dVar = this.this$0.c;
            if (dVar != null) {
                this.$editingVM.b.K(IAvSink.AvSinkType.OUTPUT, dVar);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mab(oab oab, EditingVM editingVM, Continuation<? super mab> continuation) {
        super(2, continuation);
        this.this$0 = oab;
        this.$editingVM = editingVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        mab mab = new mab(this.this$0, this.$editingVM, continuation);
        mab.L$0 = obj;
        return mab;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00dd A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
        // Method dump skipped, instructions count: 225
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mab.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(ProducerScope<? super f.b> producerScope, Continuation<? super Unit> continuation) {
        return ((mab) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
