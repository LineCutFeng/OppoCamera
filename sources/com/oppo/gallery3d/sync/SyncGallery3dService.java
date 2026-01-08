package com.oppo.gallery3d.sync;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.coloros.cloud.agent.gallery.sync.ISyncGallery3d;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lz1;
import com.oplus.aiunit.vision.qki;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class SyncGallery3dService extends Service {

    /* renamed from: a */
    public Context f16302a;
    public final ISyncGallery3d.Stub b = new ISyncGallery3d.Stub() { // from class: com.oppo.gallery3d.sync.SyncGallery3dService.1
        public List lambda$deleteRecycled$2(String str, List list) {
            kg8.F("SyncGallery3dService", "deleteRecycled " + list.size() + "items from " + str);
            return qki.e(SyncGallery3dService.this.f16302a, str, list);
        }

        public List lambda$recycle$0(String str, List list) {
            kg8.F("SyncGallery3dService", "recycle " + list.size() + "items from " + str);
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return qki.r(SyncGallery3dService.this.f16302a, str, list);
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }

        public List lambda$restore$1(String str, List list) {
            kg8.F("SyncGallery3dService", "restore " + list.size() + "items from " + str);
            HashMap s = qki.s(SyncGallery3dService.this.f16302a, list);
            ArrayList arrayList = new ArrayList();
            if (s != null && !s.isEmpty()) {
                arrayList.addAll(s.keySet());
            }
            return arrayList;
        }

        /* JADX DEBUG: Type inference failed for r1v4. Raw type applied. Possible types: java.util.List<java.lang.Object>, java.util.List<java.lang.String> */
        @Override // com.coloros.cloud.agent.gallery.sync.ISyncGallery3d
        public List<String> deleteRecycled(List<String> list, String str) {
            c cVar = new c(this, str);
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(cVar, "onBatch");
            return new lz1(list, 0, cVar).a();
        }

        /* JADX DEBUG: Type inference failed for r1v4. Raw type applied. Possible types: java.util.List<java.lang.Object>, java.util.List<java.lang.String> */
        @Override // com.coloros.cloud.agent.gallery.sync.ISyncGallery3d
        @SuppressLint({"BinderClearCallDetector"})
        public List<String> recycle(List<String> list, String str) {
            a aVar = new a(this, str);
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(aVar, "onBatch");
            return new lz1(list, 0, aVar).a();
        }

        /* JADX DEBUG: Type inference failed for r1v4. Raw type applied. Possible types: java.util.List<java.lang.Object>, java.util.List<java.lang.String> */
        @Override // com.coloros.cloud.agent.gallery.sync.ISyncGallery3d
        public List<String> restore(List<String> list, String str) {
            b bVar = new b(this, str);
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(bVar, "onBatch");
            return new lz1(list, 0, bVar).a();
        }
    };

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        kg8.B("SyncGallery3dService", "onBind");
        return this.b;
    }

    @Override // android.app.Service
    public final void onCreate() {
        kg8.B("SyncGallery3dService", "onCreate");
        this.f16302a = getApplicationContext();
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        kg8.B("SyncGallery3dService", "onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        kg8.B("SyncGallery3dService", "onUnbind");
        return super.onUnbind(intent);
    }
}
