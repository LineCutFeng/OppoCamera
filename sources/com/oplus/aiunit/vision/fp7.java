package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.rw4;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: FaceScanner.java */
/* loaded from: classes9.dex */
public final class fp7 extends vm8 {
    public static final Object u = new Object();

    /* renamed from: a  reason: collision with root package name */
    public rw4 f4231a;
    public int f;
    public int g;
    public final baa j;
    public final faa k;
    public float r;
    public float s;
    public int b = 0;
    public boolean c = false;
    public ArrayList<Long> d = new ArrayList<>();
    public HashMap<String, Integer> e = new HashMap<>();
    public final ArrayList<String> h = new ArrayList<>();
    public final ArrayList<String> i = new ArrayList<>();
    public ArrayList<qlc> l = new ArrayList<>();
    public ArrayList<qlc> m = new ArrayList<>();
    public ArrayList<qlc> n = new ArrayList<>();
    public int o = 0;
    public int p = 0;
    public long q = 0;
    public boolean t = false;

    public fp7(Context context, os8 os8, boolean z) {
        super(context);
        faa faa = (faa) ((GalleryApplication) context.getApplicationContext()).a(faa.class);
        this.k = faa;
        if (faa != null) {
            this.j = faa.Y1(context);
        }
        this.mGalleryScanProgressCollector = os8;
        this.mCanScanWhenGalleryRunOnTop = z;
    }

    public static void a(fp7 fp7, List list, qlc qlc) {
        fp7.getClass();
        if (qlc instanceof uvb) {
            fp7.mScanImageCount++;
        } else if (qlc instanceof lxb) {
            fp7.mScanVideoCount++;
        }
        fp7.calculateScanFormatCount(qlc);
        String w = qlc.w();
        if (fp7.e.containsKey(w)) {
            kg8.K("GalleryScan.FaceScanner", "loopScanNew, path: " + qlc.b + ",  this file is abort file!", null);
            return;
        }
        zc2.f12928a.getClass();
        zc2.d(w);
        List<w15> g = fp7.g(qlc);
        fp7.updateProgress(2);
        if (g != null) {
            list.addAll(g);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x014b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(com.oplus.aiunit.vision.fp7 r27, java.util.List r28) {
        /*
        // Method dump skipped, instructions count: 764
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fp7.b(com.oplus.aiunit.vision.fp7, java.util.List):boolean");
    }

    public static /* synthetic */ String c(fp7 fp7) {
        return "isScanWentWell, mNewCount=" + fp7.mNewCount + " mRemainedNewCount=" + fp7.mRemainedNewCount;
    }

    public final ContentValues d(long j, qlc qlc) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("invalid", (Integer) 0);
        if (qlc.G() == 1) {
            contentValues.put("media_type", (Integer) 1);
        } else if (qlc.G() == 3) {
            contentValues.put("media_type", (Integer) 3);
        }
        if (qlc instanceof qwb) {
            contentValues.put("is_recycled", Boolean.valueOf(qlc.X()));
        }
        contentValues.put("face_scan_date", Long.valueOf(j));
        contentValues.put("group_date", Long.valueOf(j));
        contentValues.put("model_version", Integer.valueOf(this.b));
        return contentValues;
    }

    public final void e(ArrayList<cq1> arrayList, ArrayList<xn7> arrayList2) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean z;
        boolean z2;
        kg8.e("GalleryScan.FaceScanner", "compareAndGetScanData, imagesInLocal.size: " + arrayList.size() + ", imagesScanned.size: " + arrayList2.size(), null);
        long currentTimeMillis = System.currentTimeMillis();
        yn8.e();
        HashMap d = ym8.d(arrayList);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator<xn7> it = arrayList2.iterator();
        while (it.hasNext()) {
            xn7 next = it.next();
            cq1 cq1 = (cq1) d.get(next.f.toLowerCase());
            if (cq1 == null) {
                arrayList3.add(next);
            } else {
                boolean z3 = cq1.g;
                if (z3 != next.g) {
                    z = true;
                } else {
                    z = false;
                }
                long j = cq1.b;
                if (j != next.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z || z2) {
                    next.g = z3;
                    next.b = j;
                    if (z2) {
                        arrayList5.add(next);
                    } else {
                        arrayList4.add(next);
                    }
                }
            }
        }
        yn8.g(arrayList3);
        Intrinsics.checkNotNullParameter(arrayList4, "imageList");
        if (arrayList4.isEmpty()) {
            kg8.H("GalleryScanPersonPetProviderHelper", 3, mq8.INSTANCE);
        } else {
            kg8.c("GalleryScanPersonPetProviderHelper", 3, new nq8(arrayList4.size()));
            ContentValues contentValues = new ContentValues();
            ContentValues contentValues2 = new ContentValues();
            StringBuilder sb = null;
            StringBuilder sb2 = null;
            for (Iterator it2 = arrayList4.iterator(); it2.hasNext(); it2 = it2) {
                cq1 cq12 = (cq1) it2.next();
                if (cq12.g) {
                    if (sb == null) {
                        sb = wdo.a("_data IN (");
                        contentValues.put("invalid", Boolean.TRUE);
                        contentValues.put("is_chosen", Boolean.FALSE);
                    }
                    sb.append("\"");
                    mu4.c(sb, cq12.f, "\"", ",");
                } else {
                    if (sb2 == null) {
                        sb2 = wdo.a("_data IN (");
                        contentValues2.put("invalid", Boolean.FALSE);
                    }
                    sb2.append("\"");
                    mu4.c(sb2, cq12.f, "\"", ",");
                }
            }
            if (sb != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    sb.deleteCharAt(sb.length() - 1);
                    sb.append(")");
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = 6;
                    aVar.e.put("no-notify", "1");
                    aVar.g = sb.toString();
                    aVar.f = new s7a(contentValues) { // from class: com.oplus.aiunit.vision.un8

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ ContentValues f10896a;

                        {
                            this.f10896a = r1;
                        }

                        @Override // com.oplus.aiunit.vision.s7a
                        public final Object convert(Object obj4) {
                            Void r1 = (Void) obj4;
                            ContentValues contentValues3 = this.f10896a;
                            Intrinsics.checkNotNullParameter(contentValues3, "$invalidValue");
                            return contentValues3;
                        }
                    };
                    obj2 = Result.m99constructorimpl(new h6n(aVar).a());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                if (r0 != null) {
                    kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new oq8(r0), 4);
                }
            }
            if (sb2 != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    sb2.deleteCharAt(sb2.length() - 1);
                    sb2.append(")");
                    h6n.a aVar2 = new h6n.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 6;
                    aVar2.e.put("no-notify", "1");
                    aVar2.g = sb2.toString();
                    aVar2.f = new fjj(contentValues2, 1);
                    obj3 = Result.m99constructorimpl(new h6n(aVar2).a());
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj3 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable r02 = Result.m102exceptionOrNullimpl(obj3);
                if (r02 != null) {
                    kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new pq8(r02), 4);
                }
            }
        }
        Intrinsics.checkNotNullParameter(arrayList5, "imageList");
        Ref.IntRef intRef = new Ref.IntRef();
        if (arrayList5.isEmpty()) {
            kg8.H("GalleryScanPersonPetProviderHelper", 3, qq8.INSTANCE);
        } else {
            kg8.c("GalleryScanPersonPetProviderHelper", 3, new rq8(arrayList5.size()));
            ArrayList arrayList6 = new ArrayList();
            for (Iterator it3 = arrayList5.iterator(); it3.hasNext(); it3 = it3) {
                cq1 cq13 = (cq1) it3.next();
                ContentValues contentValues3 = new ContentValues();
                h6n.a aVar3 = new h6n.a();
                aVar3.f6623a = 0;
                aVar3.e.put("no-notify", "1");
                aVar3.b = 6;
                if (cq13.g) {
                    contentValues3.put("invalid", Boolean.TRUE);
                    Boolean bool = Boolean.FALSE;
                    contentValues3.put("is_chosen", bool);
                    contentValues3.put("_data", cq13.f);
                    contentValues3.put("is_recycled", bool);
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    contentValues3.put("invalid", bool2);
                    contentValues3.put("_data", cq13.f);
                    contentValues3.put("is_recycled", bool2);
                }
                aVar3.f = new use(contentValues3, 1);
                aVar3.g = "_data = ? ";
                aVar3.h = new String[]{cq13.f};
                h6n h6n = new h6n(aVar3);
                Intrinsics.checkNotNullExpressionValue(h6n, "build(...)");
                arrayList6.add(h6n);
            }
            if (!arrayList6.isEmpty()) {
                try {
                    Result.Companion companion5 = Result.Companion;
                    nz1.a aVar4 = new nz1.a();
                    aVar4.f6623a = 0;
                    aVar4.b(arrayList6);
                    intRef.element = new nz1(aVar4).a().length;
                    kg8.c("GalleryScanPersonPetProviderHelper", 3, new sq8(intRef));
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th3));
                }
                Throwable r03 = Result.m102exceptionOrNullimpl(obj);
                if (r03 != null) {
                    kg8.s("GalleryScanPersonPetProviderHelper", 3, null, new tq8(r03), 4);
                }
            }
        }
        kg8.e("GalleryScan.FaceScanner", "compareAndGetScanData, deleteImage.size: " + arrayList3.size() + ", updateImage.size: " + (arrayList5.size() + arrayList4.size()), null);
        if (!arrayList3.isEmpty() || !arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            u7n.b(null, 6, 0);
        }
        HashMap d2 = ym8.d(arrayList2);
        if (!arrayList3.isEmpty()) {
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                d2.remove(((cq1) it4.next()).f.toLowerCase());
            }
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        Iterator<cq1> it5 = arrayList.iterator();
        while (it5.hasNext()) {
            cq1 next2 = it5.next();
            if (!next2.g) {
                xn7 xn7 = (xn7) d2.get(next2.f.toLowerCase());
                if (xn7 == null) {
                    arrayList7.add(next2);
                } else if (xn7.o != this.b) {
                    arrayList8.add(next2);
                }
            }
        }
        ArrayList<qlc> e = ws8.e(arrayList7);
        ArrayList<qlc> e2 = ws8.e(arrayList8);
        synchronized (u) {
            this.l = e;
            this.m = e2;
        }
        kg8.e("GalleryScan.FaceScanner", "compareAndGetScanData, time: " + (System.currentTimeMillis() - currentTimeMillis) + "ms newList.size:" + e.size() + " updateList.size:" + e2.size(), null);
    }

    public final void f(int i, y15 y15) {
        if (i != 2) {
            this.g++;
            if (y15.q == 1) {
                ArrayList<String> arrayList = this.h;
                if (!arrayList.contains(y15.i)) {
                    arrayList.add(y15.i);
                }
            }
            if (y15.q == 3) {
                ArrayList<String> arrayList2 = this.i;
                if (!arrayList2.contains(y15.i)) {
                    arrayList2.add(y15.i);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00e7, code lost:
        if (isVideoAllowScan(r0) == false) goto L_0x00f8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.w15> g(com.oplus.aiunit.vision.qlc r9) {
        /*
            r8 = this;
            int r0 = r9.G()
            com.oplus.aiunit.vision.baa r1 = r8.j
            r2 = 3
            java.lang.String r3 = "GalleryScan.FaceScanner"
            r4 = 0
            r5 = 1
            if (r0 != r5) goto L_0x0059
            android.graphics.Bitmap r0 = r8.getThumbnail(r9)
            if (r0 == 0) goto L_0x0047
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "getCvFaceClusters, image.path = "
            r6.<init>(r7)
            com.oplus.aiunit.vision.fue r7 = r9.b
            r6.append(r7)
            java.lang.String r7 = ", width="
            r6.append(r7)
            int r7 = r0.getWidth()
            r6.append(r7)
            java.lang.String r7 = ", height="
            r6.append(r7)
            int r7 = r0.getHeight()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.kg8.e(r3, r6, r4)
            int r6 = r9.K()
            com.oplus.aiunit.vision.hta[] r1 = r1.H5(r9, r0, r6)
            goto L_0x0077
        L_0x0047:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "getCvFaceClusters, thumbnail: null, LocalImage: "
            r8.<init>(r0)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.oplus.aiunit.vision.kg8.K(r3, r8, r4)
            return r4
        L_0x0059:
            int r0 = r9.G()
            if (r0 != r2) goto L_0x0075
            r0 = r9
            com.oplus.aiunit.vision.lxb r0 = (com.oplus.aiunit.vision.lxb) r0
            boolean r0 = r8.isVideoAllowScan(r0)
            if (r0 == 0) goto L_0x0075
            r9.F()
            java.lang.String r0 = r9.w()
            com.oplus.aiunit.vision.hta[] r1 = r1.v8(r0)
            r0 = r4
            goto L_0x0077
        L_0x0075:
            r0 = r4
            r1 = r0
        L_0x0077:
            if (r1 != 0) goto L_0x008b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "getCvFaceClusters, imageFeature is null, LocalImage: "
            r8.<init>(r0)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.oplus.aiunit.vision.kg8.G(r2, r3, r8)
            return r4
        L_0x008b:
            boolean r4 = com.oplus.aiunit.vision.at8.d
            if (r4 == 0) goto L_0x00b6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "getCvFaceClusters, imageFeature: "
            r4.<init>(r6)
            int r6 = r1.length
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            com.oplus.aiunit.vision.kg8.A(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "getCvFaceClusters, filePath-end: "
            r4.<init>(r6)
            java.lang.String r6 = r9.w()
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            com.oplus.aiunit.vision.kg8.A(r3, r4)
        L_0x00b6:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r1.length
            if (r4 <= 0) goto L_0x00ce
            int r2 = r8.b
            r4 = 0
            java.util.ArrayList r9 = com.oplus.aiunit.vision.ita.b(r1, r9, r0, r2, r4)
            r3.addAll(r9)
            int r9 = r8.p
            int r9 = r9 + r5
            r8.p = r9
            goto L_0x00f8
        L_0x00ce:
            int r0 = r9.G()
            if (r0 == r5) goto L_0x00e9
            int r0 = r9.G()
            if (r0 != r2) goto L_0x00f8
            r0 = r9
            com.oplus.aiunit.vision.lxb r0 = (com.oplus.aiunit.vision.lxb) r0
            boolean r1 = r8.isVideoDurationSupportScan(r0)
            if (r1 == 0) goto L_0x00e9
            boolean r0 = r8.isVideoAllowScan(r0)
            if (r0 == 0) goto L_0x00f8
        L_0x00e9:
            com.oplus.aiunit.vision.w15 r0 = new com.oplus.aiunit.vision.w15
            r0.<init>()
            int r8 = r8.b
            r0.d(r8, r9)
            r0.K = r5
            r3.add(r0)
        L_0x00f8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fp7.g(com.oplus.aiunit.vision.qlc):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "FaceScanner";
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(45:31|(4:34|(2:37|359)(1:358)|357|32)|355|38|(3:44|(4:47|(3:361|49|364)(1:363)|362|45)|360)|50|(1:52)|365|53|(24:55|(1:57)|366|58|329|59|60|(3:62|(4:65|(3:368|67|371)(1:370)|369|63)|367)|68|69|70|73|(1:75)|76|(2:79|77)|372|80|(4:83|(1:375)(4:85|(1:87)|88|374)|89|81)|373|90|(3:92|(1:378)(1:(2:95|(2:99|381))(4:100|(1:102)(1:103)|104|377))|105)|376|106|(5:108|(1:110)|111|(2:114|112)|382))|115|(2:117|309)(1:130)|344|131|134|335|135|136|(30:141|142|143|147|(1:149)|150|(2:153|151)|383|154|(2:156|(19:158|174|348|175|176|(17:181|182|183|187|(11:189|191|(16:338|193|351|194|(1:199)(1:198)|200|349|201|202|346|203|219|(1:221)|222|(3:225|(1:228)(1:386)|223)|385)(3:229|(4:232|(3:390|234|393)(1:392)|391|230)|389)|235|(1:237)|238|(1:243)(1:242)|244|(3:246|(8:249|336|250|(2:253|(11:258|259|(2:260|(3:262|263|(1:400)(3:331|265|(1:401)(2:267|(1:402)(4:270|271|(2:273|404)(5:342|274|(1:276)|277|403)|278))))(2:399|283))|269|284|(1:288)(1:287)|(1:292)(1:291)|293|(3:295|(2:310|398)|312)|397|314))|252|396|314|247)|394)|315|(1:317))|190|191|(0)(0)|235|(0)|238|(1:240)|243|244|(0)|315|(0))|184|190|191|(0)(0)|235|(0)|238|(0)|243|244|(0)|315|(0))(10:159|340|160|(2:163|161)|384|164|165|166|169|(20:171|173|174|348|175|176|(18:178|181|182|183|187|(0)|190|191|(0)(0)|235|(0)|238|(0)|243|244|(0)|315|(0))|184|190|191|(0)(0)|235|(0)|238|(0)|243|244|(0)|315|(0))))|172|173|174|348|175|176|(0)|184|190|191|(0)(0)|235|(0)|238|(0)|243|244|(0)|315|(0))|144|150|(1:151)|383|154|(0)|172|173|174|348|175|176|(0)|184|190|191|(0)(0)|235|(0)|238|(0)|243|244|(0)|315|(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x0546, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x0547, code lost:
        r2 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x0401 A[LOOP:9: B:151:0x03fb->B:153:0x0401, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x0417  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x051c A[Catch: all -> 0x053d, TryCatch #20 {all -> 0x0546, blocks: (B:175:0x04e9, B:183:0x052c, B:184:0x0538, B:176:0x0517, B:178:0x051c, B:181:0x0523), top: B:348:0x04e9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0557  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x05e9  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x0603  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x061b  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x0659  */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x0662  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x069f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x07a6  */
    /* JADX WARNING: Removed duplicated region for block: B:320:0x07c5  */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x07d9  */
    /* JADX WARNING: Removed duplicated region for block: B:338:0x057d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
        // Method dump skipped, instructions count: 2055
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fp7.h():void");
    }

    public final boolean i() {
        io7 io7 = new io7();
        boolean x5 = this.j.x5(false, io7, tpi.c(io7.f12360a, "GalleryScan.FaceScanner"));
        SharedPreferences f = r8j.f(this.mContext, "pref_component");
        this.c = f.getBoolean("has_face_data_update_success", false);
        this.b = f.getInt("face_component_version", 0);
        kg8.E("GalleryScan.FaceScanner", "init, mCurrentVersion:" + this.b + ", mUpdateSuccess:" + this.c);
        return x5;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean isScanWentWell() {
        if (this.mRemainedNewCount == 0 || System.currentTimeMillis() - this.mStartTime > TextUtil.ONE_HOUR) {
            return true;
        }
        int i = this.mNewCount - this.mRemainedNewCount;
        kg8.f("GalleryScan.FaceScanner", null, new wo7(this, 0));
        if (i > 5000 || i * 3 > this.mNewCount) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x000f */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(java.util.ArrayList r12) {
        /*
            r11 = this;
            boolean r0 = r12.isEmpty()
            r1 = 0
            java.lang.String r2 = "GalleryScan.FaceScanner"
            if (r0 == 0) goto L_0x000f
            java.lang.String r11 = "insertData, insetList is empty!"
            com.oplus.aiunit.vision.kg8.K(r2, r11, r1)
            return
        L_0x000f:
            long r3 = java.lang.System.currentTimeMillis()
            r0 = 6
            r5 = 0
            com.oplus.aiunit.vision.oz1[] r6 = com.oplus.aiunit.vision.ws8.r(r12)     // Catch: Exception -> 0x004e, all -> 0x004c
            if (r6 != 0) goto L_0x0027
            com.oplus.aiunit.vision.uo7 r11 = new com.oplus.aiunit.vision.uo7     // Catch: Exception -> 0x004e, all -> 0x004c
            r11.<init>(r3)     // Catch: Exception -> 0x004e, all -> 0x004c
            com.oplus.aiunit.vision.kg8.f(r2, r1, r11)     // Catch: Exception -> 0x004e, all -> 0x004c
            com.oplus.aiunit.vision.u7n.b(r1, r0, r5)
            return
        L_0x0027:
            r7 = r5
        L_0x0028:
            int r8 = r12.size()     // Catch: Exception -> 0x004e, all -> 0x004c
            if (r7 >= r8) goto L_0x0052
            java.lang.Object r8 = r12.get(r7)     // Catch: Exception -> 0x004e, all -> 0x004c
            com.oplus.aiunit.vision.w15 r8 = (com.oplus.aiunit.vision.w15) r8     // Catch: Exception -> 0x004e, all -> 0x004c
            com.oplus.aiunit.vision.qlc r9 = r8.T     // Catch: Exception -> 0x004e, all -> 0x004c
            if (r9 == 0) goto L_0x0049
            r9 = r6[r7]     // Catch: Exception -> 0x004e, all -> 0x004c
            android.net.Uri r9 = r9.f8278a     // Catch: Exception -> 0x004e, all -> 0x004c
            long r9 = android.content.ContentUris.parseId(r9)     // Catch: Exception -> 0x004e, all -> 0x004c
            r8.f12357a = r9     // Catch: Exception -> 0x004e, all -> 0x004c
            com.oplus.aiunit.vision.qlc r9 = r8.T     // Catch: Exception -> 0x004e, all -> 0x004c
            android.graphics.Bitmap r10 = r8.U     // Catch: Exception -> 0x004e, all -> 0x004c
            r11.o(r9, r8, r10)     // Catch: Exception -> 0x004e, all -> 0x004c
        L_0x0049:
            int r7 = r7 + 1
            goto L_0x0028
        L_0x004c:
            r11 = move-exception
            goto L_0x005e
        L_0x004e:
            r11 = move-exception
            com.oplus.aiunit.vision.kg8.M(r2, r11)     // Catch: all -> 0x004c
        L_0x0052:
            com.oplus.aiunit.vision.u7n.b(r1, r0, r5)
            com.oplus.aiunit.vision.vo7 r11 = new com.oplus.aiunit.vision.vo7
            r11.<init>(r3)
            com.oplus.aiunit.vision.kg8.f(r2, r1, r11)
            return
        L_0x005e:
            com.oplus.aiunit.vision.u7n.b(r1, r0, r5)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fp7.j(java.util.ArrayList):void");
    }

    public final int k(ArrayList arrayList, Function function, boolean z) {
        int size;
        int size2 = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        mq.b("loopDealItems items' size = ", size2, "GalleryScan.FaceScanner", 3);
        while (size2 > 0 && isAllowContinueScan(this.o, 5000)) {
            int i = 0;
            while (true) {
                if (i >= 50) {
                    break;
                }
                synchronized (u) {
                    if (!arrayList.isEmpty()) {
                        arrayList2.add((qlc) arrayList.remove(0));
                        i++;
                    }
                }
                break;
            }
            synchronized (u) {
                size = arrayList.size();
            }
            function.apply(arrayList2);
            if (z) {
                int size3 = arrayList2.size();
                if (!qz1.c(false)) {
                    an8.v(this.mContext);
                    int c = zn4.c(this.mContext, "face_scan_count_24h", 0) + size3;
                    this.o = c;
                    zn4.f(this.mContext, "face_scan_count_24h", c);
                }
                int size4 = arrayList2.size();
                if (at8.i) {
                    int c2 = zn4.c(this.mContext, "face_scan_count_all", 0) + size4;
                    zn4.f(this.mContext, "face_scan_count_all", c2);
                    at8.b(this.mContext, "GalleryScan.FaceScanner", (long) this.o, (long) c2);
                }
                bindSmallCore();
            }
            arrayList2.clear();
            size2 = size;
        }
        return size2;
    }

    public final void l(int i) {
        boolean z;
        kg8.A("GalleryScan.FaceScanner", "scanImage start, scanTriggerType is  " + i);
        markConditionsOnStartScan();
        this.mScanImageCount = 0;
        this.mScanVideoCount = 0;
        String a2 = at8.a(this.mContext);
        if (a2 != null && !a2.trim().isEmpty() && !a2.equals("/tag/face/group/AbortFile")) {
            ws8.y(a2);
        }
        this.e = ws8.j();
        synchronized (u) {
            z = true;
            this.mRemainedNewCount = k(this.l, new vy5(this, 1), true);
            k(this.m, new pfi(this, 2), true);
            kg8.b("GalleryScan.FaceScanner", 3, "scanImage: mRemainedNewCount = " + this.mRemainedNewCount + " , mNewImage = " + this.l.size() + " , mUpdateImage = " + this.m.size());
        }
        synchronized (this) {
            try {
                rw4 rw4 = this.f4231a;
                if (rw4 != null) {
                    synchronized (rw4.f9666a) {
                        rw4.c = true;
                        try {
                            if (rw4.b == null) {
                                rw4.b bVar = new rw4.b();
                                rw4.b = bVar;
                                bVar.start();
                            }
                            rw4.f9666a.notifyAll();
                        } catch (Exception e) {
                            kg8.G(3, "CoverBgProcessor", "[existWhenFinished] error: " + e);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.mRemainedNewCount > 0) {
            z = false;
        }
        zn4.e(this.mContext, "has_face_scan_over", z);
        n(null, false);
        kg8.A("GalleryScan.FaceScanner", "scanImage end now imageCount = " + this.mScanImageCount + ", time: " + (System.currentTimeMillis() - this.mStartScanTime) + "ms");
    }

    public final void m(v3d v3d, boolean z) {
        int reasonType = getReasonType(false, this.o, 5000);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        hashMap.put("group_face_count", String.valueOf(this.g));
        hashMap.put("is_monitor", String.valueOf(z));
        vej vej = new vej("FaceScanner_Group", this.q, System.currentTimeMillis(), this.s, qz1.a(this.mContext), this.t, this.mScanTriggerType, this.h.size(), this.i.size(), this.r, uul.a(), this.mStartNativeHeapSize, endNativeHeapSize, reasonType, qz1.c(false), an8.q(), hashMap);
        kg8.f("GalleryScan.FaceScanner", null, new zo7(vej, 0));
        sej.b(vej);
    }

    public final void n(v3d v3d, boolean z) {
        int reasonType = getReasonType(false, this.o, 5000);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        hashMap.put("scan_face_count", String.valueOf(this.p));
        hashMap.put("scan_format_count", this.mScanFormatCount.toString());
        hashMap.put("is_monitor", String.valueOf(z));
        vej generateScanTrackItem = generateScanTrackItem("FaceScanner", endNativeHeapSize, reasonType, hashMap);
        kg8.f("GalleryScan.FaceScanner", null, new ftl(generateScanTrackItem, 1));
        sej.b(generateScanTrackItem);
    }

    public final void o(qlc qlc, w15 w15, Bitmap bitmap) {
        rw4.a aVar = new rw4.a();
        aVar.f9667a = w15.f12357a;
        aVar.b = w15.g;
        aVar.c = w15.h;
        aVar.d = new Rect(w15.O, w15.P, w15.Q, w15.R);
        aVar.e = qlc;
        aVar.f = bitmap;
        synchronized (this) {
            if (this.f4231a == null) {
                this.f4231a = new rw4();
            }
            rw4 rw4 = this.f4231a;
            synchronized (rw4.f9666a) {
                rw4.f9666a.add(aVar);
                try {
                    if (rw4.b == null) {
                        rw4.b bVar = new rw4.b();
                        rw4.b = bVar;
                        bVar.start();
                    }
                    rw4.f9666a.notifyAll();
                } catch (Exception e) {
                    kg8.G(3, "CoverBgProcessor", "[addTask] error: " + e);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(@NonNull v3d v3d, boolean z) {
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        kg8.f("GalleryScan.FaceScanner", null, new Function0(z) { // from class: com.oplus.aiunit.vision.yo7
            public final /* synthetic */ boolean b;

            {
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "onMonitorRecord, event = " + v3d.this.toString() + ", reachThreshold = " + this.b;
            }
        });
        if (this.q > 0) {
            m(v3d, true);
        } else {
            n(v3d, true);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:143:0x03be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x033e  */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r18, com.oplus.aiunit.vision.aej r19) {
        /*
        // Method dump skipped, instructions count: 1145
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fp7.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
