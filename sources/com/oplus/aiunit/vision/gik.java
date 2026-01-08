package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.net.UriKt;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* compiled from: SharedFileIOManager.kt */
/* loaded from: classes11.dex */
public final class gik implements soa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ soa f4596a;
    public final /* synthetic */ zs5 b;

    public gik(soa soa, zs5 zs5) {
        this.f4596a = soa;
        this.b = zs5;
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void a(CloudDataType cloudDataType, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        this.f4596a.a(cloudDataType, list, list2);
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void b(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        boolean z;
        boolean z2;
        String str;
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
        kg8.e("SharedFileIOManager", "downloadSharedOriginFiles onIOResult error = " + cloudKitError, null);
        uck uck = (uck) ydb.c(cloudIOFile.getExtra(), uck.class);
        if (uck != null) {
            String str2 = uck.f10756a;
            boolean z3 = true;
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                boolean isSuccess = cloudKitError.isSuccess();
                zs5 zs5 = this.b;
                if (isSuccess) {
                    String cacheUri = cloudIOFile.getCacheUri();
                    if (cacheUri == null || cacheUri.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        zs5.b.add(str2);
                        Uri parse = Uri.parse(cloudIOFile.getCacheUri());
                        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                        String absolutePath = UriKt.toFile(parse).getAbsolutePath();
                        String str3 = jik.f5913a;
                        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
                        String filePath = cloudIOFile.getFilePath();
                        if (filePath == null) {
                            str = "";
                        } else {
                            String str4 = jik.f5913a;
                            if (!pv7.s(str4)) {
                                kg8.o("SharedFilePathUtil", "getSavePath ensureMakeDirectory failed", null);
                                str = null;
                            } else {
                                String str5 = null;
                                for (int i = 0; i < 10; i++) {
                                    StringBuilder a2 = wdo.a(str4);
                                    a2.append(tt7.c);
                                    a2.append("Shared_");
                                    a2.append(cloudIOFile.getMd5());
                                    a2.append('_');
                                    a2.append(System.currentTimeMillis());
                                    a2.append('_');
                                    a2.append(i);
                                    a2.append(FilenameUtils.EXTENSION_SEPARATOR);
                                    a2.append(a.p(filePath));
                                    str5 = a2.toString();
                                    if (!d61.c(str5)) {
                                        break;
                                    }
                                }
                                str = str5;
                                if (str == null) {
                                    kg8.o("SharedFilePathUtil", "createOriginalSavePath fail!", null);
                                }
                            }
                        }
                        if (!(str == null || str.length() == 0)) {
                            z3 = false;
                        }
                        if (!z3) {
                            char c = pv7.f8702a;
                            if (!TextUtils.isEmpty(absolutePath) && !TextUtils.isEmpty(str)) {
                                tt7 tt7 = new tt7(absolutePath);
                                if (pv7.g(new tt7(absolutePath), new tt7(str)) && !tt7.d()) {
                                    kg8.K("FileOperationUtils", "moveFile, delete srcFile fail! srcFile = " + tt7, null);
                                }
                            }
                            e01.f().p(new String[]{str});
                            Context context = zt4.f13129a;
                            if (context == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context = null;
                            }
                            context.getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.gallery/shared_media"), null);
                        }
                        this.f4596a.b(cloudIOFile, cloudDataType, cloudKitError);
                        return;
                    }
                }
                if (cloudKitError.getBizErrorCode() != CloudBizError.MANUAL_STOP.getCode()) {
                    zs5.c.put(str2, cloudKitError);
                }
                this.f4596a.b(cloudIOFile, cloudDataType, cloudKitError);
                return;
            }
        }
        kg8.o("SharedFileIOManager", "downloadSharedOriginFiles onIOResult itemId is null , extra = " + cloudIOFile.getExtra(), null);
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
        this.f4596a.onProgress(cloudIOFile, cloudDataType, d);
    }
}
