package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.framework.datatmp.R$string;
import com.oplus.tbluniformeditor.plugins.transform.Const;
import java.util.Date;
import java.util.Random;

/* compiled from: MemoriesNameRules.java */
/* loaded from: classes8.dex */
public final class puc {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f8691a = {201, 202};
    public static final int[] b = {302, 303};
    public static final int[] c = {307, 308};
    public static final int[] d = {402, 403};
    public static final int[] e = {501, 502};
    public static final Random f = new Random();

    public static String a(Context context, int i, String str) {
        Resources resources = context.getResources();
        if (i == 501) {
            return resources.getString(R$string.model_pet_memories_name_1);
        }
        if (i == 502) {
            return resources.getString(R$string.model_pet_memories_name_2);
        }
        switch (i) {
            case 101:
                return resources.getString(R$string.model_last_week_optimal_name);
            case 102:
                return resources.getString(R$string.model_last_two_week_optimal_name);
            case 103:
                return resources.getString(R$string.model_last_three_week_optimal_name);
            case 104:
                return resources.getString(R$string.model_last_month_optimal_name);
            case 105:
                return resources.getString(R$string.model_last_three_month_optimal_name);
            case 106:
                return resources.getString(R$string.model_last_one_year_optimal_name);
            default:
                switch (i) {
                    case 301:
                        return resources.getString(R$string.model_face_new_pic_optimal_name);
                    case 302:
                        if (TextUtils.isEmpty(str)) {
                            return resources.getString(R$string.model_face_single_person_optimal_name_1, resources.getString(R$string.model_face_single_person_default_name));
                        }
                        return resources.getString(R$string.model_face_single_person_optimal_name_1, str);
                    case 303:
                        if (TextUtils.isEmpty(str)) {
                            return resources.getString(R$string.model_face_single_person_optimal_name_2, resources.getString(R$string.model_face_single_person_default_name));
                        }
                        return resources.getString(R$string.model_face_single_person_optimal_name_2, str);
                    case 304:
                        return resources.getString(R$string.model_face_two_person_optimal_name);
                    case 305:
                        return resources.getString(R$string.model_face_three_person_optimal_name);
                    case 306:
                        return resources.getString(R$string.model_face_group_person_optimal_name);
                    case 307:
                        return resources.getString(R$string.model_face_baby_memories_name_1);
                    case 308:
                        return resources.getString(R$string.model_face_baby_memories_name_2);
                    default:
                        switch (i) {
                            case 401:
                                return resources.getString(R$string.model_birthday_memories_name);
                            case 402:
                                return resources.getString(R$string.model_wedding_memories_name_1);
                            case 403:
                                return resources.getString(R$string.model_wedding_memories_name_2);
                            case 404:
                                return resources.getString(R$string.model_festival_memories_name);
                            case Const.TRANSFORM_CODE_ROAD_COUNT_INVALID:
                                return resources.getString(R$string.model_last_year_festival_memories_name);
                            case 406:
                                return resources.getString(R$string.model_day_last_year_optimal_name);
                            default:
                                return null;
                        }
                }
        }
    }

    public static String b(Context context, String str, long j, int i) {
        if (!(i == 0 || i == 1)) {
            if (i == 107) {
                Date date = new Date(j);
                uam.k kVar = uam.f10726a;
                return DateUtils.formatDateTime(context, date.getTime(), 524288);
            } else if (!(i == 901 || i == 201 || i == 202 || i == 404 || i == 405)) {
                String a2 = a(context, i, str);
                if (TextUtils.isEmpty(a2)) {
                    return str;
                }
                return a2;
            }
        }
        return str;
    }
}
