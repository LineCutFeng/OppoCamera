package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OutUriConvert.kt */
/* loaded from: classes8.dex */
public final class vue extends cme<fue, Uri> {

    /* compiled from: OutUriConvert.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.PathToUriConvert$convert$map$1", f = "OutUriConvert.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<fue, ? extends Uri>>, Object> {
        final /* synthetic */ fue $original;
        int label;
        final /* synthetic */ vue this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vue vue, fue fue, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = vue;
            this.$original = fue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$original, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                vue vue = this.this$0;
                Set of = SetsKt.setOf(this.$original);
                this.label = 1;
                obj = vue.b(of, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<fue, ? extends Uri>> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vue(SelectionActivity selectionActivity, qqm qqm) {
        super(selectionActivity, qqm);
        Intrinsics.checkNotNullParameter(selectionActivity, "activity");
    }

    /* renamed from: c */
    public final Uri convert(fue fue) {
        if (fue == null) {
            return null;
        }
        Map map = (Map) BuildersKt__BuildersKt.runBlocking$default(null, new a(this, fue, null), 1, null);
        qlc h = fwb.h(fue);
        if (h == null) {
            return null;
        }
        Uri uri = (Uri) map.get(fue);
        if (uri == null) {
            uri = vlc.f(h);
        }
        return uri;
    }
}
