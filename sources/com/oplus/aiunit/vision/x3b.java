package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class x3b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11952a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x3b(Object obj, int i) {
        this.f11952a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ThreadPoolExecutor threadPoolExecutor;
        BlockingQueue<Runnable> queue;
        int i2 = this.f11952a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) obj;
                Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                integratePermissionManager.b.d(dialogInterface);
                return;
            default:
                EditorExportOliveUIController editorExportOliveUIController = (EditorExportOliveUIController) obj;
                Intrinsics.checkNotNullParameter(editorExportOliveUIController, "this$0");
                pi7 pi7 = editorExportOliveUIController.F;
                if (pi7 != null) {
                    pi7.e(true);
                    long currentTimeMillis = System.currentTimeMillis();
                    pi7.f12548a.o();
                    kg8.c("ExportBaseTask", 3, new zg7(currentTimeMillis));
                }
                ExecutorService executorService = (ExecutorService) editorExportOliveUIController.P.getValue();
                if (executorService instanceof ThreadPoolExecutor) {
                    threadPoolExecutor = (ThreadPoolExecutor) executorService;
                } else {
                    threadPoolExecutor = null;
                }
                if (threadPoolExecutor != null && (queue = threadPoolExecutor.getQueue()) != null) {
                    queue.clear();
                    return;
                }
                return;
        }
    }
}
