package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.oplus.gallery.videoeditorpage.video.business.output.task.SaveType;
import java.io.Closeable;
import java.io.File;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: SaveFileTask.kt */
@SourceDebugExtension({"SMAP\nSaveFileTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveFileTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/SaveFileTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,506:1\n1#2:507\n29#3:508\n81#4:509\n*S KotlinDebug\n*F\n+ 1 SaveFileTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/SaveFileTask\n*L\n238#1:508\n238#1:509\n*E\n"})
/* loaded from: classes11.dex */
public class hbj {
    public static final String[] g = {"datetaken", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "tagflags", "mime_type", "latitude", "longitude", "sync_status", "cshot_id", GalleryOpenProvider.COLUMN_DATE_ADD, GalleryOpenProvider.COLUMN_ITEM_MODIFIED};

    /* renamed from: a  reason: collision with root package name */
    public final ibj f5006a;
    public final Function0<Boolean> b;
    public final Context c;
    public long d;
    public String e;
    public bw7 f;

    public hbj(ibj ibj, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(ibj, "saveFileTaskData");
        Intrinsics.checkNotNullParameter(function0, "isStopped");
        this.f5006a = ibj;
        this.b = function0;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.c = context;
        this.d = System.currentTimeMillis();
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T] */
    public final eme<f4j> a() {
        String str;
        ibj ibj;
        String str2;
        String str3;
        boolean z;
        Uri uri;
        long j;
        String str4;
        String str5;
        Throwable th;
        String str6;
        ContentValues contentValues;
        boolean z2;
        long j2;
        String str7;
        tt7 tt7;
        String str8;
        bw7 bw7;
        Throwable th2;
        tt7 tt72;
        Bitmap bitmap;
        String str9;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        String str10;
        long j3;
        boolean z3;
        boolean z4;
        String str11;
        Cursor cursor;
        Throwable th3;
        Closeable closeable;
        Throwable th4;
        Closeable closeable2;
        Throwable th5;
        Object obj;
        StringBuilder sb = new StringBuilder("run, sourceType=");
        ibj ibj2 = this.f5006a;
        sb.append(ibj2.d);
        sb.append(", targetType=");
        sb.append(ibj2.e);
        kg8.b("SaveFileTask", 3, sb.toString());
        Lazy lazy = aaj.f1841a;
        Uri uri2 = ibj2.f5420a;
        boolean c = aaj.c(uri2);
        String a2 = v3j.a(8);
        String a3 = v3j.a(5);
        String a4 = v3j.a(6);
        String str12 = GalleryOpenProvider.COLUMN_ITEM_MODIFIED;
        String a5 = v3j.a(0);
        if (c) {
            contentValues = new ContentValues();
            ibj = ibj2;
            str6 = "SaveFileTask";
            uri = uri2;
            z = c;
            str3 = a2;
            str2 = a3;
            str = a4;
            str5 = GalleryOpenProvider.COLUMN_DATE_ADD;
            th = null;
            j = -1;
            str4 = a5;
        } else {
            str4 = a5;
            String[] strArr = g;
            long i = oc7.i(uri2);
            j = -1;
            if (i == -1) {
                str3 = a2;
                StringBuilder sb2 = new StringBuilder("querySource parseId invalid. mSourceUri: ");
                str2 = a3;
                sb2.append(que.b.a(uri2.toString()));
                kg8.o("SaveFileTask", sb2.toString(), null);
                cursor = null;
                uri = uri2;
            } else {
                str3 = a2;
                str2 = a3;
                try {
                    Result.Companion companion = Result.Companion;
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 0;
                    aVar.f = strArr;
                    aVar.g = "media_id = ?";
                    aVar.h = new String[]{String.valueOf(i)};
                    aVar.m = new e93();
                    obj = Result.m99constructorimpl((Cursor) j35.b.c(new ebi(aVar)));
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th6));
                }
                Throwable r10 = Result.m102exceptionOrNullimpl(obj);
                if (r10 != null) {
                    uri = uri2;
                    jq.a("querySource error: ", r10, "SaveFileTask", null);
                } else {
                    uri = uri2;
                }
                if (Result.m105isFailureimpl(obj)) {
                    obj = null;
                }
                cursor = (Cursor) obj;
            }
            if (cursor == null) {
                contentValues = null;
                ibj = ibj2;
                str6 = "SaveFileTask";
                th = null;
                z = c;
                str = a4;
                str5 = GalleryOpenProvider.COLUMN_DATE_ADD;
            } else {
                Cursor cursor2 = cursor;
                try {
                    Cursor cursor3 = cursor2;
                    if (cursor3.moveToNext()) {
                        try {
                            long j4 = cursor3.getLong(0);
                            z = c;
                            ibj = ibj2;
                            long j5 = (long) cursor3.getInt(1);
                            String string = cursor3.getString(2);
                            str = a4;
                            int i2 = cursor3.getInt(3);
                            closeable2 = cursor2;
                            try {
                                String string2 = cursor3.getString(4);
                                double d = cursor3.getDouble(5);
                                double d2 = cursor3.getDouble(6);
                                int i3 = cursor3.getInt(7);
                                long j6 = cursor3.getLong(8);
                                long j7 = cursor3.getLong(9);
                                long j8 = cursor3.getLong(10);
                                evb evb = new evb();
                                ContentValues contentValues2 = evb.f3859a;
                                contentValues2.put("datetaken", Long.valueOf(j4));
                                contentValues2.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(j5));
                                Intrinsics.checkNotNull(string);
                                evb.a(string);
                                contentValues2.put("tagflags", Integer.valueOf(i2));
                                Intrinsics.checkNotNull(string2);
                                Intrinsics.checkNotNullParameter(string2, "mimeType");
                                contentValues2.put("mime_type", string2);
                                contentValues2.put("latitude", Double.valueOf(d));
                                contentValues2.put("longitude", Double.valueOf(d2));
                                contentValues2.put("sync_status", Integer.valueOf(i3));
                                contentValues2.put("cshot_id", Long.valueOf(j6));
                                Long valueOf = Long.valueOf(j7);
                                str5 = GalleryOpenProvider.COLUMN_DATE_ADD;
                                contentValues2.put(str5, valueOf);
                                Long valueOf2 = Long.valueOf(j8);
                                str12 = str12;
                                contentValues2.put(str12, valueOf2);
                                str6 = "SaveFileTask";
                                kg8.b(str6, 3, "savingTimestamp =" + j4 + " ,sourceId=" + j5 + " ,sourcePath=" + que.b.a(string) + " ,syncStatus=" + i3 + " ,tagFlags=" + i2 + " ,lat=" + d + " ,lng=" + d2 + " ,cshotId=" + j6 + " ,dateAdded=" + j7 + " ,dateModified" + j8);
                                th = null;
                                contentValues = contentValues2;
                            } catch (Throwable th7) {
                                th5 = th7;
                                th3 = th5;
                                closeable = closeable2;
                                try {
                                    throw th3;
                                } finally {
                                    CloseableKt.closeFinally(closeable, th3);
                                }
                            }
                        } catch (Throwable th8) {
                            th5 = th8;
                            closeable2 = cursor2;
                        }
                    } else {
                        ibj = ibj2;
                        str6 = "SaveFileTask";
                        closeable2 = cursor2;
                        z = c;
                        str = a4;
                        str5 = GalleryOpenProvider.COLUMN_DATE_ADD;
                        try {
                            th = null;
                            kg8.l(str6, 3, "queryOriginFileInfo fail", null);
                            contentValues = null;
                        } catch (Throwable th9) {
                            th4 = th9;
                            closeable = closeable2;
                            th3 = th4;
                            throw th3;
                        }
                    }
                } catch (Throwable th10) {
                    th4 = th10;
                    closeable = cursor2;
                }
            }
        }
        if (contentValues == null) {
            return new eme<>(6, str, th);
        }
        Long valueOf3 = Long.valueOf(ibj.h);
        if (valueOf3.longValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            valueOf3 = null;
        }
        if (valueOf3 != null) {
            j2 = valueOf3.longValue();
        } else {
            j2 = System.currentTimeMillis();
        }
        long currentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        ContentValues contentValues3 = new ContentValues();
        contentValues3.put(str12, Long.valueOf(currentTimeMillis));
        contentValues3.put(str5, Long.valueOf(currentTimeMillis));
        contentValues3.put("datetaken", Long.valueOf(j2));
        this.d = j2;
        SaveType saveType = SaveType.VIDEO;
        SaveType saveType2 = ibj.b;
        String str13 = "";
        if (saveType2 == saveType) {
            contentValues3.put("media_type", (Integer) 3);
            contentValues3.put("mime_type", "video/mp4");
            str7 = "VID_" + uam.b(j2, "yyyyMMdd_HHmmss") + ".mp4";
        } else {
            contentValues3.put("media_type", (Integer) 1);
            String asString = contentValues.getAsString("mime_type");
            if (asString == null) {
                asString = str13;
            }
            Intrinsics.checkNotNullParameter(asString, "mimeType");
            if (asString.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3 && (t0d.l(asString) || (StringsKt__StringsJVMKt.equals("image/x-icon", asString, true)) || t0d.h(asString) || t0d.o(asString) || (StringsKt__StringsJVMKt.equals("image/tiff", asString, true)))) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                contentValues3.put("mime_type", "image/png");
                str11 = ".png";
            } else {
                contentValues3.put("mime_type", "image/jpeg");
                str11 = ".jpg";
            }
            str7 = "IMG_" + uam.b(j2, "yyyyMMdd_HHmmss") + str11;
        }
        this.e = str7;
        tt7 tt73 = ibj.c;
        if (tt73 == null) {
            return new eme<>(7, v3j.a(7), null);
        }
        Uri z5 = tt73.z();
        Intrinsics.checkNotNullExpressionValue(z5, "toUri(...)");
        c(z5, tt73, contentValues, contentValues3);
        String o = tt73.o();
        Intrinsics.checkNotNullExpressionValue(o, "getPath(...)");
        b(o);
        if (ibj.g) {
            tt7 = bw4.d(0, null, true);
        } else {
            String asString2 = contentValues.getAsString("_data");
            if (asString2 == null) {
                asString2 = str13;
            }
            Long asLong = contentValues.getAsLong("cshot_id");
            if (asLong == null) {
                j3 = j;
            } else {
                j3 = asLong.longValue();
            }
            tt7 = bw4.d(j3, asString2, true);
        }
        String str14 = this.e;
        Context context = this.c;
        if (str14 == null) {
            bw7 = null;
            str8 = str6;
        } else {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str14, "filename");
            pv7.r(tt7);
            tt7 J = a.J(new tt7(tt7.b, str14), Boolean.TRUE);
            bw7 e = k52.e(context, J, tt73, contentValues3, false);
            str8 = str6;
            kg8.b(str8, 3, "run, isSuccess=" + e.f2552a + " file=" + que.b.a(J.f()));
            bw7 = e;
        }
        if (bw7 == null) {
            return new eme<>(6, str, null);
        }
        this.f = bw7;
        Uri uri3 = bw7.c;
        String b = bw7.b();
        if (uri3 == null || b == null) {
            return new eme<>(6, str, null);
        }
        if (saveType2 == SaveType.OLIVE) {
            th2 = null;
            MediaStoreScannerHelper.h(context, b, false, null);
        } else {
            th2 = null;
        }
        if (z) {
            Function0<Boolean> function0 = this.b;
            if (function0.invoke().booleanValue()) {
                return new eme<>(5, str2, th2);
            }
            if (!aaj.a()) {
                kg8.e(str8, "onCheckAndPrepare, check safeBoxService failed", th2);
                aaj.d();
                return new eme<>(8, str3, th2);
            } else if (function0.invoke().booleanValue()) {
                return new eme<>(5, str2, th2);
            } else {
                String uri4 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(uri4, "toString(...)");
                Intrinsics.checkNotNullParameter(uri4, "srcFileUri");
                Intrinsics.checkNotNullParameter(b, "editPath");
                boolean saveEditVideo = aaj.b().saveEditVideo(uri4, b);
                aaj.d();
                if (!saveEditVideo) {
                    File file = new File(b);
                    if (file.exists()) {
                        file.delete();
                    }
                    if (function0.invoke().booleanValue()) {
                        return new eme<>(5, str2, null);
                    }
                    return new eme<>(8, str3, null);
                }
                bw7 bw72 = this.f;
                if (bw72 != null) {
                    str10 = bw72.b();
                } else {
                    str10 = null;
                }
                if (str10 != null) {
                    str13 = str10;
                }
                return new eme<>(0, str4, new f4j(str13, uri3, null));
            }
        } else {
            bw7 bw73 = this.f;
            if (bw73 != null) {
                tt72 = bw73.e;
            } else {
                tt72 = null;
            }
            if (tt72 != null) {
                long parseId = ContentUris.parseId(uri3);
                x2b.a aVar2 = new x2b.a();
                aVar2.f6623a = 0;
                aVar2.b = 0;
                aVar2.f = new s7a(parseId, contentValues3, tt72) { // from class: com.oplus.aiunit.vision.xaj

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ ContentValues f12035a;
                    public final /* synthetic */ tt7 b;
                    public final /* synthetic */ long c;

                    {
                        this.f12035a = r3;
                        this.b = r4;
                        this.c = r1;
                    }

                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj2) {
                        Void r5 = (Void) obj2;
                        ContentValues contentValues4 = this.f12035a;
                        Intrinsics.checkNotNullParameter(contentValues4, "$contentValues");
                        tt7 tt74 = this.b;
                        contentValues4.put("_data", tt74.f());
                        contentValues4.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(this.c));
                        contentValues4.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt74.t()));
                        contentValues4.put("bucket_id", a.c(tt74));
                        contentValues4.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.g(tt74));
                        contentValues4.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, a.q(tt74.f()));
                        contentValues4.put("relative_path", a.t(tt74.f(), true));
                        contentValues4.put("sync_status", (Integer) 1);
                        return contentValues4;
                    }
                };
                new x2b(aVar2).a();
                kg8.c(str8, 3, new dbj(uri3, parseId, tt72));
            }
            qwb n = fwb.n(uri3);
            if (n == null) {
                bitmap = null;
                kg8.o(str8, "mediaItem is null. decode failed. black flash may happen in photo page.", null);
            } else {
                sxi b2 = txi.b(n);
                if (b2 == null) {
                    kg8.o(str8, "resourceKey is null. decode failed. black flash may happen in photo page.", null);
                    bitmap = null;
                } else {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = null;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(dka.class);
                    } else {
                        autoCloseable = null;
                    }
                    dka dka = (dka) autoCloseable;
                    if (dka != null) {
                        try {
                            rxi rxi = new rxi(0, 0, 0, null, null, null, 63);
                            rxi.f9686a = m6m.b();
                            yu2.f fVar = yu2.f.b;
                            Intrinsics.checkNotNullParameter(fVar, "<set-?>");
                            rxi.g = fVar;
                            pxa<Bitmap> I = dka.I(b2, rxi, null, null);
                            if (I != null) {
                                objectRef.element = I.f8733a;
                                kg8.c(str8, 3, new ebj(objectRef));
                            }
                            Unit unit = Unit.INSTANCE;
                            th = null;
                        } catch (Throwable th11) {
                            try {
                                throw th11;
                            } finally {
                                AutoCloseableKt.closeFinally(dka, th11);
                            }
                        }
                    }
                    kg8.c(str8, 3, new fbj(currentTimeMillis2));
                    bitmap = (Bitmap) objectRef.element;
                }
            }
            bw7 bw74 = this.f;
            if (bw74 != null) {
                str9 = bw74.b();
            } else {
                str9 = null;
            }
            if (str9 != null) {
                str13 = str9;
            }
            return new eme<>(0, str4, new f4j(str13, uri3, bitmap));
        }
    }

    public void b(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
    }

    public void c(Uri uri, tt7 tt7, ContentValues contentValues, ContentValues contentValues2) {
        long j;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(tt7, "tempFile");
        Intrinsics.checkNotNullParameter(contentValues, "originContentValues");
        Intrinsics.checkNotNullParameter(contentValues2, "targetContentValues");
        Long asLong = contentValues.getAsLong("tagflags");
        if (asLong == null) {
            j = 0;
        } else {
            j = asLong.longValue();
        }
        long j2 = j & -568815637;
        IHdrMetadataPack iHdrMetadataPack = this.f5006a.f;
        if (iHdrMetadataPack != null) {
            j2 |= iHdrMetadataPack.getHdrType().getTagFlag();
        }
        contentValues2.put("tagflags", Long.valueOf(j2));
    }
}
