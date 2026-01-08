package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.net.UriKt;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSSaveResultCode;
import com.oplus.gallery.standard_lib.file.UriType;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$performSaveFile$2", f = "PhotoLnSViewModel.kt", i = {0}, l = {1373, 1392}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class z1g extends SuspendLambda implements Function2<ProducerScope<? super rrb>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ String $exportDirectoryName;
    final /* synthetic */ String $exportFileName;
    final /* synthetic */ boolean $isAsyncSave;
    final /* synthetic */ UriType $uriType;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.liftandshift.b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$performSaveFile$2$1", f = "PhotoLnSViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function4<LnSSaveResultCode, String, Uri, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProducerScope<rrb> $$this$callbackFlow;
        final /* synthetic */ boolean $isAsyncSave;
        final /* synthetic */ long $saveStartTime;
        final /* synthetic */ UriType $uriType;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;
        final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.liftandshift.b this$0;

        /* compiled from: PhotoLnSViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.z1g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0591a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isAsyncSave;
            final /* synthetic */ long $saveStartTime;
            final /* synthetic */ UriType $uriType;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0591a(long j, boolean z, UriType uriType) {
                super(0);
                this.$saveStartTime = j;
                this.$isAsyncSave = z;
                this.$uriType = uriType;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[performSaveFile] saveCostMills: ");
                long j = this.$saveStartTime;
                kg8 kg8 = kg8.f6299a;
                edo.a(j, sb, ", isAsyncSave: ");
                sb.append(this.$isAsyncSave);
                sb.append(", uriType: ");
                sb.append(this.$uriType);
                return sb.toString();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super com.oplus.aiunit.vision.rrb> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, com.oplus.gallery.photo_page.viewmodel.liftandshift.b bVar, ProducerScope<? super rrb> producerScope, long j, UriType uriType, Continuation<? super a> continuation) {
            super(4, continuation);
            this.$isAsyncSave = z;
            this.this$0 = bVar;
            this.$$this$callbackFlow = producerScope;
            this.$saveStartTime = j;
            this.$uriType = uriType;
        }

        public final Object invoke(LnSSaveResultCode lnSSaveResultCode, String str, Uri uri, Continuation<? super Unit> continuation) {
            a aVar = new a(this.$isAsyncSave, this.this$0, this.$$this$callbackFlow, this.$saveStartTime, this.$uriType, continuation);
            aVar.L$0 = lnSSaveResultCode;
            aVar.L$1 = str;
            aVar.L$2 = uri;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.oplus.aiunit.vision.rrb, T] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SendChannel<rrb> channel;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LnSSaveResultCode lnSSaveResultCode = (LnSSaveResultCode) this.L$0;
                String str = (String) this.L$1;
                Uri uri = (Uri) this.L$2;
                kg8.c("PhotoLnSViewModel", 3, new C0591a(this.$saveStartTime, this.$isAsyncSave, this.$uriType));
                if (this.$isAsyncSave) {
                    com.oplus.gallery.photo_page.viewmodel.liftandshift.b bVar = this.this$0;
                    channel = this.$$this$callbackFlow.getChannel();
                    Lazy<String> lazy = com.oplus.gallery.photo_page.viewmodel.liftandshift.b.D;
                    bVar.getClass();
                    if (lnSSaveResultCode == LnSSaveResultCode.SAVE_FAIL || uri == null) {
                        kg8.s("PhotoLnSViewModel", 3, null, new h1g(uri, str), 4);
                        ChannelsKt.trySendBlocking(channel, new rrb(lnSSaveResultCode, uri));
                        SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                    } else {
                        LnSSaveResultCode lnSSaveResultCode2 = LnSSaveResultCode.SAVE_SUCCESS;
                        try {
                            if (lnSSaveResultCode == lnSSaveResultCode2) {
                                try {
                                    if (oc7.g(uri)) {
                                        MediaStoreScannerHelper.h(bVar.c.getContext(), UriKt.toFile(uri).getPath(), false, null);
                                    }
                                    ChannelsKt.trySendBlocking(channel, new rrb(lnSSaveResultCode2, uri));
                                } catch (IllegalArgumentException e) {
                                    ChannelsKt.trySendBlocking(channel, new rrb(LnSSaveResultCode.SAVE_FAIL, uri));
                                    kg8.s("PhotoLnSViewModel", 3, null, new i1g(e), 4);
                                }
                                SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                            } else {
                                LnSSaveResultCode lnSSaveResultCode3 = LnSSaveResultCode.ASYNC_SAVE_RETURN;
                                if (lnSSaveResultCode == lnSSaveResultCode3) {
                                    ChannelsKt.trySendBlocking(channel, new rrb(lnSSaveResultCode3, uri));
                                }
                            }
                        } finally {
                        }
                    }
                } else {
                    com.oplus.gallery.photo_page.viewmodel.liftandshift.b bVar2 = this.this$0;
                    channel = this.$$this$callbackFlow.getChannel();
                    Lazy<String> lazy2 = com.oplus.gallery.photo_page.viewmodel.liftandshift.b.D;
                    bVar2.getClass();
                    LnSSaveResultCode lnSSaveResultCode4 = LnSSaveResultCode.SAVE_SUCCESS;
                    if (lnSSaveResultCode == lnSSaveResultCode4) {
                        try {
                            if (uri != null) {
                                try {
                                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    objectRef.element = new rrb(lnSSaveResultCode4, uri);
                                    if (oc7.g(uri)) {
                                        MediaStoreScannerHelper.h(bVar2.c.getContext(), UriKt.toFile(uri).getPath(), true, new yle(objectRef));
                                    }
                                    ChannelsKt.trySendBlocking(channel, objectRef.element);
                                } catch (IllegalArgumentException e2) {
                                    ChannelsKt.trySendBlocking(channel, new rrb(LnSSaveResultCode.SAVE_FAIL, uri));
                                    kg8.s("PhotoLnSViewModel", 3, null, new k1g(e2), 4);
                                }
                                SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                            }
                        } finally {
                        }
                    }
                    kg8.s("PhotoLnSViewModel", 3, null, new j1g(uri, str), 4);
                    ChannelsKt.trySendBlocking(channel, new rrb(lnSSaveResultCode, uri));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        /* compiled from: PhotoLnSViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[performSaveFile] awaitClose";
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("PhotoLnSViewModel", 3, a.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z1g(com.oplus.gallery.photo_page.viewmodel.liftandshift.b bVar, Bitmap bitmap, String str, String str2, boolean z, UriType uriType, Continuation<? super z1g> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$bitmap = bitmap;
        this.$exportDirectoryName = str;
        this.$exportFileName = str2;
        this.$isAsyncSave = z;
        this.$uriType = uriType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        z1g z1g = new z1g(this.this$0, this.$bitmap, this.$exportDirectoryName, this.$exportFileName, this.$isAsyncSave, this.$uriType, continuation);
        z1g.L$0 = obj;
        return z1g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope2 = (ProducerScope) this.L$0;
            long currentTimeMillis = System.currentTimeMillis();
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b bVar = this.this$0;
            Bitmap bitmap = this.$bitmap;
            String str = this.$exportDirectoryName;
            String str2 = this.$exportFileName;
            boolean z = this.$isAsyncSave;
            UriType uriType = this.$uriType;
            a aVar = new a(z, bVar, producerScope2, currentTimeMillis, uriType, null);
            this.L$0 = producerScope2;
            this.label = 1;
            if (bVar.e.b(bitmap, str, str2, z, uriType, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            producerScope = producerScope2;
        } else if (i == 1) {
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b bVar2 = b.INSTANCE;
        this.L$0 = null;
        this.label = 2;
        if (ProduceKt.awaitClose(producerScope, bVar2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(ProducerScope<? super rrb> producerScope, Continuation<? super Unit> continuation) {
        return ((z1g) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
