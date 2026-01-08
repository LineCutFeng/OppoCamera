package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import android.util.Size;
import com.oplus.aiunit.vision.e39;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$gifSynthesisStatusForOliveFlowData$1", f = "GifSynthesisViewModel.kt", i = {}, l = {1402}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class i extends SuspendLambda implements Function2<ProducerScope<? super GifSynthesisViewModel.a>, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<GifSynthesisDataManager.b> $oliveThumbnailDataList;
    final /* synthetic */ Size $size;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a implements e39 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ProducerScope<GifSynthesisViewModel.a> f15295a;
        public final /* synthetic */ GifSynthesisViewModel b;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$a> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ProducerScope<? super GifSynthesisViewModel.a> producerScope, GifSynthesisViewModel gifSynthesisViewModel) {
            this.f15295a = producerScope;
            this.b = gifSynthesisViewModel;
        }

        @Override // com.oplus.aiunit.vision.e39
        public final void a(double d) {
            ChannelsKt.trySendBlocking(this.f15295a, new GifSynthesisViewModel.a.c(d));
        }

        @Override // com.oplus.aiunit.vision.e39
        public final void b(String str, String str2, float f, float f2) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            Intrinsics.checkNotNullParameter(str2, "fileName");
            GifSynthesisViewModel gifSynthesisViewModel = this.b;
            if (!gifSynthesisViewModel.x) {
                gifSynthesisViewModel.y = true;
                ChannelsKt.trySendBlocking(this.f15295a, new GifSynthesisViewModel.a.C0986a(str, str2));
            }
            SendChannel.DefaultImpls.close$default(this.f15295a.getChannel(), null, 1, null);
        }

        @Override // com.oplus.aiunit.vision.e39
        public final void c(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "fileName");
            GifSynthesisViewModel.a.b bVar = new GifSynthesisViewModel.a.b(i, str);
            ProducerScope<GifSynthesisViewModel.a> producerScope = this.f15295a;
            ChannelsKt.trySendBlocking(producerScope, bVar);
            SendChannel.DefaultImpls.close$default(producerScope.getChannel(), null, 1, null);
            this.b.J();
        }

        @Override // com.oplus.aiunit.vision.e39
        public final void d() {
            GifSynthesisViewModel.a.e eVar = GifSynthesisViewModel.a.e.f15288a;
            ProducerScope<GifSynthesisViewModel.a> producerScope = this.f15295a;
            ChannelsKt.trySendBlocking(producerScope, eVar);
            SendChannel.DefaultImpls.close$default(producerScope.getChannel(), null, 1, null);
            this.b.J();
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.e("GifSynthesisViewModel", "[gifSynthesisStatusFlowData] awaitClose", null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(GifSynthesisViewModel gifSynthesisViewModel, List<GifSynthesisDataManager.b> list, Size size, Continuation<? super i> continuation) {
        super(2, continuation);
        this.this$0 = gifSynthesisViewModel;
        this.$oliveThumbnailDataList = list;
        this.$size = size;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        i iVar = new i(this.this$0, this.$oliveThumbnailDataList, this.$size, continuation);
        iVar.L$0 = obj;
        return iVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
        // Method dump skipped, instructions count: 269
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(ProducerScope<? super GifSynthesisViewModel.a> producerScope, Continuation<? super Unit> continuation) {
        return ((i) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
