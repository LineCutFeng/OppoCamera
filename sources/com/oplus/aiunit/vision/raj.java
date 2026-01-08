package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SaveExifTask.kt */
@SourceDebugExtension({"SMAP\nSaveExifTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveExifTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveExifTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
/* loaded from: classes10.dex */
public final class raj extends jv1 {
    public final String b = "SaveExifTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public raj(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    /* JADX WARNING: Removed duplicated region for block: B:115:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0282  */
    /* JADX WARNING: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0131  */
    @Override // com.oplus.aiunit.vision.jv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
        // Method dump skipped, instructions count: 650
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.raj.a():void");
    }

    public final ParcelFileDescriptor c(Context context, Uri uri, String str) {
        try {
            return context.getContentResolver().openFileDescriptor(uri, str);
        } catch (FileNotFoundException e) {
            kg8.K("SaveExifTask", "getFileDescriptorSafely, open fd fail:" + e.getMessage(), null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
