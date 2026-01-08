package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GroupPhotoSheet.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoSheet$saveAndUpdateImageState$1", f = "GroupPhotoSheet.kt", i = {}, l = {1601}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class df9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ mn7 $faceDataPack;
    final /* synthetic */ cua $imageInfoParams;
    final /* synthetic */ Function1<xc9, Unit> $operatorStateCallback;
    final /* synthetic */ jsn $watermarkInfo;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ re9 this$0;

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ cua $imageInfoParams;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cua cua) {
            super(0);
            this.$imageInfoParams = cua;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAndUpdateImageState> watermarkInfo is null, skip save. uri: " + this.$imageInfoParams.b;
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ cua $imageInfoParams;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cua cua) {
            super(0);
            this.$imageInfoParams = cua;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAndUpdateImageState> with watermark uri: " + this.$imageInfoParams.b;
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<pqn, Unit> {
        final /* synthetic */ mn7 $faceDataPack;
        final /* synthetic */ cua $imageInfoParams;
        final /* synthetic */ Function1<xc9, Unit> $operatorStateCallback;
        final /* synthetic */ pbj $saveImageData;
        final /* synthetic */ Bitmap $targetMainImage;
        final /* synthetic */ jsn $watermarkInfo;
        final /* synthetic */ re9 this$0;

        /* compiled from: GroupPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ cua $imageInfoParams;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cua cua) {
                super(0);
                this.$imageInfoParams = cua;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<saveAndUpdateImageState> addWatermarkBitmap or captureBitmap is null " + this.$imageInfoParams.b;
            }
        }

        /* compiled from: GroupPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ cua $imageInfoParams;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(cua cua) {
                super(0);
                this.$imageInfoParams = cua;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<saveAndUpdateImageState> addWatermarkBitmap or captureBitmap is null " + this.$imageInfoParams.b;
            }
        }

        /* compiled from: GroupPhotoSheet.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoSheet$saveAndUpdateImageState$1$3$4$1", f = "GroupPhotoSheet.kt", i = {}, l = {GalleryProvider.VERSION_1517}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.df9$c$c  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0150c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ mn7 $faceDataPack;
            final /* synthetic */ cua $imageInfoParams;
            final /* synthetic */ Function1<xc9, Unit> $operatorStateCallback;
            final /* synthetic */ pbj $saveImageDataParams;
            final /* synthetic */ own $watermarkParams;
            int label;
            final /* synthetic */ re9 this$0;

            /* compiled from: GroupPhotoSheet.kt */
            /* renamed from: com.oplus.aiunit.vision.df9$c$c$a */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function1<xc9, Unit> {
                final /* synthetic */ Function1<xc9, Unit> $operatorStateCallback;
                final /* synthetic */ own $watermarkParams;

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.xc9, kotlin.Unit> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(own own, Function1<? super xc9, Unit> function1) {
                    super(1);
                    this.$watermarkParams = own;
                    this.$operatorStateCallback = function1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(xc9 xc9) {
                    invoke(xc9);
                    return Unit.INSTANCE;
                }

                public final void invoke(xc9 xc9) {
                    Intrinsics.checkNotNullParameter(xc9, "it");
                    w52.r(this.$watermarkParams.b);
                    this.$operatorStateCallback.invoke(xc9);
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.xc9, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0150c(re9 re9, cua cua, pbj pbj, mn7 mn7, own own, Function1<? super xc9, Unit> function1, Continuation<? super C0150c> continuation) {
                super(2, continuation);
                this.this$0 = re9;
                this.$imageInfoParams = cua;
                this.$saveImageDataParams = pbj;
                this.$faceDataPack = mn7;
                this.$watermarkParams = own;
                this.$operatorStateCallback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0150c(this.this$0, this.$imageInfoParams, this.$saveImageDataParams, this.$faceDataPack, this.$watermarkParams, this.$operatorStateCallback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    lba i0 = this.this$0.i0();
                    if (i0 != null) {
                        cua cua = this.$imageInfoParams;
                        pbj pbj = this.$saveImageDataParams;
                        mn7 mn7 = this.$faceDataPack;
                        own own = this.$watermarkParams;
                        long currentTimeMillis = System.currentTimeMillis();
                        a aVar = new a(this.$watermarkParams, this.$operatorStateCallback);
                        this.label = 1;
                        if (i0.v1(cua, pbj, mn7, own, currentTimeMillis, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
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
                return ((C0150c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: GroupPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ cua $imageInfoParams;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(cua cua) {
                super(0);
                this.$imageInfoParams = cua;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<saveAndUpdateImageState> watermark edit fail " + this.$imageInfoParams.b;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.xc9, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(re9 re9, jsn jsn, Function1<? super xc9, Unit> function1, Bitmap bitmap, cua cua, pbj pbj, mn7 mn7) {
            super(1);
            this.this$0 = re9;
            this.$watermarkInfo = jsn;
            this.$operatorStateCallback = function1;
            this.$targetMainImage = bitmap;
            this.$imageInfoParams = cua;
            this.$saveImageData = pbj;
            this.$faceDataPack = mn7;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pqn pqn) {
            invoke(pqn);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:61:0x00f8, code lost:
            if (((r6 == null || (r6 = r6.b()) == null || (r3 = r6.get(r3)) == null) ? r1 : r3.b()) == null) goto L_0x00fa;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.pqn r22) {
            /*
            // Method dump skipped, instructions count: 421
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.df9.c.invoke(com.oplus.aiunit.vision.pqn):void");
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ cua $imageInfoParams;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cua cua) {
            super(0);
            this.$imageInfoParams = cua;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAndUpdateImageState> with watermark uri: " + this.$imageInfoParams.b;
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    @SourceDebugExtension({"SMAP\nGroupPhotoSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet$saveAndUpdateImageState$1$5\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,1821:1\n344#2,3:1822\n*S KotlinDebug\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet$saveAndUpdateImageState$1$5\n*L\n1548#1:1822,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<pqn, Unit> {
        final /* synthetic */ mn7 $faceDataPack;
        final /* synthetic */ cua $imageInfoParams;
        final /* synthetic */ Function1<xc9, Unit> $operatorStateCallback;
        final /* synthetic */ pbj $saveImageData;
        final /* synthetic */ Bitmap $targetMainImage;
        final /* synthetic */ jsn $watermarkInfo;
        final /* synthetic */ re9 this$0;

        /* compiled from: GroupPhotoSheet.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoSheet$saveAndUpdateImageState$1$5$1", f = "GroupPhotoSheet.kt", i = {}, l = {1568}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ mn7 $faceDataPack;
            final /* synthetic */ cua $imageInfoParams;
            final /* synthetic */ Function1<xc9, Unit> $operatorStateCallback;
            final /* synthetic */ pbj $saveImageDataParams;
            final /* synthetic */ own $watermarkParams;
            int label;
            final /* synthetic */ re9 this$0;

            /* compiled from: GroupPhotoSheet.kt */
            /* renamed from: com.oplus.aiunit.vision.df9$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0151a extends Lambda implements Function1<xc9, Unit> {
                final /* synthetic */ Function1<xc9, Unit> $operatorStateCallback;
                final /* synthetic */ own $watermarkParams;

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.xc9, kotlin.Unit> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0151a(own own, Function1<? super xc9, Unit> function1) {
                    super(1);
                    this.$watermarkParams = own;
                    this.$operatorStateCallback = function1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(xc9 xc9) {
                    invoke(xc9);
                    return Unit.INSTANCE;
                }

                public final void invoke(xc9 xc9) {
                    Intrinsics.checkNotNullParameter(xc9, "it");
                    w52.r(this.$watermarkParams.b);
                    this.$operatorStateCallback.invoke(xc9);
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.xc9, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(re9 re9, cua cua, pbj pbj, mn7 mn7, own own, Function1<? super xc9, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = re9;
                this.$imageInfoParams = cua;
                this.$saveImageDataParams = pbj;
                this.$faceDataPack = mn7;
                this.$watermarkParams = own;
                this.$operatorStateCallback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$imageInfoParams, this.$saveImageDataParams, this.$faceDataPack, this.$watermarkParams, this.$operatorStateCallback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    lba i0 = this.this$0.i0();
                    if (i0 != null) {
                        cua cua = this.$imageInfoParams;
                        pbj pbj = this.$saveImageDataParams;
                        mn7 mn7 = this.$faceDataPack;
                        own own = this.$watermarkParams;
                        long currentTimeMillis = System.currentTimeMillis();
                        C0151a aVar = new C0151a(this.$watermarkParams, this.$operatorStateCallback);
                        this.label = 1;
                        if (i0.v1(cua, pbj, mn7, own, currentTimeMillis, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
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
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: GroupPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ cua $imageInfoParams;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(cua cua) {
                super(0);
                this.$imageInfoParams = cua;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<saveAndUpdateImageState> addWatermarkBitmap or captureBitmap is null " + this.$imageInfoParams.b;
            }
        }

        /* compiled from: GroupPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ cua $imageInfoParams;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(cua cua) {
                super(0);
                this.$imageInfoParams = cua;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<saveAndUpdateImageState> watermark edit fail " + this.$imageInfoParams.b;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.xc9, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(re9 re9, jsn jsn, Bitmap bitmap, cua cua, pbj pbj, Function1<? super xc9, Unit> function1, mn7 mn7) {
            super(1);
            this.this$0 = re9;
            this.$watermarkInfo = jsn;
            this.$targetMainImage = bitmap;
            this.$imageInfoParams = cua;
            this.$saveImageData = pbj;
            this.$operatorStateCallback = function1;
            this.$faceDataPack = mn7;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pqn pqn) {
            invoke(pqn);
            return Unit.INSTANCE;
        }

        public final void invoke(pqn pqn) {
            Bitmap bitmap;
            Intrinsics.checkNotNullParameter(pqn, "watermarkEditResult");
            if (pqn.c()) {
                jsn d0 = re9.d0(this.this$0, this.$watermarkInfo, pqn);
                Bitmap a2 = pqn.a();
                RectF b2 = pqn.b();
                Gainmap gainmap = null;
                if (b2 != null) {
                    Bitmap bitmap2 = this.$targetMainImage;
                    Rect rect = new Rect();
                    b2.roundOut(rect);
                    bitmap = w52.l(bitmap2, rect);
                } else {
                    bitmap = null;
                }
                w52.r(this.$targetMainImage);
                if (a2 == null || bitmap == null) {
                    kg8.H("GroupPhotoSheet", 3, new b(this.$imageInfoParams));
                    this.$operatorStateCallback.invoke(new xc9(-1));
                    return;
                }
                w52.I(a2, this.$imageInfoParams.a(), "addWatermarkBitmap");
                if (h01.c()) {
                    ic9 k0 = this.this$0.k0();
                    if (k0 != null) {
                        gainmap = k0.b();
                    }
                    a2.setGainmap(gainmap);
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this.this$0, this.$imageInfoParams, new pbj(a2, this.$saveImageData.b(), this.$saveImageData.a()), this.$faceDataPack, new own(bitmap, d0), this.$operatorStateCallback, null), 2, null);
                return;
            }
            kg8.H("GroupPhotoSheet", 3, new c(this.$imageInfoParams));
            this.$operatorStateCallback.invoke(new xc9(-1));
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ cua $imageInfoParams;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(cua cua) {
            super(0);
            this.$imageInfoParams = cua;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAndUpdateImageState> without watermark uri: " + this.$imageInfoParams.b;
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<xc9, Unit> {
        final /* synthetic */ Function1<xc9, Unit> $operatorStateCallback;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.xc9, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function1<? super xc9, Unit> function1) {
            super(1);
            this.$operatorStateCallback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(xc9 xc9) {
            invoke(xc9);
            return Unit.INSTANCE;
        }

        public final void invoke(xc9 xc9) {
            Intrinsics.checkNotNullParameter(xc9, "it");
            this.$operatorStateCallback.invoke(xc9);
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ cua $imageInfoParams;
        final /* synthetic */ re9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(re9 re9, cua cua) {
            super(0);
            this.this$0 = re9;
            this.$imageInfoParams = cua;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAndUpdateImageState> decideMainAndSubImageData get null, save skip. preState=" + this.this$0.F + ", postState=" + this.this$0.G + ". uri: " + this.$imageInfoParams.b;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.xc9, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public df9(re9 re9, cua cua, jsn jsn, mn7 mn7, Function1<? super xc9, Unit> function1, Continuation<? super df9> continuation) {
        super(2, continuation);
        this.this$0 = re9;
        this.$imageInfoParams = cua;
        this.$watermarkInfo = jsn;
        this.$faceDataPack = mn7;
        this.$operatorStateCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        df9 df9 = new df9(this.this$0, this.$imageInfoParams, this.$watermarkInfo, this.$faceDataPack, this.$operatorStateCallback, continuation);
        df9.L$0 = obj;
        return df9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            pbj a0 = re9.a0(this.this$0, this.$imageInfoParams.b());
            Gainmap gainmap = null;
            if (a0 == null) {
                kg8.s("GroupPhotoSheet", 3, null, new h(this.this$0, this.$imageInfoParams), 4);
                return Unit.INSTANCE;
            }
            Bitmap c2 = a0.c();
            w52.I(c2, this.$imageInfoParams.a(), "saveAndUpdateImageState");
            jsn jsn = this.$watermarkInfo;
            if (jsn == null) {
                Function1<xc9, Unit> function1 = this.$operatorStateCallback;
                kg8.c("GroupPhotoSheet", 3, new a(this.$imageInfoParams));
                function1.invoke(new xc9(-1));
                return Unit.INSTANCE;
            } else if (jsn.j()) {
                kg8.c("GroupPhotoSheet", 3, new b(this.$imageInfoParams));
                myn myn = this.this$0.k;
                jsn jsn2 = this.$watermarkInfo;
                myn.b(c2, jsn2, true, new c(this.this$0, jsn2, this.$operatorStateCallback, c2, this.$imageInfoParams, a0, this.$faceDataPack));
            } else if (this.$watermarkInfo.i()) {
                kg8.c("GroupPhotoSheet", 3, new d(this.$imageInfoParams));
                myn myn2 = this.this$0.k;
                jsn jsn3 = this.$watermarkInfo;
                myn2.b(c2, jsn3, true, new e(this.this$0, jsn3, c2, this.$imageInfoParams, a0, this.$operatorStateCallback, this.$faceDataPack));
            } else {
                kg8.c("GroupPhotoSheet", 3, new f(this.$imageInfoParams));
                if (h01.c()) {
                    Bitmap c3 = a0.c();
                    ic9 k0 = this.this$0.k0();
                    if (k0 != null) {
                        gainmap = k0.b();
                    }
                    c3.setGainmap(gainmap);
                }
                lba lba = this.this$0.i0();
                if (lba != null) {
                    cua cua = this.$imageInfoParams;
                    mn7 mn7 = this.$faceDataPack;
                    long currentTimeMillis = System.currentTimeMillis();
                    g gVar = new g(this.$operatorStateCallback);
                    this.label = 1;
                    if (lba.v1(cua, a0, mn7, null, currentTimeMillis, gVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
        return ((df9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
