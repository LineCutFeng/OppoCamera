package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NetworkExecutor.kt */
@SourceDebugExtension({"SMAP\nNetworkExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkExecutor.kt\ncom/oplus/gallery/framework/abilities/download/NetworkExecutor$enqueue$netTask$1$doTask$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
/* loaded from: classes9.dex */
public final class eid extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ NetworkRequest<Object, Object> $request;
    final /* synthetic */ Ref.ObjectRef<pyi<Object>> $responseBean;
    final /* synthetic */ lom $trafficStrategy;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eid(NetworkRequest<Object, Object> networkRequest, Ref.ObjectRef<pyi<Object>> objectRef, lom lom, Context context) {
        super(0);
        this.$request = networkRequest;
        this.$responseBean = objectRef;
        this.$trafficStrategy = lom;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        pyi<Object> pyi;
        if (this.$request.getCacheConfig().f3414a && (pyi = this.$responseBean.element) != null) {
            Context context = this.$context;
            NetworkRequest<Object, Object> networkRequest = this.$request;
            thd thd = did.b;
            du2 cacheConfig = networkRequest.getCacheConfig();
            TypeToken<pyi<Object>> typeToken = networkRequest.getTypeToken();
            thd.getClass();
            thd.a(context, cacheConfig, pyi, typeToken);
        }
        this.$trafficStrategy.a(System.currentTimeMillis());
    }
}
