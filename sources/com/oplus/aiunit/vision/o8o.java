package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import com.oplus.gallery.framework.abilities.caching.xqip.i;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheManager.kt */
/* loaded from: classes9.dex */
public final class o8o {

    /* renamed from: a  reason: collision with root package name */
    public final i f7943a;
    public final Lazy b = LazyKt.lazy(new a(this));
    public final ConcurrentHashMap<OperationType, List<Pair<ContentValues, ContentValues>>> c = new ConcurrentHashMap<>();

    /* compiled from: XqipCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<a8o> {
        final /* synthetic */ o8o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(o8o o8o) {
            super(0);
            this.this$0 = o8o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a8o invoke() {
            return new a8o(this.this$0.f7943a.f14081a);
        }
    }

    public o8o(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "xqipCacheManager");
        this.f7943a = iVar;
    }
}
