package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoMenuLnSActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuLnSActionRule$doShareAction$1", f = "PhotoMenuLnSActionRule.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class rbg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $fileUri;
    final /* synthetic */ Function0<Unit> $onDone;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ lbg this$0;

    /* compiled from: PhotoMenuLnSActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuLnSActionRule$doShareAction$1$1", f = "PhotoMenuLnSActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ HashMap<String, Object> $paramMap;
        int label;
        final /* synthetic */ lbg this$0;

        /* compiled from: PhotoMenuLnSActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.rbg$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0424a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
            final /* synthetic */ Function0<Unit> $onDone;
            final /* synthetic */ lbg this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0424a(lbg lbg, Function0<Unit> function0) {
                super(2);
                this.this$0 = lbg;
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
                Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
                if (!Intrinsics.areEqual(str, "result_success")) {
                    this.this$0.r();
                }
                this.$onDone.invoke();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(HashMap<String, Object> hashMap, lbg lbg, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$paramMap = hashMap;
            this.this$0 = lbg;
            this.$onDone = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$paramMap, this.this$0, this.$onDone, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                jxc.f(43, this.$paramMap, new C0424a(this.this$0, this.$onDone), 8);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rbg(lbg lbg, Uri uri, Function0<Unit> function0, Continuation<? super rbg> continuation) {
        super(2, continuation);
        this.this$0 = lbg;
        this.$fileUri = uri;
        this.$onDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        rbg rbg = new rbg(this.this$0, this.$fileUri, this.$onDone, continuation);
        rbg.L$0 = obj;
        return rbg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ContentResolver contentResolver = this.this$0.c.getContext().getContentResolver();
            if (contentResolver != null) {
                str = contentResolver.getType(this.$fileUri);
            } else {
                str = null;
            }
            Context context = this.this$0.k.getContext();
            if (context == null || context.getApplicationContext() == null) {
                lbg lbg = this.this$0;
                Function0<Unit> function0 = this.$onDone;
                lbg.r();
                function0.invoke();
                kg8.o("PhotoMenuLnSActionRule", "[doShareAction] can't share because applicationContext is null", null);
                return Unit.INSTANCE;
            }
            Uri uri = this.$fileUri;
            lbg lbg2 = this.this$0;
            lsb lsb = new lsb();
            Intrinsics.checkNotNullParameter(uri, "uri");
            lsb.d = uri;
            lsb.f = str;
            WeakReference<BaseFragment> weakReference = new WeakReference<>(lbg2.k);
            Intrinsics.checkNotNullParameter(weakReference, "fragmentRef");
            lsb.e = weakReference;
            HashMap<String, Object> a2 = lsb.a();
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(a2, this.this$0, this.$onDone, null);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rbg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
