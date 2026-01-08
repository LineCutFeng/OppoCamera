package carambola;

import android.os.Bundle;
import cherry.a;
import com.oplus.interconnect.share.ShareParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareAgentImpl.kt */
/* loaded from: classes.dex */
public final class watermelon extends Lambda implements Function0<byte[]> {

    /* renamed from: carambola  reason: collision with root package name */
    public final /* synthetic */ grapefruit f373carambola;

    /* renamed from: cherry  reason: collision with root package name */
    public final /* synthetic */ ShareParams f374cherry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public watermelon(grapefruit grapefruit, ShareParams shareParams) {
        super(0);
        this.f373carambola = grapefruit;
        this.f374cherry = shareParams;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final byte[] invoke() {
        return a.a(this.f373carambola.f368a, "startShare", this.f374cherry.toByteArray(), new Bundle(), 10);
    }
}
