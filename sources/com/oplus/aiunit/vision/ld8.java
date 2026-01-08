package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.rhe;
import com.oplus.gallery.business_lib.http.cloudparameter.base.GroupResponseBean;
import com.oplus.gallery.framework.abilities.download.networkrequest.b;
import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import com.oplus.gallery.framework.abilities.download.networkrequest.request.FunctionVariableRequest$responseConvert$1;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FunctionVariableRequest.kt */
@SourceDebugExtension({"SMAP\nFunctionVariableRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionVariableRequest.kt\ncom/oplus/gallery/framework/abilities/download/networkrequest/request/FunctionVariableRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* loaded from: classes9.dex */
public final class ld8 extends d<Object, uhe<GroupResponseBean>> {

    /* renamed from: a  reason: collision with root package name */
    public final String f6717a;
    public final Lazy c;
    public final sdb d;
    public final b<GroupResponseBean> e;
    public final String b = "FunctionVariableRequest";
    public final the<GroupResponseBean> f = new the<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ld8(Context context, ghd ghd, x51 x51, boolean z, sdb sdb, String str) {
        super(context, ghd);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ghd, "allowRequestRule");
        Intrinsics.checkNotNullParameter(x51, "appsSecurityData");
        Intrinsics.checkNotNullParameter(sdb, "jsonRequestParam");
        this.f6717a = str;
        this.c = LazyKt.lazy(new kd8(z, x51));
        this.d = sdb;
        this.e = new b<>(x51.f11972a, new FunctionVariableRequest$responseConvert$1());
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.f;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return (Map) this.c.getValue();
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.b;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final tu1<Object> getRequestParam() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final lom getTrafficStrategy() {
        String str = this.f6717a;
        if (str != null) {
            return new nm4(getContext(), str, 0, false, null, 28);
        }
        return null;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        boolean z = rhe.f9484a;
        rhe.a.f9485a.getClass();
        return rhe.a("/variable/getVariable");
    }
}
