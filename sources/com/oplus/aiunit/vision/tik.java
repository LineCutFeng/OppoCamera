package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import androidx.media.MediaBrowserServiceCompat;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedMediaUploadFailedTipOperation.kt */
/* loaded from: classes8.dex */
public final class tik extends gxc<Unit> {
    public nik i;
    public WeakReference<BaseActivity> j = new WeakReference<>(null);
    public boolean k;
    public er4 l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tik(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        qlc qlc;
        fue fue;
        Object obj = this.b.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
        if (obj instanceof qlc) {
            qlc = (qlc) obj;
        } else {
            qlc = null;
        }
        if (qlc == null || (fue = qlc.b) == null) {
            return null;
        }
        return gxc.d(CollectionsKt.arrayListOf(fue));
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "shared_media_upload_failed";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        nik nik;
        Unit unit;
        WeakReference<BaseActivity> weakReference;
        Unit unit2;
        Map<String, Object> map = this.b;
        Object obj = map.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
        if (obj instanceof nik) {
            nik = (nik) obj;
        } else {
            nik = null;
        }
        if (nik != null) {
            this.i = nik;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("SharedMediaUploadFailedTipOperation", "onCheckAndPrepare, mediaItem is invalid", null, "failed_param_no_data", "mediaItem is invalid"), false, 10);
            return false;
        }
        Object obj2 = map.get("activity");
        if (obj2 instanceof WeakReference) {
            weakReference = (WeakReference) obj2;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            this.j = weakReference;
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 != null) {
            return true;
        }
        gxc.m(this, "result_error_no_data", null, wv4.a("SharedMediaUploadFailedTipOperation", "onCheckAndPrepare, BaseActivity is null", null, "failed_param_no_context", null), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        String str;
        Integer num;
        er4 er4 = this.l;
        er4 er42 = null;
        if (er4 != null && er4.f()) {
            kg8.K("SharedMediaUploadFailedTipOperation", "onRun, confirmDialog: center dialog is showing", null);
        }
        BaseActivity baseActivity = this.j.get();
        if (baseActivity != null) {
            er4.a aVar = new er4.a(baseActivity);
            aVar.i(R$string.base_shared_album_upload_failed_title);
            BaseActivity baseActivity2 = this.j.get();
            if (baseActivity2 != null) {
                nik nik = this.i;
                if (nik != null) {
                    num = Integer.valueOf(nik.b0);
                } else {
                    num = null;
                }
                if (num != null && num.intValue() == 2) {
                    str = baseActivity2.getString(R$string.base_shared_album_upload_review_failed);
                } else {
                    boolean z = true;
                    if (num != null && num.intValue() == 3) {
                        this.k = true;
                        str = baseActivity2.getString(R$string.base_shared_album_upload_service_error);
                    } else if (num != null && num.intValue() == 4) {
                        nik nik2 = this.i;
                        if (nik2 == null || nik2.w != 3) {
                            z = false;
                        }
                        if (z) {
                            str = baseActivity2.getString(R$string.base_shared_album_upload_larger_video, a.A(209715200, this.j.get()));
                        } else {
                            str = baseActivity2.getString(R$string.base_shared_album_upload_larger_photo, a.A(52428800, this.j.get()));
                        }
                    } else {
                        str = baseActivity2.getString(R$string.base_shared_album_upload_review_failed);
                    }
                }
            } else {
                str = null;
            }
            aVar.m(str);
            aVar.f(false);
            if (this.k) {
                aVar.f8573a.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) null);
                aVar.p(R$string.common_retry, new sik(this, 0));
            } else {
                aVar.p(R$string.common_ok, null);
            }
            er42 = aVar.a();
            er42.k();
        }
        this.l = er42;
        gxc.m(this, null, null, null, false, 15);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
