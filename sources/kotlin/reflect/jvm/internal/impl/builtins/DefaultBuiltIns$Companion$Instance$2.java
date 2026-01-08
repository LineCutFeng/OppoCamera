package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DefaultBuiltIns.kt */
/* loaded from: classes12.dex */
public final class DefaultBuiltIns$Companion$Instance$2 extends Lambda implements Function0<DefaultBuiltIns> {
    public static final DefaultBuiltIns$Companion$Instance$2 INSTANCE = new DefaultBuiltIns$Companion$Instance$2();

    public DefaultBuiltIns$Companion$Instance$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final DefaultBuiltIns invoke() {
        return new DefaultBuiltIns(false, 1, null);
    }
}
