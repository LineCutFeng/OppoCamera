package com.oplus.gallery.widgetpage.ui.displaylist;

import com.oplus.aiunit.core.protocol.AIProtocol;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WidgetDisplayListFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment", f = "WidgetDisplayListFragment.kt", i = {}, l = {AIProtocol.PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL, AIProtocol.PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL}, m = "collectSelectedItems", n = {}, s = {})
/* loaded from: classes11.dex */
public final class a extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WidgetDisplayListFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(WidgetDisplayListFragment widgetDisplayListFragment, Continuation<? super a> continuation) {
        super(continuation);
        this.this$0 = widgetDisplayListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return WidgetDisplayListFragment.i5(this.this$0, this);
    }
}
