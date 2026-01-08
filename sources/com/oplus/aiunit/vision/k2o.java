package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.widgetpage.R$string;
import com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WidgetDisplayListFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment$goToSelectPage$1", f = "WidgetDisplayListFragment.kt", i = {0, 0}, l = {107}, m = "invokeSuspend", n = {"activity", "selectionData"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class k2o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WidgetDisplayListFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k2o(WidgetDisplayListFragment widgetDisplayListFragment, Continuation<? super k2o> continuation) {
        super(2, continuation);
        this.this$0 = widgetDisplayListFragment;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3$lambda$2(WidgetDisplayListFragment widgetDisplayListFragment, String str, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNull(bundle);
        int i = WidgetDisplayListFragment.V1;
        widgetDisplayListFragment.getClass();
        if (bundle != null) {
            if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
                kg8.K("WidgetDisplayListFragment", "onSelectionFinished: cancel select items.", null);
                return;
            }
            String[] stringArray = bundle.getStringArray("result_data_list");
            boolean z2 = true;
            if (stringArray != null) {
                if (stringArray.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    z2 = false;
                }
            }
            if (z2) {
                kg8.K("WidgetDisplayListFragment", "onSelectionFinished: no selected items.", null);
                return;
            }
            ArrayList arrayList = new ArrayList(stringArray.length);
            for (String str2 : stringArray) {
                arrayList.add(fue.b(str2));
            }
            FragmentActivity activity = widgetDisplayListFragment.getActivity();
            if (activity != null) {
                yv7 yv7 = new yv7(activity, arrayList, new m2o(widgetDisplayListFragment, stringArray), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT);
                yv7.a();
                mp1 b = yv7.b();
                if (b != null) {
                    wv7.c(b);
                    Lifecycle lifecycle = widgetDisplayListFragment.getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    Intrinsics.checkNotNullParameter(b, "<this>");
                    Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                    fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
                }
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k2o(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        FragmentActivity fragmentActivity;
        lsj<fue> lsj;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            fragmentActivity = this.this$0.getActivity();
            if (fragmentActivity == null) {
                return Unit.INSTANCE;
            }
            lsj<fue> a2 = uue.c.a(-1);
            WidgetDisplayListFragment widgetDisplayListFragment = this.this$0;
            this.L$0 = fragmentActivity;
            this.L$1 = a2;
            this.label = 1;
            obj2 = WidgetDisplayListFragment.i5(widgetDisplayListFragment, this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            lsj = a2;
        } else if (i == 1) {
            lsj = (lsj) this.L$1;
            fragmentActivity = (FragmentActivity) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj2;
        lsj.m(CollectionsKt.toSet(list));
        Set set = CollectionsKt.toSet(list);
        Intrinsics.checkNotNullParameter(set, "value");
        lsj.c = CollectionsKt.toSet(set);
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Bundle createBundle = new SelectInputData(0, true, false, 4, 0, 50, 0, R$string.widget_custom_tip_num_limit, 0, 0, 0, 0, 0, null, lsj.f6904a, null, null, null, null, null, null, null, false, 0, 0, false, false, 134201173, null).createBundle();
        createBundle.putString("request_key", "widgetDisplayList.requestKey");
        PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
        if (panelDialog != null) {
            panelDialog.R1("widgetDisplayList.requestKey", new FragmentResultListener() { // from class: com.oplus.aiunit.vision.j2o
                @Override // androidx.fragment.app.FragmentResultListener
                public final void onFragmentResult(String str, Bundle bundle) {
                    k2o.a(WidgetDisplayListFragment.this, str, bundle);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((k2o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
