package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsAssetPackageManager;
import com.meicam.sdk.NvsStreamingContext;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: MeicamAssetManager.java */
/* loaded from: classes11.dex */
public final class hpc implements NvsAssetPackageManager.AssetPackageManagerCallback {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, ArrayList<r3a>> f5168a = new HashMap<>();
    public NvsStreamingContext b;
    public NvsAssetPackageManager c;

    public hpc(NvsStreamingContext nvsStreamingContext) {
        this.b = nvsStreamingContext;
        NvsAssetPackageManager assetPackageManager = nvsStreamingContext.getAssetPackageManager();
        this.c = assetPackageManager;
        assetPackageManager.setCallbackInterface(this);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0069, code lost:
        r16.onFinishAssetPackageInstallation(r9, r14, r15.intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.String r14, java.lang.Integer r15, com.oplus.aiunit.vision.r3a r16) {
        /*
            r13 = this;
            r0 = r13
            r7 = r14
            r8 = r16
            r3 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r14)
            if (r1 != 0) goto L_0x0094
            if (r15 != 0) goto L_0x000f
            goto L_0x0094
        L_0x000f:
            com.meicam.sdk.NvsAssetPackageManager r1 = r0.c     // Catch: all -> 0x0089
            java.lang.String r9 = r1.getAssetPackageIdFromAssetPackageFilePath(r14)     // Catch: all -> 0x0089
            com.meicam.sdk.NvsAssetPackageManager r1 = r0.c     // Catch: all -> 0x0089
            int r2 = r15.intValue()     // Catch: all -> 0x0089
            int r1 = r1.getAssetPackageStatus(r9, r2)     // Catch: all -> 0x0089
            r10 = 1
            r11 = 0
            r12 = 2
            if (r1 != 0) goto L_0x0037
            com.meicam.sdk.NvsAssetPackageManager r1 = r0.c     // Catch: all -> 0x0089
            int r4 = r15.intValue()     // Catch: all -> 0x0089
            r5 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0089
            r6.<init>()     // Catch: all -> 0x0089
            r3 = 0
            r2 = r14
            int r1 = r1.installAssetPackage(r2, r3, r4, r5, r6)     // Catch: all -> 0x0089
            goto L_0x0061
        L_0x0037:
            com.meicam.sdk.NvsAssetPackageManager r1 = r0.c     // Catch: all -> 0x0089
            int r2 = r15.intValue()     // Catch: all -> 0x0089
            int r1 = r1.getAssetPackageVersion(r9, r2)     // Catch: all -> 0x0089
            com.meicam.sdk.NvsAssetPackageManager r2 = r0.c     // Catch: all -> 0x0089
            int r2 = r2.getAssetPackageVersionFromAssetPackageFilePath(r14)     // Catch: all -> 0x0089
            if (r1 >= r2) goto L_0x004b
            r1 = r10
            goto L_0x004c
        L_0x004b:
            r1 = r11
        L_0x004c:
            if (r1 == 0) goto L_0x0060
            com.meicam.sdk.NvsAssetPackageManager r1 = r0.c     // Catch: all -> 0x0089
            int r4 = r15.intValue()     // Catch: all -> 0x0089
            r5 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0089
            r6.<init>()     // Catch: all -> 0x0089
            r2 = r14
            int r1 = r1.upgradeAssetPackage(r2, r3, r4, r5, r6)     // Catch: all -> 0x0089
            goto L_0x0061
        L_0x0060:
            r1 = r12
        L_0x0061:
            if (r1 == r12) goto L_0x0067
            if (r1 != 0) goto L_0x0066
            goto L_0x0067
        L_0x0066:
            r10 = r11
        L_0x0067:
            if (r10 == 0) goto L_0x0071
            int r0 = r15.intValue()     // Catch: all -> 0x0089
            r8.onFinishAssetPackageInstallation(r9, r14, r0)     // Catch: all -> 0x0089
            goto L_0x0093
        L_0x0071:
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.oplus.aiunit.vision.r3a>> r1 = r0.f5168a     // Catch: all -> 0x0089
            monitor-enter(r1)     // Catch: all -> 0x0089
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.oplus.aiunit.vision.r3a>> r0 = r0.f5168a     // Catch: all -> 0x0086
            com.oplus.aiunit.vision.aec r2 = new com.oplus.aiunit.vision.aec     // Catch: all -> 0x0086
            r2.<init>(r12)     // Catch: all -> 0x0086
            java.lang.Object r0 = r0.computeIfAbsent(r9, r2)     // Catch: all -> 0x0086
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: all -> 0x0086
            r0.add(r8)     // Catch: all -> 0x0086
            monitor-exit(r1)     // Catch: all -> 0x0086
            goto L_0x0093
        L_0x0086:
            r0 = move-exception
            monitor-exit(r1)     // Catch: all -> 0x0086
            throw r0     // Catch: all -> 0x0089
        L_0x0089:
            r0 = move-exception
            java.lang.String r1 = "MeicamAssetManager"
            java.lang.String r2 = "installAsset error:"
            r3 = 0
            r4 = 3
            com.oplus.aiunit.vision.v83.f(r2, r0, r1, r4, r3)
        L_0x0093:
            return
        L_0x0094:
            r0 = 13
            r8.onAssetProcessError(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hpc.a(java.lang.String, java.lang.Integer, com.oplus.aiunit.vision.r3a):void");
    }

    public final String b(String str) {
        NvsStreamingContext nvsStreamingContext = this.b;
        if (nvsStreamingContext != null) {
            return nvsStreamingContext.registerFontByFilePath(str);
        }
        kg8.n("MeicamAssetManager", "createVideoFrameRetriever, mNvsStreamingContext == null");
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0036 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0032 A[SYNTHETIC] */
    @Override // com.meicam.sdk.NvsAssetPackageManager.AssetPackageManagerCallback
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onFinishAssetPackageInstallation(java.lang.String r4, java.lang.String r5, int r6, int r7) {
        /*
            r3 = this;
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.oplus.aiunit.vision.r3a>> r0 = r3.f5168a
            monitor-enter(r0)
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.oplus.aiunit.vision.r3a>> r1 = r3.f5168a     // Catch: all -> 0x003c
            boolean r1 = r1.isEmpty()     // Catch: all -> 0x003c
            if (r1 == 0) goto L_0x000d
            monitor-exit(r0)     // Catch: all -> 0x003c
            return
        L_0x000d:
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.oplus.aiunit.vision.r3a>> r3 = r3.f5168a     // Catch: all -> 0x003c
            java.lang.Object r3 = r3.remove(r4)     // Catch: all -> 0x003c
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch: all -> 0x003c
            if (r3 == 0) goto L_0x003a
            java.util.Iterator r3 = r3.iterator()     // Catch: all -> 0x003c
        L_0x001b:
            boolean r1 = r3.hasNext()     // Catch: all -> 0x003c
            if (r1 == 0) goto L_0x003a
            java.lang.Object r1 = r3.next()     // Catch: all -> 0x003c
            com.oplus.aiunit.vision.r3a r1 = (com.oplus.aiunit.vision.r3a) r1     // Catch: all -> 0x003c
            r2 = 2
            if (r7 == r2) goto L_0x002f
            if (r7 != 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r2 = 0
            goto L_0x0030
        L_0x002f:
            r2 = 1
        L_0x0030:
            if (r2 == 0) goto L_0x0036
            r1.onFinishAssetPackageInstallation(r4, r5, r6)     // Catch: all -> 0x003c
            goto L_0x001b
        L_0x0036:
            r1.onAssetProcessError(r7)     // Catch: all -> 0x003c
            goto L_0x001b
        L_0x003a:
            monitor-exit(r0)     // Catch: all -> 0x003c
            return
        L_0x003c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x003c
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hpc.onFinishAssetPackageInstallation(java.lang.String, java.lang.String, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0036 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0032 A[SYNTHETIC] */
    @Override // com.meicam.sdk.NvsAssetPackageManager.AssetPackageManagerCallback
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onFinishAssetPackageUpgrading(java.lang.String r4, java.lang.String r5, int r6, int r7) {
        /*
            r3 = this;
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.oplus.aiunit.vision.r3a>> r0 = r3.f5168a
            monitor-enter(r0)
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.oplus.aiunit.vision.r3a>> r1 = r3.f5168a     // Catch: all -> 0x003c
            boolean r1 = r1.isEmpty()     // Catch: all -> 0x003c
            if (r1 == 0) goto L_0x000d
            monitor-exit(r0)     // Catch: all -> 0x003c
            return
        L_0x000d:
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.oplus.aiunit.vision.r3a>> r3 = r3.f5168a     // Catch: all -> 0x003c
            java.lang.Object r3 = r3.remove(r4)     // Catch: all -> 0x003c
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch: all -> 0x003c
            if (r3 == 0) goto L_0x003a
            java.util.Iterator r3 = r3.iterator()     // Catch: all -> 0x003c
        L_0x001b:
            boolean r1 = r3.hasNext()     // Catch: all -> 0x003c
            if (r1 == 0) goto L_0x003a
            java.lang.Object r1 = r3.next()     // Catch: all -> 0x003c
            com.oplus.aiunit.vision.r3a r1 = (com.oplus.aiunit.vision.r3a) r1     // Catch: all -> 0x003c
            r2 = 2
            if (r7 == r2) goto L_0x002f
            if (r7 != 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r2 = 0
            goto L_0x0030
        L_0x002f:
            r2 = 1
        L_0x0030:
            if (r2 == 0) goto L_0x0036
            r1.onFinishAssetPackageUpgrading(r4, r5, r6)     // Catch: all -> 0x003c
            goto L_0x001b
        L_0x0036:
            r1.onAssetProcessError(r7)     // Catch: all -> 0x003c
            goto L_0x001b
        L_0x003a:
            monitor-exit(r0)     // Catch: all -> 0x003c
            return
        L_0x003c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x003c
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hpc.onFinishAssetPackageUpgrading(java.lang.String, java.lang.String, int, int):void");
    }
}
