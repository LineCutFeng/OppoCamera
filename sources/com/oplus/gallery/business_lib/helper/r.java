package com.oplus.gallery.business_lib.helper;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.mp1;
import com.oplus.aiunit.vision.wv7;
import com.oplus.aiunit.vision.y18;
import com.oplus.aiunit.vision.yv7;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class r extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ Context $context;
    final /* synthetic */ fue $itemPath;
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.BottomMenuHelper$downloadAndSubmitSelection$1$1$1", f = "BottomMenuHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ Context $context;
        final /* synthetic */ BaseActivity $it;
        final /* synthetic */ fue $itemPath;
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        int label;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* renamed from: com.oplus.gallery.business_lib.helper.r$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0662a implements y18 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ BottomMenuHelper f13570a;
            public final /* synthetic */ Context b;
            public final /* synthetic */ Lifecycle c;
            public final /* synthetic */ fue d;
            public final /* synthetic */ TrackCallerEntry e;
            public final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper f;

            public C0662a(BottomMenuHelper bottomMenuHelper, Lifecycle lifecycle, Context context, fue fue, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
                this.f13570a = bottomMenuHelper;
                this.b = context;
                this.c = lifecycle;
                this.d = fue;
                this.e = trackCallerEntry;
                this.f = lifecycleCallbackWrapper;
            }

            @Override // com.oplus.aiunit.vision.y18
            public final void a(int i, String str, boolean z) {
                if (z) {
                    BottomMenuHelper bottomMenuHelper = this.f13570a;
                    Context context = this.b;
                    Lifecycle lifecycle = this.c;
                    fue fue = this.d;
                    TrackCallerEntry trackCallerEntry = this.e;
                    BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.f;
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    bottomMenuHelper.R(context, lifecycle, fue, trackCallerEntry, lifecycleCallbackWrapper);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BottomMenuHelper bottomMenuHelper, Set<fue> set, BaseActivity baseActivity, Context context, Lifecycle lifecycle, fue fue, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = bottomMenuHelper;
            this.$set = set;
            this.$it = baseActivity;
            this.$context = context;
            this.$lifecycle = lifecycle;
            this.$itemPath = fue;
            this.$trackCallerEntry = trackCallerEntry;
            this.$callbackWrapper = lifecycleCallbackWrapper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$set, this.$it, this.$context, this.$lifecycle, this.$itemPath, this.$trackCallerEntry, this.$callbackWrapper, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList d = BottomMenuHelper.d(this.this$0, CollectionsKt.toList(this.$set));
                BaseActivity baseActivity = this.$it;
                Intrinsics.checkNotNullExpressionValue(baseActivity, "$it");
                yv7 yv7 = new yv7(baseActivity, d, new C0662a(this.this$0, this.$lifecycle, this.$context, this.$itemPath, this.$trackCallerEntry, this.$callbackWrapper), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MOVE_TO_SAFE_BOX);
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r(BottomMenuHelper bottomMenuHelper, Lifecycle lifecycle, Context context, fue fue, TrackCallerEntry trackCallerEntry, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$lifecycle = lifecycle;
        this.$context = context;
        this.$itemPath = fue;
        this.$trackCallerEntry = trackCallerEntry;
        this.$callbackWrapper = lifecycleCallbackWrapper;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<fue> set) {
        BaseActivity baseActivity;
        Intrinsics.checkNotNullParameter(set, "set");
        WeakReference<BaseActivity> weakReference = this.this$0.f13559a;
        if (weakReference != null && (baseActivity = weakReference.get()) != null) {
            Lifecycle lifecycle = this.$lifecycle;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getIO(), null, new a(this.this$0, set, baseActivity, this.$context, lifecycle, this.$itemPath, this.$trackCallerEntry, this.$callbackWrapper, null), 2, null);
        }
    }
}
