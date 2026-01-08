package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.OneShotPreDrawListener;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.sharepage.GalleryShareActivity;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.concurrent.atomic.AtomicInteger;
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

/* compiled from: GalleryShareActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.GalleryShareActivity$startGalleryShareAction$1", f = "GalleryShareActivity.kt", i = {}, l = {260, 279}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class et8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ GalleryShareActivity this$0;

    /* compiled from: GalleryShareActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startGalleryShareAction mediaSetPath is empty, finish share activity";
        }
    }

    /* compiled from: GalleryShareActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.GalleryShareActivity$startGalleryShareAction$1$2", f = "GalleryShareActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GalleryShareActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(GalleryShareActivity galleryShareActivity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = galleryShareActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.finish();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GalleryShareActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharepage.GalleryShareActivity$startGalleryShareAction$1$4$1", f = "GalleryShareActivity.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ fue $it;
        final /* synthetic */ String $mediaSetPath;
        final /* synthetic */ String $modelType;
        int label;
        final /* synthetic */ GalleryShareActivity this$0;

        /* compiled from: GalleryShareActivity.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.GalleryShareActivity$startGalleryShareAction$1$4$1$1", f = "GalleryShareActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ fue $it;
            final /* synthetic */ String $mediaSetPath;
            final /* synthetic */ String $modelType;
            int label;
            final /* synthetic */ GalleryShareActivity this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(GalleryShareActivity galleryShareActivity, fue fue, String str, String str2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = galleryShareActivity;
                this.$it = fue;
                this.$mediaSetPath = str;
                this.$modelType = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$it, this.$mediaSetPath, this.$modelType, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                View view;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    GalleryShareActivity galleryShareActivity = this.this$0;
                    if (!galleryShareActivity.Q) {
                        return Unit.INSTANCE;
                    }
                    galleryShareActivity.Q = false;
                    ViewGroup viewGroup = galleryShareActivity.T;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    if (this.this$0.v0()) {
                        GalleryShareActivity galleryShareActivity2 = this.this$0;
                        fue fue = this.$it;
                        String str = this.$mediaSetPath;
                        String str2 = this.$modelType;
                        galleryShareActivity2.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putString("view_data_id", str);
                        bundle.putString("model_type", str2);
                        bundle.putBoolean("is_show_share_delete", galleryShareActivity2.w0());
                        bundle.putBoolean("is_from_external", true);
                        bundle.putBoolean("order_revert", !galleryShareActivity2.u0());
                        l7k.f(galleryShareActivity2, bundle, fue, -1, fue, new dt8(galleryShareActivity2), new TrackCallerEntry(galleryShareActivity2.D, null, galleryShareActivity2.H, null, null, 26, null));
                    } else {
                        GalleryShareActivity galleryShareActivity3 = this.this$0;
                        fue fue2 = this.$it;
                        String str3 = this.$mediaSetPath;
                        String str4 = this.$modelType;
                        galleryShareActivity3.getClass();
                        lsj<fue> a2 = uue.c.a(-1);
                        AtomicInteger atomicInteger = lsj.h;
                        a2.l(fue2, true);
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("view_data_id", str3);
                        bundle2.putString("model_type", str4);
                        bundle2.putBoolean("is_show_share_delete", galleryShareActivity3.w0());
                        bundle2.putBoolean("is_from_external", true);
                        bundle2.putBoolean("order_revert", !galleryShareActivity3.u0());
                        bundle2.putString("key-media-path", fue2.toString());
                        bundle2.putInt("key_selection_data_id", a2.f6904a);
                        galleryShareActivity3.getIntent().putExtras(bundle2);
                        ((ShareInnerViewModel) galleryShareActivity3.R.getValue()).c0(galleryShareActivity3);
                        ShareViewBinding shareViewBinding = (ShareViewBinding) galleryShareActivity3.C;
                        if (shareViewBinding != null) {
                            shareViewBinding.h(galleryShareActivity3);
                        }
                        ShareViewBinding shareViewBinding2 = (ShareViewBinding) galleryShareActivity3.C;
                        if (!(shareViewBinding2 == null || (view = shareViewBinding2.e) == null)) {
                            OneShotPreDrawListener.add(view, new x9k(view, shareViewBinding2));
                        }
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
        public c(GalleryShareActivity galleryShareActivity, fue fue, String str, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = galleryShareActivity;
            this.$it = fue;
            this.$mediaSetPath = str;
            this.$modelType = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, this.$it, this.$mediaSetPath, this.$modelType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                a aVar = new a(this.this$0, this.$it, this.$mediaSetPath, this.$modelType, null);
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
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public et8(GalleryShareActivity galleryShareActivity, Continuation<? super et8> continuation) {
        super(2, continuation);
        this.this$0 = galleryShareActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new et8(this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00cb, code lost:
        if (r7 == null) goto L_0x00e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00e4, code lost:
        if (r7 == null) goto L_0x00e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00e6, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e9, code lost:
        if (r1 != null) goto L_0x00ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ec, code lost:
        r14 = r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x02c1  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01e4  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x020e  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0213  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x022f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
        // Method dump skipped, instructions count: 709
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.et8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((et8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
