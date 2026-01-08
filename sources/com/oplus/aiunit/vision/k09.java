package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.cloudkit.libsync.metadata.IGetBizMetaDataDbAgent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetBizMetaDataAgent.kt */
/* loaded from: classes7.dex */
public final class k09 implements IGetBizMetaDataDbAgent {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6109a;
    public final sna b;

    public k09(Context context, sna sna) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sna, "syncAllow");
        this.f6109a = context;
        this.b = sna;
    }

    @Override // com.heytap.cloudkit.libsync.metadata.IGetBizMetaDataDbAgent
    public final List<File> getAllDbFileList() {
        String[] strArr = {"", "-shm", "-wal"};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            File databasePath = this.f6109a.getDatabasePath("gallery.db" + str);
            Intrinsics.checkNotNullExpressionValue(databasePath, "getDatabasePath(...)");
            arrayList.add(databasePath);
        }
        return arrayList;
    }

    @Override // com.heytap.cloudkit.libsync.metadata.IGetBizMetaDataDbAgent
    public final int onCheckAllowToSync() {
        return this.b.a(0).c;
    }
}
