package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.heytap.nearx.cloudconfig.api.ConfigParser;
import com.heytap.nearx.cloudconfig.observable.Disposable;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalConfigEntity;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlobalConfigControl.kt */
/* loaded from: classes11.dex */
public final class f79 extends no1 {
    public Disposable f;
    public final String g;

    /* compiled from: GlobalConfigControl.kt */
    /* loaded from: classes11.dex */
    public static final class a implements ConfigParser {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f79 f4020a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(f79 f79) {
            this.f4020a = f79;
        }

        @Override // com.heytap.nearx.cloudconfig.api.ConfigParser
        public final Pair<String, Integer> configInfo(Class<?> cls) {
            Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
            return new Pair<>(this.f4020a.g, 1);
        }
    }

    public f79(boolean z) {
        super(-1, "50351", false);
        String str;
        if (z) {
            str = "TrackGlobalConfig3_test";
        } else {
            str = "TrackGlobalConfig3";
        }
        this.g = str;
    }

    @Override // com.oplus.aiunit.vision.no1
    public final ConfigParser b() {
        return new a(this);
    }

    @Override // com.oplus.aiunit.vision.no1
    public final List<Class<?>> c() {
        return CollectionsKt.listOf(GlobalConfigEntity.class);
    }

    public final void g() {
        d().destroy();
        try {
            Result.Companion companion = Result.Companion;
            Disposable disposable = this.f;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f = null;
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }
}
