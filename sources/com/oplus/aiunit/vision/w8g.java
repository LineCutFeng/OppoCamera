package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuEditActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule$trackPrivacyWatermarkClick$1", f = "PhotoMenuEditActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class w8g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    int label;
    final /* synthetic */ x6g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w8g(x6g x6g, qlc qlc, Continuation<? super w8g> continuation) {
        super(2, continuation);
        this.this$0 = x6g;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w8g(this.this$0, this.$mediaItem, continuation);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.ClickTrackTemplate] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        u3i u3;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            x6g x6g = this.this$0;
            VideoEditSpecHelper videoEditSpecHelper = x6g.z;
            aqa aqa = (aqa) x6g.s.getValue();
            if (!(aqa == null || (u3 = aqa.u3()) == null)) {
                qlc qlc = this.$mediaItem;
                x6g x6g2 = this.this$0;
                try {
                    ArrayList e = cjj.e(qlc.w());
                    th = 0;
                    if (e != null) {
                        String string = x6g2.l.getString(R$string.base_join_symbol);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        str = CollectionsKt___CollectionsKt.joinToString$default(e, string, null, null, 0, null, null, 62, null);
                    } else {
                        str = th;
                    }
                    h2h a0 = x6g2.c.a0();
                    boolean c = u3.c(qlc);
                    a0.d.b().getClass();
                    e9h.c("2006007062", th, new h9h(str, c), 2);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((w8g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
