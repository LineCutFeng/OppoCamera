package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.rtb;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PrivacyWatermarkSheet.kt */
@SourceDebugExtension({"SMAP\nPrivacyWatermarkSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyWatermarkSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/privacywatermark/PrivacyWatermarkSheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,320:1\n1#2:321\n*E\n"})
/* loaded from: classes10.dex */
public final class d4i extends ljk {
    public Bitmap r;
    public Bitmap s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final c w = new c(this);

    /* compiled from: PrivacyWatermarkSheet.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3112a;

        static {
            int[] iArr = new int[PrivacyWatermarkStyle.values().length];
            try {
                iArr[PrivacyWatermarkStyle.APPLY_CERTIFICATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrivacyWatermarkStyle.REGISTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrivacyWatermarkStyle.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3112a = iArr;
        }
    }

    /* compiled from: PrivacyWatermarkSheet.kt */
    @SourceDebugExtension({"SMAP\nPrivacyWatermarkSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyWatermarkSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/privacywatermark/PrivacyWatermarkSheet$addWatermark$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,320:1\n1#2:321\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<pqn, Unit> {
        final /* synthetic */ d4i this$0;

        /* compiled from: PrivacyWatermarkSheet.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.privacywatermark.PrivacyWatermarkSheet$addWatermark$1$2", f = "PrivacyWatermarkSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kim.g(R$string.picture3d_ai_filter_toast_add_failed);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(d4i d4i) {
            super(1);
            this.this$0 = d4i;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1(pqn pqn, d4i d4i, boolean z, Bitmap bitmap, yyl yyl) {
            Intrinsics.checkNotNullParameter(pqn, "$watermarkTaskResult");
            Intrinsics.checkNotNullParameter(d4i, "this$0");
            if (z) {
                Bitmap bitmap2 = pqn.e;
                if (bitmap2 != null) {
                    d4i.s = bitmap2;
                }
                d4i.c.b.f = yyl;
                jkd jkd = d4i.e.j;
                jkd.c();
                rtb.a aVar = jkd.f;
                aVar.sendMessageDelayed(aVar.obtainMessage(3, 450L), 0);
                d4i.W();
                return;
            }
            d4i.c0();
            kg8.o("PrivacyWatermarkSheet", "[addWatermark] updateTexture failed.", null);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pqn pqn) {
            invoke(pqn);
            return Unit.INSTANCE;
        }

        public final void invoke(pqn pqn) {
            Intrinsics.checkNotNullParameter(pqn, "watermarkTaskResult");
            boolean z = true;
            if (pqn.f8620a) {
                d4i d4i = this.this$0;
                Bitmap bitmap = pqn.e;
                d4i.getClass();
                yyl yyl = new yyl(bitmap);
                d4i.d.d0(yyl);
                invoke$lambda$1(pqn, d4i, true, bitmap, yyl);
                return;
            }
            this.this$0.c0();
            if (pqn.b != WatermarkCode.DRAW_BACKGROUND_EXCEED_LIMIT) {
                z = false;
            }
            if (z) {
                kg8.e("PrivacyWatermarkSheet", "[addWatermark] bitmapHeightExceedLimit.", null);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(null), 2, null);
            }
        }
    }

    /* compiled from: PrivacyWatermarkSheet.kt */
    /* loaded from: classes10.dex */
    public static final class c extends vn6.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d4i f3113a;

        public c(d4i d4i) {
            this.f3113a = d4i;
        }

        @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.e
        public final void c(yyl yyl) {
            d4i d4i = this.f3113a;
            if (d4i.u) {
                d4i.d0();
            }
        }

        @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.d
        public final void d(yyl yyl) {
            d4i d4i = this.f3113a;
            d4i.s = d4i.u(d4i.c.b.e);
            d4i.r = d4i.w(false);
        }
    }

    /* compiled from: PrivacyWatermarkSheet.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function2<Boolean, String, Unit> {
        final /* synthetic */ d4i this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(d4i d4i) {
            super(2);
            this.this$0 = d4i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
            invoke(bool.booleanValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            kg8.e("PrivacyWatermarkSheet", "remove watermark result:" + z + ",msg:" + str, null);
            d4i d4i = this.this$0;
            isn b0 = d4i.b0();
            if (b0 != null) {
                b0.b(WatermarkPattern.PATTERN_PRIVACY, null);
            }
            d4i.a0();
            if (!z) {
                this.this$0.c0();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        this.c.a(this.w);
        this.e.j.e(500);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        this.c.m(this.w);
        w52.r(this.s);
        w52.r(this.r);
        c0();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void I() {
        super.I();
        this.t = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void K() {
        Bitmap bitmap;
        super.K();
        if (this.t && (bitmap = this.s) != null) {
            yyl yyl = new yyl(bitmap);
            this.d.d0(yyl);
            Intrinsics.checkNotNullParameter(this, "this$0");
            this.c.b.f = yyl;
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        if (bVar != null) {
            bVar.onPrepared();
        }
        Bitmap bitmap = this.s;
        vn6 vn6 = this.c;
        if (vn6.g.e(bitmap, vn6.b.d)) {
            q(bVar, true);
            return 0;
        }
        q(bVar, false);
        return 6;
    }

    public final void a0() {
        Bitmap bitmap = this.r;
        if (bitmap == null) {
            bitmap = w(false);
        }
        jsn p = p();
        if (bitmap != null) {
            myn myn = this.k;
            Intrinsics.checkNotNullExpressionValue(myn, "mWatermarkProcessor");
            myn.b(bitmap, p, false, new b(this));
            return;
        }
        kg8.K("PrivacyWatermarkSheet", "addWatermark(): originBitmap or watermarkInfo is null", null);
        c0();
    }

    public final isn b0() {
        sua sua;
        vn6.g gVar;
        vn6 vn6 = this.c;
        if (vn6 == null || (gVar = vn6.b) == null) {
            sua = null;
        } else {
            sua = gVar.f11340a;
        }
        if (sua instanceof isn) {
            return (isn) sua;
        }
        return null;
    }

    public final void c0() {
        this.e.j.a(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0() {
        /*
        // Method dump skipped, instructions count: 257
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.d4i.d0():void");
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void q(zd6.b bVar, boolean z) {
        if (z) {
            this.j = this.c.n(bVar);
        }
        super.q(bVar, z);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        c4i c4i;
        jsn jsn;
        isn b0 = b0();
        if (b0 == null || (jsn = b0.e) == null) {
            c4i = null;
        } else {
            c4i = jsn.f;
        }
        if (c4i != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void R() {
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
