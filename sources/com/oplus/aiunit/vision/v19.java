package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifImageDecoder.kt */
@SourceDebugExtension({"SMAP\nGifImageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifImageDecoder.kt\ncom/oplus/gallery/standard_lib/codec/gif/GifImageDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
/* loaded from: classes10.dex */
public final class v19 implements dca {

    /* renamed from: a  reason: collision with root package name */
    public final int f11065a;

    /* compiled from: GifImageDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Error decoding GIF from FileDescriptor";
        }
    }

    public v19(int i) {
        this.f11065a = i;
    }

    @Override // com.oplus.aiunit.vision.dca
    public final String a() {
        return "GifImageDecoder";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000a, code lost:
        if (r4.inJustDecodeBounds == true) goto L_0x000e;
     */
    @Override // com.oplus.aiunit.vision.dca
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa b(java.io.FileDescriptor r3, android.graphics.BitmapFactory.Options r4) {
        /*
            r2 = this;
            java.lang.String r0 = "fd"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 == 0) goto L_0x000d
            boolean r0 = r4.inJustDecodeBounds
            r1 = 1
            if (r0 != r1) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r1 = 0
        L_0x000e:
            r0 = 0
            if (r1 == 0) goto L_0x001c
            android.graphics.BitmapFactory.decodeFileDescriptor(r3, r0, r4)
            com.oplus.aiunit.vision.dsa r2 = new com.oplus.aiunit.vision.dsa
            com.oplus.gallery.standard_lib.codec.ImageCode r3 = com.oplus.gallery.standard_lib.codec.ImageCode.FAILED_JUST_BOUNDS
            r2.<init>(r3)
            return r2
        L_0x001c:
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0036
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: all -> 0x0036
            r4.<init>(r3)     // Catch: all -> 0x0036
            com.oplus.aiunit.vision.dsa r2 = r2.c(r4)     // Catch: all -> 0x002f
            kotlin.io.CloseableKt.closeFinally(r4, r0)     // Catch: all -> 0x0036
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x0036
            goto L_0x0041
        L_0x002f:
            r2 = move-exception
            throw r2     // Catch: all -> 0x0031
        L_0x0031:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r2)     // Catch: all -> 0x0036
            throw r3     // Catch: all -> 0x0036
        L_0x0036:
            r2 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x0041:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r3 == 0) goto L_0x004f
            com.oplus.aiunit.vision.v19$a r4 = com.oplus.aiunit.vision.v19.a.INSTANCE
            java.lang.String r0 = "GifImageDecoder"
            r1 = 3
            com.oplus.aiunit.vision.kg8.m(r0, r1, r3, r4)
        L_0x004f:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r3 != 0) goto L_0x0056
            goto L_0x005d
        L_0x0056:
            com.oplus.aiunit.vision.dsa r2 = new com.oplus.aiunit.vision.dsa
            com.oplus.gallery.standard_lib.codec.ImageCode r3 = com.oplus.gallery.standard_lib.codec.ImageCode.FAILED_CATCH_EXCEPTION
            r2.<init>(r3)
        L_0x005d:
            com.oplus.aiunit.vision.dsa r2 = (com.oplus.aiunit.vision.dsa) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v19.b(java.io.FileDescriptor, android.graphics.BitmapFactory$Options):com.oplus.aiunit.vision.dsa");
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x009d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa c(java.io.FileInputStream r14) {
        /*
            r13 = this;
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 4
            java.lang.String r3 = "GifImageDecoder"
            r4 = 0
            r5 = 3
            int r6 = r13.f11065a
            if (r6 > 0) goto L_0x001d
            com.oplus.aiunit.vision.w19 r14 = new com.oplus.aiunit.vision.w19
            r14.<init>(r13)
            com.oplus.aiunit.vision.kg8.s(r3, r5, r4, r14, r2)
            com.oplus.aiunit.vision.dsa r13 = new com.oplus.aiunit.vision.dsa
            com.oplus.gallery.standard_lib.codec.ImageCode r14 = com.oplus.gallery.standard_lib.codec.ImageCode.FAILED_SIZE_ERROR
            r13.<init>(r14)
            return r13
        L_0x001d:
            com.oplus.aiunit.vision.d2c r7 = com.oplus.aiunit.vision.t69.f10226a
            java.lang.String r7 = "stream"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r7)
            java.io.ByteArrayOutputStream r7 = new java.io.ByteArrayOutputStream
            r7.<init>()
            r8 = 4096(0x1000, float:5.74E-42)
            byte[] r8 = new byte[r8]
        L_0x002d:
            int r9 = r14.read(r8)
            r10 = -1
            r11 = 0
            if (r10 == r9) goto L_0x0039
            r7.write(r8, r11, r9)
            goto L_0x002d
        L_0x0039:
            byte[] r14 = r7.toByteArray()
            if (r14 == 0) goto L_0x008d
            com.oplus.aiunit.vision.t19 r7 = new com.oplus.aiunit.vision.t19
            r7.<init>()
            r7.g(r14)
            com.oplus.aiunit.vision.r19 r7 = r7.b()
            java.lang.String r8 = "parseHeader(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            int r8 = r7.c
            if (r8 > 0) goto L_0x005c
            com.oplus.aiunit.vision.s69 r14 = com.oplus.aiunit.vision.s69.INSTANCE
            java.lang.String r6 = "GlideGifDecoder"
            com.oplus.aiunit.vision.kg8.H(r6, r5, r14)
            goto L_0x008d
        L_0x005c:
            com.oplus.aiunit.vision.v6l r8 = new com.oplus.aiunit.vision.v6l
            com.oplus.aiunit.vision.w09 r9 = new com.oplus.aiunit.vision.w09
            com.oplus.aiunit.vision.d2c r10 = com.oplus.aiunit.vision.t69.f10226a
            r9.<init>(r10)
            java.nio.ByteBuffer r14 = java.nio.ByteBuffer.wrap(r14)
            int r10 = r7.g
            int r10 = r10 / r6
            int r12 = r7.f
            int r12 = r12 / r6
            int r6 = java.lang.Math.min(r10, r12)
            if (r6 != 0) goto L_0x0076
            goto L_0x007a
        L_0x0076:
            int r11 = java.lang.Integer.highestOneBit(r6)
        L_0x007a:
            r6 = 1
            int r6 = java.lang.Math.max(r6, r11)
            r8.<init>(r9, r7, r14, r6)
            r8.d()
            android.graphics.Bitmap r14 = r8.b()
            r8.clear()
            goto L_0x008e
        L_0x008d:
            r14 = r4
        L_0x008e:
            if (r14 != 0) goto L_0x009d
            com.oplus.aiunit.vision.x19 r13 = com.oplus.aiunit.vision.x19.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r3, r5, r4, r13, r2)
            com.oplus.aiunit.vision.dsa r13 = new com.oplus.aiunit.vision.dsa
            com.oplus.gallery.standard_lib.codec.ImageCode r14 = com.oplus.gallery.standard_lib.codec.ImageCode.FAILED
            r13.<init>(r14)
            return r13
        L_0x009d:
            boolean r2 = com.oplus.aiunit.vision.bi8.a()
            if (r2 == 0) goto L_0x00ab
            com.oplus.aiunit.vision.y19 r2 = new com.oplus.aiunit.vision.y19
            r2.<init>(r0, r14, r13)
            com.oplus.aiunit.vision.kg8.c(r3, r5, r2)
        L_0x00ab:
            com.oplus.aiunit.vision.dsa r13 = new com.oplus.aiunit.vision.dsa
            com.oplus.gallery.standard_lib.codec.ImageCode r0 = com.oplus.gallery.standard_lib.codec.ImageCode.SUCCESS
            r13.<init>(r14, r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v19.c(java.io.FileInputStream):com.oplus.aiunit.vision.dsa");
    }
}
