package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import kotlin.jvm.functions.Function2;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class osc implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemoriesActivity.c f8204a;

    public /* synthetic */ osc(MemoriesActivity.c cVar) {
        this.f8204a = cVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0072  */
    @Override // kotlin.jvm.functions.Function2
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity$c r7 = r7.f8204a
            com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity r7 = com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity.this
            com.oplus.aiunit.vision.muc r8 = r7.T
            com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity$b r7 = r7.q0
            r9 = 0
            r0 = 1
            if (r8 == 0) goto L_0x0079
            java.lang.String r1 = r8.g
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r2 = "MemoriesManager"
            if (r1 == 0) goto L_0x0020
            java.lang.String r8 = "saveVideoFinishSandbox mVideoFileName is null"
            com.oplus.aiunit.vision.kg8.K(r2, r8, r9)
            goto L_0x0056
        L_0x0020:
            com.oplus.aiunit.vision.tt7 r1 = new com.oplus.aiunit.vision.tt7
            com.oplus.aiunit.vision.tt7 r3 = r8.f
            java.lang.String r4 = r8.g
            r1.<init>(r3, r4)
            boolean r3 = r1.e()
            if (r3 != 0) goto L_0x0041
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r3 = "saveVideoFinishSandbox failed. the file does not exists, mediaFile = "
            r8.<init>(r3)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            com.oplus.aiunit.vision.kg8.o(r2, r8, r9)
            goto L_0x0056
        L_0x0041:
            java.lang.String r3 = r1.f()
            r4 = 3000(0xbb8, double:1.482E-320)
            android.content.Context r6 = r8.b
            android.net.Uri r3 = com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.f(r6, r3, r4)
            r8.h = r3
            if (r3 != 0) goto L_0x0058
            java.lang.String r8 = "saveVideoFinishSandbox mMediaUri is null. "
            com.oplus.aiunit.vision.kg8.o(r2, r8, r9)
        L_0x0056:
            r8 = 0
            goto L_0x0070
        L_0x0058:
            com.oplus.aiunit.vision.rdn.j(r6, r3, r1)
            java.lang.String r2 = "key_memories_video_pref"
            com.oplus.aiunit.vision.rdn.h(r6, r2, r9)
            java.lang.String r2 = "key_memories_video_uri_pref"
            com.oplus.aiunit.vision.rdn.h(r6, r2, r9)
            com.oplus.aiunit.vision.auc r2 = new com.oplus.aiunit.vision.auc
            r2.<init>(r1)
            android.os.Handler r8 = r8.c
            r8.post(r2)
            r8 = r0
        L_0x0070:
            if (r8 == 0) goto L_0x0079
            r8 = 6
            r1 = 1000(0x3e8, double:4.94E-321)
            r7.sendEmptyMessageDelayed(r8, r1)
            goto L_0x007e
        L_0x0079:
            r8 = 100
            r7.sendEmptyMessage(r8)
        L_0x007e:
            com.oplus.gallery.addon.osense.CpuFrequencyManager$Action r7 = com.oplus.aiunit.vision.muc.k
            com.oplus.gallery.addon.osense.CpuFrequencyManager.a(r7, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.osc.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
