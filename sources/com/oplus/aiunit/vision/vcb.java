package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.bad;
import com.oplus.aiunit.vision.yvh;
import com.oplus.gallery.olive_editor.OLiveEditor;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* loaded from: classes9.dex */
public final class vcb implements OLiveEditor {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11189a;
    public final String b;
    public xcb d;
    public final Lazy c = LazyKt.lazy(new a(this));
    public final Lazy e = LazyKt.lazy(new b(this));

    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<xcb> {
        public final /* synthetic */ vcb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vcb vcb) {
            super(0);
            this.this$0 = vcb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xcb invoke() {
            vcb vcb = this.this$0;
            return new xcb(vcb.f11189a, vcb.b);
        }
    }

    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public final /* synthetic */ vcb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(vcb vcb) {
            super(0);
            this.this$0 = vcb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.f11189a.getFilesDir().getAbsolutePath() + ((Object) File.separator) + "tmp_cover";
        }
    }

    public vcb(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "path");
        this.f11189a = context;
        this.b = str;
    }

    public static yvh.a b(yvh yvh) {
        List<yvh.a> list;
        Object obj = null;
        if (yvh == null || (list = yvh.j) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((yvh.a) next).b, "GainMap")) {
                obj = next;
                break;
            }
        }
        return (yvh.a) obj;
    }

    public static int d(xcb xcb) {
        yvh yvh;
        List<yvh.a> list;
        Pair f = a65.f(xcb.c);
        if (f == null) {
            yvh = null;
        } else {
            yvh = (yvh) f.getSecond();
        }
        if (!(yvh == null || (list = yvh.j) == null)) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((yvh.a) obj).b, "Original")) {
                    return i;
                }
                i = i2;
            }
        }
        return -1;
    }

    public static boolean e(adb adb) {
        byte[] a2 = adb.a();
        if (a2.length < 4) {
            return false;
        }
        try {
            byte[] bArr = new byte[4];
            System.arraycopy(a2, 0, bArr, 0, 4);
            Charset forName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(forName, "forName(\"UTF-8\")");
            if (Intrinsics.areEqual(new String(bArr, forName), "Exif")) {
                return true;
            }
            return false;
        } catch (UnsupportedEncodingException e) {
            Log.w("JpegOLiveEditorImpl", Intrinsics.stringPlus("isExifSection error, ", e));
            return false;
        }
    }

    public final long a() {
        String str;
        List<bad.b> list;
        StringBuilder sb;
        bad bad;
        bad.e eVar;
        int d = d(c());
        if (d <= 0) {
            str = "[getOriginalCoverSizeFromNextImage] original file do not change cover";
        } else {
            Pair e = a65.e(c().c);
            if (e == null || (bad = (bad) e.getSecond()) == null || (eVar = bad.c) == null) {
                list = null;
            } else {
                list = eVar.f2281a;
            }
            if (list == null) {
                str = "[getOriginalCoverSizeFromNextImage] mpf entry is null.";
            } else {
                if (list.size() <= d) {
                    sb = new StringBuilder("[getOriginalCoverSizeFromNextImage] mpf entry size:");
                    nd5.a(list, sb, ", but index:");
                } else {
                    bad.b bVar = (bad.b) CollectionsKt.getOrNull(list, d);
                    if (bVar != null) {
                        return (long) (bVar.c + ((adb) e.getFirst()).c + 8);
                    }
                    sb = new StringBuilder("[getOriginalCoverSizeFromNextImage] get null for index:");
                }
                str = kj1.a(sb, d, FilenameUtils.EXTENSION_SEPARATOR);
            }
        }
        Log.w("JpegOLiveEditorImpl", str);
        return -1;
    }

    public final xcb c() {
        return (xcb) this.c.getValue();
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0062 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x001d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x00bb A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x007c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(java.lang.String r15) {
        /*
        // Method dump skipped, instructions count: 456
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vcb.f(java.lang.String):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:144:0x0238  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x023e A[LOOP:4: B:133:0x0205->B:147:0x023e, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0241 A[EDGE_INSN: B:205:0x0241->B:149:0x0241 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(long r19, java.lang.String r21, boolean r22) {
        /*
        // Method dump skipped, instructions count: 738
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vcb.g(long, java.lang.String, boolean):void");
    }

    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    public final yvh getXmpData() {
        Pair f = a65.f(c().c);
        if (f == null) {
            return null;
        }
        return (yvh) f.getSecond();
    }

    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    public final int restoreOriginalCover() {
        boolean z;
        yvh yvh;
        List<yvh.a> list;
        String str = this.b;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || !j5i.a(str)) {
            Log.w("JpegOLiveEditorImpl", "source file not exist");
            return 7;
        } else if (!c().b.b()) {
            Log.w("JpegOLiveEditorImpl", "current file is not olive, can't setCover");
            return 4;
        } else {
            List<adb> list2 = c().c;
            Lazy lazy = this.e;
            this.d = new xcb(this.f11189a, (String) lazy.getValue());
            Pair f = a65.f(list2);
            Object obj = null;
            if (f == null) {
                yvh = null;
            } else {
                yvh = (yvh) f.getSecond();
            }
            if (!(yvh == null || (list = yvh.j) == null)) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((yvh.a) next).b, "Original")) {
                        obj = next;
                        break;
                    }
                }
                obj = (yvh.a) obj;
            }
            if (obj == null) {
                Log.w("JpegOLiveEditorImpl", "current file is not olive, can't setCover");
                return 7;
            }
            xcb xcb = this.d;
            if (xcb == null) {
                return 3;
            }
            a65.d(c().c);
            long a2 = a();
            FileInputStream b2 = c().b();
            b2.skip(a2);
            bi6.b(b2, xcb.c(false));
            bi6.b(xcb.b(), c().c(false));
            new File((String) lazy.getValue()).delete();
            return 0;
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    @WorkerThread
    public final int setCover(Bitmap bitmap, long j) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String str = this.b;
        if (str == null || !j5i.a(str)) {
            Log.w("JpegOLiveEditorImpl", "source file not exist");
            return 7;
        } else if (!c().b.b()) {
            Log.w("JpegOLiveEditorImpl", "current file is not olive, can't setCover");
            return 4;
        } else {
            Lazy lazy = this.e;
            FileOutputStream fileOutputStream = new FileOutputStream((String) lazy.getValue());
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.close();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                return setCover((String) lazy.getValue(), j);
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
    }

    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    public final boolean setOLiveEditorFlag(int i) {
        yvh yvh;
        Pair f = a65.f(c().c);
        if (f == null) {
            yvh = null;
        } else {
            yvh = (yvh) f.getSecond();
        }
        if (yvh == null) {
            return false;
        }
        yvh.n = Integer.valueOf(i);
        return c().h(yvh);
    }

    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    public final boolean setOLiveEnable(boolean z) {
        yvh yvh;
        Pair f = a65.f(c().c);
        if (f == null) {
            yvh = null;
        } else {
            yvh = (yvh) f.getSecond();
        }
        if (yvh == null) {
            return false;
        }
        yvh.l = Boolean.valueOf(z);
        return c().h(yvh);
    }

    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    public final boolean setOLiveSoundEnable(boolean z) {
        yvh yvh;
        Pair f = a65.f(c().c);
        if (f == null) {
            yvh = null;
        } else {
            yvh = (yvh) f.getSecond();
        }
        if (yvh == null) {
            return false;
        }
        yvh.m = Boolean.valueOf(z);
        return c().h(yvh);
    }

    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    public final boolean setOliveFeatureFlag(long j) {
        yvh yvh;
        Pair f = a65.f(c().c);
        if (f == null) {
            yvh = null;
        } else {
            yvh = (yvh) f.getSecond();
        }
        if (yvh == null) {
            return false;
        }
        yvh.o = Long.valueOf(j);
        return c().h(yvh);
    }

    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    public final boolean setVideoTrimRange(long j, long j2) {
        yvh yvh;
        if (j < 0 || j2 < 0 || j > j2) {
            StringBuilder a2 = gq.a("[setVideoTrimRange] startUs or endUs not valid. startUs=", j, ", endUs=");
            a2.append(j2);
            Log.w("JpegOLiveEditorImpl", a2.toString());
            return false;
        }
        Pair f = a65.f(c().c);
        if (f == null) {
            yvh = null;
        } else {
            yvh = (yvh) f.getSecond();
        }
        if (yvh == null) {
            return false;
        }
        yvh.p = Long.valueOf(j);
        yvh.q = Long.valueOf(j2);
        return c().h(yvh);
    }

    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    public final boolean writeMpfData(bad bad) {
        Intrinsics.checkNotNullParameter(bad, "mpfInfo");
        return c().g(bad);
    }

    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    public final boolean writeXmpData(yvh yvh) {
        Intrinsics.checkNotNullParameter(yvh, "primaryXmpInfo");
        return c().h(yvh);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x006c  */
    @Override // com.oplus.gallery.olive_editor.OLiveEditor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int setCover(java.lang.String r21, long r22) {
        /*
        // Method dump skipped, instructions count: 650
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vcb.setCover(java.lang.String, long):int");
    }
}
