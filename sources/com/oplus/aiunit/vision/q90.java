package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.s90;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiWatermarkBitmapExtInfo.kt */
@SourceDebugExtension({"SMAP\nAiWatermarkBitmapExtInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiWatermarkBitmapExtInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkBitmapExtInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1855#2,2:194\n*S KotlinDebug\n*F\n+ 1 AiWatermarkBitmapExtInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkBitmapExtInfo\n*L\n100#1:194,2\n*E\n"})
/* loaded from: classes9.dex */
public final class q90 {

    /* renamed from: a  reason: collision with root package name */
    public final int f8866a;
    public final List<s90> b;
    public RectF c;
    public final int d;
    public final byte[] e;
    public int f;
    public byte[] g;
    public final r90 h;

    /* compiled from: AiWatermarkBitmapExtInfo.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f8867a;
        public List<s90> b;
        public int d;
        public byte[] e;
        public int f;
        public byte[] g;
        public RectF c = new RectF();
        public r90 h = new r90(-1, -1);
    }

    /* compiled from: AiWatermarkBitmapExtInfo.kt */
    @SourceDebugExtension({"SMAP\nAiWatermarkBitmapExtInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiWatermarkBitmapExtInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkBitmapExtInfo$Companion\n*L\n1#1,193:1\n158#1:194\n*S KotlinDebug\n*F\n+ 1 AiWatermarkBitmapExtInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkBitmapExtInfo$Companion\n*L\n128#1:194\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b {
        public static q90 a(ByteBuffer byteBuffer) {
            boolean z;
            Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
            a aVar = new a();
            int i = byteBuffer.getInt();
            aVar.f8867a = i;
            short s = 1;
            if (i > 0) {
                aVar.b = new ArrayList();
                int i2 = aVar.f8867a;
                for (int i3 = 0; i3 < i2; i3++) {
                    List<s90> list = aVar.b;
                    if (list != null) {
                        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
                        s90.a aVar2 = new s90.a();
                        aVar2.f9804a = byteBuffer.getInt();
                        aVar2.b = byteBuffer.getShort();
                        byte[] bArr = new byte[512];
                        byteBuffer.get(bArr, 0, 512);
                        String b = u90.b(bArr);
                        Intrinsics.checkNotNullParameter(b, "<set-?>");
                        aVar2.c = b;
                        byte[] bArr2 = new byte[512];
                        byteBuffer.get(bArr2, 0, 512);
                        String b2 = u90.b(bArr2);
                        Intrinsics.checkNotNullParameter(b2, "<set-?>");
                        aVar2.d = b2;
                        byte[] bArr3 = new byte[256];
                        byteBuffer.get(bArr3, 0, 256);
                        String b3 = u90.b(bArr3);
                        Intrinsics.checkNotNullParameter(b3, "<set-?>");
                        aVar2.e = b3;
                        aVar2.f = byteBuffer.getShort();
                        byte[] bArr4 = new byte[256];
                        byteBuffer.get(bArr4, 0, 256);
                        String b4 = u90.b(bArr4);
                        Intrinsics.checkNotNullParameter(b4, "<set-?>");
                        aVar2.g = b4;
                        if (byteBuffer.get() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        aVar2.h = z;
                        list.add(new s90(aVar2));
                    }
                }
            }
            RectF rectF = new RectF(byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat(), byteBuffer.getFloat());
            Intrinsics.checkNotNullParameter(rectF, "<set-?>");
            aVar.c = rectF;
            int i4 = byteBuffer.getInt();
            aVar.d = i4;
            if (i4 > 0) {
                byte[] bArr5 = new byte[i4];
                byteBuffer.get(bArr5, 0, i4);
                aVar.e = bArr5;
            }
            int i5 = byteBuffer.getInt();
            aVar.f = i5;
            if (i5 > 0) {
                byte[] bArr6 = new byte[i5];
                byteBuffer.get(bArr6, 0, i5);
                aVar.g = bArr6;
            }
            Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
            r90 r90 = new r90(-1, -1);
            short s2 = byteBuffer.getShort();
            if (s2 != -1) {
                s = s2;
            }
            r90.f9334a = s;
            short s3 = byteBuffer.getShort();
            if (s3 == -1) {
                s3 = 3;
            }
            r90.b = s3;
            Intrinsics.checkNotNullParameter(r90, "<set-?>");
            aVar.h = r90;
            return new q90(aVar);
        }
    }

    public q90() {
        throw null;
    }

    public q90(a aVar) {
        int i = aVar.f8867a;
        List<s90> list = aVar.b;
        RectF rectF = aVar.c;
        int i2 = aVar.d;
        byte[] bArr = aVar.e;
        int i3 = aVar.f;
        byte[] bArr2 = aVar.g;
        r90 r90 = aVar.h;
        this.f8866a = i;
        this.b = list;
        this.c = rectF;
        this.d = i2;
        this.e = bArr;
        this.f = i3;
        this.g = bArr2;
        this.h = r90;
    }

    public final int a() {
        boolean z;
        int i;
        int i2;
        List<s90> list = this.b;
        List<s90> list2 = list;
        int i3 = 0;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = this.e;
        r90 r90 = this.h;
        if (z) {
            r90.getClass();
            if (bArr != null) {
                i2 = bArr.length;
            } else {
                i2 = 0;
            }
            int i4 = i2 + 16;
            byte[] bArr2 = this.g;
            if (bArr2 != null) {
                i3 = bArr2.length;
            }
            return i4 + i3 + 16;
        }
        int i5 = 0;
        for (s90 s90 : list) {
            s90.getClass();
            i5 += 1545;
        }
        r90.getClass();
        int i6 = i5 + 12 + 4;
        if (bArr != null) {
            i = bArr.length;
        } else {
            i = 0;
        }
        int i7 = i6 + i;
        byte[] bArr3 = this.g;
        if (bArr3 != null) {
            i3 = bArr3.length;
        }
        return i7 + i3 + 16;
    }

    public final byte[] b() {
        return this.g;
    }

    public final void c(byte[] bArr) {
        this.g = bArr;
    }

    public final void d(int i) {
        this.f = i;
    }

    public final String toString() {
        return "AiWatermarkBitmapExtInfo(elementNum=" + this.f8866a + ", elementInfos=" + this.b + ", overlayDisplayRectF=" + this.c + ",overlayCaptureBitmapLength=" + this.f + ",  aiWatermarkCompositeExtInfo=" + this.h + ')';
    }
}
