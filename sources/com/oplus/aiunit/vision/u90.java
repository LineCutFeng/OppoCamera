package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: AiWatermarkFileExtendInfo.kt */
@SourceDebugExtension({"SMAP\nAiWatermarkFileExtendInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiWatermarkFileExtendInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkFileExtendInfoKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,240:1\n1855#2,2:241\n*S KotlinDebug\n*F\n+ 1 AiWatermarkFileExtendInfo.kt\ncom/oplus/gallery/framework/abilities/watermark/masterextend/AiWatermarkFileExtendInfoKt\n*L\n219#1:241,2\n*E\n"})
/* loaded from: classes9.dex */
public final class u90 {
    public static final ByteBuffer a(t90 t90) {
        boolean z;
        int i;
        List<q90> list;
        Intrinsics.checkNotNullParameter(t90, "<this>");
        List<q90> list2 = t90.e;
        List<q90> list3 = list2;
        if (list3 == null || list3.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        p90 p90 = t90.c;
        if (z) {
            p90.getClass();
            i = 248;
        } else {
            int i2 = 0;
            for (q90 q90 : list2) {
                i2 += q90.a();
            }
            p90.getClass();
            i = i2 + EventType.SCENE_MODE_BT_DEVICE + 16 + 16;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        allocate.order(byteOrder);
        allocate.putFloat(t90.f10256a);
        ByteBuffer allocate2 = ByteBuffer.allocate(64);
        allocate2.order(byteOrder);
        Charset forName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
        byte[] bytes = t90.b.getBytes(forName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        allocate2.put(bytes);
        allocate.put(allocate2.array());
        p90 p902 = t90.c;
        Intrinsics.checkNotNullParameter(p902, "<this>");
        p902.getClass();
        ByteBuffer allocate3 = ByteBuffer.allocate(146);
        allocate3.order(byteOrder);
        allocate3.putShort(p902.f8388a);
        ByteBuffer allocate4 = ByteBuffer.allocate(16);
        String str = p902.b;
        Charset forName2 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(forName2, "forName(...)");
        byte[] bytes2 = str.getBytes(forName2);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        allocate4.put(bytes2);
        allocate3.put(allocate4.array());
        ByteBuffer allocate5 = ByteBuffer.allocate(128);
        String str2 = p902.c;
        Charset forName3 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(forName3, "forName(...)");
        byte[] bytes3 = str2.getBytes(forName3);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        allocate5.put(bytes3);
        allocate3.put(allocate5.array());
        Intrinsics.checkNotNull(allocate3);
        allocate.put(allocate3.array());
        allocate.putShort(t90.d);
        if (t90.d > 0 && (list = t90.e) != null) {
            for (q90 q902 : list) {
                Intrinsics.checkNotNullParameter(q902, "<this>");
                ByteBuffer allocate6 = ByteBuffer.allocate(q902.a());
                allocate6.order(ByteOrder.LITTLE_ENDIAN);
                int i3 = q902.f8866a;
                allocate6.putInt(i3);
                if (i3 > 0) {
                    List<s90> list4 = q902.b;
                    Intrinsics.checkNotNull(list4);
                    for (s90 s90 : list4) {
                        Intrinsics.checkNotNullParameter(s90, "<this>");
                        s90.getClass();
                        ByteBuffer allocate7 = ByteBuffer.allocate(1545);
                        allocate7.order(ByteOrder.LITTLE_ENDIAN);
                        allocate7.putInt(s90.f9803a);
                        allocate7.putShort(s90.b);
                        ByteBuffer allocate8 = ByteBuffer.allocate(512);
                        Charset forName4 = Charset.forName("UTF-8");
                        Intrinsics.checkNotNullExpressionValue(forName4, "forName(...)");
                        byte[] bytes4 = s90.c.getBytes(forName4);
                        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                        allocate8.put(bytes4);
                        allocate7.put(allocate8.array());
                        ByteBuffer allocate9 = ByteBuffer.allocate(512);
                        Charset forName5 = Charset.forName("UTF-8");
                        Intrinsics.checkNotNullExpressionValue(forName5, "forName(...)");
                        byte[] bytes5 = s90.d.getBytes(forName5);
                        Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                        allocate9.put(bytes5);
                        allocate7.put(allocate9.array());
                        ByteBuffer allocate10 = ByteBuffer.allocate(256);
                        Charset forName6 = Charset.forName("UTF-8");
                        Intrinsics.checkNotNullExpressionValue(forName6, "forName(...)");
                        byte[] bytes6 = s90.e.getBytes(forName6);
                        Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
                        allocate10.put(bytes6);
                        allocate7.put(allocate10.array());
                        allocate7.putShort(s90.f);
                        ByteBuffer allocate11 = ByteBuffer.allocate(256);
                        Charset forName7 = Charset.forName("UTF-8");
                        Intrinsics.checkNotNullExpressionValue(forName7, "forName(...)");
                        byte[] bytes7 = s90.g.getBytes(forName7);
                        Intrinsics.checkNotNullExpressionValue(bytes7, "getBytes(...)");
                        allocate11.put(bytes7);
                        allocate7.put(allocate11.array());
                        allocate7.put(s90.h ? (byte) 1 : 0);
                        Intrinsics.checkNotNullExpressionValue(allocate7, "also(...)");
                        allocate6.put(allocate7.array());
                    }
                }
                allocate6.putFloat(q902.c.left);
                allocate6.putFloat(q902.c.top);
                allocate6.putFloat(q902.c.right);
                allocate6.putFloat(q902.c.bottom);
                byte[] bArr = q902.e;
                if (bArr == null) {
                    allocate6.putInt(0);
                } else {
                    allocate6.putInt(q902.d);
                    allocate6.put(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).array());
                }
                if (q902.g == null) {
                    allocate6.putInt(0);
                } else {
                    allocate6.putInt(q902.f);
                    allocate6.put(ByteBuffer.wrap(q902.g).order(ByteOrder.LITTLE_ENDIAN).array());
                }
                r90 r90 = q902.h;
                Intrinsics.checkNotNullParameter(r90, "<this>");
                r90.getClass();
                ByteBuffer allocate12 = ByteBuffer.allocate(4);
                allocate12.order(ByteOrder.LITTLE_ENDIAN);
                allocate12.putShort(r90.f9334a);
                allocate12.putShort(r90.b);
                Intrinsics.checkNotNullExpressionValue(allocate12, "also(...)");
                allocate6.put(allocate12.array());
                Intrinsics.checkNotNull(allocate6);
                allocate.put(allocate6.array());
            }
        }
        allocate.putFloat(t90.f.left);
        allocate.putFloat(t90.f.top);
        allocate.putFloat(t90.f.right);
        allocate.putFloat(t90.f.bottom);
        RectF rectF = t90.g;
        if (rectF != null) {
            allocate.putFloat(rectF.left);
            allocate.putFloat(rectF.top);
            allocate.putFloat(rectF.right);
            allocate.putFloat(rectF.bottom);
        }
        Intrinsics.checkNotNullExpressionValue(allocate, "also(...)");
        return allocate;
    }

    public static final String b(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Charset forName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
        return StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(new String(bArr, forName), "\u0000", "", false, 4, (Object) null)).toString();
    }
}
