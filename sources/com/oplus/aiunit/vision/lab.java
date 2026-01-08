package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.d;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: IpuRecoverManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.ipu.IpuRecoverManager$getImageInfo$2", f = "IpuRecoverManager.kt", i = {}, l = {VibrateUtils.TYPE_STEPABLE_EDGE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class lab extends SuspendLambda implements Function2<ProducerScope<? super f.b>, Continuation<? super Unit>, Object> {
    final /* synthetic */ EditingVM $editingVM;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: IpuRecoverManager.kt */
    @SourceDebugExtension({"SMAP\nIpuRecoverManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IpuRecoverManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ipu/IpuRecoverManager$getImageInfo$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,277:1\n1#2:278\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ d $defaultOutputSin;
        final /* synthetic */ EditingVM $editingVM;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, EditingVM editingVM) {
            super(0);
            this.$defaultOutputSin = dVar;
            this.$editingVM = editingVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d dVar = this.$defaultOutputSin;
            a0k a0k = this.$editingVM.b;
            dVar.getClass();
            a0k.K(IAvSink.AvSinkType.OUTPUT, dVar);
        }
    }

    /* compiled from: IpuRecoverManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function3<Bitmap, rba, Integer, Unit> {
        final /* synthetic */ ProducerScope<f.b> $$this$callbackFlow;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super com.oplus.gallery.photoeditor.editingvvm.operating.f$b> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ProducerScope<? super f.b> producerScope) {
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

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lab(EditingVM editingVM, Continuation<? super lab> continuation) {
        super(2, continuation);
        this.$editingVM = editingVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        lab lab = new lab(this.$editingVM, continuation);
        lab.L$0 = obj;
        return lab;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            int i2 = wp4.b.b;
            d dVar = new d(new wh1(i2, i2), "", new b(producerScope));
            this.$editingVM.b.c(IAvSink.AvSinkType.OUTPUT, dVar);
            a aVar = new a(dVar, this.$editingVM);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(ProducerScope<? super f.b> producerScope, Continuation<? super Unit> continuation) {
        return ((lab) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
