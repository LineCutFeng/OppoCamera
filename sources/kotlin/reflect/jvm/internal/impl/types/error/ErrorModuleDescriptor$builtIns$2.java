package kotlin.reflect.jvm.internal.impl.types.error;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;

/* compiled from: ErrorModuleDescriptor.kt */
/* loaded from: classes2.dex */
public final class ErrorModuleDescriptor$builtIns$2 extends Lambda implements Function0<DefaultBuiltIns> {
    public static final ErrorModuleDescriptor$builtIns$2 INSTANCE = new ErrorModuleDescriptor$builtIns$2();

    public ErrorModuleDescriptor$builtIns$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final DefaultBuiltIns invoke() {
        return DefaultBuiltIns.Companion.getInstance();
    }
}
