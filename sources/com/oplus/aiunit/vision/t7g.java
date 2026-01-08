package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuEditActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule$getWithoutWatermarkThumbnailDrawable$2", f = "PhotoMenuEditActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class t7g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Drawable, ? extends rba>>, Object> {
    final /* synthetic */ Rect $contentDisplayRect;
    final /* synthetic */ rba $hdrImageContent;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Drawable $preThumbnail;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ x6g this$0;

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getWithoutWatermarkThumbnailDrawable] preThumbnail is null, loadPreviewThumbnail is null, we could not get targetDrawable.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t7g(Drawable drawable, x6g x6g, qlc qlc, rba rba, Rect rect, Continuation<? super t7g> continuation) {
        super(2, continuation);
        this.$preThumbnail = drawable;
        this.this$0 = x6g;
        this.$mediaItem = qlc;
        this.$hdrImageContent = rba;
        this.$contentDisplayRect = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        t7g t7g = new t7g(this.$preThumbnail, this.this$0, this.$mediaItem, this.$hdrImageContent, this.$contentDisplayRect, continuation);
        t7g.L$0 = obj;
        return t7g;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: com.oplus.aiunit.vision.orn */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, java.lang.Object, android.util.Size] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f5m f5m;
        ColorSpace colorSpace;
        Pair pair;
        boolean z;
        Bitmap bitmap;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Drawable drawable = this.$preThumbnail;
            if (drawable == null) {
                drawable = x6g.s(this.$mediaItem, this.this$0);
            }
            th = 0;
            if (drawable == null) {
                kg8.s("PhotoMenuEditActionRule", 3, th, a.INSTANCE, 4);
                return th;
            }
            if (drawable instanceof f5m) {
                f5m = (f5m) drawable;
            } else {
                f5m = th;
            }
            if (f5m == null || (bitmap = f5m.c) == null) {
                colorSpace = th;
            } else {
                colorSpace = bitmap.getColorSpace();
            }
            Bitmap n = w52.n(drawable, colorSpace);
            x6g x6g = this.this$0;
            VideoEditSpecHelper videoEditSpecHelper = x6g.z;
            fqa fqa = (fqa) x6g.t.getValue();
            if (fqa != null) {
                qlc qlc = this.$mediaItem;
                rba rba = this.$hdrImageContent;
                x6g x6g2 = this.this$0;
                Drawable drawable2 = this.$preThumbnail;
                Rect rect = this.$contentDisplayRect;
                Uri e = qlc.e();
                Intrinsics.checkNotNullExpressionValue(e, "getContentUri(...)");
                eqa eqa = fqa.x(e, OpenFileMode.MODE_READ);
                if (eqa != null) {
                    try {
                        orn orn = (orn) eqa;
                        jsn f8 = orn.f8(th);
                        jsn a2 = jsn.a(f8, null, null, null, null, null, null, null, null, null, null, orn.a(f8), false, 7167);
                        if (a2.j()) {
                            boolean e2 = bq4.e("feature_is_support_lumo_watermark", false, 6);
                            String str = tol.g;
                            boolean z2 = tol.f10448a;
                            boolean z3 = tol.b;
                            boolean z4 = tol.c;
                            boolean z5 = tol.f;
                            if (e2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!a2.k(str, z2, z3, z4, z5, z)) {
                                pair = new Pair(drawable, rba);
                            } else {
                                Intrinsics.checkNotNull(n);
                                pair = x6g.u(x6g2, eqa, a2, fqa, qlc, drawable2, rect, n, rba);
                                if (pair == null) {
                                    pair = new Pair(drawable, rba);
                                }
                            }
                        } else {
                            Intrinsics.checkNotNull(n);
                            pair = x6g.v(x6g2, qlc, drawable2, rect, n, rba);
                            if (pair == null) {
                                pair = new Pair(drawable, rba);
                            }
                        }
                        return pair;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            return new Pair(drawable, this.$hdrImageContent);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Drawable, ? extends rba>> continuation) {
        return ((t7g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
