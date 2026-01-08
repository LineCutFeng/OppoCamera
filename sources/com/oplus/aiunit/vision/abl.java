package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: StickerSheet.kt */
/* loaded from: classes10.dex */
public final class abl extends qr5 {
    public boolean u;
    public Bitmap v;
    public final a w = new a(this);

    /* compiled from: StickerSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends vn6.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ abl f1855a;

        /* compiled from: StickerSheet.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.sticker.StickerSheet$simpleOnEffectTextureListener$1$onTextureUploaded$1$1$1", f = "StickerSheet.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.abl$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0086a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Deferred<Bitmap> $picFuture;
            Object L$0;
            int label;
            final /* synthetic */ abl this$0;

            /* compiled from: StickerSheet.kt */
            /* renamed from: com.oplus.aiunit.vision.abl$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0087a extends Lambda implements Function0<Unit> {
                final /* synthetic */ Bitmap $bitmap;
                final /* synthetic */ abl this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0087a(abl abl, Bitmap bitmap) {
                    super(0);
                    this.this$0 = abl;
                    this.$bitmap = bitmap;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    zd6 zd6 = this.this$0.e;
                    ks6 ks6 = zd6 instanceof ks6 ? (ks6) zd6 : null;
                    if (ks6 != null) {
                        Bitmap bitmap = this.$bitmap;
                        qi8.d("EditorStickerState.createFocusSticker");
                        EditorStickerUIController editorStickerUIController = ks6.p;
                        editorStickerUIController.getClass();
                        editorStickerUIController.z0(new BitmapDrawable(editorStickerUIController.c.getResources(), bitmap), null);
                        qi8.g();
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0086a(abl abl, Deferred<Bitmap> deferred, Continuation<? super C0086a> continuation) {
                super(2, continuation);
                this.this$0 = abl;
                this.$picFuture = deferred;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0086a(this.this$0, this.$picFuture, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                abl abl;
                Unit unit;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    abl abl2 = this.this$0;
                    Deferred<Bitmap> deferred = this.$picFuture;
                    this.L$0 = abl2;
                    this.label = 1;
                    Object await = deferred.await(this);
                    if (await == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    abl = abl2;
                    obj = await;
                } else if (i == 1) {
                    abl = (abl) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                abl.v = (Bitmap) obj;
                abl abl3 = this.this$0;
                Bitmap bitmap = abl3.v;
                if (bitmap != null) {
                    fw4.b(y41.f12395a, new C0087a(abl3, bitmap));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.K("StickerSheet", "[onTextureUploaded] dropBitmap is null", null);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0086a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(abl abl) {
            this.f1855a = abl;
        }

        @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.e
        public final void c(yyl yyl) {
            r86 r86;
            Deferred<Bitmap> deferred;
            abl abl = this.f1855a;
            zd6 zd6 = abl.e;
            if (zd6 != null && (r86 = zd6.b) != null && (deferred = r86.o0) != null) {
                Intrinsics.checkNotNull(deferred);
                if (!abl.u) {
                    abl.u = true;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.d(Dispatchers.INSTANCE), null, new C0086a(abl, deferred, null), 2, null);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qr5, com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        this.c.a(this.w);
    }

    @Override // com.oplus.aiunit.vision.qr5, com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        this.c.m(this.w);
        Bitmap bitmap = this.v;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    @Override // com.oplus.aiunit.vision.qr5, com.oplus.aiunit.vision.ljk
    public final String x() {
        return "StickerSheet";
    }
}
