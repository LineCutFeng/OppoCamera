package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.util.ArrayMap;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.photoeditor.editingvvm.output.task.SaveTaskException;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveToInternalDirTask.kt */
/* loaded from: classes10.dex */
public class tcj extends jv1 {
    public final String b = "SaveToInternalDirTask";

    /* compiled from: SaveToInternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[run] bitmap = ");
            mqa.a(this.$bitmap, sb, " x ");
            sb.append(this.$bitmap.getHeight());
            return sb.toString();
        }
    }

    /* compiled from: SaveToInternalDirTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[processUhdr] gainBitmap = " + this.$bitmap.getGainmap();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tcj(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        Bitmap c;
        String str;
        int i;
        laj laj = this.f6060a;
        Context context = (Context) laj.a("KEY_CONTEXT", "SaveToInternalDirTask");
        if (context != null && (c = c()) != null) {
            ContentValues contentValues = (ContentValues) laj.a("KEY_ORIGIN_CONTENT_VALUES", "SaveToInternalDirTask");
            String str2 = (String) laj.a("KEY_SAVE_FILE_NAME", "SaveToInternalDirTask");
            if (str2 != null) {
                if (contentValues != null) {
                    str = contentValues.getAsString("mime_type");
                } else {
                    str = null;
                }
                ColorSpace colorSpace = (ColorSpace) laj.a("KEY_COLOR_SPACE", "SaveToInternalDirTask");
                Integer num = (Integer) laj.a("KEY_QUALITY", "SaveToInternalDirTask");
                if (num != null) {
                    i = num.intValue();
                } else {
                    i = 100;
                }
                if (h01.c()) {
                    e(c);
                }
                tt7 b2 = k52.b(context);
                StringBuilder a2 = d61.a(str2, '_');
                a2.append(Thread.currentThread().getId());
                a2.append(d());
                tt7 tt7 = new tt7(b2.b, a2.toString());
                kg8.c("SaveToInternalDirTask", 3, new a(c));
                k52.d(c, str, colorSpace, i, tt7);
                if (tt7.e()) {
                    GalleryFileProvider.Companion.getClass();
                    Uri b3 = GalleryFileProvider.a.b(context, tt7);
                    ArrayMap<String, Object> arrayMap = laj.f6685a;
                    arrayMap.put("KEY_TEMP_FILE_URI", b3);
                    arrayMap.put("KEY_TEMP_FILE", tt7);
                    int allocationByteCount = c.getAllocationByteCount();
                    rba rba = (rba) laj.a("KEY_HDR_IMAGE_CONTENT", "SaveToInternalDirTask");
                    if (rba != null) {
                        allocationByteCount += rba.f().getAllocationByteCount() + rba.getMetadata().size();
                    }
                    boolean f = StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, (long) allocationByteCount);
                    if (!f) {
                        StringBuilder a3 = be8.a("isSpaceAvailable, applySpace=", allocationByteCount, ", bitmap.w=");
                        a3.append(c.getWidth());
                        a3.append(", bitmap.h=");
                        a3.append(c.getHeight());
                        kg8.o("SaveToInternalDirTask", a3.toString(), null);
                    }
                    if (!f) {
                        throw new SaveTaskException(1, "space not available!");
                    }
                    return;
                }
                kg8.o("SaveToInternalDirTask", "saveFile, save temp file fail! return null", null);
                throw new SaveTaskException(3, "save temp file fail!");
            }
        }
    }

    public Bitmap c() {
        return (Bitmap) this.f6060a.a("KEY_EFFECT_BITMAP", "SaveToInternalDirTask");
    }

    public String d() {
        return "";
    }

    @TargetApi(34)
    public void e(Bitmap bitmap) {
        UltraHdrInfo ultraHdrInfo;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        rba rba = (rba) b().a("KEY_HDR_IMAGE_CONTENT", "SaveToInternalDirTask");
        if (rba != null && rba.getMetadata().getHdrType() == HdrImageType.UHDR) {
            Object metadata = rba.getMetadata().getMetadata();
            if (metadata instanceof UltraHdrInfo) {
                ultraHdrInfo = (UltraHdrInfo) metadata;
            } else {
                ultraHdrInfo = null;
            }
            if (ultraHdrInfo != null) {
                bitmap.setGainmap(com.oplus.gallery.addon.graphics.a.d(rba.f(), ultraHdrInfo));
                kg8.c("SaveToInternalDirTask", 5, new b(bitmap));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public String getName() {
        return this.b;
    }
}
