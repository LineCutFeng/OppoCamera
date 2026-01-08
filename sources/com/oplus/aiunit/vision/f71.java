package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.Size;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.editingability.cache.BitmapContent;
import com.oplus.gallery.framework.editingability.cache.IContent;
import com.oplus.gallery.framework.editingability.cache.TextureContent;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: AssetFrameAccessor.kt */
@SourceDebugExtension({"SMAP\nAssetFrameAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetFrameAccessor.kt\ncom/oplus/gallery/framework/editingability/pipeline/accessor/AssetFrameAccessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n1#2:394\n*E\n"})
/* loaded from: classes9.dex */
public final class f71 {
    public static final IntRange e = new IntRange(512, 4096);

    /* renamed from: a  reason: collision with root package name */
    public final fic f4015a;
    public final tg1 b;
    public final o71 c;
    public final x58 d;

    /* compiled from: AssetFrameAccessor.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4016a;

        static {
            int[] iArr = new int[IAvSink.HdrFrameType.values().length];
            try {
                iArr[IAvSink.HdrFrameType.TYPE_LOCAL_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAvSink.HdrFrameType.TYPE_ULTRA_HDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IAvSink.HdrFrameType.SDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4016a = iArr;
        }
    }

    public f71(fic fic, tg1 tg1, o71 o71, x58 x58) {
        Intrinsics.checkNotNullParameter(fic, "mediaCache");
        Intrinsics.checkNotNullParameter(tg1, "avAssetManager");
        Intrinsics.checkNotNullParameter(o71, "metadataAccessor");
        Intrinsics.checkNotNullParameter(x58, "bitmapPool");
        this.f4015a = fic;
        this.b = tg1;
        this.c = o71;
        this.d = x58;
    }

    public final Bitmap a(String str) {
        ReentrantLock contentLock;
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        fic fic = this.f4015a;
        IContent c = fic.c(str);
        Bitmap bitmap = null;
        if (!(c == null || (contentLock = c.getContentLock()) == null)) {
            contentLock.lock();
            try {
                Bitmap bitmap2 = c.getBitmap();
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap = this.d.a(bitmap2);
                }
                fic.a(str);
            } finally {
                contentLock.unlock();
            }
        }
        return bitmap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap b(com.oplus.aiunit.vision.sg1 r9, android.util.Size r10, com.oplus.gallery.framework.abilities.editing.sink.IAvSink.HdrFrameType r11) {
        /*
        // Method dump skipped, instructions count: 303
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f71.b(com.oplus.aiunit.vision.sg1, android.util.Size, com.oplus.gallery.framework.abilities.editing.sink.IAvSink$HdrFrameType):android.graphics.Bitmap");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] c(com.oplus.aiunit.vision.sg1 r6, int r7, int r8, com.oplus.gallery.framework.abilities.editing.sink.IAvSink.HdrFrameType r9) {
        /*
            r5 = this;
            java.lang.String r0 = "asset"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r1 = "hdrFrameType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "-metadata-"
            r1.<init>(r2)
            java.lang.String r2 = r9.name()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.net.Uri r2 = r6.b
            int r2 = r2.hashCode()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String[] r7 = new java.lang.String[]{r2, r7, r8, r1}
            java.lang.String r7 = com.oplus.aiunit.vision.sg1.c(r7)
            java.lang.String r8 = "cacheKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r8)
            com.oplus.aiunit.vision.fic r1 = r5.f4015a
            com.oplus.gallery.framework.editingability.cache.IContent r2 = r1.c(r7)
            r3 = 0
            if (r2 == 0) goto L_0x004c
            byte[] r2 = r2.getByteArray()
            goto L_0x004d
        L_0x004c:
            r2 = r3
        L_0x004d:
            if (r2 == 0) goto L_0x005f
            int r4 = r2.length
            byte[] r2 = java.util.Arrays.copyOf(r2, r4)
            java.lang.String r4 = "copyOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            if (r2 != 0) goto L_0x005c
            goto L_0x005f
        L_0x005c:
            r3 = r2
            goto L_0x00d6
        L_0x005f:
            int[] r2 = com.oplus.aiunit.vision.f71.a.f4016a
            int r9 = r9.ordinal()
            r9 = r2[r9]
            r2 = 3
            r4 = 1
            com.oplus.aiunit.vision.o71 r5 = r5.c
            if (r9 == r4) goto L_0x0094
            r4 = 2
            if (r9 == r4) goto L_0x0079
            if (r9 != r2) goto L_0x0073
            goto L_0x00ae
        L_0x0073:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L_0x0079:
            r5.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Pair r5 = r5.c(r6)
            if (r5 == 0) goto L_0x008c
            java.lang.Object r5 = r5.getSecond()
            com.oplus.gallery.addon.graphics.UltraHdrInfo r5 = (com.oplus.gallery.addon.graphics.UltraHdrInfo) r5
            goto L_0x008d
        L_0x008c:
            r5 = r3
        L_0x008d:
            if (r5 == 0) goto L_0x00ae
            byte[] r5 = com.oplus.aiunit.vision.k78.e(r5)
            goto L_0x00af
        L_0x0094:
            r5.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.gallery.framework.abilities.editing.asset.MetadataType r9 = com.oplus.gallery.framework.abilities.editing.asset.MetadataType.EXTENDED
            java.lang.String r0 = "local.hdr.meta.data"
            java.lang.Object r5 = r5.b(r6, r9, r0)
            if (r5 == 0) goto L_0x00ae
            com.oplus.aiunit.vision.fm7 r6 = com.oplus.aiunit.vision.fm7.f4205a
            r6.getClass()
            byte[] r5 = com.oplus.aiunit.vision.fm7.a(r5)
            goto L_0x00af
        L_0x00ae:
            r5 = r3
        L_0x00af:
            if (r5 == 0) goto L_0x00d6
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r8)
            java.lang.String r6 = "bytes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r6)
            r1.getClass()
            java.lang.String r6 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r6)
            java.lang.String r6 = com.oplus.aiunit.vision.fic.b(r7)
            com.oplus.aiunit.vision.mv2 r8 = r1.f4152a
            boolean r6 = r8.e(r6)
            if (r6 != 0) goto L_0x00d5
            com.oplus.gallery.framework.editingability.cache.ByteArrayContent r6 = new com.oplus.gallery.framework.editingability.cache.ByteArrayContent
            r6.<init>(r7, r2, r5)
            r1.d(r7, r6)
        L_0x00d5:
            r3 = r5
        L_0x00d6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f71.c(com.oplus.aiunit.vision.sg1, int, int, com.oplus.gallery.framework.abilities.editing.sink.IAvSink$HdrFrameType):byte[]");
    }

    public final Triple<Integer, Size, ColorSpace> d(String str) {
        TextureContent textureContent;
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        fic fic = this.f4015a;
        IContent c = fic.c(str);
        if (c instanceof TextureContent) {
            textureContent = (TextureContent) c;
        } else {
            textureContent = null;
        }
        if (textureContent == null) {
            return null;
        }
        textureContent.setInUse(true);
        fic.d(str, textureContent);
        return new Triple<>(Integer.valueOf(textureContent.getTextureId()), new Size(textureContent.getWidth(), textureContent.getHeight()), textureContent.getColorSpace());
    }

    public final void e(Bitmap bitmap, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str2, "mimeType");
        f96.a(kg8.f6299a, "Pipe#AssetFrameGetter", new i71(bitmap, str2));
        f(str, bitmap, str2);
    }

    public final void f(String str, Bitmap bitmap, String str2) {
        boolean z;
        if (bitmap.isRecycled()) {
            f96.b(kg8.f6299a, "Pipe#AssetFrameGetter", new j71(str, bitmap, 3));
            if (bi8.t()) {
                bitmap.isRecycled();
                return;
            }
            return;
        }
        fic fic = this.f4015a;
        fic.getClass();
        Intrinsics.checkNotNullParameter(str, "key");
        if (!fic.f4152a.e(fic.b(str))) {
            boolean z2 = true;
            if (str2 == null || str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z || (!t0d.l(str2) && !(StringsKt__StringsJVMKt.equals("image/x-icon", str2, true)) && !t0d.h(str2) && !t0d.o(str2) && !(StringsKt__StringsJVMKt.equals("image/tiff", str2, true)))) {
                z2 = false;
            }
            fic.d(str, new BitmapContent(str, 3, bitmap, z2));
        }
    }
}
