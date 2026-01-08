package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditMultipleVideoOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.EditMultipleVideoOperation$downloadIfNeed$2$1", f = "EditMultipleVideoOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEditMultipleVideoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditMultipleVideoOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/EditMultipleVideoOperation$downloadIfNeed$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,239:1\n1#2:240\n*E\n"})
/* loaded from: classes8.dex */
public final class s26 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Fragment $this_apply;
    int label;
    final /* synthetic */ v26 this$0;

    /* compiled from: EditMultipleVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a implements y18 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Fragment f9732a;
        public final /* synthetic */ v26 b;

        public a(Fragment fragment, v26 v26) {
            this.f9732a = fragment;
            this.b = v26;
        }

        @Override // com.oplus.aiunit.vision.y18
        public final void a(int i, String str, boolean z) {
            Fragment fragment = this.f9732a;
            Intrinsics.checkNotNullExpressionValue(fragment, "$this_apply");
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragment), tfj.i(Dispatchers.INSTANCE), null, new r26(z, this.b, this.f9732a, i, str, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s26(Fragment fragment, v26 v26, Continuation<? super s26> continuation) {
        super(2, continuation);
        this.$this_apply = fragment;
        this.this$0 = v26;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s26(this.$this_apply, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Lifecycle lifecycle;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FragmentActivity activity = this.$this_apply.getActivity();
            if (activity != null) {
                v26 v26 = this.this$0;
                yv7 yv7 = new yv7(activity, v26.l, new a(this.$this_apply, v26), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MULTIPLE_VIDEO_EDIT);
                yv7.a();
                mp1 b = yv7.b();
                if (b != null) {
                    wv7.c(b);
                    WeakReference<Lifecycle> weakReference = v26.h;
                    if (!(weakReference == null || (lifecycle = weakReference.get()) == null)) {
                        Intrinsics.checkNotNull(lifecycle);
                        Intrinsics.checkNotNullParameter(b, "<this>");
                        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                        fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((s26) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
