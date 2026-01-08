package carambola;

import android.os.Bundle;
import com.oplus.aiunit.vision.fgo;
import com.oplus.interconnect.share.InternalShareAgentClient;
import com.oplus.interconnect.share.ShareAgentEvent;
import com.oplus.interconnect.share.sdk.ShareEventCallback;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import watermelon.b;
import watermelon.cherry;

/* compiled from: ShareClientImpl.kt */
/* loaded from: classes.dex */
public final class lime extends Lambda implements Function3<String, byte[], Bundle, Boolean> {

    /* renamed from: carambola  reason: collision with root package name */
    public final /* synthetic */ fgo f370carambola;

    /* renamed from: cherry  reason: collision with root package name */
    public final /* synthetic */ ShareEventCallback f371cherry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lime(fgo fgo, ShareEventCallback shareEventCallback) {
        super(3);
        this.f370carambola = fgo;
        this.f371cherry = shareEventCallback;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public final Boolean invoke(String str, byte[] bArr, Bundle bundle) {
        String str2 = str;
        byte[] bArr2 = bArr;
        b bVar = this.f370carambola.b;
        bVar.getClass();
        bVar.a("receive event callback: " + str2, cherry.carambola.f16404cherry);
        if (Intrinsics.areEqual(str2, "onShareAgentFound")) {
            ShareAgentEvent parseFrom = ShareAgentEvent.parseFrom(bArr2);
            if (parseFrom.getType() != ShareAgentEvent.EventType.AGENT_FOUND) {
                b bVar2 = this.f370carambola.b;
                bVar2.getClass();
                bVar2.a("agent event error: " + parseFrom.getType(), cherry.carambola.grapefruit);
            } else {
                InternalShareAgentClient client = parseFrom.getClient();
                this.f371cherry.onAgentFound(new grapefruit(this.f370carambola.f4128a, client.getAgentId(), client.getPkg(), client.getAppName(), client.getPid()));
            }
        } else {
            b bVar3 = this.f370carambola.b;
            bVar3.getClass();
            bVar3.a("unknown callback method", cherry.carambola.f16405watermelon);
        }
        return Boolean.TRUE;
    }
}
