package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.accountservice.o;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.cloudkitlib.metadata.b;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.supertext.core.view.InvokeTextView;
import com.platform.usercenter.account.ams.apis.AcCallback;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class lgo implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6761a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lgo(int i, Object obj, Object obj2) {
        this.f6761a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6761a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                o.a((o) obj2, (AcCallback) obj);
                return;
            case 1:
                nu0 nu0 = (nu0) obj2;
                aga aga = (aga) obj;
                nu0 nu02 = nu0.e;
                nu0.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                dv0 dv0 = nu0.b;
                dv0.getClass();
                Intrinsics.checkNotNullParameter(aga, "ocrEmbeddingAbility");
                pma pma = dv0.j.f10222a;
                Intrinsics.checkNotNullExpressionValue(pma, "getSqliteAbility(...)");
                avd avd = dv0.g;
                avd.getClass();
                Intrinsics.checkNotNullParameter(pma, "sqliteAbility");
                avd.b = pma;
                Intrinsics.checkNotNullParameter(aga, "ability");
                aga.a(avd.d);
                aga.c(avd.e);
                avd.f2109a = aga;
                avd.a();
                yzb.a("AndesPhotosKit", "[setOcrEmbeddingRetrieval] " + yzb.f(currentTimeMillis));
                return;
            case 2:
                b bVar = (b) obj2;
                jnl jnl = (jnl) obj;
                Intrinsics.checkNotNullParameter(bVar, "$metaDataListener");
                Intrinsics.checkNotNullParameter(jnl, "$syncLock");
                kg8.e("CloudDebugUtil", "recoveryMetaData debug on RECOVERY_ON_ERROR", null);
                CloudKitError cloudKitError = CloudKitError.ERROR_RECOVERY_RESPONSE;
                Intrinsics.checkNotNull(cloudKitError);
                bVar.e(cloudKitError);
                jnl.a(new lnl(cloudKitError));
                return;
            case 3:
                dz4 dz4 = (dz4) obj2;
                AppUiResponder.b bVar2 = (AppUiResponder.b) obj;
                Intrinsics.checkNotNullParameter(dz4, "this$0");
                Intrinsics.checkNotNullParameter(bVar2, "$appUiConfig");
                Context requireContext = dz4.f3481a.Y().requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                boolean k = ogj.k(requireContext);
                boolean t = kw6.t(bVar2);
                EditorLinearListView editorLinearListView = dz4.b;
                if (editorLinearListView != null) {
                    ViewGroup.LayoutParams layoutParams = editorLinearListView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    if (k) {
                        layoutParams2.bottomMargin = editorLinearListView.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_thumbnail_list_margin_bottom_large);
                    } else if (!t) {
                        layoutParams2.bottomMargin = editorLinearListView.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_thumbnail_list_margin_bottom);
                    } else {
                        layoutParams2.topMargin = editorLinearListView.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_crop_list_bottom_margin_small_screen_landscape);
                    }
                    editorLinearListView.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 4:
                qc6.a((rc6) obj2, (NotificationAction) obj);
                return;
            case 5:
                ig6 ig6 = (ig6) obj2;
                Bitmap bitmap = (Bitmap) obj;
                float[] fArr = ig6.c0;
                if (!ig6.B0()) {
                    ig6.D = bitmap;
                    ig6.Y = bitmap.getWidth();
                    ig6.Z = ig6.D.getHeight();
                    ig6.A0();
                    ig6.B.onResume();
                    return;
                }
                return;
            default:
                InvokeTextView invokeTextView = (InvokeTextView) obj2;
                int i2 = InvokeTextView.v;
                Intrinsics.checkNotNullParameter(invokeTextView, "this$0");
                invokeTextView.onTouchEvent((MotionEvent) obj);
                return;
        }
    }
}
