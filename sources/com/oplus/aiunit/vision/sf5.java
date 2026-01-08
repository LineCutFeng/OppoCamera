package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.lf5;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.util.Locale;

/* compiled from: DetailsHelper.java */
/* loaded from: classes8.dex */
public final class sf5 {
    public static lf5 b;

    /* renamed from: a  reason: collision with root package name */
    public final rf5 f9898a;

    /* compiled from: DetailsHelper.java */
    /* loaded from: classes8.dex */
    public interface a {
    }

    public sf5(BaseActivity baseActivity, vjc vjc) {
        this.f9898a = new rf5(baseActivity, vjc);
    }

    public static String a(int i, BaseActivity baseActivity) {
        if (i == 1) {
            return baseActivity.getString(R$string.base_details_title);
        }
        if (i == 2) {
            return baseActivity.getString(R$string.base_details_description);
        }
        if (i == 3) {
            return baseActivity.getString(R$string.base_details_time);
        }
        if (i == 4) {
            return baseActivity.getString(R$string.base_details_location);
        }
        if (i == 108) {
            return baseActivity.getString(R$string.base_details_exposure_time);
        }
        switch (i) {
            case 8:
                return baseActivity.getString(R$string.base_details_duration);
            case 9:
                return baseActivity.getString(R$string.base_details_mimetype);
            case 10:
                return baseActivity.getString(R$string.base_details_width_height);
            case 11:
                return baseActivity.getString(R$string.base_details_fps);
            case 12:
                return baseActivity.getString(R$string.base_details_file_size);
            case 13:
                return baseActivity.getString(R$string.base_details_file_number);
            case 14:
                return baseActivity.getString(R$string.base_details_hdr_format);
            default:
                switch (i) {
                    case 100:
                        return baseActivity.getString(R$string.base_details_path);
                    case 101:
                        return baseActivity.getString(R$string.base_details_model);
                    case 102:
                        return baseActivity.getString(R$string.base_details_focal_length);
                    case 103:
                        return baseActivity.getString(R$string.base_details_aperture);
                    case 104:
                        return baseActivity.getString(R$string.base_details_iso);
                    case 105:
                        return baseActivity.getString(R$string.base_details_flash);
                    case 106:
                        return baseActivity.getString(R$string.base_details_white_balance);
                    default:
                        return bic.a("Unknown key", i);
                }
        }
    }

    public static void b(Context context, double[] dArr, lf5.c cVar) {
        lf5 lf5 = b;
        if (lf5 == null) {
            b = new lf5(context);
        } else {
            lf5.a();
            lf5 lf52 = b;
            lf52.getClass();
            Locale locale = Locale.getDefault();
            if (!locale.equals(lf52.f)) {
                lf52.f = locale;
            }
        }
        b.b(dArr, cVar);
    }
}
