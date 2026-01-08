package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.zhk;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$plurals;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.model.SharedAlbumSingleLiveData;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineViewModel.kt */
/* loaded from: classes10.dex */
public final class bhk implements soa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SharedAlbumTimelineViewModel f2374a;
    public final /* synthetic */ List<tck> b;

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ CloudKitError $cloudKitError;
        final /* synthetic */ CloudIOFile $file;
        final /* synthetic */ SharedAlbumTimelineViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
            super(0);
            this.this$0 = sharedAlbumTimelineViewModel;
            this.$file = cloudIOFile;
            this.$cloudKitError = cloudKitError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("downloadOrigin onIOResult total = ");
            q62.b(this.this$0.q.f13117a, sb, ", fileId: ");
            sb.append(this.$file.getId());
            sb.append(", cloudKitError = ");
            sb.append(this.$cloudKitError);
            return sb.toString();
        }
    }

    /* compiled from: SharedAlbumTimelineViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ CloudIOFile $file;
        final /* synthetic */ double $progress;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(double d, CloudIOFile cloudIOFile) {
            super(0);
            this.$progress = d;
            this.$file = cloudIOFile;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "downloadOrigin onProgress progress = " + this.$progress + ", fileId: " + this.$file.getId();
        }
    }

    public bhk(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, List<tck> list) {
        this.f2374a = sharedAlbumTimelineViewModel;
        this.b = list;
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void a(CloudDataType cloudDataType, List list, List list2) {
        Object obj;
        boolean z;
        Object obj2;
        boolean z2;
        Object obj3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        String str = null;
        k3c.a(new StringBuilder("downloadOrigin batchResult cancel = "), this.f2374a.p, "SharedAlbumTimelineViewModel", null);
        if (!this.f2374a.p) {
            SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.f2374a;
            Iterator<T> it = sharedAlbumTimelineViewModel.q.c.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((CloudKitError) obj).getSubServerErrorCode() == 9409) {
                    z6 = true;
                    continue;
                } else {
                    z6 = false;
                    continue;
                }
                if (z6) {
                    break;
                }
            }
            if (obj != null) {
                z = true;
            } else {
                z = false;
            }
            SharedAlbumSingleLiveData<zhk> sharedAlbumSingleLiveData = sharedAlbumTimelineViewModel.h;
            if (z) {
                String string = sharedAlbumTimelineViewModel.getContext().getString(R$string.shared_album_your_be_removed, sharedAlbumTimelineViewModel.K());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                zhk.i iVar = new zhk.i();
                iVar.a(string);
                Unit unit = Unit.INSTANCE;
                sharedAlbumTimelineViewModel.T(sharedAlbumSingleLiveData, iVar);
            } else {
                Iterator<T> it2 = sharedAlbumTimelineViewModel.q.c.values().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    if (((CloudKitError) obj2).getBizErrorCode() == CloudBizError.NETWORK.getCode()) {
                        z5 = true;
                        continue;
                    } else {
                        z5 = false;
                        continue;
                    }
                    if (z5) {
                        break;
                    }
                }
                if (obj2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    int size = sharedAlbumTimelineViewModel.q.f13117a.size() - sharedAlbumTimelineViewModel.q.b.size();
                    String quantityString = sharedAlbumTimelineViewModel.getContext().getResources().getQuantityString(R$plurals.shared_album_network_error_project_download, size, Integer.valueOf(size));
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    zhk.e eVar = new zhk.e();
                    eVar.d(quantityString);
                    String string2 = sharedAlbumTimelineViewModel.getContext().getString(R$string.shared_album_connect_wlan);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    eVar.c(string2);
                    String string3 = sharedAlbumTimelineViewModel.getContext().getString(com.oplus.gallery.basebiz.R$string.common_cancel);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    eVar.b(string3);
                    sharedAlbumTimelineViewModel.T(sharedAlbumSingleLiveData, eVar);
                } else {
                    sharedAlbumTimelineViewModel.T(sharedAlbumSingleLiveData, new zhk.c(100));
                    int size2 = sharedAlbumTimelineViewModel.q.b.size();
                    int size3 = sharedAlbumTimelineViewModel.q.d.size() + sharedAlbumTimelineViewModel.q.f13117a.size();
                    int size4 = sharedAlbumTimelineViewModel.q.c.size();
                    if (size3 != 0) {
                        if (size4 == 0) {
                            str = size3 == 1 ? sharedAlbumTimelineViewModel.getContext().getString(R$string.shared_album_downloaded_from_shared_album) : sharedAlbumTimelineViewModel.q.d.isEmpty() ^ true ? sharedAlbumTimelineViewModel.getContext().getResources().getQuantityString(R$plurals.shared_album_from_sharing_not_cloud_project_unable_download, size2, Integer.valueOf(size2)) : sharedAlbumTimelineViewModel.getContext().getResources().getQuantityString(R$plurals.shared_album_download_from_sharing, size3, Integer.valueOf(size3));
                        } else {
                            Iterator<T> it3 = sharedAlbumTimelineViewModel.q.c.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = it3.next();
                                if (((CloudKitError) obj3).getSubServerErrorCode() == 9404) {
                                    z4 = true;
                                    continue;
                                } else {
                                    z4 = false;
                                    continue;
                                }
                                if (z4) {
                                    break;
                                }
                            }
                            if (obj3 != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                str = size3 == 1 ? sharedAlbumTimelineViewModel.getContext().getString(R$string.shared_album_album_file_del_no_download) : sharedAlbumTimelineViewModel.q.d.isEmpty() ^ true ? size2 > 0 ? sharedAlbumTimelineViewModel.getContext().getResources().getQuantityString(R$plurals.shared_album_not_on_unable_download, size2, Integer.valueOf(size2)) : sharedAlbumTimelineViewModel.getContext().getString(R$string.shared_album_not_on_cloud_del_unable_download) : size2 > 0 ? sharedAlbumTimelineViewModel.getContext().getResources().getQuantityString(R$plurals.shared_album_download_from_sharing_file_del, size2, Integer.valueOf(size2)) : sharedAlbumTimelineViewModel.getContext().getString(R$string.shared_album_album_file_del_download);
                            } else if (size4 > 0) {
                                str = sharedAlbumTimelineViewModel.getContext().getString(R$string.shared_album_server_error_download_fail);
                            }
                        }
                    }
                    if (str != null) {
                        sharedAlbumTimelineViewModel.T(sharedAlbumTimelineViewModel.j, str);
                    }
                }
            }
            this.f2374a.I();
            SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.f2374a;
            sharedAlbumTimelineViewModel2.T(sharedAlbumTimelineViewModel2.r, Boolean.TRUE);
            this.f2374a.o = false;
        }
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void b(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
        SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.f2374a;
        kg8.c("SharedAlbumTimelineViewModel", 3, new a(sharedAlbumTimelineViewModel, cloudIOFile, cloudKitError));
        if (cloudKitError.getBizErrorCode() != CloudBizError.MANUAL_STOP.getCode()) {
            sharedAlbumTimelineViewModel.t.put(Long.valueOf(cloudIOFile.getId()), Double.valueOf(100.0d / ((double) this.b.size())));
            sharedAlbumTimelineViewModel.T(sharedAlbumTimelineViewModel.h, new zhk.c(SharedAlbumTimelineViewModel.C(sharedAlbumTimelineViewModel)));
        }
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
        kg8.c("SharedAlbumTimelineViewModel", 3, new b(d, cloudIOFile));
        SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.f2374a;
        sharedAlbumTimelineViewModel.t.put(Long.valueOf(cloudIOFile.getId()), Double.valueOf((d * ((double) 100)) / ((double) this.b.size())));
        sharedAlbumTimelineViewModel.T(sharedAlbumTimelineViewModel.h, new zhk.c(SharedAlbumTimelineViewModel.C(sharedAlbumTimelineViewModel)));
    }
}
