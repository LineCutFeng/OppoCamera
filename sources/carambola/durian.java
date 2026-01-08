package carambola;

import android.os.Bundle;
import cherry.a;
import com.oplus.aiunit.vision.fgo;
import com.oplus.interconnect.share.ShareRegisterParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareClientImpl.kt */
/* loaded from: classes.dex */
public final class durian extends Lambda implements Function0<byte[]> {

    /* renamed from: carambola  reason: collision with root package name */
    public final /* synthetic */ fgo f365carambola;

    /* renamed from: cherry  reason: collision with root package name */
    public final /* synthetic */ ShareRegisterParams f366cherry;

    /* renamed from: watermelon  reason: collision with root package name */
    public final /* synthetic */ Function3<String, byte[], Bundle, Boolean> f367watermelon;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public durian(fgo fgo, ShareRegisterParams shareRegisterParams, lime lime) {
        super(0);
        this.f365carambola = fgo;
        this.f366cherry = shareRegisterParams;
        this.f367watermelon = lime;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final byte[] invoke() {
        return a.b(this.f365carambola.f4128a, "registerShareAgent", this.f366cherry.toByteArray(), new Bundle(), new lychee(this.f367watermelon));
    }
}
