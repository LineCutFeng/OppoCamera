package carambola;

import android.os.Bundle;
import cherry.a;
import com.oplus.aiunit.vision.fgo;
import com.oplus.interconnect.share.ShareRegisterParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareClientImpl.kt */
/* loaded from: classes.dex */
public final class dates extends Lambda implements Function0<byte[]> {

    /* renamed from: carambola  reason: collision with root package name */
    public final /* synthetic */ fgo f363carambola;

    /* renamed from: cherry  reason: collision with root package name */
    public final /* synthetic */ ShareRegisterParams f364cherry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dates(fgo fgo, ShareRegisterParams shareRegisterParams) {
        super(0);
        this.f363carambola = fgo;
        this.f364cherry = shareRegisterParams;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final byte[] invoke() {
        return a.a(this.f363carambola.f4128a, "unregisterShareAgent", this.f364cherry.toByteArray(), new Bundle(), 10);
    }
}
