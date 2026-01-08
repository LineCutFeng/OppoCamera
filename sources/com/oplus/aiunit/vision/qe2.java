package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.dka;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.transition.BrightenPreviewTransitionCompatLHDR$loadHdrContent$1", f = "BrightenPreviewTransitionCompatLHDR.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class qe2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    int label;
    final /* synthetic */ je2 this$0;

    /* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadHdrContent] isSupportHdrImagePresent false, do nothing.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qe2(qlc qlc, je2 je2, Continuation<? super qe2> continuation) {
        super(2, continuation);
        this.$mediaItem = qlc;
        this.this$0 = je2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qe2(this.$mediaItem, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        up9 up9;
        IBrightenSession iBrightenSession;
        pxa b;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("BrightenPreviewTransitionCompatLHDR.loadLocalHdrContent");
            qlc qlc = this.$mediaItem;
            je2 je2 = this.this$0;
            if ((!vlc.p(qlc) || !je2.b.C().t()) && ((!vlc.w(qlc) || !je2.b.C().v()) && !kr7.g(qlc))) {
                kg8.c("BrightenPreviewTransitionCompatLHDR", 3, a.INSTANCE);
            } else {
                i9f C = je2.b.C();
                C.getClass();
                Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                sxi a2 = txi.a(qlc);
                if (a2 == null) {
                    kg8.H("PhotoBrightenViewModel", 3, new baf(qlc));
                } else {
                    dka dka = (dka) C.A.getValue();
                    if (!(dka == null || (b = dka.a.b(dka, a2, null, up9.class, 14)) == null)) {
                        up9 = (up9) b.f8733a;
                        je2.g = up9;
                        if (!(up9 == null || (iBrightenSession = je2.h) == null)) {
                            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(je2.b), tfj.b(Dispatchers.INSTANCE), null, new ve2(iBrightenSession, up9, je2, null), 2, null);
                        }
                        kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "[loadHdrContent] filePath = " + que.b.a(qlc.w()) + " content:" + je2.g + " end ");
                    }
                }
                up9 = null;
                je2.g = up9;
                if (up9 == null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(je2.b), tfj.b(Dispatchers.INSTANCE), null, new ve2(iBrightenSession, up9, je2, null), 2, null);
                }
                kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "[loadHdrContent] filePath = " + que.b.a(qlc.w()) + " content:" + je2.g + " end ");
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qe2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
