package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import com.oplus.aiunit.vision.zz7;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.R$string;
import java.util.List;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: AiCompositionVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionVM$filterOptRep$1$onSingleReply$2", f = "AiCompositionVM.kt", i = {}, l = {448}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAiCompositionVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/AiCompositionVM$filterOptRep$1$onSingleReply$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,871:1\n1#2:872\n*E\n"})
/* loaded from: classes10.dex */
public final class c00 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $arg;
    final /* synthetic */ int $filterIndex;
    int label;
    final /* synthetic */ sz this$0;

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "filterKey: " + epc.c + ", filterType: " + epc.d;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c00(sz szVar, int i, int i2, Continuation<? super c00> continuation) {
        super(2, continuation);
        this.this$0 = szVar;
        this.$filterIndex = i;
        this.$arg = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c00(this.this$0, this.$filterIndex, this.$arg, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        c08 c08;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(100, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        d08 d08 = this.this$0.t;
        int i2 = this.$filterIndex;
        d08.getClass();
        c08 c082 = new c08((String) null, (String) null, 0.0f, (String) null, 0.0f, 0, false, (Float) null, (Float) null, (Float) null, (Rect[]) null, (hz1) null, 8191);
        List<zz7.b> list = d08.b;
        if (i2 <= list.size()) {
            c08 = d08.f;
            if (i2 == 0) {
                c08.p = false;
            } else {
                AvEffect.n nVar = list.get(i2 - 1).b;
                String str = xy7.f12325a.get(nVar.f14116a);
                if (str == null) {
                    str = nVar.f14116a;
                }
                c08 = new c08(str, nVar.b, 0.0f, c08.i, c08.k, 0, false, (Float) null, (Float) null, (Float) null, (Rect[]) null, (hz1) null, 8164);
            }
        } else {
            c08 = c082;
        }
        String str2 = "";
        if (!((Boolean) this.this$0.r.getValue()).booleanValue() || this.$arg != 1) {
            this.this$0.l.d(false);
            if (this.$filterIndex == 0) {
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                epc.c = str2;
                String string = this.this$0.d.getString(R$string.track_ai_composition_filter_name_no_filter);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Intrinsics.checkNotNullParameter(string, "<set-?>");
                epc.d = string;
            } else {
                String str3 = c08.i;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                epc.c = str3;
                Integer num = pz.f8753a.get(c08.i);
                String str4 = null;
                Context context = null;
                if (num != null) {
                    int intValue = num.intValue();
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    str4 = context.getString(intValue);
                }
                if (str4 != null) {
                    str2 = str4;
                }
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                epc.d = str2;
            }
            kg8.c("AiCompositionVM", 3, a.INSTANCE);
            this.this$0.l.e(c08, true);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        epc.c = str2;
        String string2 = this.this$0.d.getString(R$string.track_ai_composition_filter_name_no_filter);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Intrinsics.checkNotNullParameter(string2, "<set-?>");
        epc.d = string2;
        this.this$0.l.e(c08, false);
        this.this$0.l.d(true);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c00) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
