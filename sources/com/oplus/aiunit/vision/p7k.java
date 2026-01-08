package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.helper.ShareHelper$downloadOriginalPhoto$1", f = "ShareHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class p7k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ List<fue> $selectedItems;
    final /* synthetic */ t5o $session;
    final /* synthetic */ Function1<List<fue>, Unit> $successCallback;
    int label;

    /* compiled from: ShareHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a implements y18 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseActivity f8374a;
        public final /* synthetic */ t5o b;
        public final /* synthetic */ Function1<List<fue>, Unit> c;
        public final /* synthetic */ List<fue> d;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.aiunit.vision.fue>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(BaseActivity baseActivity, t5o t5o, Function1<? super List<fue>, Unit> function1, List<fue> list) {
            this.f8374a = baseActivity;
            this.b = t5o;
            this.c = function1;
            this.d = list;
        }

        @Override // com.oplus.aiunit.vision.y18
        public final void a(int i, String str, boolean z) {
            StringBuilder sb = new StringBuilder("[downloadOriginalPhoto-onFinished] success: ");
            sb.append(z);
            sb.append(" , errCode: ");
            sb.append(i);
            sb.append(" , errMsg: ");
            zr2.e(sb, str, "ShareHelper", null);
            if (z) {
                BaseActivity baseActivity = this.f8374a;
                if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
                    kg8.K("ShareHelper", "[downloadOriginalPhoto-onFinished] activity is invalid!", null);
                    return;
                }
                Lazy lazy = l7k.f6653a;
                Intrinsics.checkNotNullParameter(baseActivity, "localActivity");
                t5o t5o = this.b;
                Intrinsics.checkNotNullParameter(t5o, "session");
                qqm qqm = new qqm(baseActivity, t5o, TransformMode.APP_CACHE);
                qqm.c(TransformType.HEIF);
                qqm.c(TransformType.HDR_VIDEO);
                qqm.c(TransformType.OLIVE);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new bpj(null), 2, null);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseActivity), tfj.i(Dispatchers.INSTANCE), null, new o7k(this.c, this.d, null), 2, null);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.aiunit.vision.fue>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p7k(BaseActivity baseActivity, List<fue> list, t5o t5o, Function1<? super List<fue>, Unit> function1, Lifecycle lifecycle, Continuation<? super p7k> continuation) {
        super(2, continuation);
        this.$activity = baseActivity;
        this.$selectedItems = list;
        this.$session = t5o;
        this.$successCallback = function1;
        this.$lifecycle = lifecycle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p7k(this.$activity, this.$selectedItems, this.$session, this.$successCallback, this.$lifecycle, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BaseActivity baseActivity = this.$activity;
            List<fue> list = this.$selectedItems;
            yv7 yv7 = new yv7(baseActivity, list, new a(baseActivity, this.$session, this.$successCallback, list), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_SHARE);
            yv7.a();
            mp1 b = yv7.b();
            if (b != null) {
                Lifecycle lifecycle = this.$lifecycle;
                wv7.c(b);
                Intrinsics.checkNotNullParameter(b, "<this>");
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((p7k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
