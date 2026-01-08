package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseTextureRender.kt */
@SourceDebugExtension({"SMAP\nBaseTextureRender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTextureRender.kt\ncom/oplus/gallery/foundation/opengl/renderer/BaseTextureRender\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n1#2:149\n*E\n"})
/* loaded from: classes9.dex */
public abstract class vw1 {

    /* renamed from: a  reason: collision with root package name */
    public int f11443a = -1;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public final int[] e = new int[1];
    public final int[] f = new int[2];
    public int g = -1;
    public final int[] h = new int[1];

    public static FloatBuffer a(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(asFloatBuffer, "apply(...)");
        return asFloatBuffer;
    }
}
