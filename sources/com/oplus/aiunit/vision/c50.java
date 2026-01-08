package com.oplus.aiunit.vision;

import android.content.Context;
import com.meicam.sdk.NvsCaptureSceneInfo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiIDPhotoManager.kt */
@SourceDebugExtension({"SMAP\nAiIDPhotoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiIDPhotoManager.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/AiIDPhotoManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,263:1\n1#2:264\n50#3:265\n29#3:266\n81#4:267\n*S KotlinDebug\n*F\n+ 1 AiIDPhotoManager.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/AiIDPhotoManager\n*L\n220#1:265\n220#1:266\n220#1:267\n*E\n"})
/* loaded from: classes10.dex */
public final class c50 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2648a;
    public final p2a b;
    public c60 c;
    public g40 d;
    public boolean e;

    /* compiled from: AiIDPhotoManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.AiIDPhotoManager", f = "AiIDPhotoManager.kt", i = {0, 0}, l = {EventType.SCENE_MODE_NAVIGATION}, m = "adjustForPrint", n = {"this", "dstBitmap"}, s = {"L$0", "L$1"})
    /* loaded from: classes10.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ c50 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c50 c50, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = c50;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.a(null, null, this);
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adjustForPrint] failed! cropInfo is null!";
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Exception $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Exception exc) {
            super(0);
            this.$e = exc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adjustForPrint] failed! e=" + this.$e;
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.AiIDPhotoManager", f = "AiIDPhotoManager.kt", i = {0}, l = {165}, m = NvsCaptureSceneInfo.CAPTURESCENE_INFO_IMAGE_FILLMODE_CROP, n = {"this"}, s = {"L$0"})
    /* loaded from: classes10.dex */
    public static final class d extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ c50 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(c50 c50, Continuation<? super d> continuation) {
            super(continuation);
            this.this$0 = c50;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.b(null, this);
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[crop] failed! preCropInfo is null!";
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[crop] failed, released";
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ g40 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(g40 g40) {
            super(0);
            this.$it = g40;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[crop] failed, code=" + this.$it.f1783a.c;
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[crop] failed, cropRect is invalide";
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.AiIDPhotoManager", f = "AiIDPhotoManager.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {104, 107, 112}, m = "preCrop", n = {"this", "originalBitmap", "this", "originalBitmap", "portraitInfo", "this", "originalBitmap", "portraitInfo", "preCropInfo"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    /* loaded from: classes10.dex */
    public static final class i extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ c50 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(c50 c50, Continuation<? super i> continuation) {
            super(continuation);
            this.this$0 = c50;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.c(null, this);
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preCrop] failed! originalBitmap is null!";
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preCrop] failed, released";
        }
    }

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ a4j $resultInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(a4j a4j) {
            super(0);
            this.$resultInfo = a4j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[preCrop] failed resultInfo=" + this.$resultInfo + ", code=" + this.$resultInfo.f1783a.c;
        }
    }

    public c50(Context context) {
        String str;
        int i2 = u40.f10638a;
        if (e01.b().a() != null) {
            str = "https://album-idcard.heytapmobi.com";
        } else {
            str = null;
        }
        k95 k95 = new k95(new nn7(new ip3(context, str)));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(k95, "aiIdPhotoEditor");
        this.f2648a = context;
        this.b = k95;
    }

    public static final vkh d(c50 c50, a4j a4j) {
        if (c50.e) {
            kg8.s("AiIDPhotoManager", 3, null, k.INSTANCE, 4);
            a4j.a();
            c60 c60 = c50.c;
            if (c60 != null) {
                c60.a();
            }
            c50.c = null;
            c50.d = null;
            return new vkh(new e60(-1, -1), null, null);
        } else if (a4j.f1783a.d) {
            return null;
        } else {
            kg8.s("AiIDPhotoManager", 3, null, new l(a4j), 4);
            a4j.a();
            c60 c602 = c50.c;
            if (c602 != null) {
                c602.a();
            }
            c50.c = null;
            c50.d = null;
            return new vkh(a4j.f1783a, null, null);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:2|(2:4|(10:6|8|63|(1:(3:11|12|13)(2:15|16))(2:17|(2:19|20)(3:21|(4:25|(1:30)|31|(1:33))|62))|34|(7:38|(1:40)(1:41)|(2:43|44)(1:45)|46|(2:48|(1:50)(1:51))|52|53)|(1:55)(1:56)|57|(1:59)|60))|7|8|63|(0)(0)|34|(8:36|38|(0)(0)|(0)(0)|46|(0)|52|53)|(0)(0)|57|(0)|60) */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0042, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0155, code lost:
        com.oplus.aiunit.vision.kg8.s("AiIDPhotoManager", 3, null, new com.oplus.aiunit.vision.c50.c(r0), 4);
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0100 A[Catch: Exception -> 0x0042, TryCatch #2 {Exception -> 0x0042, blocks: (B:12:0x0038, B:28:0x00a8, B:30:0x00ae, B:31:0x00ba, B:34:0x00ee, B:36:0x00f2, B:38:0x00f6, B:40:0x0100, B:43:0x0106, B:53:0x0138, B:55:0x0147, B:57:0x014b, B:59:0x0151, B:46:0x010f, B:48:0x0114, B:50:0x0123, B:51:0x012d, B:52:0x0136), top: B:63:0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0106 A[Catch: Exception -> 0x0042, TRY_LEAVE, TryCatch #2 {Exception -> 0x0042, blocks: (B:12:0x0038, B:28:0x00a8, B:30:0x00ae, B:31:0x00ba, B:34:0x00ee, B:36:0x00f2, B:38:0x00f6, B:40:0x0100, B:43:0x0106, B:53:0x0138, B:55:0x0147, B:57:0x014b, B:59:0x0151, B:46:0x010f, B:48:0x0114, B:50:0x0123, B:51:0x012d, B:52:0x0136), top: B:63:0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0114 A[Catch: all -> 0x013c, TryCatch #2 {Exception -> 0x0042, blocks: (B:12:0x0038, B:28:0x00a8, B:30:0x00ae, B:31:0x00ba, B:34:0x00ee, B:36:0x00f2, B:38:0x00f6, B:40:0x0100, B:43:0x0106, B:53:0x0138, B:55:0x0147, B:57:0x014b, B:59:0x0151, B:46:0x010f, B:48:0x0114, B:50:0x0123, B:51:0x012d, B:52:0x0136), top: B:63:0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0147 A[Catch: Exception -> 0x0042, TryCatch #2 {Exception -> 0x0042, blocks: (B:12:0x0038, B:28:0x00a8, B:30:0x00ae, B:31:0x00ba, B:34:0x00ee, B:36:0x00f2, B:38:0x00f6, B:40:0x0100, B:43:0x0106, B:53:0x0138, B:55:0x0147, B:57:0x014b, B:59:0x0151, B:46:0x010f, B:48:0x0114, B:50:0x0123, B:51:0x012d, B:52:0x0136), top: B:63:0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0151 A[Catch: Exception -> 0x0042, TRY_LEAVE, TryCatch #2 {Exception -> 0x0042, blocks: (B:12:0x0038, B:28:0x00a8, B:30:0x00ae, B:31:0x00ba, B:34:0x00ee, B:36:0x00f2, B:38:0x00f6, B:40:0x0100, B:43:0x0106, B:53:0x0138, B:55:0x0147, B:57:0x014b, B:59:0x0151, B:46:0x010f, B:48:0x0114, B:50:0x0123, B:51:0x012d, B:52:0x0136), top: B:63:0x002c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(android.graphics.Bitmap r21, com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.BackgroundConfig r22, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.d60> r23) {
        /*
        // Method dump skipped, instructions count: 352
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c50.a(android.graphics.Bitmap, com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.BackgroundConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0077  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.oplus.aiunit.vision.gy4 r9, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.bz4> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.oplus.aiunit.vision.c50.d
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.oplus.aiunit.vision.c50$d r0 = (com.oplus.aiunit.vision.c50.d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.c50$d r0 = new com.oplus.aiunit.vision.c50$d
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            java.lang.String r5 = "AiIDPhotoManager"
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r7) goto L_0x0032
            java.lang.Object r8 = r0.L$0
            com.oplus.aiunit.vision.c50 r8 = (com.oplus.aiunit.vision.c50) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L_0x0060
        L_0x0032:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003a:
            kotlin.ResultKt.throwOnFailure(r10)
            com.oplus.aiunit.vision.c60 r10 = r8.c
            if (r10 != 0) goto L_0x0050
            com.oplus.aiunit.vision.c50$e r8 = com.oplus.aiunit.vision.c50.e.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r5, r4, r6, r8, r3)
            com.oplus.aiunit.vision.bz4 r8 = new com.oplus.aiunit.vision.bz4
            com.oplus.aiunit.vision.e60 r9 = com.oplus.aiunit.vision.x7i.e()
            r8.<init>(r9, r6)
            return r8
        L_0x0050:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            r0.L$0 = r8
            r0.label = r7
            com.oplus.aiunit.vision.p2a r0 = r8.b
            com.oplus.aiunit.vision.g40 r10 = r0.d(r10, r9)
            if (r10 != r1) goto L_0x0060
            return r1
        L_0x0060:
            com.oplus.aiunit.vision.g40 r10 = (com.oplus.aiunit.vision.g40) r10
            boolean r9 = r8.e
            if (r9 == 0) goto L_0x0077
            com.oplus.aiunit.vision.c50$f r8 = com.oplus.aiunit.vision.c50.f.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r5, r4, r6, r8, r3)
            com.oplus.aiunit.vision.bz4 r8 = new com.oplus.aiunit.vision.bz4
            com.oplus.aiunit.vision.e60 r9 = new com.oplus.aiunit.vision.e60
            r10 = -1
            r9.<init>(r10, r10)
            r8.<init>(r9, r6)
            goto L_0x00ab
        L_0x0077:
            com.oplus.aiunit.vision.e60 r9 = r10.f1783a
            boolean r0 = r9.d
            if (r0 != 0) goto L_0x008b
            com.oplus.aiunit.vision.c50$g r8 = new com.oplus.aiunit.vision.c50$g
            r8.<init>(r10)
            com.oplus.aiunit.vision.kg8.s(r5, r4, r6, r8, r3)
            com.oplus.aiunit.vision.bz4 r8 = new com.oplus.aiunit.vision.bz4
            r8.<init>(r9, r6)
            goto L_0x00ab
        L_0x008b:
            com.oplus.aiunit.vision.vy4 r0 = r10.b()
            if (r0 != 0) goto L_0x00a0
            com.oplus.aiunit.vision.c50$h r8 = com.oplus.aiunit.vision.c50.h.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r5, r4, r6, r8, r3)
            com.oplus.aiunit.vision.bz4 r8 = new com.oplus.aiunit.vision.bz4
            com.oplus.aiunit.vision.e60 r9 = com.oplus.aiunit.vision.x7i.e()
            r8.<init>(r9, r6)
            goto L_0x00ab
        L_0x00a0:
            r8.d = r10
            com.oplus.aiunit.vision.bz4 r8 = new com.oplus.aiunit.vision.bz4
            com.oplus.aiunit.vision.vy4 r10 = r10.b()
            r8.<init>(r9, r10)
        L_0x00ab:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c50.b(com.oplus.aiunit.vision.gy4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00d6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0101 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0102  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(android.graphics.Bitmap r20, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.vkh> r21) {
        /*
        // Method dump skipped, instructions count: 347
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c50.c(android.graphics.Bitmap, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
