package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.bv4;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.olive_editor.OLiveEditor;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CopyOliveToInternalDirTask.kt */
/* loaded from: classes10.dex */
public final class dv4 extends jv1 {
    public final boolean b;
    public final String c = "CopyOliveToInternalDirTask";

    /* compiled from: CopyOliveToInternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("run, costTime=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: CopyOliveToInternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<bw7> $copyResponse;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.ObjectRef<bw7> objectRef) {
            super(0);
            this.$copyResponse = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("run, filePath=");
            que que = que.b;
            bw7 bw7 = this.$copyResponse.element;
            Uri uri = null;
            xr4.c(que, bw7 != null ? bw7.b() : null, sb, ", uri=");
            bw7 bw72 = this.$copyResponse.element;
            if (bw72 != null) {
                uri = bw72.c;
            }
            sb.append(que.a(String.valueOf(uri)));
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dv4(laj laj, boolean z) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        this.b = z;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Type inference failed for: r1v29, types: [com.oplus.aiunit.vision.bw7, T] */
    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        String str;
        String str2;
        Context context;
        m1e m1e;
        int i;
        boolean z;
        Object obj;
        tt7 tt7;
        Uri uri;
        String str3;
        Uri uri2;
        b.c t;
        Unit unit;
        laj laj = this.f6060a;
        b65 b65 = (b65) laj.a("KEY_DATA_SOURCE", "CopyOliveToInternalDirTask");
        if (b65 != null && (str = b65.b) != null && (str2 = (String) laj.a("KEY_SAVE_FILE_NAME", "CopyOliveToInternalDirTask")) != null && (context = (Context) laj.a("KEY_CONTEXT", "CopyOliveToInternalDirTask")) != null && (m1e = (m1e) laj.a("KEY_OLIVE_DATA", "CopyOliveToInternalDirTask")) != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Bitmap bitmap = m1e.b.f8614a;
            long t2 = new tt7(str).t();
            boolean z2 = false;
            if (bitmap != null) {
                i = bitmap.getAllocationByteCount();
            } else {
                i = 0;
            }
            if (StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, (t2 + ((long) i)) * ((long) 2))) {
                tt7 tt72 = new tt7(str);
                if (tt72.e()) {
                    String a2 = fu.a(new StringBuilder(k52.b(context).f()), tt7.c, str2, ".", com.oplus.gallery.standard_lib.file.utils.a.p(str));
                    Intrinsics.checkNotNullExpressionValue(a2, "toString(...)");
                    tt7 tt73 = new tt7(a2);
                    boolean r = OplusEnvironment.r(a2);
                    String e = OplusEnvironment.e();
                    if (e != null) {
                        z = StringsKt__StringsJVMKt.startsWith$default(a2, e, false, 2, null);
                    } else {
                        z = true;
                    }
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    try {
                        Result.Companion companion = Result.Companion;
                        bv4.a aVar = new bv4.a();
                        aVar.f2540a = tt72;
                        aVar.c = tt73;
                        aVar.b = Boolean.TRUE;
                        aVar.j = Boolean.valueOf(r).booleanValue();
                        aVar.k = Boolean.valueOf(z).booleanValue();
                        aVar.i = true;
                        aVar.h = new ms();
                        objectRef.element = fnc.a(context, new bv4(aVar));
                        kg8.c("CopyOliveToInternalDirTask", 3, new a(currentTimeMillis));
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                    if (r1 != null) {
                        kg8.l("CopyOliveToInternalDirTask", 3, "run, copy failed! error=", r1);
                    }
                    T t3 = objectRef.element;
                    if (t3 != 0) {
                        bw7 bw7 = (bw7) t3;
                        if (bw7.f2552a) {
                            z2 = true;
                        }
                        if (z2) {
                            String b2 = bw7.b();
                            if (b2 != null) {
                                bw7 bw72 = (bw7) objectRef.element;
                                if (bw72 != null) {
                                    tt7 = bw72.e;
                                } else {
                                    tt7 = null;
                                }
                                if (tt7 != null) {
                                    if (bw72 != null) {
                                        uri = bw72.c;
                                    } else {
                                        uri = null;
                                    }
                                    if (uri == null) {
                                        GalleryFileProvider.Companion.getClass();
                                        uri = GalleryFileProvider.a.b(context, tt7);
                                    }
                                    ArrayMap<String, Object> arrayMap = laj.f6685a;
                                    arrayMap.put("KEY_SAVE_FILE", tt7);
                                    bw7 bw73 = (bw7) objectRef.element;
                                    if (bw73 != null) {
                                        str3 = bw73.b();
                                    } else {
                                        str3 = null;
                                    }
                                    arrayMap.put("KEY_FILE_PATH", str3);
                                    bw7 bw74 = (bw7) objectRef.element;
                                    if (bw74 != null) {
                                        uri2 = bw74.c;
                                    } else {
                                        uri2 = null;
                                    }
                                    if (uri2 == null) {
                                        GalleryFileProvider.Companion.getClass();
                                        uri2 = GalleryFileProvider.a.b(context, tt7);
                                    }
                                    arrayMap.put("KEY_RESULT_URI", uri2);
                                    kg8.c("CopyOliveToInternalDirTask", 3, new b(objectRef));
                                    if (!this.b) {
                                        kg8.c("CopyOliveToInternalDirTask", 3, ev4.INSTANCE);
                                        return;
                                    }
                                    OLiveEditor create = OLiveEditor.create(context, b2);
                                    if (create != null) {
                                        create.restoreOriginalCover();
                                        ParcelFileDescriptor d = oc7.d(context, uri, OpenFileMode.MODE_READ.getMode(), "CopyOliveToInternalDirTask");
                                        if (d != null) {
                                            try {
                                                t = com.oplus.gallery.foundation.exif.raw.b.t(d.getFileDescriptor());
                                                if (t == null) {
                                                    kg8.l("CopyOliveToInternalDirTask", 3, "run updateExifData, readExif got null, migrate failed.", null);
                                                    CloseableKt.closeFinally(d, null);
                                                    return;
                                                }
                                                Unit unit2 = Unit.INSTANCE;
                                                CloseableKt.closeFinally(d, null);
                                                unit = Unit.INSTANCE;
                                            } catch (Throwable th2) {
                                                try {
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    CloseableKt.closeFinally(d, th2);
                                                    throw th3;
                                                }
                                            }
                                        } else {
                                            unit = null;
                                            t = null;
                                        }
                                        if (unit == null) {
                                            kg8.l("CopyOliveToInternalDirTask", 3, "run updateExifData, srcUri fd is null, migrate failed.", null);
                                        }
                                        if (t != null) {
                                            long b3 = pd7.b(t, 0, 3);
                                            arrayMap.put("KEY_SAVE_TAG_FLAGS", Long.valueOf(b3));
                                            kg8.c("CopyOliveToInternalDirTask", 3, new fv4(b3));
                                            return;
                                        }
                                        return;
                                    }
                                    throw new SaveTaskException(3, "remove cover but oliveEditor null!");
                                }
                                return;
                            }
                            return;
                        }
                    }
                    throw new SaveTaskException(3, "copy file fail!");
                }
                throw new SaveTaskException(3, "file(" + que.b.a(tt72.f()) + ") not exist!");
            }
            throw new SaveTaskException(1, "space not available!");
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.c;
    }
}
