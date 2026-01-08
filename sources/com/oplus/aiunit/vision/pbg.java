package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.Map;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuLnSActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuLnSActionRule$doSaveAction$1", f = "PhotoMenuLnSActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class pbg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $fileUri;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ String $packageName;
    int label;
    final /* synthetic */ lbg this$0;

    /* compiled from: PhotoMenuLnSActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ Function0<Unit> $onDone;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(2);
            this.$onDone = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
            this.$onDone.invoke();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pbg(lbg lbg, String str, Uri uri, Function0<Unit> function0, Continuation<? super pbg> continuation) {
        super(2, continuation);
        this.this$0 = lbg;
        this.$packageName = str;
        this.$fileUri = uri;
        this.$onDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pbg(this.this$0, this.$packageName, this.$fileUri, this.$onDone, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            zrb zrb = new zrb();
            BaseFragment baseFragment = this.this$0.k;
            Intrinsics.checkNotNullParameter(baseFragment, "fragment");
            zrb.d = new WeakReference<>(baseFragment);
            zrb.e = 10;
            String str = this.$packageName;
            Intrinsics.checkNotNullParameter(str, "packageName");
            zrb.f = str;
            Uri uri = this.$fileUri;
            Intrinsics.checkNotNullParameter(uri, "savedResultUri");
            zrb.g = uri;
            jxc.f(42, zrb.a(), new a(this.$onDone), 8);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pbg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
