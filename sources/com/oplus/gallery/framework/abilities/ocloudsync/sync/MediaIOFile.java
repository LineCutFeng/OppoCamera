package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import android.net.Uri;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.cu5;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o6n;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.q62;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.t4m;
import com.oplus.aiunit.vision.u4m;
import com.oplus.aiunit.vision.us5;
import com.oplus.aiunit.vision.xr4;
import com.oplus.cloudkitlib.base.CloudTypeIOFile;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.framework.abilities.ocloudsync.file.CloudThumbInfo$FormatType;
import com.oplus.gallery.framework.abilities.ocloudsync.file.CloudThumbInfo$QualityType;
import com.platform.usercenter.tools.algorithm.MD5Util;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: MediaIOFile.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\fB\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/sync/MediaIOFile;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/cloudkitlib/base/CloudTypeIOFile;", "fileParam", "Ljava/lang/Object;", "getFileParam", "()Ljava/lang/Object;", "Lcom/heytap/cloudkit/libsync/service/CloudIOFile;", BusinessConstants.AI_RECALL_RESOURCE_FILE, "<init>", "(Lcom/heytap/cloudkit/libsync/service/CloudIOFile;Ljava/lang/Object;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MediaIOFile<T> extends CloudTypeIOFile {
    public static final a Companion = new a();
    public static final String TAG = "MediaIOFile";
    private final T fileParam;

    /* compiled from: MediaIOFile.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* compiled from: MediaIOFile.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0803a extends Lambda implements Function0<String> {
            final /* synthetic */ String $fileMD5;
            final /* synthetic */ String $filePath;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0803a(String str, String str2) {
                super(0);
                this.$filePath = str;
                this.$fileMD5 = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("createDownloadFile params error ");
                xr4.c(que.b, this.$filePath, sb, " , ");
                sb.append(this.$fileMD5);
                return sb.toString();
            }
        }

        /* compiled from: MediaIOFile.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ String $fileMD5;
            final /* synthetic */ String $filePath;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, String str2) {
                super(0);
                this.$filePath = str;
                this.$fileMD5 = str2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("createUploadFile params error ");
                xr4.c(que.b, this.$filePath, sb, " , ");
                return q15.a(sb, this.$fileMD5, ' ');
            }
        }

        /* compiled from: MediaIOFile.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ String $filePath;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(0);
                this.$filePath = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return q62.a(que.b, this.$filePath, new StringBuilder("createUploadFile params error fileUri is null "));
            }
        }

        @JvmStatic
        public static MediaIOFile a(us5 us5) {
            boolean z;
            String str;
            t4m t4m;
            Intrinsics.checkNotNullParameter(us5, "downloadFileInfo");
            String str2 = us5.b;
            String str3 = us5.e;
            if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                kg8.P(MediaIOFile.TAG, null, new C0803a(str2, str3), 2);
                return null;
            }
            CloudIOFile createDownloadFile = CloudIOFile.createDownloadFile(c(str2, str3, us5.f10956a.isOrigin()), "albumMetadata", "albumMetadata", str3, us5.d, str2);
            createDownloadFile.setFileSize(us5.c);
            if (us5.g == 3) {
                z = true;
            } else {
                z = false;
            }
            cu5 cu5 = us5.h;
            int i = us5.m;
            int i2 = us5.l;
            if (!z || us5.f10956a != DownloadSpec.THUMB) {
                DownloadSpec downloadSpec = us5.f10956a;
                if (downloadSpec != DownloadSpec.ORIGIN) {
                    t4m = u4m.a(i2, i, downloadSpec);
                } else {
                    t4m = null;
                }
                if (t4m != null) {
                    int i3 = t4m.f10213a;
                    cu5.f2991a = i3;
                    int i4 = t4m.b;
                    cu5.b = i4;
                    CloudThumbInfo$QualityType cloudThumbInfo$QualityType = CloudThumbInfo$QualityType.Q_90;
                    CloudThumbInfo$FormatType cloudThumbInfo$FormatType = CloudThumbInfo$FormatType.JPG;
                    Intrinsics.checkNotNullParameter(cloudThumbInfo$QualityType, "qualityType");
                    Intrinsics.checkNotNullParameter(cloudThumbInfo$FormatType, "formatType");
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    str = gg8.b(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), cloudThumbInfo$QualityType.getQualityType(), cloudThumbInfo$FormatType.getFormatType()}, 4, "image/resize,w_%s,h_%s/quality,%s/format,%s", "format(...)");
                } else {
                    str = null;
                }
            } else {
                t4m a2 = u4m.a(i2, i, DownloadSpec.COMPRESSED);
                int i5 = a2.f10213a;
                cu5.f2991a = i5;
                int i6 = a2.b;
                cu5.b = i6;
                CloudThumbInfo$QualityType cloudThumbInfo$QualityType2 = CloudThumbInfo$QualityType.Q_90;
                CloudThumbInfo$FormatType cloudThumbInfo$FormatType2 = CloudThumbInfo$FormatType.JPG;
                Intrinsics.checkNotNullParameter(cloudThumbInfo$QualityType2, "qualityType");
                Intrinsics.checkNotNullParameter(cloudThumbInfo$FormatType2, "formatType");
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                str = gg8.b(new Object[]{Integer.valueOf(i5), Integer.valueOf(i6), cloudThumbInfo$QualityType2.getQualityType(), cloudThumbInfo$FormatType2.getFormatType()}, 4, "video/resize,w_%s,h_%s/quality,%s/format,%s", "format(...)");
            }
            if (str != null) {
                createDownloadFile.setCloudThumbInfo(str);
            }
            kg8.e(MediaIOFile.TAG, "createDownloadFile: cloudThumbInfo=" + createDownloadFile.getCloudThumbInfo(), null);
            Intrinsics.checkNotNull(createDownloadFile);
            return new MediaIOFile(createDownloadFile, us5);
        }

        @JvmStatic
        public static MediaIOFile b(o6n o6n) {
            String str;
            Intrinsics.checkNotNullParameter(o6n, "uploadFileInfo");
            com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar = o6n.f7912a;
            String str2 = aVar.F;
            String str3 = aVar.s;
            if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                kg8.P(MediaIOFile.TAG, null, new b(str2, str3), 2);
                return null;
            }
            String c2 = c(str2, str3, true);
            Uri uri = o6n.b;
            if (uri == null) {
                kg8.P(MediaIOFile.TAG, null, new c(str2), 2);
                str = new File(str2).toURI().toString();
            } else {
                str = String.valueOf(uri);
            }
            Intrinsics.checkNotNull(str);
            CloudIOFile createUploadFile = CloudIOFile.createUploadFile("albumMetadata", "albumMetadata", str, str3);
            createUploadFile.setFilePath(str2);
            createUploadFile.setFileSize(o6n.f7912a.x);
            createUploadFile.setRecordId(c2);
            Intrinsics.checkNotNull(createUploadFile);
            return new MediaIOFile(createUploadFile, o6n);
        }

        @JvmStatic
        public static String c(String str, String str2, boolean z) {
            String md5Hex = MD5Util.md5Hex(str + str2 + z);
            Intrinsics.checkNotNullExpressionValue(md5Hex, "md5Hex(...)");
            return md5Hex;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MediaIOFile(CloudIOFile cloudIOFile, T t) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        this.fileParam = t;
        set(cloudIOFile);
    }

    @JvmStatic
    public static final MediaIOFile<us5> createDownloadFile(us5 us5) {
        Companion.getClass();
        return a.a(us5);
    }

    @JvmStatic
    public static final MediaIOFile<o6n> createUploadFile(o6n o6n) {
        Companion.getClass();
        return a.b(o6n);
    }

    @JvmStatic
    public static final String getTransferFileRecordId(String str, String str2, boolean z) {
        Companion.getClass();
        return a.c(str, str2, z);
    }

    public final T getFileParam() {
        return this.fileParam;
    }
}
