package kotlin.reflect.jvm.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: KClassImpl.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class KClassImpl$Data$objectInstance$2 extends Lambda implements Function0<T> {
    final /* synthetic */ KClassImpl<T>.Data this$0;
    final /* synthetic */ KClassImpl<T> this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public KClassImpl$Data$objectInstance$2(KClassImpl<T>.Data data, KClassImpl<T> kClassImpl) {
        super(0);
        this.this$0 = data;
        this.this$1 = kClassImpl;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final T invoke() {
        /*
            r4 = this;
            kotlin.reflect.jvm.internal.KClassImpl<T>$Data r0 = r4.this$0
            kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor r0 = r0.getDescriptor()
            kotlin.reflect.jvm.internal.impl.descriptors.ClassKind r1 = r0.getKind()
            kotlin.reflect.jvm.internal.impl.descriptors.ClassKind r2 = kotlin.reflect.jvm.internal.impl.descriptors.ClassKind.OBJECT
            r3 = 0
            if (r1 == r2) goto L_0x0010
            return r3
        L_0x0010:
            boolean r1 = r0.isCompanionObject()
            if (r1 == 0) goto L_0x0035
            kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping r1 = kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping.INSTANCE
            boolean r1 = kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt.isMappedIntrinsicCompanionObject(r1, r0)
            if (r1 != 0) goto L_0x0035
            kotlin.reflect.jvm.internal.KClassImpl<T> r4 = r4.this$1
            java.lang.Class r4 = r4.getJClass()
            java.lang.Class r4 = r4.getEnclosingClass()
            kotlin.reflect.jvm.internal.impl.name.Name r0 = r0.getName()
            java.lang.String r0 = r0.asString()
            java.lang.reflect.Field r4 = r4.getDeclaredField(r0)
            goto L_0x0041
        L_0x0035:
            kotlin.reflect.jvm.internal.KClassImpl<T> r4 = r4.this$1
            java.lang.Class r4 = r4.getJClass()
            java.lang.String r0 = "INSTANCE"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r0)
        L_0x0041:
            java.lang.Object r4 = r4.get(r3)
            java.lang.String r0 = "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KClassImpl$Data$objectInstance$2.invoke():java.lang.Object");
    }
}
