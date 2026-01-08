package carambola;

import android.os.Bundle;
import cherry.a;
import com.oplus.interconnect.share.ResumeShareParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareAgentImpl.kt */
/* loaded from: classes.dex */
public final class cherry extends Lambda implements Function0<byte[]> {

    /* renamed from: carambola  reason: collision with root package name */
    public final /* synthetic */ grapefruit f361carambola;

    /* renamed from: cherry  reason: collision with root package name */
    public final /* synthetic */ ResumeShareParams f362cherry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cherry(grapefruit grapefruit, ResumeShareParams resumeShareParams) {
        super(0);
        this.f361carambola = grapefruit;
        this.f362cherry = resumeShareParams;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final byte[] invoke() {
        return a.a(this.f361carambola.f368a, "resumeShare", this.f362cherry.toByteArray(), new Bundle(), 10);
    }
}
