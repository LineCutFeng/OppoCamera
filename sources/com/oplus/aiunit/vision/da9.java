package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class da9 extends Lambda implements Function1<ykh, Unit> {
    final /* synthetic */ xkh $preHandleCallback;
    final /* synthetic */ q99 this$0;

    /* compiled from: GroupPhotoAbilityImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoAbilityImpl$mainFramePreHandle$2$1", f = "GroupPhotoAbilityImpl.kt", i = {0}, l = {435}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ykh $faceFeatureList;
        final /* synthetic */ xkh $preHandleCallback;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ q99 this$0;

        /* compiled from: GroupPhotoAbilityImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.da9$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0146a extends Lambda implements Function0<String> {
            public static final C0146a INSTANCE = new C0146a();

            public C0146a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[mainFramePreHandle] get null faceFeatureList! mainFrame or one of extraFrame preHandle task failed!";
            }
        }

        /* compiled from: GroupPhotoAbilityImpl.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ ykh $faceFeatureList;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ykh ykh) {
                super(0);
                this.$faceFeatureList = ykh;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[mainFramePreHandle] all frame faceDetect done, start clustering. featureListSize=" + this.$faceFeatureList.f12589a.size() + FilenameUtils.EXTENSION_SEPARATOR;
            }
        }

        /* compiled from: GroupPhotoAbilityImpl.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[mainFramePreHandle] mainFrame faceCluster failed!";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ykh ykh, xkh xkh, q99 q99, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$faceFeatureList = ykh;
            this.$preHandleCallback = xkh;
            this.this$0 = q99;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$faceFeatureList, this.$preHandleCallback, this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ykh ykh = this.$faceFeatureList;
                if (ykh == null) {
                    kg8.H("GroupPhotoAbilityImpl", 3, C0146a.INSTANCE);
                    this.$preHandleCallback.a(-1, null, "preHandle result of main/sub task is null");
                    return Unit.INSTANCE;
                }
                kg8.c("GroupPhotoAbilityImpl", 3, new b(ykh));
                q99 q99 = this.this$0;
                ykh ykh2 = this.$faceFeatureList;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = q99.e3().e(ykh2);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ykh ykh3 = (ykh) obj;
            if (ykh3 == null) {
                xkh xkh = this.$preHandleCallback;
                kg8.H("GroupPhotoAbilityImpl", 3, c.INSTANCE);
                xkh.a(-1, null, "get null cluster result");
                return Unit.INSTANCE;
            }
            this.$preHandleCallback.a(0, ykh3, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public da9(xkh xkh, q99 q99) {
        super(1);
        this.$preHandleCallback = xkh;
        this.this$0 = q99;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ykh ykh) {
        invoke(ykh);
        return Unit.INSTANCE;
    }

    public final void invoke(ykh ykh) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new a(ykh, this.$preHandleCallback, this.this$0, null), 2, null);
    }
}
