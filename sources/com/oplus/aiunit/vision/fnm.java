package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TrackParseUtil.kt */
/* loaded from: classes11.dex */
public final class fnm extends Lambda implements Function1<AppConfig, Unit> {
    final /* synthetic */ Ref.ObjectRef $appConfig;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fnm(Ref.ObjectRef objectRef) {
        super(1);
        this.$appConfig = objectRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AppConfig appConfig) {
        invoke(appConfig);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig */
    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(AppConfig appConfig) {
        this.$appConfig.element = appConfig;
    }
}
