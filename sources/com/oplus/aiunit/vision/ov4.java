package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.bv4;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExtKt;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CopyResourceFileToDataDirTask.kt */
@SourceDebugExtension({"SMAP\nCopyResourceFileToDataDirTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyResourceFileToDataDirTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/parametric/CopyResourceFileToDataDirTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,356:1\n1#2:357\n46#3,3:358\n46#3,3:361\n46#3,3:364\n*S KotlinDebug\n*F\n+ 1 CopyResourceFileToDataDirTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/parametric/CopyResourceFileToDataDirTask\n*L\n181#1:358,3\n212#1:361,3\n243#1:364,3\n*E\n"})
/* loaded from: classes10.dex */
public final class ov4 extends jv1 {
    public final String b = "CopyOriginalFileToDataDirTask";
    public final lse c = new lse((String) null, (String) null, (String) null, (String) null, 31);

    /* compiled from: CopyResourceFileToDataDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ lse $oldParametricDataEntity;
        final /* synthetic */ ContentValues $originContentValues;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(lse lse, ContentValues contentValues) {
            super(0);
            this.$oldParametricDataEntity = lse;
            this.$originContentValues = contentValues;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] oldParametricDataEntity=" + this.$oldParametricDataEntity + ", originContentValues=" + this.$originContentValues;
        }
    }

    /* compiled from: CopyResourceFileToDataDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ov4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ov4 ov4) {
            super(0);
            this.this$0 = ov4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] newParametricDataEntity=" + this.this$0.c;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    public static String c(Context context, String str, Uri uri, tt7 tt7) {
        boolean z;
        boolean z2 = false;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.u("CopyOriginalFileToDataDirTask", null, new lv4(str), 2);
            return null;
        }
        boolean z3 = StorageLimitHelper.f14066a;
        if (!TextUtils.isEmpty(str)) {
            z2 = StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, new tt7(str).t());
        }
        if (z2) {
            bv4.a aVar = new bv4.a();
            aVar.f2540a = new tt7(str);
            aVar.c = tt7;
            aVar.e = uri;
            aVar.b = Boolean.FALSE;
            aVar.g = true;
            bw7 h = ut7.j().h(context, new bv4(aVar));
            kg8.i("CopyOriginalFileToDataDirTask", new mv4(h), 2);
            if (h == null || !h.f2552a) {
                return null;
            }
            return h.b();
        }
        kg8.o("CopyOriginalFileToDataDirTask", "copyFileToDataDir, space not available, return", null);
        throw new SaveTaskException(1, "space not available!");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        ContentValues contentValues;
        String asString;
        Uri uri;
        int i;
        boolean z;
        lse lse;
        boolean z2;
        lse lse2;
        String str;
        String str2;
        Object obj;
        tt7 tt7;
        String str3;
        String k;
        FileExtendedContainer fileExtendedContainer;
        FileDescriptor fileDescriptor;
        Throwable th;
        byte[] bArr;
        UltraHdrInfo ultraHdrInfo;
        String str4;
        laj laj = this.f6060a;
        Context context = (Context) laj.a("KEY_CONTEXT", "CopyOriginalFileToDataDirTask");
        if (context != null && (contentValues = (ContentValues) laj.a("KEY_ORIGIN_CONTENT_VALUES", "CopyOriginalFileToDataDirTask")) != null && (asString = contentValues.getAsString("_data")) != null) {
            b65 b65 = (b65) laj.a("KEY_DATA_SOURCE", "CopyOriginalFileToDataDirTask");
            if (b65 != null) {
                uri = b65.f2226a;
            } else {
                uri = null;
            }
            ColorSpace colorSpace = (ColorSpace) laj.a("KEY_COLOR_SPACE", "CopyOriginalFileToDataDirTask");
            Integer num = (Integer) laj.a("KEY_QUALITY", "CopyOriginalFileToDataDirTask");
            if (num != null) {
                i = num.intValue();
            } else {
                i = 100;
            }
            Bitmap bitmap = (Bitmap) laj.a("KEY_CONTENT_EDIT_BITMAP", "CopyOriginalFileToDataDirTask");
            if ((contentValues.getAsLong("tagflags").longValue() & 16777216) == 16777216) {
                z = true;
            } else {
                z = false;
            }
            if (!z || uri == null) {
                lse = null;
            } else {
                wse.f11839a.getClass();
                lse = wse.j(uri);
            }
            String str5 = (String) laj.a("key_slow_motion_video_frame_file_path", "CopyOriginalFileToDataDirTask");
            kg8.i("CopyOriginalFileToDataDirTask", new a(lse, contentValues), 2);
            if (lse == null || !lse.f()) {
                z2 = false;
            } else {
                z2 = true;
            }
            lse lse3 = this.c;
            if (z2) {
                if (lse != null) {
                    str4 = lse.b;
                } else {
                    str4 = null;
                }
                kg8.i("CopyOriginalFileToDataDirTask", new nv4(str4), 2);
                lse3.b = str4;
                str = "KEY_CONTENT_EDIT_BITMAP";
                lse2 = lse;
                str2 = str5;
            } else {
                StringBuilder sb = new StringBuilder("origin_");
                str2 = str5;
                sb.append(System.currentTimeMillis());
                String sb2 = sb.toString();
                String substring = asString.substring(StringsKt__StringsKt.lastIndexOf$default(asString, ".", 0, false, 6, (Object) null), asString.length());
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                str = "KEY_CONTENT_EDIT_BITMAP";
                lse2 = lse;
                String c = c(context, asString, uri, new tt7(new tt7(context.getFilesDir().getAbsolutePath(), "edit/parametric/files").b, eq.a(sb2, substring)));
                if (c != null) {
                    lse3.b = com.oplus.gallery.standard_lib.file.utils.a.l(c);
                }
            }
            if (bitmap == null) {
                kg8.K("CopyOriginalFileToDataDirTask", "getOrLog: [saveContentEditFileToProjectDir] contentBitmap is null.", null);
            }
            if (bitmap != null) {
                kg8.c("CopyOriginalFileToDataDirTask", 3, new sv4(bitmap));
                boolean z3 = StorageLimitHelper.f14066a;
                if (StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, (long) bitmap.getAllocationByteCount())) {
                    tt7 tt72 = new tt7(new tt7(context.getFilesDir().getAbsolutePath(), "edit/parametric/files").b, "content_edit_" + System.currentTimeMillis() + ".jpg");
                    String asString2 = contentValues.getAsString("mime_type");
                    rba rba = (rba) laj.a("KEY_HDR_IMAGE_CONTENT_FOR_CONTENT_EDIT", "CopyOriginalFileToDataDirTask");
                    if (rba != null && h01.c() && rba.getMetadata().getHdrType() == HdrImageType.UHDR) {
                        Object metadata = rba.getMetadata().getMetadata();
                        if (metadata instanceof UltraHdrInfo) {
                            ultraHdrInfo = (UltraHdrInfo) metadata;
                        } else {
                            ultraHdrInfo = null;
                        }
                        if (ultraHdrInfo != null) {
                            bitmap.setGainmap(com.oplus.gallery.addon.graphics.a.d(rba.f(), ultraHdrInfo));
                            kg8.c("CopyOriginalFileToDataDirTask", 5, new rv4(rba));
                        }
                    }
                    k52.d(bitmap, asString2, colorSpace, i, tt72);
                    if (tt72.e()) {
                        lse3.g(com.oplus.gallery.standard_lib.file.utils.a.l(tt72.f()));
                    }
                    GalleryFileProvider.a aVar = GalleryFileProvider.Companion;
                    String f = tt72.f();
                    aVar.getClass();
                    Uri f2 = GalleryFileProvider.a.f(context, f);
                    if (f2 == null) {
                        kg8.K("CopyOriginalFileToDataDirTask", "getOrLog: [processLHDR] content uri is null is null.", null);
                        f2 = null;
                    }
                    if (f2 != null) {
                        if (rba != null && rba.getMetadata().getHdrType() == HdrImageType.LHDR) {
                            ihe ihe = ihe.f5501a;
                            Bitmap f3 = rba.f();
                            ihe.getClass();
                            byte[] a2 = ihe.a(f3);
                            if (a2 != null) {
                                fileExtendedContainer = new FileExtendedContainer();
                                try {
                                    fileExtendedContainer.setDataSource(context, f2, OpenFileMode.MODE_READ_AND_WRITE);
                                    FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
                                    if (editor == null) {
                                        kg8.K("CopyOriginalFileToDataDirTask", "getOrLog: [processLHDR] container editor is null is null.", null);
                                        editor = null;
                                    }
                                    if (editor != null) {
                                        FileExtendedContainer.Editor.addExtensionData$default(editor, "local.hdr.linear.mask", a2, 0, 4, null);
                                        Object metadata2 = rba.getMetadata().getMetadata();
                                        if (metadata2 instanceof byte[]) {
                                            bArr = (byte[]) metadata2;
                                        } else {
                                            bArr = null;
                                        }
                                        if (bArr != null) {
                                            FileExtendedContainer.Editor.addExtensionData$default(editor, "local.hdr.meta.data", bArr, 0, 4, null);
                                            editor.setTag(FileExtendedContainerExtKt.FILE_EXTENDED_CONTAINER_TAG);
                                            editor.commit();
                                        } else {
                                            kg8.P("CopyOriginalFileToDataDirTask", null, pv4.INSTANCE, 2);
                                            th = null;
                                            Unit unit = Unit.INSTANCE;
                                        }
                                    }
                                    th = null;
                                    Unit unit = Unit.INSTANCE;
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                        }
                        if (rba != null) {
                            Ref.LongRef longRef = new Ref.LongRef();
                            if (rba.getMetadata().getHdrType() == HdrImageType.LHDR) {
                                longRef.element |= 262144;
                            }
                            if (rba.getMetadata().getHdrType() == HdrImageType.UHDR) {
                                longRef.element |= 2097152;
                            }
                            try {
                                fileExtendedContainer = context.getContentResolver().openFileDescriptor(f2, OpenFileMode.MODE_READ_AND_WRITE.getMode());
                            } catch (FileNotFoundException e) {
                                kg8.K("CopyOriginalFileToDataDirTask", "getFileDescriptorSafely, open fd fail:" + e.getMessage(), null);
                                fileExtendedContainer = null;
                            }
                            try {
                                b.c cVar = new b.c();
                                kg8.c("CopyOriginalFileToDataDirTask", 3, new qv4(longRef));
                                cVar.F = "Oplus_" + longRef.element;
                                if (fileExtendedContainer != null) {
                                    fileDescriptor = fileExtendedContainer.getFileDescriptor();
                                } else {
                                    fileDescriptor = null;
                                }
                                com.oplus.gallery.foundation.exif.raw.b.D(fileDescriptor, cVar);
                                Unit unit2 = Unit.INSTANCE;
                                th = null;
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                    }
                } else {
                    kg8.K("CopyOriginalFileToDataDirTask", "[saveContentEditFileToProjectDir] space not available!", null);
                    throw new SaveTaskException(1, "space not available!");
                }
            }
            if (str2 == null) {
                obj = null;
            } else {
                if (lse2 == null || (str3 = lse2.e) == null || (k = com.oplus.gallery.standard_lib.file.utils.a.k(str3)) == null) {
                    tt7 = new tt7(new tt7(context.getFilesDir().getAbsolutePath(), "edit/parametric/files").b, "origin_res_" + System.currentTimeMillis());
                } else {
                    tt7 = new tt7(k);
                }
                if (!tt7.e() && !tt7.w()) {
                    kg8.l("CopyOriginalFileToDataDirTask", 3, "copySlowMotionFile, create dir, failed!", null);
                }
                tt7 tt73 = new tt7(tt7.b, "slow_frame.mp4");
                if (!tt73.e()) {
                    c(context, str2, null, tt73);
                    obj = null;
                } else {
                    obj = null;
                }
                lse3.e = com.oplus.gallery.standard_lib.file.utils.a.l(tt7.f());
            }
            w52.r(bitmap);
            b().b().put(str, obj);
            ArrayMap<String, Object> b2 = b().b();
            kg8.c("CopyOriginalFileToDataDirTask", 5, new b(this));
            b2.put("KEY_TARGET_PARAMETRIC_DATA", lse3);
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
