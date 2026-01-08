package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.dka;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SharedAlbumViewDataBinding.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.binding.SharedAlbumViewDataBinding$onBindViewHolder$2$3", f = "SharedAlbumViewDataBinding.kt", i = {}, l = {AIProtocol.PROTOCOL_VERSION_AIGC_EXP}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumViewDataBinding.kt\ncom/oplus/gallery/sharedalbumpage/ui/binding/SharedAlbumViewDataBinding$onBindViewHolder$2$3\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,173:1\n50#2:174\n29#2:175\n81#3:176\n*S KotlinDebug\n*F\n+ 1 SharedAlbumViewDataBinding.kt\ncom/oplus/gallery/sharedalbumpage/ui/binding/SharedAlbumViewDataBinding$onBindViewHolder$2$3\n*L\n126#1:174\n126#1:175\n126#1:176\n*E\n"})
/* loaded from: classes10.dex */
public final class xhk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $fileId;
    final /* synthetic */ WeakReference<SlotView> $imageViewRef;
    int label;
    final /* synthetic */ yhk this$0;

    /* compiled from: SharedAlbumViewDataBinding.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.binding.SharedAlbumViewDataBinding$onBindViewHolder$2$3$2$1", f = "SharedAlbumViewDataBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ String $fileId;
        final /* synthetic */ WeakReference<SlotView> $imageViewRef;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(WeakReference<SlotView> weakReference, String str, Drawable drawable, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$imageViewRef = weakReference;
            this.$fileId = str;
            this.$drawable = drawable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$imageViewRef, this.$fileId, this.$drawable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SlotView slotView = this.$imageViewRef.get();
                if (slotView != null) {
                    String str = this.$fileId;
                    Drawable drawable = this.$drawable;
                    if (Intrinsics.areEqual(slotView.getTag(), str)) {
                        slotView.setImageDrawable(drawable);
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
    public xhk(WeakReference<SlotView> weakReference, yhk yhk, String str, Continuation<? super xhk> continuation) {
        super(2, continuation);
        this.$imageViewRef = weakReference;
        this.this$0 = yhk;
        this.$fileId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xhk(this.$imageViewRef, this.this$0, this.$fileId, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: com.oplus.aiunit.vision.ggl */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation, com.oplus.aiunit.vision.k5a, com.oplus.gallery.standard_lib.graphics.StyleData] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Bitmap bitmap;
        pxa a2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$imageViewRef.get() == null) {
                return Unit.INSTANCE;
            }
            yhk yhk = this.this$0;
            int i2 = yhk.n;
            Context context = yhk.f4837a;
            String str = this.$fileId;
            Context applicationContext = context.getApplicationContext();
            th = 0;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(dka.class);
            } else {
                autoCloseable = th;
            }
            try {
                dka dka = (dka) autoCloseable;
                fue e = a2l.c.e(str);
                Intrinsics.checkNotNullExpressionValue(e, "getChild(...)");
                MediaObject g = j45.g(e);
                Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
                sxi b = txi.b((qlc) g);
                if (b == null || dka == null || (a2 = dka.a.a(dka, b, new rxi(m6m.d(0), 0, 0, null, null, null, 62), th, 12)) == null) {
                    bitmap = th;
                } else {
                    bitmap = (Bitmap) a2.f8733a;
                }
                if (bitmap != null) {
                    yhk yhk2 = this.this$0;
                    WeakReference<SlotView> weakReference = this.$imageViewRef;
                    String str2 = this.$fileId;
                    Drawable a3 = new ggl(yhk2.m).a(bitmap, 0, th);
                    MainCoroutineDispatcher i3 = tfj.i(Dispatchers.INSTANCE);
                    a aVar = new a(weakReference, str2, a3, th);
                    this.label = 1;
                    if (BuildersKt.withContext(i3, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xhk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
