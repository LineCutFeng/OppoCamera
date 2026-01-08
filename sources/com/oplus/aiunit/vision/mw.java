package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.l0;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.aiask.AIAskState;
import com.oplus.dmp.sdk.aiask.data.QueryScope;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.searchpage.SearchResultFragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiAskCallback.kt */
/* loaded from: classes10.dex */
public final class mw implements l0 {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<SearchResultFragment> f7349a;

    /* compiled from: AiAskCallback.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AIAskState<?, ?> $aiAskState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AIAskState<?, ?> aIAskState) {
            super(0);
            this.$aiAskState = aIAskState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAIAskStateChanged. aiAskState: " + this.$aiAskState;
        }
    }

    public mw(SearchResultFragment searchResultFragment) {
        Intrinsics.checkNotNullParameter(searchResultFragment, "fragment");
        this.f7349a = new WeakReference<>(searchResultFragment);
    }

    @Override // com.oplus.aiunit.vision.l0
    public final QueryScope[] a() {
        return l0.a.a();
    }

    @Override // com.oplus.aiunit.vision.l0
    public final void b(String str) {
        tij tij;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        WeakReference<SearchResultFragment> weakReference = this.f7349a;
        SearchResultFragment searchResultFragment = weakReference.get();
        if (searchResultFragment != null) {
            searchResultFragment.G = str;
        }
        SearchResultFragment searchResultFragment2 = weakReference.get();
        if (searchResultFragment2 != null && (tij = searchResultFragment2.F) != null) {
            SearchActivity searchActivity = (SearchActivity) tij;
            searchActivity.P.c();
            searchActivity.P.j(str, false);
        }
    }

    @Override // com.oplus.aiunit.vision.l0
    public final void c(Reference reference) {
        Intrinsics.checkNotNullParameter(reference, "reference");
    }

    @Override // com.oplus.aiunit.vision.l0
    public final QueryScope[] d() {
        return new QueryScope[]{QueryScope.PICTURE};
    }

    @Override // com.oplus.aiunit.vision.l0
    public final void onAIAskStateChanged(AIAskState<?, ?> aIAskState) {
        Intrinsics.checkNotNullParameter(aIAskState, "aiAskState");
        kg8.c("AiAskCallback", 3, new a(aIAskState));
    }
}
