package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.cloudkitlib.metadata.BackupDataResult;
import com.oplus.cloudkitlib.metadata.b;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class gf3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4560a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gf3(int i, Object obj, Object obj2) {
        this.f4560a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4560a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                b bVar = (b) obj2;
                jnl jnl = (jnl) obj;
                Intrinsics.checkNotNullParameter(bVar, "$iMetaDataListener");
                Intrinsics.checkNotNullParameter(jnl, "$syncLock");
                kg8.e("CloudDebugUtil", "backupMetaData debug on BACKUP_SKIP", null);
                BackupDataResult backupDataResult = new BackupDataResult(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
                bVar.c(CollectionsKt.emptyList());
                jnl.a(new lnl(backupDataResult));
                return;
            case 1:
                SearchActivity searchActivity = (SearchActivity) obj2;
                String str = (String) obj;
                int[] iArr = SearchActivity.o0;
                searchActivity.getClass();
                if (!TextUtils.isEmpty(str)) {
                    searchActivity.x0(str);
                    return;
                }
                return;
            default:
                EditorExportOliveUIController editorExportOliveUIController = (EditorExportOliveUIController) obj2;
                pi7 pi7 = (pi7) obj;
                Intrinsics.checkNotNullParameter(editorExportOliveUIController, "this$0");
                Intrinsics.checkNotNullParameter(pi7, "$newTask");
                editorExportOliveUIController.F = pi7;
                editorExportOliveUIController.H = System.currentTimeMillis();
                pi7 pi72 = editorExportOliveUIController.F;
                if (pi72 != null) {
                    pi72.i();
                }
                try {
                    if (!editorExportOliveUIController.R.tryAcquire(30, TimeUnit.SECONDS)) {
                        kg8.s("EditorExportOliveUIController", 3, null, yh6.INSTANCE, 4);
                        return;
                    }
                    return;
                } catch (InterruptedException e) {
                    kg8.m("EditorExportOliveUIController", 3, e, zh6.INSTANCE);
                    return;
                }
        }
    }
}
