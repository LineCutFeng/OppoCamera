package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoMenuEditActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule$downloadOriginalAndEdit$2", f = "PhotoMenuEditActionRule.kt", i = {}, l = {852}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class k7g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isCallFromXDRDialog;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ FileProcessScene $scene;
    int label;
    final /* synthetic */ x6g this$0;

    /* compiled from: PhotoMenuEditActionRule.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule$downloadOriginalAndEdit$2$1", f = "PhotoMenuEditActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCallFromXDRDialog;
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ FileProcessScene $scene;
        final /* synthetic */ Drawable $thumbnail;
        int label;
        final /* synthetic */ x6g this$0;

        /* compiled from: PhotoMenuEditActionRule.kt */
        /* renamed from: com.oplus.aiunit.vision.k7g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0287a extends Lambda implements Function2<Integer, String, Unit> {
            final /* synthetic */ Function0<Unit> $onDone;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0287a(Function0<Unit> function0) {
                super(2);
                this.$onDone = function0;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                invoke(num.intValue(), str);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, String str) {
                this.$onDone.invoke();
            }
        }

        /* compiled from: PhotoMenuEditActionRule.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ boolean $isCallFromXDRDialog;
            final /* synthetic */ qlc $mediaItem;
            final /* synthetic */ Function0<Unit> $onDone;
            final /* synthetic */ Drawable $thumbnail;
            final /* synthetic */ x6g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(x6g x6g, qlc qlc, Function0<Unit> function0, Drawable drawable, boolean z) {
                super(0);
                this.this$0 = x6g;
                this.$mediaItem = qlc;
                this.$onDone = function0;
                this.$thumbnail = drawable;
                this.$isCallFromXDRDialog = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                x6g x6g = this.this$0;
                qlc qlc = this.$mediaItem;
                Function0<Unit> function0 = this.$onDone;
                Drawable drawable = this.$thumbnail;
                boolean z = this.$isCallFromXDRDialog;
                VideoEditSpecHelper videoEditSpecHelper = x6g.z;
                x6g.x(qlc, function0, drawable, z);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(x6g x6g, FileProcessScene fileProcessScene, Function0<Unit> function0, qlc qlc, Drawable drawable, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = x6g;
            this.$scene = fileProcessScene;
            this.$onDone = function0;
            this.$mediaItem = qlc;
            this.$thumbnail = drawable;
            this.$isCallFromXDRDialog = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$scene, this.$onDone, this.$mediaItem, this.$thumbnail, this.$isCallFromXDRDialog, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.c.D().j(this.this$0.l, this.$scene, new C0287a(this.$onDone), new b(this.this$0, this.$mediaItem, this.$onDone, this.$thumbnail, this.$isCallFromXDRDialog));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k7g(x6g x6g, qlc qlc, FileProcessScene fileProcessScene, Function0<Unit> function0, boolean z, Continuation<? super k7g> continuation) {
        super(2, continuation);
        this.this$0 = x6g;
        this.$mediaItem = qlc;
        this.$scene = fileProcessScene;
        this.$onDone = function0;
        this.$isCallFromXDRDialog = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k7g(this.this$0, this.$mediaItem, this.$scene, this.$onDone, this.$isCallFromXDRDialog, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f5m s = x6g.s(this.$mediaItem, this.this$0);
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, this.$scene, this.$onDone, this.$mediaItem, s, this.$isCallFromXDRDialog, null);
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
        return ((k7g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
