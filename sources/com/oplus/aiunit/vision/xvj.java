package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import com.oplus.gallery.sharepage.SendMediaFragment;
import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SendMediaFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.SendMediaFragment$downloadOriginalPhoto$2", f = "SendMediaFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class xvj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $localActivity;
    final /* synthetic */ Set<fue> $selectedItems;
    final /* synthetic */ Function1<Set<fue>, Unit> $successCallback;
    int label;
    final /* synthetic */ SendMediaFragment this$0;

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadOriginalPhoto] Execute file process task";
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b implements y18 {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f12293a;
        public final /* synthetic */ SendMediaFragment b;
        public final /* synthetic */ Function1<Set<fue>, Unit> c;
        public final /* synthetic */ Set<fue> d;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.Set<com.oplus.aiunit.vision.fue>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(FragmentActivity fragmentActivity, SendMediaFragment sendMediaFragment, Function1<? super Set<fue>, Unit> function1, Set<fue> set) {
            this.f12293a = fragmentActivity;
            this.b = sendMediaFragment;
            this.c = function1;
            this.d = set;
        }

        @Override // com.oplus.aiunit.vision.y18
        public final void a(int i, String str, boolean z) {
            boolean z2;
            boolean z3;
            kg8.c("SendMediaFragment", 3, new yvj(z, i, str));
            if (z) {
                if (this.f12293a.isFinishing() || this.f12293a.isDestroyed()) {
                    kg8.H("SendMediaFragment", 3, zvj.INSTANCE);
                    return;
                }
                SendMediaFragment sendMediaFragment = this.b;
                FragmentActivity fragmentActivity = this.f12293a;
                int i2 = SendMediaFragment.j0;
                qqm qqm = new qqm(fragmentActivity, sendMediaFragment.c2(), TransformMode.APP_CACHE);
                qqm.c(TransformType.HEIF);
                qqm.c(TransformType.HDR_VIDEO);
                qqm.c(TransformType.OLIVE);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new bpj(null), 2, null);
                if (i == 200) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i != 304 || !this.b.a0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z2 || z3) {
                    SendMediaFragment sendMediaFragment2 = this.b;
                    awj awj = new awj(this.c, this.d);
                    sendMediaFragment2.getClass();
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sendMediaFragment2), tfj.f(Dispatchers.INSTANCE), null, new owj(sendMediaFragment2, z3, false, awj, null), 2, null);
                    return;
                }
                fw4.b(LifecycleOwnerKt.getLifecycleScope(this.b), new bwj(this.c, this.d));
            }
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ SendMediaFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SendMediaFragment sendMediaFragment) {
            super(0);
            this.this$0 = sendMediaFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadOriginalPhoto] canceled : lifecycle.currentState = " + this.this$0.getLifecycle().getCurrentState();
        }
    }

    /* compiled from: SendMediaFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ SendMediaFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SendMediaFragment sendMediaFragment) {
            super(0);
            this.this$0 = sendMediaFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadOriginalPhoto] execute : lifecycle.currentState = " + this.this$0.getLifecycle().getCurrentState();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.Set<com.oplus.aiunit.vision.fue>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xvj(FragmentActivity fragmentActivity, Set<fue> set, SendMediaFragment sendMediaFragment, Function1<? super Set<fue>, Unit> function1, Continuation<? super xvj> continuation) {
        super(2, continuation);
        this.$localActivity = fragmentActivity;
        this.$selectedItems = set;
        this.this$0 = sendMediaFragment;
        this.$successCallback = function1;
    }

    public static final void invokeSuspend$lambda$0(SendMediaFragment sendMediaFragment) {
        kg8.H("SendMediaFragment", 3, new c(sendMediaFragment));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xvj(this.$localActivity, this.$selectedItems, this.this$0, this.$successCallback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.c("SendMediaFragment", 3, a.INSTANCE);
            yv7 yv7 = new yv7(this.$localActivity, new ArrayList(this.$selectedItems), new b(this.$localActivity, this.this$0, this.$successCallback, this.$selectedItems), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_SHARE);
            yv7.a();
            yv7.g = new qk2(this.this$0, 3);
            mp1 b2 = yv7.b();
            if (b2 != null) {
                SendMediaFragment sendMediaFragment = this.this$0;
                wv7.c(b2);
                Lifecycle lifecycle = sendMediaFragment.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                Intrinsics.checkNotNullParameter(b2, "<this>");
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b2));
                kg8.c("SendMediaFragment", 3, new d(sendMediaFragment));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xvj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
