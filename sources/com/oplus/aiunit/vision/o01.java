package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.dfm.ICloudSyncRouterRegister;
import com.oplus.gallery.basebiz.dfm.ICollageRouterRegister;
import com.oplus.gallery.basebiz.dfm.IPictureEditorRouterRegister;
import com.oplus.gallery.basebiz.dfm.ISharedAlbumRouterRegister;
import com.oplus.gallery.basebiz.dfm.IVideoEditorRouterRegister;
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

/* compiled from: App.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.App$registerPluginRouter$1", f = "App.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class o01 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    /* compiled from: App.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            zdh.b(ICloudSyncRouterRegister.class);
            zdh.b(IPictureEditorRouterRegister.class);
            zdh.b(IVideoEditorRouterRegister.class);
            zdh.b(ICollageRouterRegister.class);
            zdh.b(ISharedAlbumRouterRegister.class);
        }
    }

    public o01(Continuation<? super o01> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o01(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("App.registerPluginRouter", a.INSTANCE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o01) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
