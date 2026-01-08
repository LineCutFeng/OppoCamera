package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.vision.d19;
import com.oplus.aiunit.vision.e39;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.g59;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o59;
import com.oplus.aiunit.vision.p59;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.xzb;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$gifSynthesisStatusFlowData$1", f = "GifSynthesisViewModel.kt", i = {}, l = {1492}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class h extends SuspendLambda implements Function2<ProducerScope<? super GifSynthesisViewModel.a>, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<fue> $listPath;
    final /* synthetic */ Size $size;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a implements e39 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ProducerScope<GifSynthesisViewModel.a> f15294a;
        public final /* synthetic */ GifSynthesisViewModel b;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$a> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ProducerScope<? super GifSynthesisViewModel.a> producerScope, GifSynthesisViewModel gifSynthesisViewModel) {
            this.f15294a = producerScope;
            this.b = gifSynthesisViewModel;
        }

        @Override // com.oplus.aiunit.vision.e39
        public final void a(double d) {
            ChannelsKt.trySendBlocking(this.f15294a, new GifSynthesisViewModel.a.c(d));
        }

        @Override // com.oplus.aiunit.vision.e39
        public final void b(String str, String str2, float f, float f2) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            Intrinsics.checkNotNullParameter(str2, "fileName");
            GifSynthesisViewModel gifSynthesisViewModel = this.b;
            if (!gifSynthesisViewModel.x) {
                gifSynthesisViewModel.y = true;
                ChannelsKt.trySendBlocking(this.f15294a, new GifSynthesisViewModel.a.C0986a(str, str2));
            }
            SendChannel.DefaultImpls.close$default(this.f15294a.getChannel(), null, 1, null);
        }

        @Override // com.oplus.aiunit.vision.e39
        public final void c(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "fileName");
            GifSynthesisViewModel.a.b bVar = new GifSynthesisViewModel.a.b(i, str);
            ProducerScope<GifSynthesisViewModel.a> producerScope = this.f15294a;
            ChannelsKt.trySendBlocking(producerScope, bVar);
            SendChannel.DefaultImpls.close$default(producerScope.getChannel(), null, 1, null);
            this.b.J();
        }

        @Override // com.oplus.aiunit.vision.e39
        public final void d() {
            GifSynthesisViewModel.a.e eVar = GifSynthesisViewModel.a.e.f15288a;
            ProducerScope<GifSynthesisViewModel.a> producerScope = this.f15294a;
            ChannelsKt.trySendBlocking(producerScope, eVar);
            SendChannel.DefaultImpls.close$default(producerScope.getChannel(), null, 1, null);
            this.b.J();
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[gifSynthesisStatusFlowData] first bitmap is null";
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[gifSynthesisStatusFlowData] first mediaItem is null";
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.e("GifSynthesisViewModel", "[gifSynthesisStatusFlowData] awaitClose", null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(GifSynthesisViewModel gifSynthesisViewModel, List<fue> list, Size size, Continuation<? super h> continuation) {
        super(2, continuation);
        this.this$0 = gifSynthesisViewModel;
        this.$listPath = list;
        this.$size = size;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        h hVar = new h(this.this$0, this.$listPath, this.$size, continuation);
        hVar.L$0 = obj;
        return hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<fue> list;
        RectF rectF;
        ArrayList arrayList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
            gifSynthesisViewModel.x = false;
            gifSynthesisViewModel.y = false;
            ChannelsKt.trySendBlocking(producerScope, GifSynthesisViewModel.a.d.f15287a);
            qlc i2 = fwb.i((fue) CollectionsKt.first((List<? extends Object>) this.$listPath), false, false);
            if (i2 != null) {
                GifSynthesisViewModel gifSynthesisViewModel2 = this.this$0;
                List<fue> list2 = this.$listPath;
                Size size = this.$size;
                Bitmap O = gifSynthesisViewModel2.O(i2);
                if (O != null) {
                    int i3 = GifSynthesisViewModel.c.f15290a[gifSynthesisViewModel2.d.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            arrayList = CollectionsKt.reversed(list2);
                        } else if (i3 == 3) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(list2);
                            arrayList = arrayList2;
                            if (list2.size() > 2) {
                                arrayList2.addAll(CollectionsKt.reversed(list2.subList(1, list2.size() - 1)));
                                arrayList = arrayList2;
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        list = arrayList;
                    } else {
                        list = list2;
                    }
                    RectF rectF2 = new RectF(0.0f, 0.0f, (float) O.getWidth(), (float) O.getHeight());
                    ClipRatio clipRatio = gifSynthesisViewModel2.c;
                    if (clipRatio == ClipRatio.RATIO_ORIGINAL) {
                        rectF = rectF2;
                    } else {
                        rectF = xzb.d(clipRatio.getValue(), rectF2);
                    }
                    float f = 1.0f / gifSynthesisViewModel2.b;
                    a aVar = new a(producerScope, gifSynthesisViewModel2);
                    String a2 = g59.a();
                    if (a2 == null) {
                        aVar.c(1, "");
                    } else {
                        gifSynthesisViewModel2.p = new d19(list.size(), a2, f, GifSynthesisViewModel.U(gifSynthesisViewModel2.f), aVar);
                        gifSynthesisViewModel2.v = BuildersKt__Builders_commonKt.async$default(gifSynthesisViewModel2, null, null, new o59(gifSynthesisViewModel2, list, rectF2, rectF, size, aVar, null), 3, null);
                        gifSynthesisViewModel2.w = BuildersKt__Builders_commonKt.async$default(gifSynthesisViewModel2, null, null, new p59(gifSynthesisViewModel2, null), 3, null);
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    kg8.i("GifSynthesisViewModel", b.INSTANCE, 2);
                    gifSynthesisViewModel2.J();
                    ChannelsKt.trySendBlocking(producerScope, new GifSynthesisViewModel.a.b(1, ""));
                    Boxing.boxBoolean(SendChannel.DefaultImpls.close$default(producerScope.getChannel(), null, 1, null));
                }
            } else {
                GifSynthesisViewModel gifSynthesisViewModel3 = this.this$0;
                kg8.i("GifSynthesisViewModel", c.INSTANCE, 2);
                gifSynthesisViewModel3.J();
                ChannelsKt.trySendBlocking(producerScope, new GifSynthesisViewModel.a.b(1, ""));
                Boxing.boxBoolean(SendChannel.DefaultImpls.close$default(producerScope.getChannel(), null, 1, null));
            }
            d dVar = d.INSTANCE;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, dVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(ProducerScope<? super GifSynthesisViewModel.a> producerScope, Continuation<? super Unit> continuation) {
        return ((h) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
