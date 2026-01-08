package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.widget.ImageView;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* compiled from: MemoriesManager.java */
/* loaded from: classes11.dex */
public final class muc {
    public static final CpuFrequencyManager.Action k = CpuFrequencyManager.Action.STORAGE_BOOST;
    public static final ArrayList<MediaInfo> l = new ArrayList<>();
    public static final ConcurrentHashMap m = new ConcurrentHashMap();
    public static final a n = new a();
    public static xtc o = new xtc();
    public static xtc p = new xtc();
    public static int q = -1;
    public static boolean r = false;

    /* renamed from: a  reason: collision with root package name */
    public final mu8 f7337a;
    public final Context b;
    public final Handler c;
    public final HandlerThread d;
    public long e = 0;
    public tt7 f = null;
    public String g = null;
    public Uri h = null;
    public h6i i;
    public Handler j;

    /* compiled from: MemoriesManager.java */
    /* loaded from: classes11.dex */
    public class a implements Comparator<MediaInfo> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(MediaInfo mediaInfo, MediaInfo mediaInfo2) {
            int i = ((mediaInfo.mFileTime - mediaInfo2.mFileTime) > 0 ? 1 : ((mediaInfo.mFileTime - mediaInfo2.mFileTime) == 0 ? 0 : -1));
            if (i < 0) {
                return -1;
            }
            if (i > 0) {
                return 1;
            }
            return 0;
        }
    }

    /* compiled from: MemoriesManager.java */
    /* loaded from: classes11.dex */
    public static class b extends AsyncTask<MediaInfo, Void, MediaInfo> {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<ImageView> f7338a;

        public b(ImageView imageView) {
            WeakReference<ImageView> weakReference;
            if (imageView != null) {
                weakReference = new WeakReference<>(imageView);
            } else {
                weakReference = null;
            }
            this.f7338a = weakReference;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
        @Override // android.os.AsyncTask
        public final MediaInfo doInBackground(MediaInfo[] mediaInfoArr) {
            try {
                MediaInfo mediaInfo = mediaInfoArr[0];
                if (mediaInfo != null) {
                    muc.i(mediaInfo);
                    return mediaInfo;
                }
            } catch (Exception e) {
                k85.b("doInBackground Exception: ", e, "MemoriesManager");
            }
            return null;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // android.os.AsyncTask
        public final void onPostExecute(MediaInfo mediaInfo) {
            MediaInfo mediaInfo2 = mediaInfo;
            WeakReference<ImageView> weakReference = this.f7338a;
            if (weakReference != null && mediaInfo2 != null) {
                Bitmap bitmap = (Bitmap) muc.m.get(mediaInfo2.mUri);
                if (bitmap != null) {
                    ImageView imageView = weakReference.get();
                    kg8.e("MemoriesManager", "onPostExecute------>success width = " + bitmap.getWidth() + ", height = " + bitmap.getHeight() + ", view = " + imageView, null);
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                }
            }
        }
    }

    public muc(Context context, MemoriesActivity.b bVar, mu8 mu8) {
        this.b = context;
        this.c = bVar;
        this.f7337a = mu8;
        HandlerThread handlerThread = new HandlerThread("MemoriesManagerTask");
        this.d = handlerThread;
        handlerThread.start();
        this.j = new Handler(handlerThread.getLooper());
    }

    public static void b(PrintWriter printWriter) {
        List<ThemeItem> x = com.oplus.gallery.videoeditorpage.memories.resource.manager.b.v().x();
        printWriter.println("----------------------- Dump dumpThemeAndMusicList start -----------------------");
        if (x != null && x.size() > 0) {
            printWriter.println("-------- dump sThemeList --------");
            for (int i = 0; i < x.size(); i++) {
                StringBuilder a2 = be8.a("dump sThemeList i ", i, ", info = ");
                a2.append(x.get(i));
                printWriter.println(a2.toString());
            }
        }
        if (x != null && x.size() > 0) {
            printWriter.println("-------- dump sMusicList --------");
            for (int i2 = 0; i2 < x.size(); i2++) {
                StringBuilder a3 = be8.a("dump sMusicList i ", i2, ", info = ");
                a3.append(x.get(i2));
                printWriter.println(a3.toString());
            }
        }
        ArrayList<MediaInfo> arrayList = l;
        if (arrayList != null && arrayList.size() > 0) {
            printWriter.println("-------- dump sCurrentVideoFileList --------");
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                StringBuilder a4 = be8.a("dump sCurrentVideoFileList i ", i3, ", mediaInfo = ");
                a4.append(arrayList.get(i3));
                printWriter.println(a4.toString());
            }
        }
        printWriter.println("----------------------- Dump dumpThemeAndMusicList end -----------------------");
        printWriter.println("");
    }

    public static MediaInfo c() {
        xtc xtc = p;
        MediaInfo mediaInfo = xtc.l;
        if (mediaInfo != null) {
            Iterator it = xtc.m.iterator();
            while (it.hasNext()) {
                MediaInfo mediaInfo2 = (MediaInfo) it.next();
                if (mediaInfo2 != null && (TextUtils.equals(mediaInfo2.mPath, mediaInfo.mPath) || TextUtils.equals(mediaInfo2.mUri, mediaInfo.mPath))) {
                    mediaInfo = mediaInfo2;
                    break;
                }
            }
        }
        kg8.e("MemoriesManager", "getCurrentCoverInfo info = " + mediaInfo, null);
        return mediaInfo;
    }

    public static ArrayList d() {
        ArrayList<MediaInfo> arrayList = l;
        arrayList.clear();
        if (!p.m.isEmpty()) {
            Iterator it = p.m.iterator();
            while (it.hasNext()) {
                MediaInfo mediaInfo = (MediaInfo) it.next();
                if (mediaInfo != null && mediaInfo.mInVideo) {
                    arrayList.add(mediaInfo);
                }
            }
        }
        kg8.c("MemoriesManager", 3, new fuc());
        return arrayList;
    }

    public static MediaInfo e(String str) {
        Iterator it = p.m.iterator();
        while (it.hasNext()) {
            MediaInfo mediaInfo = (MediaInfo) it.next();
            if (mediaInfo != null && (TextUtils.equals(mediaInfo.mPath, str) || TextUtils.equals(mediaInfo.mUri, str))) {
                return mediaInfo;
            }
        }
        return null;
    }

    public static MediaInfo f(String str) {
        MediaInfo mediaInfo;
        d();
        ArrayList<MediaInfo> arrayList = l;
        if (!arrayList.isEmpty()) {
            Iterator<MediaInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                mediaInfo = it.next();
                if (mediaInfo != null && (TextUtils.equals(mediaInfo.mPath, str) || TextUtils.equals(mediaInfo.mUri, str))) {
                    break;
                }
            }
        }
        mediaInfo = null;
        kg8.b("MemoriesManager", 3, "getMediaInfoFromCurrent path = " + str + " info = " + mediaInfo);
        return mediaInfo;
    }

    public static MediaInfo g() {
        d();
        ArrayList<MediaInfo> arrayList = l;
        if (!arrayList.isEmpty()) {
            ArrayList<MediaInfo> arrayList2 = new ArrayList<>();
            if (p.b == 3002) {
                arrayList2 = new ArrayList<>();
                Iterator<MediaInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    MediaInfo next = it.next();
                    if (next != null && next.mSingleFace) {
                        arrayList2.add(next);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
            MediaInfo mediaInfo = arrayList.get(0);
            if (mediaInfo != null) {
                mediaInfo.mIsCover = true;
                kg8.e("MemoriesManager", "getNextCover oldCover = " + p.l + ", newCover = " + mediaInfo, null);
                p.l = mediaInfo;
            }
        }
        return p.l;
    }

    public static boolean h() {
        return o.equals(p);
    }

    public static void i(MediaInfo mediaInfo) {
        Exception e;
        ParcelFileDescriptor parcelFileDescriptor;
        long currentTimeMillis;
        BitmapFactory.Options options;
        int i;
        int i2;
        if (mediaInfo != null) {
            String str = mediaInfo.mUri;
            ConcurrentHashMap concurrentHashMap = m;
            if (((Bitmap) concurrentHashMap.get(str)) == null) {
                ParcelFileDescriptor parcelFileDescriptor2 = null;
                try {
                    currentTimeMillis = System.currentTimeMillis();
                    options = new BitmapFactory.Options();
                    parcelFileDescriptor = ut7.j().e(zt4.f13129a, Uri.parse(mediaInfo.mUri));
                } catch (Exception e2) {
                    e = e2;
                    parcelFileDescriptor2 = null;
                } catch (Throwable th) {
                    th = th;
                    parcelFileDescriptor = parcelFileDescriptor2;
                    yfa.a(parcelFileDescriptor);
                    throw th;
                }
                try {
                    if (parcelFileDescriptor == null) {
                        kg8.K("MemoriesManager", "loadThumbnail failed to open file.", null);
                        yfa.a(parcelFileDescriptor);
                        return;
                    }
                    FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                    int i3 = 1;
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    int i4 = options.outWidth;
                    if (i4 > 0 && (i = options.outHeight) > 0) {
                        int intValue = ((Number) kw6.e.getValue()).intValue();
                        int min = Math.min(i4 / intValue, i / intValue);
                        if (min > 1) {
                            if (min > 0) {
                                i3 = Integer.highestOneBit(min);
                            } else {
                                throw new IllegalArgumentException();
                            }
                        }
                        options.inSampleSize = i3;
                        options.inJustDecodeBounds = false;
                        sgd b2 = os7.b(new Function0(fileDescriptor, options) { // from class: com.oplus.aiunit.vision.euc

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ FileDescriptor f3852a;
                            public final /* synthetic */ BitmapFactory.Options b;

                            {
                                this.f3852a = r1;
                                this.b = r2;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return q64.a(this.f3852a, this.b);
                            }
                        }, "OriginalRegionDecoder", bd2.c(mediaInfo.mPath, Long.valueOf(mediaInfo.mFileTime)));
                        b2.b(new ck8(mediaInfo, options));
                        Bitmap bitmap = (Bitmap) b2.a();
                        c7a c7a = (c7a) ((GalleryApplication) zt4.f13129a).a(c7a.class);
                        if (c7a != null) {
                            try {
                                c7a.X5(bitmap);
                            } catch (Throwable th2) {
                                try {
                                    c7a.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        }
                        if (c7a != null) {
                            c7a.close();
                        }
                        int d = rdn.d(mediaInfo);
                        if (bitmap == null || d == 0) {
                            i2 = d;
                        } else {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            Matrix matrix = new Matrix();
                            matrix.postRotate((float) d, ((float) width) / 2.0f, ((float) height) / 2.0f);
                            i2 = d;
                            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                            if (createBitmap != bitmap) {
                                bitmap.recycle();
                            }
                            bitmap = createBitmap;
                        }
                        if (bitmap != null) {
                            concurrentHashMap.put(mediaInfo.mUri, bitmap);
                            kg8.e("MemoriesManager", "doInBackground ok time = " + (System.currentTimeMillis() - currentTimeMillis) + " degree = " + i2 + " w = " + bitmap.getWidth() + " h = " + bitmap.getHeight() + " info = " + mediaInfo, null);
                        } else {
                            kg8.K("MemoriesManager", "doInBackground bmp is null, info = " + mediaInfo, null);
                        }
                        yfa.a(parcelFileDescriptor);
                        return;
                    }
                    yfa.a(parcelFileDescriptor);
                } catch (Exception e3) {
                    e = e3;
                    parcelFileDescriptor2 = parcelFileDescriptor;
                    try {
                        kg8.M("MemoriesManager", e);
                        yfa.a(parcelFileDescriptor2);
                    } catch (Throwable th4) {
                        th = th4;
                        parcelFileDescriptor = parcelFileDescriptor2;
                        yfa.a(parcelFileDescriptor);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    yfa.a(parcelFileDescriptor);
                    throw th;
                }
            }
        }
    }

    public static void j(MediaInfo mediaInfo, ImageView imageView) {
        if (mediaInfo != null && ((Bitmap) m.get(mediaInfo.mUri)) == null) {
            new b(imageView).execute(mediaInfo);
        }
    }

    public final void a() {
        kg8.d("MemoriesManager", "destroyDialog mProgressDialog = " + this.i);
        h6i h6i = this.i;
        if (h6i != null) {
            h6i.b();
            this.i = null;
        }
    }

    public final void k() {
        kg8.c("MemoriesManager", 3, new vmc(1));
        p.g = this.f7337a.Y0();
        xtc xtc = p;
        xtc xtc2 = o;
        if (xtc.l == null) {
            kg8.H("MemoriesProviderHelper", 3, new Function0(xtc2) { // from class: com.oplus.aiunit.vision.suc
                public final /* synthetic */ xtc b;

                {
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "updateMemoriesInfo, mCover is null! newInfo = " + xtc.this + ", oldInfo = " + this.b;
                }
            });
        } else {
            kg8.c("MemoriesProviderHelper", 3, new a64(xtc, 1));
            try {
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 3;
                aVar.g = "_id = " + xtc.f12261a;
                aVar.f = new cvc(xtc, xtc2);
                kg8.c("MemoriesProviderHelper", 3, new Function0(new h6n(aVar).a().intValue()) { // from class: com.oplus.aiunit.vision.uuc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f10986a;

                    {
                        this.f10986a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "updateMemoriesInfo, count: " + this.f10986a;
                    }
                });
            } catch (Exception e) {
                kg8.K("MemoriesProviderHelper", "updateMemoriesInfo error:", e);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = o.m.iterator();
        while (it.hasNext()) {
            MediaInfo mediaInfo = (MediaInfo) it.next();
            MediaInfo e2 = e(mediaInfo.mPath);
            if (e2 != null && !e2.equals(mediaInfo)) {
                kg8.c("MemoriesManager", 3, new Function0(e2) { // from class: com.oplus.aiunit.vision.cuc
                    public final /* synthetic */ MediaInfo b;

                    {
                        this.b = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "findDifferentMedias baseInfo = " + MediaInfo.this + ", curInfo = " + this.b;
                    }
                });
                arrayList.add(e2);
            }
        }
        kg8.x("MemoriesManager", 3, new fq3(arrayList, 2));
        if (!arrayList.isEmpty()) {
            if (arrayList.isEmpty()) {
                kg8.G(3, "MemoriesProviderHelper", "updateMediaList, mediaList is null or empty!");
            } else {
                kg8.c("MemoriesProviderHelper", 3, new Function0(arrayList.size()) { // from class: com.oplus.aiunit.vision.wuc

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f11865a;

                    {
                        this.f11865a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "updateMediaList, mediaList.size: " + this.f11865a;
                    }
                });
                try {
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            MediaInfo mediaInfo2 = (MediaInfo) it2.next();
                            h6n.a aVar2 = new h6n.a();
                            aVar2.f6623a = 0;
                            aVar2.b = 4;
                            aVar2.e.put("no-notify", "1");
                            aVar2.g = "set_id = ? AND _data = ? ";
                            aVar2.h = new String[]{String.valueOf(mediaInfo2.mSetId), String.valueOf(mediaInfo2.mPath)};
                            aVar2.f = new evc(mediaInfo2);
                            arrayList2.add(new h6n(aVar2));
                        }
                        nz1.a aVar3 = new nz1.a();
                        aVar3.f6623a = 0;
                        aVar3.b = 4;
                        aVar3.b(arrayList2);
                        kg8.c("MemoriesProviderHelper", 3, new Function0(new nz1(aVar3).a().length) { // from class: com.oplus.aiunit.vision.xuc

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ int f12275a;

                            {
                                this.f12275a = r1;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return "updateMemoriesInfo, count: " + this.f12275a;
                            }
                        });
                    } catch (Exception e3) {
                        kg8.K("MemoriesProviderHelper", "updateMediaList, error:", e3);
                    }
                    u7n.b(null, 4, 0);
                } catch (Throwable th) {
                    u7n.b(null, 4, 0);
                    throw th;
                }
            }
        }
        d();
        o = p.f();
    }
}
