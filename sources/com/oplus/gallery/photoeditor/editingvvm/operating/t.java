package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.content.Context;
import com.oplus.aiunit.vision.b65;
import com.oplus.aiunit.vision.bia;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mse;
import com.oplus.aiunit.vision.ose;
import com.oplus.aiunit.vision.pse;
import com.oplus.aiunit.vision.xpa;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.inputarguments.InputsEditFrom;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$collectForParameterize$1", f = "RecoverPreviewManager.kt", i = {}, l = {301}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class t extends SuspendLambda implements Function2<ProducerScope<? super mse>, Continuation<? super Unit>, Object> {
    final /* synthetic */ b65 $dataSource;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* compiled from: RecoverPreviewManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$collectForParameterize$1$1", f = "RecoverPreviewManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nRecoverPreviewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$collectForParameterize$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,998:1\n29#2:999\n81#3:1000\n*S KotlinDebug\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$collectForParameterize$1$1\n*L\n290#1:999\n290#1:1000\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProducerScope<mse> $$this$callbackFlow;
        final /* synthetic */ b65 $dataSource;
        int label;
        final /* synthetic */ RecoverPreviewManager this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super com.oplus.aiunit.vision.mse> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RecoverPreviewManager recoverPreviewManager, b65 b65, ProducerScope<? super mse> producerScope, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = recoverPreviewManager;
            this.$dataSource = b65;
            this.$$this$callbackFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$dataSource, this.$$this$callbackFlow, continuation);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.pse, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context applicationContext = this.this$0.b.getApplication().getApplicationContext();
                th = 0;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(bia.class);
                } else {
                    autoCloseable = th;
                }
                bia bia = (bia) autoCloseable;
                if (bia != null) {
                    try {
                        ose z7 = bia.z7(this.$dataSource.f2226a);
                        if (z7 != null) {
                            b65 b65 = this.$dataSource;
                            ProducerScope<mse> producerScope = this.$$this$callbackFlow;
                            pse pse = z7.f8206a;
                            b65.h = pse.h();
                            producerScope.mo1583trySendJP2dKIU(new mse(z7.b, true, pse, 8));
                            SendChannel.DefaultImpls.close$default(producerScope, th, 1, th);
                            return Unit.INSTANCE;
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                ProducerScope<mse> producerScope2 = this.$$this$callbackFlow;
                producerScope2.mo1583trySendJP2dKIU(new mse("", false, th, 12));
                SendChannel.DefaultImpls.close$default(producerScope2, th, 1, th);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        /* compiled from: RecoverPreviewManager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[collectForParameterize]: finish";
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("RecoverPreviewManager", 3, a.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t(RecoverPreviewManager recoverPreviewManager, b65 b65, Continuation<? super t> continuation) {
        super(2, continuation);
        this.this$0 = recoverPreviewManager;
        this.$dataSource = b65;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        t tVar = new t(this.this$0, this.$dataSource, continuation);
        tVar.L$0 = obj;
        return tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        InputsEditFrom inputsEditFrom;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            xpa xpa = this.this$0.b.x;
            if (xpa != null) {
                str = (String) han.b(xpa, "InputArgumentsVM/EditType");
            } else {
                str = null;
            }
            xpa xpa2 = this.this$0.b.x;
            if (xpa2 != null) {
                inputsEditFrom = (InputsEditFrom) han.b(xpa2, "InputArgumentsVM/EditFrom");
            } else {
                inputsEditFrom = null;
            }
            if (!RecoverPreviewManager.a.a(str, inputsEditFrom, true)) {
                producerScope.mo1583trySendJP2dKIU(new mse("", false, null, 4));
                SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new a(this.this$0, this.$dataSource, producerScope, null), 3, null);
            b bVar = b.INSTANCE;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, bVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(ProducerScope<? super mse> producerScope, Continuation<? super Unit> continuation) {
        return ((t) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
