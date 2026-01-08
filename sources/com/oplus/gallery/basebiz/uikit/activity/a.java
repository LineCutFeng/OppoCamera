package com.oplus.gallery.basebiz.uikit.activity;

import android.content.Context;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qz1;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.uul;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.activity.BaseActivity$Companion$logCurrentTemperature$1", f = "BaseActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $appContext;
    final /* synthetic */ String $clazzSimpleName;
    final /* synthetic */ String $tag;
    int label;

    /* compiled from: BaseActivity.kt */
    /* renamed from: com.oplus.gallery.basebiz.uikit.activity.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0642a extends Lambda implements Function0<String> {
        final /* synthetic */ int $batteryLevel;
        final /* synthetic */ String $clazzSimpleName;
        final /* synthetic */ String $currentTime;
        final /* synthetic */ String $tag;
        final /* synthetic */ float $temperature;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0642a(String str, String str2, float f, int i, String str3) {
            super(0);
            this.$tag = str;
            this.$clazzSimpleName = str2;
            this.$temperature = f;
            this.$batteryLevel = i;
            this.$currentTime = str3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$tag + ": <" + this.$clazzSimpleName + "> currentTemperature:" + this.$temperature + ", battery:" + this.$batteryLevel + ",cpu=" + PerformanceLevelUtils.b() + ",time:" + this.$currentTime;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, String str, String str2, Continuation<? super a> continuation) {
        super(2, continuation);
        this.$appContext = context;
        this.$tag = str;
        this.$clazzSimpleName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.$appContext, this.$tag, this.$clazzSimpleName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String i = uam.i();
            kg8.H("BaseActivity", 3, new C0642a(this.$tag, this.$clazzSimpleName, uul.a(), (int) (qz1.a(this.$appContext) * 100.0f), i));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
