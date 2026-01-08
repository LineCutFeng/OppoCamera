package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.a6e;
import com.oplus.cardwidget.util.Logger;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.searchpage.SearchResultFragment;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class jao implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5819a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jao(int i, Object obj, Object obj2) {
        this.f5819a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5819a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                String str = (String) obj2;
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(str, "$widgetCode");
                Intrinsics.checkNotNullParameter(function0, "$run");
                Logger.INSTANCE.debug("ExecutorTask", str, "runOnDataThread, task submit");
                dco.a("ExecutorTask", new pao(function0));
                return;
            case 1:
                a6e.a.a((r52) obj2, (r52) obj);
                return;
            case 2:
                SearchResultFragment searchResultFragment = (SearchResultFragment) obj;
                String str2 = (String) obj2;
                AIAskContainer aIAskContainer = searchResultFragment.B0;
                aIAskContainer.getClass();
                Intrinsics.checkNotNullParameter(str2, AIAskManager.KEY_QUERY);
                AIAskContainer.v(aIAskContainer, str2, false, false, 14);
                searchResultFragment.h0 = str2;
                return;
            default:
                BaseProtocolTokenHandleBound.h((BaseProtocolTokenHandleBound) obj2, (CoreResponse) obj);
                return;
        }
    }

    public /* synthetic */ jao(SearchResultFragment searchResultFragment, String str) {
        this.f5819a = 2;
        this.c = searchResultFragment;
        this.b = str;
    }
}
