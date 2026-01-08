package cherry;

import android.os.Bundle;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppIpc.kt */
/* loaded from: classes.dex */
public final class carambola extends Lambda implements Function3<String, byte[], Bundle, Boolean> {

    /* renamed from: carambola  reason: collision with root package name */
    public final /* synthetic */ Function3<String, byte[], Bundle, Boolean> f376carambola;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function3<? super java.lang.String, ? super byte[], ? super android.os.Bundle, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public carambola(Function3<? super String, ? super byte[], ? super Bundle, Boolean> function3) {
        super(3);
        this.f376carambola = function3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public final Boolean invoke(String str, byte[] bArr, Bundle bundle) {
        return this.f376carambola.invoke(str, bArr, bundle);
    }
}
