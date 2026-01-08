package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.aiunit.vision.q13;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: FontDownloadListenerImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.FontDownloadListenerImpl$onFinish$1", f = "FontDownloadListenerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class FontDownloadListenerImpl$onFinish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ CaptionFontItem $item;
    int label;
    final /* synthetic */ FontDownloadListenerImpl this$0;

    /* compiled from: FontDownloadListenerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.FontDownloadListenerImpl$onFinish$1$1", f = "FontDownloadListenerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.caption.resource.FontDownloadListenerImpl$onFinish$1$1  reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            return new AnonymousClass1(captionFontItem, d, fontDownloadListenerImpl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                captionFontItem.setDownloadState(1);
                captionFontItem.setLocalPath(d);
                fontDownloadListenerImpl.notifyItemChangedCallback.invoke(captionFontItem, Boxing.boxInt(fontDownloadListenerImpl.position), Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FontDownloadListenerImpl$onFinish$1(String str, CaptionFontItem captionFontItem, FontDownloadListenerImpl fontDownloadListenerImpl, Continuation<? super FontDownloadListenerImpl$onFinish$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$item = captionFontItem;
        this.this$0 = fontDownloadListenerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontDownloadListenerImpl$onFinish$1(this.$filePath, this.$item, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            File file = new File(this.$filePath);
            if (!q13.c(file)) {
                return Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(this.$item.getResourceMd5(), q13.a(file))) {
                return Unit.INSTANCE;
            }
            final String d = q13.d(this.$filePath);
            if (d.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LifecycleCoroutineScope lifecycleCoroutineScope = this.this$0.captionScope;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                final CaptionFontItem captionFontItem = this.$item;
                final FontDownloadListenerImpl fontDownloadListenerImpl = this.this$0;
                Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, main, null, new AnonymousClass1(null), 2, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontDownloadListenerImpl$onFinish$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
