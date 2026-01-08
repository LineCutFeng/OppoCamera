package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionDownloadFinishedType;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: StyleDownloadListenerImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.StyleDownloadListenerImpl$onFinish$1", f = "StyleDownloadListenerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StyleDownloadListenerImpl$onFinish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CaptionStyleItem $item;
    int label;
    final /* synthetic */ StyleDownloadListenerImpl this$0;

    /* compiled from: StyleDownloadListenerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.StyleDownloadListenerImpl$onFinish$1$1", f = "StyleDownloadListenerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.caption.resource.StyleDownloadListenerImpl$onFinish$1$1  reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            return new AnonymousClass1(styleDownloadListenerImpl, captionStyleItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                styleDownloadListenerImpl.notifyItemChangedCallback.invoke(captionStyleItem, Boxing.boxInt(styleDownloadListenerImpl.position), Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: StyleDownloadListenerImpl.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CaptionDownloadFinishedType.values().length];
            try {
                iArr[CaptionDownloadFinishedType.STYLE_DOWNLOAD_FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CaptionDownloadFinishedType.FONT_DOWNLOAD_FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StyleDownloadListenerImpl$onFinish$1(CaptionStyleItem captionStyleItem, StyleDownloadListenerImpl styleDownloadListenerImpl, Continuation<? super StyleDownloadListenerImpl$onFinish$1> continuation) {
        super(2, continuation);
        this.$item = captionStyleItem;
        this.this$0 = styleDownloadListenerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StyleDownloadListenerImpl$onFinish$1(this.$item, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = WhenMappings.$EnumSwitchMapping$0[this.$item.getDownloadFinishedType().ordinal()];
            if (i == 1) {
                this.this$0.processDownloadedStyle(this.$item);
            } else if (i == 2) {
                this.this$0.processDownloadedFont(this.$item);
            }
            if ((this.this$0.isStyleDownloaded) && (this.this$0.isFontDownloaded)) {
                LifecycleCoroutineScope lifecycleCoroutineScope = this.this$0.captionScope;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                final StyleDownloadListenerImpl styleDownloadListenerImpl = this.this$0;
                final CaptionStyleItem captionStyleItem = this.$item;
                Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, main, null, new AnonymousClass1(null), 2, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StyleDownloadListenerImpl$onFinish$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
