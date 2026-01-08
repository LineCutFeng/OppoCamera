package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.heytap.nearx.cloudconfig.api.ConfigParser;
import com.heytap.nearx.cloudconfig.observable.Disposable;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigFlexibleEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventBlackEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppConfigControl.kt */
/* loaded from: classes11.dex */
public final class d21 extends no1 {
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public Disposable j;
    public Disposable k;
    public Disposable l;
    public Disposable m;

    /* compiled from: AppConfigControl.kt */
    /* loaded from: classes11.dex */
    public static final class a implements ConfigParser {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d21 f3089a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(d21 d21) {
            this.f3089a = d21;
        }

        @Override // com.heytap.nearx.cloudconfig.api.ConfigParser
        public final Pair<String, Integer> configInfo(Class<?> cls) {
            Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
            boolean areEqual = Intrinsics.areEqual(cls, EventRuleEntity.class);
            d21 d21 = this.f3089a;
            if (areEqual) {
                return new Pair<>(d21.i, 1);
            }
            if (Intrinsics.areEqual(cls, AppConfigEntity.class)) {
                return new Pair<>(d21.f, 1);
            }
            if (Intrinsics.areEqual(cls, AppConfigFlexibleEntity.class)) {
                return new Pair<>(d21.g, 1);
            }
            if (Intrinsics.areEqual(cls, EventBlackEntity.class)) {
                return new Pair<>(d21.i, 1);
            }
            return new Pair<>("", 1);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d21(long r4, boolean r6) {
        /*
            r3 = this;
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            if (r6 == 0) goto L_0x0016
            java.lang.String r2 = "compass_%s_test"
            java.lang.String r0 = java.lang.String.format(r2, r0)
            goto L_0x001c
        L_0x0016:
            java.lang.String r2 = "compass_%s"
            java.lang.String r0 = java.lang.String.format(r2, r0)
        L_0x001c:
            java.lang.String r2 = "java.lang.String.format(this, *args)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2)
            r6 = r6 ^ r1
            r3.<init>(r4, r0, r6)
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r1)
            java.lang.String r0 = "BUSINESS_%s_CONFIG"
            java.lang.String r6 = java.lang.String.format(r0, r6)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r2)
            r3.f = r6
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r1)
            java.lang.String r0 = "BUSINESS_%s_CONFIG_FLEXIBLE"
            java.lang.String r6 = java.lang.String.format(r0, r6)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r2)
            r3.g = r6
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r1)
            java.lang.String r0 = "BUSINESS_%s_BanList_V3"
            java.lang.String r6 = java.lang.String.format(r0, r6)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r2)
            r3.h = r6
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.String r5 = "BUSINESS_%s_EventRule_V3"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r2)
            r3.i = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.d21.<init>(long, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.no1
    public final ConfigParser b() {
        return new a(this);
    }

    @Override // com.oplus.aiunit.vision.no1
    public final List<Class<?>> c() {
        return CollectionsKt.listOf((Object[]) new Class[]{EventRuleEntity.class, AppConfigEntity.class, EventBlackEntity.class});
    }

    public final void g() {
        d().destroy();
        try {
            Result.Companion companion = Result.Companion;
            Disposable disposable = this.j;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.k;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Disposable disposable3 = this.l;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            Disposable disposable4 = this.m;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = null;
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }
}
