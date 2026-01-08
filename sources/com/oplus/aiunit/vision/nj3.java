package com.oplus.aiunit.vision;

import android.view.View;
import com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler;
import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class nj3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7617a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nj3(int i, Object obj, Object obj2) {
        this.f7617a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7617a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((CloudIOScheduler) obj2).lambda$delete$10((String) obj);
                return;
            case 1:
                TextOcrComponent textOcrComponent = (TextOcrComponent) obj2;
                View view = (View) obj;
                Intrinsics.checkNotNullParameter(textOcrComponent, "this$0");
                Intrinsics.checkNotNullParameter(view, "$this_apply");
                View view2 = textOcrComponent.b;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                textOcrComponent.c(view, true);
                return;
            default:
                COERenderer.b((COERenderer) obj2, (String) obj);
                return;
        }
    }
}
