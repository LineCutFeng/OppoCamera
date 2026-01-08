package kotlin.reflect.jvm.internal.calls;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;

/* compiled from: ValueClassAwareCaller.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0001 \u0001*\u0004\u0018\u00010\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ljava/lang/reflect/Member;", "M", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "", "invoke", "(Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class ValueClassAwareCaller$data$1$kotlinParameterTypes$1 extends Lambda implements Function1<ClassDescriptor, Boolean> {
    public static final ValueClassAwareCaller$data$1$kotlinParameterTypes$1 INSTANCE = new ValueClassAwareCaller$data$1$kotlinParameterTypes$1();

    public ValueClassAwareCaller$data$1$kotlinParameterTypes$1() {
        super(1);
    }

    public final Boolean invoke(ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "$this$makeKotlinParameterTypes");
        return Boolean.valueOf(InlineClassesUtilsKt.isValueClass(classDescriptor));
    }
}
