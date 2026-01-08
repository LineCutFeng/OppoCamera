package com.oplus.dmp.sdk.aiask.route;

import android.os.Bundle;
import com.oplus.dmp.sdk.DMPAbilityService;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* compiled from: SearchResultRouteManager.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/route/SearchResultRouteManager;", "", "()V", "abilityService", "Lcom/oplus/dmp/sdk/DMPAbilityService;", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "route", "", SearchProtocol.ARG_REQUEST, "Landroid/os/Bundle;", "Companion", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SearchResultRouteManager {
    private static final String ABILITY_NAME_ROUTE = "abilityRoute";
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "SearchResultRouteManager";
    private final CoroutineScope mainScope = CoroutineScopeKt.MainScope();
    private final DMPAbilityService abilityService = new DMPAbilityService();

    /* compiled from: SearchResultRouteManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/route/SearchResultRouteManager$Companion;", "", "()V", "ABILITY_NAME_ROUTE", "", "TAG", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void route(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, SearchProtocol.ARG_REQUEST);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new SearchResultRouteManager$route$1(this, bundle, null), 3, null);
    }
}
