package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.Window;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.R$id;
import com.oplus.support.dmp.aiask.R$layout;
import com.oplus.support.dmp.aiask.R$menu;
import com.oplus.support.dmp.aiask.R$string;
import com.oplus.support.dmp.aiask.R$style;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: AIAskContainer.kt */
@DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$collectFlowData$3$1$1", f = "AIAskContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(AIAskContainer aIAskContainer, Continuation<? super m> continuation) {
        super(2, continuation);
        this.this$0 = aIAskContainer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        ContextWrapper contextWrapper;
        COUIBottomSheetDialog cOUIBottomSheetDialog;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AIAskContainer aIAskContainer = this.this$0;
            p0 p0Var = new p0();
            aIAskContainer.v = p0Var;
            Context context = aIAskContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AIAskViewModel mViewModel = this.this$0.getMViewModel();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
            COUIBottomSheetDialog cOUIBottomSheetDialog2 = p0Var.f8291a;
            if (cOUIBottomSheetDialog2 == null || !cOUIBottomSheetDialog2.isShowing()) {
                z = false;
            } else {
                z = true;
            }
            if (z && (cOUIBottomSheetDialog = p0Var.f8291a) != null) {
                cOUIBottomSheetDialog.dismiss();
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog3 = new COUIBottomSheetDialog(context, R$style.AIAskCustomBottomSheetDialog);
            Context context2 = null;
            cOUIBottomSheetDialog3.setContentView(LayoutInflater.from(context).inflate(R$layout.ai_ask_layout_panel, (ViewGroup) null));
            cOUIBottomSheetDialog3.getContentView().setForceDarkAllowed(false);
            COUIToolbar cOUIToolbar = (COUIToolbar) cOUIBottomSheetDialog3.getContentView().findViewById(R$id.ai_ask_panel_toolbar);
            cOUIToolbar.setTitle(context.getString(R$string.ai_ask_title_default));
            cOUIToolbar.setVisibility(0);
            cOUIToolbar.setIsTitleCenterStyle(true);
            cOUIToolbar.inflateMenu(R$menu.ai_ask_menu_panel_item);
            cOUIToolbar.getMenu().findItem(R$id.ai_ask_menu_close).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.m0
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    p0 p0Var2 = p0.this;
                    Intrinsics.checkNotNullParameter(p0Var2, "this$0");
                    Intrinsics.checkNotNullParameter(menuItem, "it");
                    COUIBottomSheetDialog cOUIBottomSheetDialog4 = p0Var2.f8291a;
                    if (cOUIBottomSheetDialog4 == null) {
                        return true;
                    }
                    cOUIBottomSheetDialog4.dismiss();
                    return true;
                }
            });
            cOUIBottomSheetDialog3.setOnDismissListener(new n0());
            p0Var.c = (COUIRecyclerView) cOUIBottomSheetDialog3.getContentView().findViewById(R$id.ai_ask_panel_result_rv);
            Job unused = BuildersKt__Builders_commonKt.launch$default(mViewModel.h, null, null, new o0(mViewModel, context, p0Var, null), 3, null);
            if (!(context instanceof Activity)) {
                if (context instanceof ContextWrapper) {
                    contextWrapper = (ContextWrapper) context;
                } else {
                    contextWrapper = null;
                }
                if (contextWrapper != null) {
                    context2 = contextWrapper.getBaseContext();
                }
                if (!(context2 instanceof Activity)) {
                    if (!Settings.canDrawOverlays(context) || cOUIBottomSheetDialog3.getWindow() == null) {
                        try {
                            Result.Companion companion = Result.Companion;
                            cOUIBottomSheetDialog3.show();
                            Result.m99constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Logger.d("AIAskResultPanel", "showAIAskResultSheetDialog maybe failed, because context is [" + context.getClass() + "]", new Object[0]);
                    } else {
                        Window window = cOUIBottomSheetDialog3.getWindow();
                        Intrinsics.checkNotNull(window);
                        window.setType(2038);
                        cOUIBottomSheetDialog3.show();
                    }
                    p0Var.f8291a = cOUIBottomSheetDialog3;
                    return Unit.INSTANCE;
                }
            }
            cOUIBottomSheetDialog3.show();
            p0Var.f8291a = cOUIBottomSheetDialog3;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
