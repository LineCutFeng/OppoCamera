package com.oplus.aiunit.vision;

import com.heytap.addon.app.OplusActivityManager;
import com.heytap.addon.app.OplusAppInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusActivityManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class mge {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f7177a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: OplusActivityManagerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<OplusActivityManager> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final OplusActivityManager invoke() {
            return new OplusActivityManager();
        }
    }

    public final List<oge> a() {
        try {
            Result.Companion companion = Result.Companion;
            ArrayList arrayList = new ArrayList();
            for (OplusAppInfo oplusAppInfo : ((OplusActivityManager) this.f7177a.getValue()).getAllTopAppInfos()) {
                Intrinsics.checkNotNull(oplusAppInfo);
                arrayList.add(new oge(oplusAppInfo));
            }
            return arrayList;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                q8j.f("OplusActivityManagerWrapper", "getAllTopAppInfos onFailure, e:", c);
            }
            return CollectionsKt.emptyList();
        }
    }
}
