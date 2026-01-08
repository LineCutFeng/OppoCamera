package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.gm;
import com.oplus.aiunit.vision.j2l;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class vvb extends sl {

    /* compiled from: LocalImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getBitmapFromCameraThumbInfo] get bitmap cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: LocalImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Bitmap $this_apply;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, Bitmap bitmap, Bitmap bitmap2) {
            super(0);
            this.$time = j;
            this.$bitmap = bitmap;
            this.$this_apply = bitmap2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getBitmapFromCameraThumbInfo] scale cost time:");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " cache:");
            sb.append(a42.v(this.$bitmap));
            sb.append(" scaled:");
            Bitmap bitmap = this.$this_apply;
            Intrinsics.checkNotNullExpressionValue(bitmap, "$this_apply");
            sb.append(a42.v(bitmap));
            sb.append(' ');
            return sb.toString();
        }
    }

    /* compiled from: LocalImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBitmapFromCameraThumbInfo] error: " + this.$it;
        }
    }

    /* compiled from: LocalImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ lu2 $cacheKey;
        final /* synthetic */ zu2 $cacheOptions;
        final /* synthetic */ Bitmap $it;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, lu2 lu2, zu2 zu2, Bitmap bitmap) {
            super(0);
            this.$startTime = j;
            this.$cacheKey = lu2;
            this.$cacheOptions = zu2;
            this.$it = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getBitmapFromCameraThumbInfo] cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " cacheKey:");
            sb.append(this.$cacheKey);
            sb.append(" cacheOptions:");
            sb.append(this.$cacheOptions);
            sb.append(' ');
            Bitmap bitmap = this.$it;
            sb.append(bitmap != null ? a42.v(bitmap) : null);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vvb(Context context, swb swb, rxi rxi, z1a z1a, g5a g5a, c7a c7a, k5a k5a) {
        super(context, swb, rxi, z1a, g5a, c7a, k5a, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swb, "key");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007b, code lost:
        if ((java.lang.System.currentTimeMillis() - r6.q()) < 604800000) goto L_0x007f;
     */
    @Override // com.oplus.aiunit.vision.gm
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap d(com.oplus.aiunit.vision.g5a r23) {
        /*
        // Method dump skipped, instructions count: 308
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vvb.d(com.oplus.aiunit.vision.g5a):android.graphics.Bitmap");
    }

    @Override // com.oplus.aiunit.vision.gm
    public final String f() {
        return "LocalImageBitmapRequester";
    }

    @Override // com.oplus.aiunit.vision.gm
    /* renamed from: i */
    public final pxa<Bitmap> request() {
        Object obj;
        pxa<Bitmap> pxa;
        try {
            Result.Companion companion = Result.Companion;
            fue fue = this.b.f10117a.b;
            if ((m6m.j(this.c.f9686a) || m6m.h(this.c.f9686a)) && fue != null && qf0.b(fue)) {
                synchronized (fue) {
                    pxa = super.request();
                }
            } else {
                pxa = super.request();
            }
            obj = Result.m99constructorimpl(pxa);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            String w = this.t.f10117a.w();
            boolean c2 = d61.c(w);
            kg8.l("LocalImageBitmapRequester", 3, "request: isRecycledItem = " + this.t.f10117a.h0 + ", mediaId = " + this.t.d() + ", path = " + this.t.f10117a.b + ", filePath = " + que.b.a(w) + "isExists = " + c2, r1);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (pxa) obj;
    }

    @Override // com.oplus.aiunit.vision.gm
    public final Bitmap j() {
        if (this.c.h.a(j2l.c.b)) {
            return b(new gm.h(this.b), true);
        }
        kg8.l("LocalImageBitmapRequester", 3, "requestSource bitmap is null", null);
        return null;
    }
}
