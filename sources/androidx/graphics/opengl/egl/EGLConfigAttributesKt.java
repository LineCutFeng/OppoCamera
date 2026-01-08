package androidx.graphics.opengl.egl;

import androidx.graphics.opengl.egl.EGLConfigAttributes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EGLConfigAttributes.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0007"}, d2 = {"EGLConfigAttributes", "Landroidx/graphics/opengl/egl/EGLConfigAttributes;", "block", "Lkotlin/Function1;", "Landroidx/graphics/opengl/egl/EGLConfigAttributes$Builder;", "", "Lkotlin/ExtensionFunctionType;", "graphics-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEGLConfigAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EGLConfigAttributes.kt\nandroidx/graphics/opengl/egl/EGLConfigAttributesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
/* loaded from: classes.dex */
public final class EGLConfigAttributesKt {
    public static final /* synthetic */ EGLConfigAttributes EGLConfigAttributes(Function1<? super EGLConfigAttributes.Builder, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        EGLConfigAttributes.Builder builder = new EGLConfigAttributes.Builder();
        function1.invoke(builder);
        return builder.build();
    }
}
