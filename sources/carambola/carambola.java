package carambola;

import android.os.Bundle;
import com.oplus.interconnect.share.SealedResult;
import com.oplus.interconnect.share.sdk.ShareOperationCallback;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import watermelon.b;
import watermelon.cherry;

/* compiled from: ShareAgentImpl.kt */
/* loaded from: classes.dex */
public final class carambola extends Lambda implements Function3<String, byte[], Bundle, Boolean> {

    /* renamed from: carambola  reason: collision with root package name */
    public final /* synthetic */ grapefruit f359carambola;

    /* renamed from: cherry  reason: collision with root package name */
    public final /* synthetic */ ShareOperationCallback f360cherry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public carambola(grapefruit grapefruit, ShareOperationCallback shareOperationCallback) {
        super(3);
        this.f359carambola = grapefruit;
        this.f360cherry = shareOperationCallback;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public final Boolean invoke(String str, byte[] bArr, Bundle bundle) {
        String str2 = str;
        b bVar = this.f359carambola.f;
        bVar.getClass();
        bVar.a("user operation callback: " + str2, cherry.carambola.f16404cherry);
        SealedResult parseFrom = SealedResult.parseFrom(bArr);
        if (Intrinsics.areEqual(str2, "onShareCallback")) {
            ShareOperationCallback shareOperationCallback = this.f360cherry;
            if (shareOperationCallback != null) {
                shareOperationCallback.onShareOperationCallback(parseFrom.getResultCode());
            }
        } else {
            b bVar2 = this.f359carambola.f;
            bVar2.getClass();
            bVar2.a("unknown callback method", cherry.carambola.f16405watermelon);
        }
        return Boolean.TRUE;
    }
}
