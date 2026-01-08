package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.os.Handler;
import android.widget.ImageView;
import com.oplus.aiunit.vision.r4o;
import com.oplus.aiunit.vision.sxk;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.gallery.photopager.strategy.windowstrategy.FailureAction;
import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import com.oplus.tbl.exoplayer2.offline.DownloadHelper;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class vwn implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11448a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vwn(int i, Object obj, Object obj2) {
        this.f11448a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        FailureAction failureAction;
        int i;
        int i2 = this.f11448a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ImageView imageView = (ImageView) obj2;
                WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = (WatermarkPersonalizedEditSection) obj;
                int i3 = WatermarkPersonalizedEditSection.i1;
                Intrinsics.checkNotNullParameter(imageView, "$it");
                Intrinsics.checkNotNullParameter(watermarkPersonalizedEditSection, "this$0");
                RectF rectF = new RectF();
                rectF.left = (float) imageView.getLeft();
                rectF.top = (float) imageView.getTop();
                rectF.right = (float) (imageView.getWidth() + imageView.getLeft());
                rectF.bottom = (float) (imageView.getHeight() + imageView.getTop());
                watermarkPersonalizedEditSection.J0().g(rectF);
                watermarkPersonalizedEditSection.J0().e(0);
                ((Handler) watermarkPersonalizedEditSection.Z0.getValue()).postDelayed(watermarkPersonalizedEditSection.b1, 200);
                return;
            case 1:
                r4o r4o = (r4o) obj2;
                q4o q4o = (q4o) obj;
                int i4 = r4o.n;
                Intrinsics.checkNotNullParameter(r4o, "this$0");
                Intrinsics.checkNotNullParameter(q4o, "$reply");
                r4o.getClass();
                Intrinsics.checkNotNullParameter(q4o, "stateEvent");
                if (q4o.d()) {
                    r4o.j.remove(q4o);
                }
                sxk sxk = q4o.f;
                sxk sxk2 = q4o.e;
                boolean z3 = false;
                if (sxk.compareTo(sxk2) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                Result<? extends vv7> result = q4o.c;
                if (result == null || !Result.m106isSuccessimpl(result.m108unboximpl())) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                n85.b("WindowStateMachine", new c5o(q4o, z2));
                sxk.c cVar = sxk.c.b;
                ved<sxk> ved = r4o.f11458a;
                int i5 = sxk.f10128a;
                int i6 = sxk2.f10128a;
                if (z2) {
                    if (z) {
                        Intrinsics.checkNotNullParameter(sxk, "<this>");
                        ved.b(sxk, true);
                        if (i5 >= r4o.b.f10128a) {
                            r4o.b = r4o.b();
                        }
                        Intrinsics.checkNotNullParameter(sxk, "slotState");
                        if (r4o.b.compareTo(cVar) <= 0) {
                            z3 = true;
                        }
                        if (z3) {
                            r4o.g.invoke(r4o);
                        }
                    } else {
                        Intrinsics.checkNotNullParameter(sxk2, "<this>");
                        ved.b(sxk2, false);
                        if (i6 >= r4o.b.f10128a) {
                            r4o.b = r4o.b();
                        }
                        Intrinsics.checkNotNullParameter(sxk2, "slotState");
                        if (r4o.b.compareTo(cVar) <= 0) {
                            z3 = true;
                        }
                        if (z3) {
                            r4o.g.invoke(r4o);
                        }
                    }
                    r4o.h();
                    return;
                }
                pum pum = r4o.h;
                if (pum != null) {
                    failureAction = pum.a(q4o);
                } else {
                    failureAction = null;
                }
                if (failureAction == null) {
                    i = -1;
                } else {
                    i = r4o.f.f9280a[failureAction.ordinal()];
                }
                if (i == 2) {
                    if (z) {
                        Intrinsics.checkNotNullParameter(sxk, "<this>");
                        ved.b(sxk, true);
                        if (i5 >= r4o.b.f10128a) {
                            r4o.b = r4o.b();
                        }
                        Intrinsics.checkNotNullParameter(sxk, "slotState");
                        if (r4o.b.compareTo(cVar) <= 0) {
                            z3 = true;
                        }
                        if (z3) {
                            r4o.g.invoke(r4o);
                        }
                    } else {
                        Intrinsics.checkNotNullParameter(sxk2, "<this>");
                        ved.b(sxk2, false);
                        if (i6 >= r4o.b.f10128a) {
                            r4o.b = r4o.b();
                        }
                        Intrinsics.checkNotNullParameter(sxk2, "slotState");
                        if (r4o.b.compareTo(cVar) <= 0) {
                            z3 = true;
                        }
                        if (z3) {
                            r4o.g.invoke(r4o);
                        }
                    }
                    r4o.h();
                    return;
                } else if (i == 3) {
                    r4o.h();
                    return;
                } else {
                    return;
                }
            case 2:
                EditorOliveUIController editorOliveUIController = (EditorOliveUIController) obj2;
                cdj cdj = (cdj) obj;
                Intrinsics.checkNotNullParameter(editorOliveUIController, "this$0");
                Intrinsics.checkNotNullParameter(cdj, "$it");
                editorOliveUIController.F0().f(cdj);
                editorOliveUIController.F0().e(cdj);
                return;
            default:
                ((DownloadHelper) obj2).lambda$prepare$3((DownloadHelper.Callback) obj);
                return;
        }
    }
}
