package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tpi;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveCoverProXDRModelDownloader.kt */
/* loaded from: classes10.dex */
public final class kxd implements tpi.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<Boolean, Unit> f6510a;

    /* compiled from: OliveCoverProXDRModelDownloader.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$code = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[refreshVersionInfo]  RemoteModelInfoManager.fetch remote model failed, error code = " + this.$code;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public kxd(Function1<? super Boolean, Unit> function1) {
        this.f6510a = function1;
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void a(HashMap<String, qpi> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "modelInfoMap");
        Integer num = jxd.f6083a;
        jxd.d().e = hashMap.get(jxd.d().f12360a);
        kg8.b("OliveCoverProXDRModelDownloader", 3, "[refreshVersionInfo] RemoteModelInfoManager.fetch onSuccess. " + jxd.d().e);
        this.f6510a.invoke(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void onFailure(int i) {
        kg8.c("OliveCoverProXDRModelDownloader", 3, new a(i));
        this.f6510a.invoke(Boolean.FALSE);
    }
}
