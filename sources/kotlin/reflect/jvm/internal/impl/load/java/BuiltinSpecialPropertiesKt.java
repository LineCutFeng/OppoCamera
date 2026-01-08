package kotlin.reflect.jvm.internal.impl.load.java;

import com.oplus.aiunit.vision.x6l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* compiled from: BuiltinSpecialProperties.kt */
/* loaded from: classes12.dex */
public final class BuiltinSpecialPropertiesKt {
    public static final FqName child(FqName fqName, String str) {
        return x6l.a(str, fqName, "child(...)");
    }

    public static final FqName childSafe(FqNameUnsafe fqNameUnsafe, String str) {
        FqName safe = fqNameUnsafe.child(Name.identifier(str)).toSafe();
        Intrinsics.checkNotNullExpressionValue(safe, "toSafe(...)");
        return safe;
    }
}
