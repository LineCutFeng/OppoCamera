package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FunctionSwitcherHelper.java */
/* loaded from: classes8.dex */
public final class jd8 {
    public static volatile jd8 b;

    /* renamed from: a  reason: collision with root package name */
    public a f5847a;

    /* compiled from: FunctionSwitcherHelper.java */
    /* loaded from: classes8.dex */
    public interface a {
        void b(ArrayList arrayList, boolean z);
    }

    public final void a() {
        a aVar = this.f5847a;
        if (aVar != null) {
            aVar.b(null, false);
            this.f5847a = null;
        }
    }

    public final void b(String str, a aVar) {
        String str2;
        w48 w48;
        boolean z;
        this.f5847a = aVar;
        String str3 = null;
        if (str != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("groupName", str);
            w48 w482 = new w48(hashMap);
            ArrayList arrayList = hd8.f5027a;
            Intrinsics.checkNotNullParameter(str, "groupName");
            switch (str.hashCode()) {
                case -2000010840:
                    if (str.equals("VideoEditor")) {
                        str3 = "pref_video_editor_function_switch_request_time_key";
                        break;
                    }
                    break;
                case -1878496800:
                    if (str.equals("AiFilter")) {
                        str3 = "pref_ai_filter_function_switch_request_time_key";
                        break;
                    }
                    break;
                case -1538540043:
                    if (str.equals("AiRepair")) {
                        str3 = "pref_ai_repair_function_switch_request_time_key";
                        break;
                    }
                    break;
                case -1061858591:
                    if (str.equals("OCloudSync")) {
                        str3 = "pref_o_cloud_sync_function_switch_request_time_key";
                        break;
                    }
                    break;
                case -821799793:
                    if (str.equals("AiIDPhoto")) {
                        str3 = "pref_ai_id_photo_function_switch_request_time_key";
                        break;
                    }
                    break;
                case 451288283:
                    if (str.equals("EnhanceText")) {
                        str3 = "pref_enhance_text_function_switch_request_time_key";
                        break;
                    }
                    break;
                case 1101553986:
                    if (str.equals("yuv_group_name_value")) {
                        str3 = "pref_yuv_function_switch_request_time_key";
                        break;
                    }
                    break;
                case 1939845654:
                    if (str.equals("media_sync")) {
                        str3 = "pref_media_sync_function_switch_request_time_key";
                        break;
                    }
                    break;
            }
            str2 = str3;
            w48 = w482;
        } else {
            w48 = null;
            str2 = null;
        }
        Context context = zt4.f13129a;
        IDownloadAbility iDownloadAbility = (IDownloadAbility) ((GalleryApplication) context).a(IDownloadAbility.class);
        if (iDownloadAbility == null) {
            a();
            return;
        }
        if (bq4.d("is_region_cn", false, true) || !y11.i.a()) {
            z = false;
        } else {
            z = true;
        }
        iDownloadAbility.Y(context, new id8(this, str), new gd8(context, new ghd(), z, w48, str2));
        iDownloadAbility.close();
    }
}
