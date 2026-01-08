package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.cloudkitlib.metadata.BackupDataResult;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SyncResult.kt */
/* loaded from: classes7.dex */
public final class lnl {

    /* renamed from: a  reason: collision with root package name */
    public anm f6847a;
    public boolean b;
    public int c;
    public Integer d;
    public final BackupDataResult<?> e;
    public final mii<?> f;
    public final CloudKitError g;
    public final int h;

    /* compiled from: SyncResult.kt */
    /* loaded from: classes7.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6848a;

        static {
            int[] iArr = new int[CloudBizError.values().length];
            try {
                iArr[CloudBizError.MANUAL_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudBizError.NO_FIND_LOCAL_FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CloudBizError.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CloudBizError.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CloudBizError.NO_LOCAL_SPACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CloudBizError.SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CloudBizError.LIMIT_STOP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CloudBizError.SERVER_SHUTDOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f6848a = iArr;
        }
    }

    public lnl(boolean z, int i) {
        this.f6847a = new anm();
        this.b = z;
        this.c = i;
    }

    public final int a(CloudKitError cloudKitError) {
        int i;
        CloudBizError byCode = CloudBizError.getByCode(cloudKitError.getBizErrorCode());
        if (byCode == null) {
            i = -1;
        } else {
            i = a.f6848a[byCode.ordinal()];
        }
        switch (i) {
            case 1:
            case 2:
            case 6:
                return 0;
            case 3:
                int subServerErrorCode = cloudKitError.getSubServerErrorCode();
                if (!(subServerErrorCode == 403 || subServerErrorCode == 406)) {
                    if (subServerErrorCode == 410) {
                        return 1011;
                    }
                    if (subServerErrorCode == 423) {
                        return 1006;
                    }
                    if (subServerErrorCode != 429) {
                        if (subServerErrorCode != 9403) {
                            if (subServerErrorCode == 9530) {
                                return 1003;
                            }
                            switch (subServerErrorCode) {
                                case 100000:
                                case 100001:
                                case 100002:
                                    break;
                                case CloudHttpStatusCode.BizFocusServerCode.HTTP_CLIENT_NOT_LOGIN_IN:
                                    return 108;
                                default:
                                    return 1010;
                            }
                        }
                    }
                    return 1005;
                }
                return 1002;
            case 4:
                if (NetworkMonitor.d) {
                    return 1001;
                }
                return 109;
            case 5:
                return 1004;
            case 7:
                int i2 = this.h;
                if (i2 < 101 || i2 > 111) {
                    return 101;
                }
                return i2;
            case 8:
                return 1009;
            default:
                return 1;
        }
    }

    public final int b() {
        int i;
        int i2 = this.c;
        if (i2 != 1) {
            return i2;
        }
        CloudKitError cloudKitError = this.g;
        if (cloudKitError == null) {
            return 1;
        }
        if (cloudKitError.getSubServerErrorCode() != 0) {
            i = cloudKitError.getSubServerErrorCode();
        } else {
            i = cloudKitError.getInnerErrorCode();
        }
        return i;
    }

    public final String toString() {
        return "SyncResult[isSuccess=" + this.b + ",resultCode=" + this.c + ",backupDataResult=" + this.e + ",error=" + this.g + ']';
    }

    public lnl(CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        this.f6847a = new anm();
        this.g = cloudKitError;
        int a2 = a(cloudKitError);
        this.c = a2;
        this.b = a2 == 0;
    }

    public lnl(CloudKitError cloudKitError, int i) {
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        this.f6847a = new anm();
        this.g = cloudKitError;
        this.h = i;
        int a2 = a(cloudKitError);
        this.c = a2;
        this.b = a2 == 0;
    }

    public lnl(List<? extends ag3<?>> list) {
        Intrinsics.checkNotNullParameter(list, "errorList");
        this.f6847a = new anm();
        Iterator<? extends ag3<?>> it = list.iterator();
        q05 q05 = null;
        while (it.hasNext()) {
            ag3 ag3 = (ag3) it.next();
            if (ag3.b.f8766a.getBizErrorCode() != CloudBizError.NO_FIND_LOCAL_FILE.getCode()) {
                q05 q052 = ag3.b;
                if (q052.f8766a.getInnerErrorCode() == CloudKitError.STOP_DOWNLOAD_LIMIT.getInnerErrorCode() || q052.f8766a.getInnerErrorCode() == CloudKitError.STOP_UPLOAD_LIMIT.getInnerErrorCode()) {
                    q05 = q052;
                    break;
                } else if (q05 == null) {
                    q05 = q052;
                }
            }
        }
        boolean z = true;
        if (q05 == null) {
            this.c = 0;
            this.b = true;
            return;
        }
        CloudKitError cloudKitError = q05.f8766a;
        this.g = cloudKitError;
        this.h = q05.b;
        int a2 = a(cloudKitError);
        this.c = a2;
        this.b = a2 != 0 ? false : z;
    }

    public lnl(BackupDataResult<?> backupDataResult) {
        Intrinsics.checkNotNullParameter(backupDataResult, "backupData");
        this.f6847a = new anm();
        this.b = true;
        this.c = 0;
        this.e = backupDataResult;
    }

    public lnl(mii<?> mii) {
        Intrinsics.checkNotNullParameter(mii, "recoveryData");
        this.f6847a = new anm();
        this.b = true;
        this.c = 0;
        this.f = mii;
    }
}
