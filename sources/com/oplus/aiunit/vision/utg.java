package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.aiunit.vision.qug;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoSharedMediaProxy.kt */
/* loaded from: classes8.dex */
public final class utg implements lia {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vtg f10974a;

    public utg(vtg vtg) {
        this.f10974a = vtg;
    }

    @Override // com.oplus.aiunit.vision.lia
    public final void a() {
        vtg vtg = this.f10974a;
        int size = vtg.g.d.size() + vtg.g.c.size() + vtg.g.b.size();
        kg8.e("PhotoShareAlbumProxy", "downloadOrigin onIOResult total = " + vtg.g.f13117a.size() + " ,downloadProgress = " + size, null);
        vtg.b(vtg.d, new qug.b(100));
    }

    @Override // com.oplus.aiunit.vision.lia
    public final void b(double d) {
        kg8.e("PhotoShareAlbumProxy", "downloadOrigin onProgress progress = " + d, null);
        qug.b bVar = new qug.b((int) (d * ((double) 100)));
        vtg vtg = this.f10974a;
        vtg.b(vtg.d, bVar);
    }

    @Override // com.oplus.aiunit.vision.lia
    public final void c() {
        boolean z;
        Object obj;
        boolean z2;
        Object obj2;
        boolean z3;
        Object obj3;
        boolean z4;
        boolean z5;
        boolean z6;
        String str = null;
        k3c.a(new StringBuilder("downloadOrigin batchResult cancel = "), this.f10974a.h, "PhotoShareAlbumProxy", null);
        if (!this.f10974a.h) {
            vtg vtg = this.f10974a;
            Iterator<T> it = vtg.g.c.values().iterator();
            while (true) {
                z = false;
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
                z2 = true;
            } else {
                z2 = false;
            }
            MutableLiveData<qug> mutableLiveData = vtg.d;
            Context context = vtg.f11412a;
            if (z2) {
                int i = R$string.base_shared_album_your_be_removed;
                Object[] objArr = new Object[1];
                SharedAlbumResponse a2 = vtg.a();
                if (a2 != null) {
                    str = a2.getAlbumName();
                }
                objArr[0] = str;
                String string = context.getString(i, objArr);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                qug.h hVar = new qug.h();
                Intrinsics.checkNotNullParameter(string, "<set-?>");
                hVar.b = string;
                Unit unit = Unit.INSTANCE;
                vtg.b(mutableLiveData, hVar);
                return;
            }
            Iterator<T> it2 = vtg.g.c.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (((CloudKitError) obj2).getBizErrorCode() == 2) {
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
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                int size = vtg.g.f13117a.size() - vtg.g.b.size();
                String quantityString = context.getResources().getQuantityString(R$plurals.base_shared_album_network_error_project_download, size, Integer.valueOf(size));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                qug.c cVar = new qug.c();
                cVar.c(quantityString);
                String string2 = context.getString(R$string.base_shared_album_connect_wlan);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                cVar.b(string2);
                String string3 = context.getString(R$string.common_cancel);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                cVar.a(string3);
                vtg.b(mutableLiveData, cVar);
                return;
            }
            int size2 = vtg.g.d.size() + vtg.g.f13117a.size();
            int size3 = vtg.g.c.size();
            if (size2 != 0) {
                if (size3 == 0 && size2 == 1) {
                    str = context.getString(R$string.base_shared_album_downloaded_from_shared_album);
                } else {
                    Iterator<T> it3 = vtg.g.c.values().iterator();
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
                        z = true;
                    }
                    if (z) {
                        str = size2 == 1 ? context.getString(R$string.base_shared_album_album_file_del_no_download) : context.getString(R$string.base_shared_album_album_file_del_download);
                    } else if (size3 > 0) {
                        str = context.getString(R$string.base_shared_album_server_error_download_fail);
                    }
                }
            }
            if (str != null) {
                vtg.b(vtg.e, str);
            }
        }
    }
}
