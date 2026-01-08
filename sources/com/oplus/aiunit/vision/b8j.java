package com.oplus.aiunit.vision;

import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.zoa;
import com.oplus.vfxsdk.common.UniformType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: RuntimeShaderAnimator.kt */
@SourceDebugExtension({"SMAP\nRuntimeShaderAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeShaderAnimator.kt\ncom/oplus/vfxsdk/rsview/RuntimeShaderAnimator$doInit$1$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,313:1\n11115#2:314\n11450#2,3:315\n37#3,2:318\n*S KotlinDebug\n*F\n+ 1 RuntimeShaderAnimator.kt\ncom/oplus/vfxsdk/rsview/RuntimeShaderAnimator$doInit$1$1$1\n*L\n47#1:314\n47#1:315,3\n47#1:318,2\n*E\n"})
/* loaded from: classes4.dex */
public final class b8j implements zoa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v93 f2260a;
    public final /* synthetic */ a8j b;

    public b8j(v93 v93, a8j a8j) {
        this.f2260a = v93;
        this.b = a8j;
    }

    @Override // com.oplus.aiunit.vision.zoa
    @RequiresApi(33)
    public final void a(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        UniformType uniformType = this.f2260a.b;
        UniformType uniformType2 = UniformType.Vec2;
        a8j a8j = this.b;
        if (uniformType == uniformType2 || uniformType == UniformType.Vec3 || uniformType == UniformType.Vec4 || uniformType == UniformType.Color) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.add(Boolean.TRUE);
            float[] fArr = (float[]) obj;
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f : fArr) {
                Intrinsics.checkNotNull(Float.valueOf(f), "null cannot be cast to non-null type kotlin.Any");
                arrayList.add(Float.valueOf(f));
            }
            spreadBuilder.addSpread(arrayList.toArray(new Object[0]));
            a8j.j(str, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
            return;
        }
        a8j.j(str, Boolean.TRUE, obj);
    }

    @Override // com.oplus.aiunit.vision.zoa
    public final void b(v93 v93, String str, Float f, int i) {
        zoa.a.a(this, str, f);
    }
}
