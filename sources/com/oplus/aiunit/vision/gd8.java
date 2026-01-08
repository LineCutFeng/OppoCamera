package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.rhe;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import com.oplus.gallery.framework.abilities.download.networkrequest.c;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FunctionSwitchRequest.kt */
@SourceDebugExtension({"SMAP\nFunctionSwitchRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionSwitchRequest.kt\ncom/oplus/gallery/framework/abilities/download/networkrequest/request/FunctionSwitchRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: classes9.dex */
public final class gd8 extends a<uhe<dd8>> {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4538a;
    public final String b;
    public final String c = "FunctionSwitchRequest";
    public final c<dd8> d = new c<>(new TypeToken<dd8>() { // from class: com.oplus.gallery.framework.abilities.download.networkrequest.request.FunctionSwitchRequest$responseConvert$1
    });
    public final the<dd8> e = new the<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gd8(Context context, ghd ghd, boolean z, w48 w48, String str) {
        super(context, ghd, w48);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4538a = z;
        this.b = str;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return f1a.a(this.f4538a);
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.d;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final lom getTrafficStrategy() {
        String str = this.b;
        if (str != null) {
            return new nm4(getContext(), str, 0, false, null, 28);
        }
        return null;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        boolean z = rhe.f9484a;
        rhe.a.f9485a.getClass();
        return rhe.a("/album/getFunctionSwitchsNew");
    }
}
