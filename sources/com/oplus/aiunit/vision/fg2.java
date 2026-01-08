package com.oplus.aiunit.vision;

import androidx.webkit.ProxyConfig;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BucketViewAction.kt */
@SourceDebugExtension({"SMAP\nBucketViewAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BucketViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/BucketViewAction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,392:1\n1#2:393\n*E\n"})
/* loaded from: classes8.dex */
public final class fg2 extends fln {
    public final String b = "BucketViewAction";

    /* compiled from: BucketViewAction.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.viewgallery.viewaction.BucketViewAction$onHandleIntent$1", f = "BucketViewAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ fue $itemPath;
        int label;
        final /* synthetic */ fg2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fg2 fg2, fue fue, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = fg2;
            this.$itemPath = fue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$itemPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            qwb qwb;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                fg2 fg2 = this.this$0;
                fue fue = this.$itemPath;
                fg2.getClass();
                MediaObject g = j45.g(fue);
                if (g instanceof qwb) {
                    qwb = (qwb) g;
                } else {
                    qwb = null;
                }
                if (qwb != null) {
                    fwb.h(fue);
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
    public fg2(ViewGalleryActivity viewGalleryActivity, l6b l6b) {
        super(viewGalleryActivity, l6b);
        Intrinsics.checkNotNullParameter(viewGalleryActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final String b() {
        return this.b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00af, code lost:
        if (r8.equals("from_camera") == false) goto L_0x0128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01e6, code lost:
        if (r4 == null) goto L_0x01ea;
     */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0208 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x020a  */
    @Override // com.oplus.aiunit.vision.fln
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(com.oplus.aiunit.vision.ka7 r24, android.content.Intent r25) {
        /*
        // Method dump skipped, instructions count: 696
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fg2.d(com.oplus.aiunit.vision.ka7, android.content.Intent):boolean");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final void e(l6b l6b) {
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        l6b.a("android.intent.action.VIEW");
        l6b.a("com.android.camera.action.REVIEW");
        l6b.b("android.intent.category.DEFAULT");
        l6b.b("android.intent.category.BROWSABLE");
        l6b.d(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        l6b.d(ProxyConfig.MATCH_HTTP);
        l6b.d(ProxyConfig.MATCH_HTTPS);
        l6b.d("content");
        l6b.c(VideoUtils.IMAGE_UNSPECIFIED);
        l6b.c(VideoUtils.VIDEO_UNSPECIFIED);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b3, code lost:
        r9 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String i(android.content.Intent r9) {
        /*
        // Method dump skipped, instructions count: 267
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fg2.i(android.content.Intent):java.lang.String");
    }
}
