package com.oplus.gallery.photoeditor.editingvvm.operating;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.a4a;
import com.oplus.aiunit.vision.b4a;
import com.oplus.aiunit.vision.c9a;
import com.oplus.aiunit.vision.di1;
import com.oplus.aiunit.vision.fhm;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.rhi;
import com.oplus.aiunit.vision.sg1;
import com.oplus.aiunit.vision.vm1;
import com.oplus.aiunit.vision.wh1;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.z8a;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$getContentEditFileImageInfo$2", f = "RecoverPreviewManager.kt", i = {}, l = {506}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class u extends SuspendLambda implements Function2<ProducerScope<? super f.b>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getContentEditFileImageInfo] start";
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<b4a, Unit> {
        final /* synthetic */ IAvAsset $asset;
        final /* synthetic */ com.oplus.gallery.framework.abilities.editing.sink.d $it;
        final /* synthetic */ c9a $this_apply;
        final /* synthetic */ IAvTrack $track;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(c9a c9a, IAvTrack iAvTrack, IAvAsset iAvAsset, com.oplus.gallery.framework.abilities.editing.sink.d dVar) {
            super(1);
            this.$this_apply = c9a;
            this.$track = iAvTrack;
            this.$asset = iAvAsset;
            this.$it = dVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
            invoke(b4a);
            return Unit.INSTANCE;
        }

        public final void invoke(b4a b4a) {
            Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
            a4a unused = this.$this_apply.a().c(this.$track, this.$asset, fhm.d, "");
            this.$this_apply.X().f12982a.b(IAvSink.AvSinkType.OUTPUT, this.$it);
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ RecoverPreviewManager this$0;

        /* compiled from: RecoverPreviewManager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j) {
                super(0);
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("[getContentEditFileImageInfo] end costTime = "));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(RecoverPreviewManager recoverPreviewManager, long j) {
            super(0);
            this.this$0 = recoverPreviewManager;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.g();
            kg8.c("RecoverPreviewManager", 5, new a(this.$startTime));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u(RecoverPreviewManager recoverPreviewManager, Uri uri, Continuation<? super u> continuation) {
        super(2, continuation);
        this.this$0 = recoverPreviewManager;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        u uVar = new u(this.this$0, this.$uri, continuation);
        uVar.L$0 = obj;
        return uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        c9a c9a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            kg8.c("RecoverPreviewManager", 5, a.INSTANCE);
            long currentTimeMillis = System.currentTimeMillis();
            RecoverPreviewManager recoverPreviewManager = this.this$0;
            Context applicationContext = recoverPreviewManager.c.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(z8a.class);
            } else {
                autoCloseable = null;
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a != null) {
                c9a = z8a.a.a(z8a, new vm1(), null, new rhi(recoverPreviewManager), 5);
            } else {
                c9a = null;
            }
            recoverPreviewManager.h = c9a;
            RecoverPreviewManager recoverPreviewManager2 = this.this$0;
            c9a c9a2 = recoverPreviewManager2.h;
            if (c9a2 != null) {
                Uri uri = this.$uri;
                di1 n = c9a2.a().n("SrcFileImageTrack", IAvTrack.AvTrackType.VIDEO);
                sg1 k = c9a2.a().k(uri, null, IAvAsset.AvAssetType.VIDEO);
                List unused = c9a2.n0().a(false, false);
                int i2 = wp4.b.b;
                com.oplus.gallery.framework.abilities.editing.sink.d dVar = new com.oplus.gallery.framework.abilities.editing.sink.d(new wh1(i2, i2), "contentEditBitmapSink", new b(producerScope));
                c9a2.a().a1(IAvSink.a.a(dVar), new c(c9a2, n, k, dVar));
                recoverPreviewManager2.l = dVar;
                d dVar2 = new d(recoverPreviewManager2, currentTimeMillis);
                this.L$0 = c9a2;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, dVar2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            c9a c9a3 = (c9a) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function3<Bitmap, rba, Integer, Unit> {
        final /* synthetic */ ProducerScope<f.b> $$this$callbackFlow;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super com.oplus.gallery.photoeditor.editingvvm.operating.f$b> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ProducerScope<? super f.b> producerScope) {
            super(3);
            this.$$this$callbackFlow = producerScope;
        }

        public final void invoke(Bitmap bitmap, rba rba, int i) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.$$this$callbackFlow.mo1583trySendJP2dKIU(new f.b(bitmap, rba, i));
            SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba, Integer num) {
            invoke(bitmap, rba, num.intValue());
            return Unit.INSTANCE;
        }
    }

    public final Object invoke(ProducerScope<? super f.b> producerScope, Continuation<? super Unit> continuation) {
        return ((u) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
