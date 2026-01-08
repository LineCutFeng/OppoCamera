package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.memories.resource.manager.b;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.concurrent.Callable;

/* compiled from: ThemeSourceManager.java */
/* loaded from: classes11.dex */
public final class i0m implements dt5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dt5 f5311a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ b d;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public i0m(b bVar, dt5 dt5, int i, int i2) {
        this.d = bVar;
        this.f5311a = dt5;
        this.b = i;
        this.c = i2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x0056 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: com.oplus.aiunit.vision.tt7 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.aiunit.vision.tt7] */
    @Override // com.oplus.aiunit.vision.dt5
    public final void a(int i, String str) {
        boolean w = pv7.w(str);
        Object obj = null;
        dt5 dt5 = this.f5311a;
        if (!w) {
            kg8.o("Memories.ThemeSourceManager", "downloadNormal destFilePath is invalid!", null);
            if (dt5 != null) {
                dt5.onError(265);
                return;
            }
            return;
        }
        boolean z = false;
        int i2 = this.c;
        b bVar = this.d;
        int i3 = this.b;
        if (i3 == 1) {
            bVar.getClass();
            gxi a2 = gxi.a();
            f0m f0m = new Callable(i2, dt5, bVar, str) { // from class: com.oplus.aiunit.vision.f0m

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ b f3915a;
                public final /* synthetic */ int b;
                public final /* synthetic */ dt5 c;
                public final /* synthetic */ String d;

                {
                    this.f3915a = r3;
                    this.b = r1;
                    this.c = r2;
                    this.d = r4;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    nq1 nq1 = this.f3915a.c;
                    ThemeItem n = ((k0m) nq1).n(this.b);
                    dt5 dt52 = this.c;
                    if (n == null) {
                        if (dt52 != null) {
                            dt52.onError(263);
                        }
                        return Boolean.FALSE;
                    }
                    n.setThumbnailPath(this.d);
                    n.updateDownloadState(1);
                    if (nq1.l(n) < 0) {
                        kg8.o("Memories.ThemeSourceManager", "updateDownloadIconState: downloadNormal update data failed!", null);
                        if (dt52 != null) {
                            dt52.onError(258);
                        }
                        return Boolean.FALSE;
                    }
                    kg8.e("Memories.ThemeSourceManager", "updateDownloadIconState update themeItem (" + n + ")success!", null);
                    return Boolean.TRUE;
                }
            };
            VideoEditorSourceDatabase videoEditorSourceDatabase = a2.f4832a;
            if (videoEditorSourceDatabase != null) {
                obj = videoEditorSourceDatabase.runInTransaction(f0m);
            }
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                z = bool.booleanValue();
            }
            if (!z) {
                return;
            }
        } else {
            tt7 tt7 = 2;
            if (i3 == 2) {
                ThemeItem n = ((k0m) bVar.c).n(i2);
                if (n != null) {
                    try {
                        tt7 = new tt7(str);
                        kg8.e("Memories.ThemeSourceManager", "updateDownloadZipState: ThemeItem = " + n, null);
                        String substring = str.substring(0, str.length() + -4);
                        try {
                            pv7.A(str, substring);
                            tt7.d();
                            gxi a3 = gxi.a();
                            g0m g0m = new Callable(i2, dt5, bVar, substring) { // from class: com.oplus.aiunit.vision.g0m

                                /* renamed from: a  reason: collision with root package name */
                                public final /* synthetic */ b f4361a;
                                public final /* synthetic */ int b;
                                public final /* synthetic */ dt5 c;
                                public final /* synthetic */ String d;

                                {
                                    this.f4361a = r3;
                                    this.b = r1;
                                    this.c = r2;
                                    this.d = r4;
                                }

                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    nq1 nq1 = this.f4361a.c;
                                    ThemeItem n2 = ((k0m) nq1).n(this.b);
                                    dt5 dt52 = this.c;
                                    if (n2 == null) {
                                        if (dt52 != null) {
                                            dt52.onError(263);
                                        }
                                        return Boolean.FALSE;
                                    }
                                    n2.setSourcePath(this.d);
                                    n2.updateDownloadState(2);
                                    if (nq1.l(n2) < 0) {
                                        kg8.o("Memories.ThemeSourceManager", "updateDownloadZipState: downloadNormal update data failed!", null);
                                        if (dt52 != null) {
                                            dt52.onError(258);
                                        }
                                        return Boolean.FALSE;
                                    }
                                    kg8.e("Memories.ThemeSourceManager", "updateDownloadZipState success! currentItem = " + n2, null);
                                    return Boolean.TRUE;
                                }
                            };
                            VideoEditorSourceDatabase videoEditorSourceDatabase2 = a3.f4832a;
                            if (videoEditorSourceDatabase2 != null) {
                                obj = videoEditorSourceDatabase2.runInTransaction(g0m);
                            }
                            Boolean bool2 = (Boolean) obj;
                            if (bool2 != null) {
                                z = bool2.booleanValue();
                            }
                        } catch (Exception e) {
                            if (dt5 != null) {
                                dt5.onError(264);
                            }
                            kg8.o("Memories.ThemeSourceManager", "updateDownloadZipState: downloadNormal finish, unZipFolder exception", e);
                            tt7.d();
                        }
                    } catch (Throwable th) {
                        tt7.d();
                        throw th;
                    }
                } else if (dt5 != null) {
                    dt5.onError(263);
                }
                if (!z) {
                    return;
                }
            }
        }
        if (dt5 != null) {
            dt5.a(i, str);
        }
    }

    @Override // com.oplus.aiunit.vision.dt5
    public final void onError(int i) {
        kg8.n("Memories.ThemeSourceManager", "downloadNormal File errCode = " + i);
        dt5 dt5 = this.f5311a;
        if (dt5 != null) {
            dt5.onError(i);
        }
    }

    @Override // com.oplus.aiunit.vision.dt5
    public final void onProgress(int i) {
        dt5 dt5 = this.f5311a;
        if (dt5 != null) {
            dt5.onProgress(i);
        }
    }
}
