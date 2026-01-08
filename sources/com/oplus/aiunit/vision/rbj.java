package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveImageQualityEnhanceExtendTask.kt */
/* loaded from: classes10.dex */
public final class rbj extends jv1 {
    public final String b = "SaveImageQualityEnhanceExtendTask";

    /* compiled from: SaveImageQualityEnhanceExtendTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $addExtendOk;
        final /* synthetic */ boolean $commitOk;
        final /* synthetic */ boolean $imageQualityEnhanced;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2, boolean z3) {
            super(0);
            this.$imageQualityEnhanced = z;
            this.$addExtendOk = z2;
            this.$commitOk = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run. imageQualityEnhanced: " + this.$imageQualityEnhanced + ", addExtendOk: " + this.$addExtendOk + ",  commitOk: " + this.$commitOk;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rbj(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: byte */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: byte[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        Context context;
        byte b;
        boolean z;
        boolean z2;
        ParcelFileDescriptor parcelFileDescriptor;
        laj laj = this.f6060a;
        Uri uri = (Uri) laj.a("KEY_TEMP_FILE_URI", "SaveImageQualityEnhanceExtendTask");
        if (uri != null && (context = (Context) laj.a("KEY_CONTEXT", "SaveImageQualityEnhanceExtendTask")) != null) {
            Boolean bool = (Boolean) laj.a("key_is_image_quality_enhanced", "SaveImageQualityEnhanceExtendTask");
            if (bool != null) {
                b = bool.booleanValue();
            } else {
                b = 0;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            gta gta = new gta(applicationContext, uri);
            byte[] bArr = {b};
            Intrinsics.checkNotNullParameter("image.quality.enhanced", "key");
            if (!gta.c) {
                gta.c = true;
                try {
                    Result.Companion companion = Result.Companion;
                    parcelFileDescriptor = gta.f4734a.getContentResolver().openFileDescriptor(gta.b, "rw");
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Throwable c = vp1.c(th);
                    if (c != null) {
                        f96.b(kg8.f6299a, "Codec#ImageExtendedDataWriter", new fta(c));
                    }
                    parcelFileDescriptor = null;
                }
                if (parcelFileDescriptor == null) {
                    f96.b(kg8.f6299a, "Codec#ImageExtendedDataWriter", new eta(gta));
                } else {
                    Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0, OsConstants.SEEK_SET);
                    FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
                    fileExtendedContainer.setDataSource(parcelFileDescriptor, OpenFileMode.MODE_READ_AND_WRITE, true);
                    gta.e = fileExtendedContainer.editor();
                    gta.d = fileExtendedContainer;
                }
            }
            FileExtendedContainer.Editor editor = gta.e;
            if (editor != null) {
                z = editor.addExtensionData("image.quality.enhanced", bArr, 1);
            } else {
                z = false;
            }
            FileExtendedContainer.Editor editor2 = gta.e;
            if (editor2 != null) {
                z2 = editor2.commit();
            } else {
                z2 = false;
            }
            gta.c = false;
            FileExtendedContainer fileExtendedContainer2 = gta.d;
            if (fileExtendedContainer2 != null) {
                fileExtendedContainer2.close();
            }
            gta.d = null;
            gta.e = null;
            kg8.c("SaveImageQualityEnhanceExtendTask", 3, new a(b, z, z2));
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
