package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalVideoBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class sxb extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ txb this$0;

    /* compiled from: LocalVideoBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;
        final /* synthetic */ txb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(txb txb, Throwable th) {
            super(0);
            this.this$0 = txb;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getMediaThumbnail mediaId:");
            sb.append(this.this$0.b.d());
            sb.append(" error:");
            return hb5.b(this.$it, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sxb(txb txb) {
        super(0);
        this.this$0 = txb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        Object obj;
        Bitmap bitmap;
        String o;
        txb txb = this.this$0;
        Bitmap bitmap2 = null;
        try {
            Result.Companion companion = Result.Companion;
            tt7 c = pv7.c(txb.b.d() + ".jpg", "/Movies/.thumbnails");
            if (c == null || (o = c.o()) == null) {
                bitmap = null;
            } else {
                Intrinsics.checkNotNull(o);
                bitmap = BitmapFactory.decodeFile(o);
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        txb txb2 = this.this$0;
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.m("LocalVideoBitmapRequester", 3, r2, new a(txb2, r2));
        }
        if (!Result.m105isFailureimpl(obj)) {
            bitmap2 = obj;
        }
        return bitmap2;
    }
}
