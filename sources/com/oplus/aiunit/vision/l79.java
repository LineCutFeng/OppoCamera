package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.heytap.nearx.cloudconfig.AreaHostEntity;
import com.heytap.nearx.cloudconfig.api.ConfigParser;
import com.heytap.nearx.cloudconfig.observable.Disposable;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlobalDomainControl.kt */
/* loaded from: classes11.dex */
public final class l79 extends no1 {
    public Disposable f;
    public final String g;

    /* compiled from: GlobalDomainControl.kt */
    /* loaded from: classes11.dex */
    public static final class a implements ConfigParser {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ l79 f6650a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(l79 l79) {
            this.f6650a = l79;
        }

        @Override // com.heytap.nearx.cloudconfig.api.ConfigParser
        public final Pair<String, Integer> configInfo(Class<?> cls) {
            Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
            return new Pair<>(this.f6650a.g, 1);
        }
    }

    public l79(long j, boolean z) {
        super(j, "global-domain_1281", false);
        String str;
        if (z) {
            str = String.format("BUSINESS_%s_DOMAIN_TEST", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
        } else {
            str = String.format("BUSINESS_%s_DOMAIN", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
        }
        this.g = str;
    }

    @Override // com.oplus.aiunit.vision.no1
    public final ConfigParser b() {
        return new a(this);
    }

    @Override // com.oplus.aiunit.vision.no1
    public final List<Class<?>> c() {
        return CollectionsKt.listOf(AreaHostEntity.class);
    }
}
