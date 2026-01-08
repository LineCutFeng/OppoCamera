package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.view.View;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.media3.common.SimpleBasePlayer;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.google.common.util.concurrent.ListenableFuture;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCOEView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class yok implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12648a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yok(int i, Object obj, Object obj2) {
        this.f12648a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        RectF rectF;
        boolean z;
        boolean z2;
        AIBestTakeCOEView aIBestTakeCOEView;
        int i2 = this.f12648a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((SimpleBasePlayer) obj2).lambda$updateStateForPendingOperation$55((ListenableFuture) obj);
                return;
            case 1:
                String str = (String) obj2;
                ln lnVar = (ln) obj;
                Intrinsics.checkNotNullParameter(str, "$entrance");
                Intrinsics.checkNotNullParameter(lnVar, "this$0");
                kg8.b("LOADTASK.AbsLoadTaskDispatcher", 3, "[showTasksInfoMonitor] entrance:" + str + ", thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName());
                lnVar.f6838a.a(lnVar.g, lnVar.f, lnVar.h, lnVar.e);
                return;
            case 2:
                AIBestTakeSection aIBestTakeSection = (AIBestTakeSection) obj2;
                View view = (View) obj;
                doj doj = AIBestTakeSection.l0;
                Intrinsics.checkNotNullParameter(aIBestTakeSection, "this$0");
                v0 v0Var = aIBestTakeSection.F;
                if (v0Var != null) {
                    Intrinsics.checkNotNull(view);
                    v0Var.d(view);
                    hm5 hm5 = (hm5) han.b(aIBestTakeSection.j, "PreviewVM/DisplayRectWrapper");
                    if (hm5 == null || (rectF = hm5.f5135a) == null) {
                        rectF = new RectF();
                    }
                    Intrinsics.checkNotNullParameter(rectF, "previewArea");
                    if (rectF.width() == 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (rectF.height() == 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2 && !Intrinsics.areEqual(rectF, v0Var.i)) {
                            v0Var.i = rectF;
                            AIBestTakeCOEView aIBestTakeCOEView2 = v0Var.b;
                            if (aIBestTakeCOEView2 == null) {
                                return;
                            }
                            if (!ViewCompat.isLaidOut(aIBestTakeCOEView2) || aIBestTakeCOEView2.isLayoutRequested()) {
                                aIBestTakeCOEView2.addOnLayoutChangeListener(new t0(v0Var));
                                return;
                            }
                            String str2 = v0Var.g;
                            switch (str2.hashCode()) {
                                case 100571:
                                    if (str2.equals("end") && (aIBestTakeCOEView = v0Var.b) != null) {
                                        aIBestTakeCOEView.setVisibility(8);
                                        return;
                                    }
                                    return;
                                case 1327881133:
                                    if (str2.equals("start-focus")) {
                                        AIBestTakeCOEView aIBestTakeCOEView3 = v0Var.b;
                                        if (aIBestTakeCOEView3 != null) {
                                            aIBestTakeCOEView3.setVisibility(0);
                                        }
                                        v0Var.h(true);
                                        return;
                                    }
                                    return;
                                case 1516177105:
                                    if (str2.equals("start-loading")) {
                                        AIBestTakeCOEView aIBestTakeCOEView4 = v0Var.b;
                                        if (aIBestTakeCOEView4 != null) {
                                            aIBestTakeCOEView4.setVisibility(0);
                                        }
                                        v0.b(v0Var, true);
                                        return;
                                    }
                                    return;
                                case 1544803905:
                                    if (str2.equals("default")) {
                                        AIBestTakeCOEView aIBestTakeCOEView5 = v0Var.b;
                                        if (aIBestTakeCOEView5 != null) {
                                            aIBestTakeCOEView5.setVisibility(0);
                                        }
                                        v0.a(v0Var, new u0(v0Var));
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            default:
                l6i l6i = (l6i) obj2;
                i2d i2d = (i2d) obj;
                Intrinsics.checkNotNullParameter(i2d, "this$0");
                if (l6i != null) {
                    l6i.dismiss();
                }
                Toast.makeText(i2d.e, R$string.picture3d_ai_filter_toast_download_fail, 0).show();
                z2a z2a = i2d.b;
                if (z2a != null) {
                    if (l6i != null) {
                        i = l6i.c;
                    } else {
                        i = 6;
                    }
                    z2a.a(i);
                    return;
                }
                return;
        }
    }
}
