package com.oplus.ocs.camera.ipuapi.process.face;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.lda;
import com.oplus.ocs.camera.ipusdk.IPULog;
import com.oplus.ocs.camera.ipusdk.processunit.BaseProcessUnitSDK;
import com.oplus.ocs.camera.ipusdk.processunit.face.ItemsManagerSDK;
import com.oplus.ocs.camera.ipusdk.processunit.filter.list.CommonUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes11.dex */
public final class FaceBeautyItemsManager {
    public static final a e = new a();
    public static final b f = new b();
    public static final c g = new c();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f15986a;
    public final int[] b;
    public final int[] c;
    public final int[] d;

    /* loaded from: classes11.dex */
    public static class FaceBeautyItem {

        /* renamed from: a  reason: collision with root package name */
        public final FaceBeautyType f15987a;
        public String b;
        public final String c;
        public final String d;
        public final int[] e;

        /* loaded from: classes11.dex */
        public enum FaceBeautyType {
            NONE,
            NATIVE,
            CLASSICAL,
            RESET,
            EXFOLIATING,
            WHITENING,
            THIN_FACE,
            LITTLE_FACE,
            BIG_EYE,
            NARROW,
            FACE_LENGTH,
            HAIRLINE,
            TEMPLE,
            CHEEKBONE,
            THIN_NASAL,
            THREE_D,
            DEFAULT,
            LITTLE_HEAD,
            CHIN,
            MAKE_UP,
            TOUCH_UP
        }

        public FaceBeautyItem(FaceBeautyType faceBeautyType, String str, String str2, String str3, int[] iArr) {
            this.f15987a = faceBeautyType;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = iArr;
        }

        @NonNull
        public final String toString() {
            return "FaceBeautyItem{FaceBeautyType=" + this.f15987a.name() + ", mItemValues=" + Arrays.toString(this.e) + "}";
        }
    }

    /* loaded from: classes11.dex */
    public class a extends HashMap<Integer, FaceBeautyItem> {
        public a() {
            FaceBeautyItem.FaceBeautyType faceBeautyType = FaceBeautyItem.FaceBeautyType.NONE;
            put(Integer.valueOf(faceBeautyType.ordinal()), new FaceBeautyItem(faceBeautyType, "camera_face_beauty_menu_level_none", "face_beauty_level_none_dark", "face_beauty_default_value_double_items_menu_level_none", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType2 = FaceBeautyItem.FaceBeautyType.DEFAULT;
            put(Integer.valueOf(faceBeautyType2.ordinal()), new FaceBeautyItem(faceBeautyType2, "camera_face_beauty_menu_reset_default", "face_beauty_menu_default", "face_beauty_default_value_new_items_menu_reset_default", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType3 = FaceBeautyItem.FaceBeautyType.EXFOLIATING;
            put(Integer.valueOf(faceBeautyType3.ordinal()), new FaceBeautyItem(faceBeautyType3, "camera_beauty_custom_exfoliating", "face_beauty_custom_exfoliating_dark", "face_beauty_default_value_new_items_custom_exfoliating", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType4 = FaceBeautyItem.FaceBeautyType.THIN_FACE;
            put(Integer.valueOf(faceBeautyType4.ordinal()), new FaceBeautyItem(faceBeautyType4, "camera_beauty_custom_thin_face", "face_beauty_custom_thin_face_dark", "face_beauty_default_value_new_items_custom_thin_face", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType5 = FaceBeautyItem.FaceBeautyType.MAKE_UP;
            put(Integer.valueOf(faceBeautyType5.ordinal()), new FaceBeautyItem(faceBeautyType5, "camera_beauty_custom_beautify", "face_beauty_custom_makeup_dark", "face_beauty_default_value_new_items_custom_beautify", null));
            put(Integer.valueOf(FaceBeautyItem.FaceBeautyType.LITTLE_HEAD.ordinal()), new FaceBeautyItem(FaceBeautyItem.FaceBeautyType.LITTLE_FACE, "camera_beauty_custom_little_head", "face_beauty_custom_little_head_dark", "face_beauty_default_value_new_items_custom_little_head", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType6 = FaceBeautyItem.FaceBeautyType.BIG_EYE;
            put(Integer.valueOf(faceBeautyType6.ordinal()), new FaceBeautyItem(faceBeautyType6, "camera_beauty_custom_big_eye", "face_beauty_custom_big_eye_new", "face_beauty_default_value_new_items_custom_big_eye", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType7 = FaceBeautyItem.FaceBeautyType.NARROW;
            put(Integer.valueOf(faceBeautyType7.ordinal()), new FaceBeautyItem(faceBeautyType7, "camera_beauty_custom_narrow_face", "face_beauty_custom_narrow_face", "face_beauty_default_value_new_items_custom_narrow_face", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType8 = FaceBeautyItem.FaceBeautyType.FACE_LENGTH;
            put(Integer.valueOf(faceBeautyType8.ordinal()), new FaceBeautyItem(faceBeautyType8, "camera_beauty_custom_short_face", "face_beauty_custom_face_length", "face_beauty_default_value_new_items_custom_short_face", new int[]{-100, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType9 = FaceBeautyItem.FaceBeautyType.HAIRLINE;
            put(Integer.valueOf(faceBeautyType9.ordinal()), new FaceBeautyItem(faceBeautyType9, "camera_beauty_custom_hearline", "face_beauty_custom_hairline", "face_beauty_default_value_new_items_custom_hearline", new int[]{-100, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType10 = FaceBeautyItem.FaceBeautyType.TEMPLE;
            put(Integer.valueOf(faceBeautyType10.ordinal()), new FaceBeautyItem(faceBeautyType10, "camera_beauty_custom_temple", "face_beauty_custom_temple", "face_beauty_default_value_new_items_custom_temple", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType11 = FaceBeautyItem.FaceBeautyType.CHEEKBONE;
            put(Integer.valueOf(faceBeautyType11.ordinal()), new FaceBeautyItem(faceBeautyType11, "camera_beauty_custom_cheekbone", "face_beauty_custom_cheekbone", "face_beauty_default_value_new_items_custom_cheekbone", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType12 = FaceBeautyItem.FaceBeautyType.THIN_NASAL;
            put(Integer.valueOf(faceBeautyType12.ordinal()), new FaceBeautyItem(faceBeautyType12, "camera_beauty_custom_thin_nasal", "face_beauty_custom_thin_nasal_dark", "face_beauty_default_value_new_items_custom_thin_nasal", new int[]{0, 100}));
        }
    }

    /* loaded from: classes11.dex */
    public class b extends HashMap<Integer, FaceBeautyItem> {
        public b() {
            FaceBeautyItem.FaceBeautyType faceBeautyType = FaceBeautyItem.FaceBeautyType.NONE;
            put(Integer.valueOf(faceBeautyType.ordinal()), new FaceBeautyItem(faceBeautyType, "camera_face_beauty_menu_level_none", "face_beauty_level_none_dark", "face_beauty_default_value_double_items_menu_level_none", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType2 = FaceBeautyItem.FaceBeautyType.NATIVE;
            put(Integer.valueOf(faceBeautyType2.ordinal()), new FaceBeautyItem(faceBeautyType2, "camera_face_beauty_menu_native", "face_beauty_level_native", "face_beauty_default_value_double_items_menu_native", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType3 = FaceBeautyItem.FaceBeautyType.CLASSICAL;
            put(Integer.valueOf(faceBeautyType3.ordinal()), new FaceBeautyItem(faceBeautyType3, "camera_face_beauty_menu_classical", "face_beauty_level_classical", "face_beauty_default_value_double_items_menu_classical", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType4 = FaceBeautyItem.FaceBeautyType.RESET;
            put(Integer.valueOf(faceBeautyType4.ordinal()), new FaceBeautyItem(faceBeautyType4, "camera_face_beauty_menu_reset", "face_beauty_menu_reset_selected", "face_beauty_default_value_double_items_menu_reset", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType5 = FaceBeautyItem.FaceBeautyType.EXFOLIATING;
            put(Integer.valueOf(faceBeautyType5.ordinal()), new FaceBeautyItem(faceBeautyType5, "camera_beauty_custom_exfoliating", "face_beauty_custom_exfoliating_dark", "face_beauty_default_value_double_items_custom_exfoliating", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType6 = FaceBeautyItem.FaceBeautyType.WHITENING;
            put(Integer.valueOf(faceBeautyType6.ordinal()), new FaceBeautyItem(faceBeautyType6, "camera_beauty_custom_whitening", "face_beauty_custom_face_whitening", "face_beauty_default_value_double_items_custom_whitening", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType7 = FaceBeautyItem.FaceBeautyType.THIN_FACE;
            put(Integer.valueOf(faceBeautyType7.ordinal()), new FaceBeautyItem(faceBeautyType7, "camera_beauty_custom_thin_face", "face_beauty_custom_thin_face_dark", "face_beauty_default_value_double_items_custom_thin_face", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType8 = FaceBeautyItem.FaceBeautyType.MAKE_UP;
            put(Integer.valueOf(faceBeautyType8.ordinal()), new FaceBeautyItem(faceBeautyType8, "camera_beauty_custom_beautify", "face_beauty_custom_makeup_dark", "face_beauty_default_value_double_items_custom_beautify", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType9 = FaceBeautyItem.FaceBeautyType.TOUCH_UP;
            put(Integer.valueOf(faceBeautyType9.ordinal()), new FaceBeautyItem(faceBeautyType9, "camera_beauty_custom_makeup", "face_beauty_custom_makeup_dark", "face_beauty_default_value_double_items_custom_makeup", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType10 = FaceBeautyItem.FaceBeautyType.LITTLE_FACE;
            put(Integer.valueOf(faceBeautyType10.ordinal()), new FaceBeautyItem(faceBeautyType10, "camera_beauty_custom_little_head", "face_beauty_custom_little_face_dark", "face_beauty_default_value_double_items_custom_little_head", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType11 = FaceBeautyItem.FaceBeautyType.BIG_EYE;
            put(Integer.valueOf(faceBeautyType11.ordinal()), new FaceBeautyItem(faceBeautyType11, "camera_beauty_custom_big_eye", "face_beauty_custom_big_eye_new", "face_beauty_default_value_double_items_custom_big_eye", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType12 = FaceBeautyItem.FaceBeautyType.NARROW;
            put(Integer.valueOf(faceBeautyType12.ordinal()), new FaceBeautyItem(faceBeautyType12, "camera_beauty_custom_narrow_face", "face_beauty_custom_narrow_face", "face_beauty_default_value_double_items_custom_narrow_face", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType13 = FaceBeautyItem.FaceBeautyType.FACE_LENGTH;
            put(Integer.valueOf(faceBeautyType13.ordinal()), new FaceBeautyItem(faceBeautyType13, "camera_beauty_custom_short_face", "face_beauty_custom_face_length", "face_beauty_default_value_double_items_custom_short_face", new int[]{-100, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType14 = FaceBeautyItem.FaceBeautyType.HAIRLINE;
            put(Integer.valueOf(faceBeautyType14.ordinal()), new FaceBeautyItem(faceBeautyType14, "camera_beauty_custom_hearline", "face_beauty_custom_hairline", "face_beauty_default_value_double_items_custom_hearline", new int[]{-100, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType15 = FaceBeautyItem.FaceBeautyType.TEMPLE;
            put(Integer.valueOf(faceBeautyType15.ordinal()), new FaceBeautyItem(faceBeautyType15, "camera_beauty_custom_temple", "face_beauty_custom_temple", "face_beauty_default_value_double_items_custom_temple", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType16 = FaceBeautyItem.FaceBeautyType.CHEEKBONE;
            put(Integer.valueOf(faceBeautyType16.ordinal()), new FaceBeautyItem(faceBeautyType16, "camera_beauty_custom_cheekbone", "face_beauty_custom_cheekbone", "face_beauty_default_value_double_items_custom_cheekbone", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType17 = FaceBeautyItem.FaceBeautyType.THIN_NASAL;
            put(Integer.valueOf(faceBeautyType17.ordinal()), new FaceBeautyItem(faceBeautyType17, "camera_beauty_custom_thin_nasal", "face_beauty_custom_thin_nasal_dark", "face_beauty_default_value_double_items_custom_thin_nasal", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType18 = FaceBeautyItem.FaceBeautyType.THREE_D;
            put(Integer.valueOf(faceBeautyType18.ordinal()), new FaceBeautyItem(faceBeautyType18, "camera_beauty_custom_3d", "face_beauty_custom_3d_dark_new", "face_beauty_default_value_double_items_custom_custom_3d", new int[]{0, 100}));
        }
    }

    /* loaded from: classes11.dex */
    public class c extends HashMap<Integer, FaceBeautyItem> {
        public c() {
            FaceBeautyItem.FaceBeautyType faceBeautyType = FaceBeautyItem.FaceBeautyType.NONE;
            put(Integer.valueOf(faceBeautyType.ordinal()), new FaceBeautyItem(faceBeautyType, "camera_face_beauty_menu_level_none", "face_beauty_level_none_dark", "face_beauty_default_value_old_items_menu_level_none", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType2 = FaceBeautyItem.FaceBeautyType.DEFAULT;
            put(Integer.valueOf(faceBeautyType2.ordinal()), new FaceBeautyItem(faceBeautyType2, "camera_face_beauty_menu_reset_default", "face_beauty_menu_default", "face_beauty_default_value_old_items_menu_reset_default", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType3 = FaceBeautyItem.FaceBeautyType.MAKE_UP;
            put(Integer.valueOf(faceBeautyType3.ordinal()), new FaceBeautyItem(faceBeautyType3, "camera_beauty_custom_beautify", "face_beauty_custom_makeup_dark", "face_beauty_default_value_old_items_custom_beautify", null));
            FaceBeautyItem.FaceBeautyType faceBeautyType4 = FaceBeautyItem.FaceBeautyType.EXFOLIATING;
            put(Integer.valueOf(faceBeautyType4.ordinal()), new FaceBeautyItem(faceBeautyType4, "camera_beauty_custom_exfoliating", "face_beauty_custom_exfoliating_dark", "face_beauty_default_value_old_items_custom_exfoliating", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType5 = FaceBeautyItem.FaceBeautyType.THIN_FACE;
            put(Integer.valueOf(faceBeautyType5.ordinal()), new FaceBeautyItem(faceBeautyType5, "camera_beauty_custom_thin_face", "face_beauty_custom_thin_face_dark", "face_beauty_default_value_old_items_custom_thin_face", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType6 = FaceBeautyItem.FaceBeautyType.BIG_EYE;
            put(Integer.valueOf(faceBeautyType6.ordinal()), new FaceBeautyItem(faceBeautyType6, "camera_beauty_custom_big_eye", "face_beauty_custom_big_eye_new", "face_beauty_default_value_old_items_custom_big_eye", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType7 = FaceBeautyItem.FaceBeautyType.THIN_NASAL;
            put(Integer.valueOf(faceBeautyType7.ordinal()), new FaceBeautyItem(faceBeautyType7, "camera_beauty_custom_thin_nasal", "face_beauty_custom_thin_nasal_dark", "face_beauty_default_value_old_items_custom_thin_nasal", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType8 = FaceBeautyItem.FaceBeautyType.CHIN;
            put(Integer.valueOf(faceBeautyType8.ordinal()), new FaceBeautyItem(faceBeautyType8, "camera_beauty_custom_chin", "face_beauty_custom_chin_dark", "face_beauty_default_value_old_items_custom_chin", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType9 = FaceBeautyItem.FaceBeautyType.LITTLE_FACE;
            put(Integer.valueOf(faceBeautyType9.ordinal()), new FaceBeautyItem(faceBeautyType9, "camera_beauty_custom_little_face", "face_beauty_custom_little_face_dark", "face_beauty_default_value_old_items_custom_little_face", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType10 = FaceBeautyItem.FaceBeautyType.TOUCH_UP;
            put(Integer.valueOf(faceBeautyType10.ordinal()), new FaceBeautyItem(faceBeautyType10, "camera_beauty_custom_makeup", "face_beauty_custom_makeup_dark", "face_beauty_default_value_old_items_custom_makeup", new int[]{0, 100}));
            FaceBeautyItem.FaceBeautyType faceBeautyType11 = FaceBeautyItem.FaceBeautyType.THREE_D;
            put(Integer.valueOf(faceBeautyType11.ordinal()), new FaceBeautyItem(faceBeautyType11, "camera_beauty_custom_3d", "face_beauty_custom_3d_dark", "face_beauty_default_value_old_items_custom_3d", new int[]{0, 100}));
        }
    }

    public FaceBeautyItemsManager() {
        FaceBeautyItem.FaceBeautyType faceBeautyType = FaceBeautyItem.FaceBeautyType.NONE;
        FaceBeautyItem.FaceBeautyType faceBeautyType2 = FaceBeautyItem.FaceBeautyType.EXFOLIATING;
        FaceBeautyItem.FaceBeautyType faceBeautyType3 = FaceBeautyItem.FaceBeautyType.THIN_FACE;
        FaceBeautyItem.FaceBeautyType faceBeautyType4 = FaceBeautyItem.FaceBeautyType.MAKE_UP;
        FaceBeautyItem.FaceBeautyType faceBeautyType5 = FaceBeautyItem.FaceBeautyType.TOUCH_UP;
        FaceBeautyItem.FaceBeautyType faceBeautyType6 = FaceBeautyItem.FaceBeautyType.LITTLE_FACE;
        FaceBeautyItem.FaceBeautyType faceBeautyType7 = FaceBeautyItem.FaceBeautyType.BIG_EYE;
        FaceBeautyItem.FaceBeautyType faceBeautyType8 = FaceBeautyItem.FaceBeautyType.NARROW;
        FaceBeautyItem.FaceBeautyType faceBeautyType9 = FaceBeautyItem.FaceBeautyType.FACE_LENGTH;
        FaceBeautyItem.FaceBeautyType faceBeautyType10 = FaceBeautyItem.FaceBeautyType.HAIRLINE;
        FaceBeautyItem.FaceBeautyType faceBeautyType11 = FaceBeautyItem.FaceBeautyType.TEMPLE;
        FaceBeautyItem.FaceBeautyType faceBeautyType12 = FaceBeautyItem.FaceBeautyType.CHEEKBONE;
        FaceBeautyItem.FaceBeautyType faceBeautyType13 = FaceBeautyItem.FaceBeautyType.THIN_NASAL;
        FaceBeautyItem.FaceBeautyType faceBeautyType14 = FaceBeautyItem.FaceBeautyType.THREE_D;
        this.f15986a = new int[]{faceBeautyType.ordinal(), FaceBeautyItem.FaceBeautyType.NATIVE.ordinal(), FaceBeautyItem.FaceBeautyType.CLASSICAL.ordinal(), FaceBeautyItem.FaceBeautyType.RESET.ordinal(), faceBeautyType2.ordinal(), FaceBeautyItem.FaceBeautyType.WHITENING.ordinal(), faceBeautyType3.ordinal(), faceBeautyType4.ordinal(), faceBeautyType5.ordinal(), faceBeautyType6.ordinal(), faceBeautyType7.ordinal(), faceBeautyType8.ordinal(), faceBeautyType9.ordinal(), faceBeautyType10.ordinal(), faceBeautyType11.ordinal(), faceBeautyType12.ordinal(), faceBeautyType13.ordinal(), faceBeautyType14.ordinal()};
        FaceBeautyItem.FaceBeautyType faceBeautyType15 = FaceBeautyItem.FaceBeautyType.DEFAULT;
        this.b = new int[]{faceBeautyType.ordinal(), faceBeautyType15.ordinal(), faceBeautyType2.ordinal(), faceBeautyType3.ordinal(), faceBeautyType4.ordinal(), FaceBeautyItem.FaceBeautyType.LITTLE_HEAD.ordinal(), faceBeautyType7.ordinal(), faceBeautyType8.ordinal(), faceBeautyType9.ordinal(), faceBeautyType10.ordinal(), faceBeautyType11.ordinal(), faceBeautyType12.ordinal(), faceBeautyType13.ordinal()};
        this.c = new int[]{faceBeautyType.ordinal(), faceBeautyType15.ordinal(), faceBeautyType4.ordinal(), faceBeautyType2.ordinal(), faceBeautyType3.ordinal(), faceBeautyType7.ordinal(), faceBeautyType13.ordinal(), FaceBeautyItem.FaceBeautyType.CHIN.ordinal(), faceBeautyType6.ordinal(), faceBeautyType5.ordinal(), faceBeautyType14.ordinal()};
        String vendorTagConfig = BaseProcessUnitSDK.getVendorTagConfig("com.oplus.feature.face.beauty.config.items");
        if (!TextUtils.isEmpty(vendorTagConfig)) {
            String[] split = vendorTagConfig.split(",");
            int length = split.length;
            int[] iArr = new int[length];
            for (int i = 0; i < length; i++) {
                iArr[i] = Integer.parseInt(split[i]);
            }
            this.d = iArr;
        }
    }

    public static boolean e() {
        int i;
        String vendorTagConfig = BaseProcessUnitSDK.getVendorTagConfig("com.oplus.feature.face.beauty.custom.menu.version");
        IPULog.v("FaceBeautyItemsManager", lda.b("isSupportDoubleMode value: ", vendorTagConfig));
        if (!TextUtils.isEmpty(vendorTagConfig)) {
            i = Integer.parseInt(vendorTagConfig);
        } else {
            i = -1;
        }
        if (1 == i) {
            return true;
        }
        return false;
    }

    public static boolean f() {
        int i;
        String vendorTagConfig = BaseProcessUnitSDK.getVendorTagConfig("com.oplus.feature.face.beauty.custom.menu.refinement.support");
        IPULog.v("FaceBeautyItemsManager", lda.b("isSupportNewFaceBeautyItems value: ", vendorTagConfig));
        if (!TextUtils.isEmpty(vendorTagConfig)) {
            i = Integer.parseInt(vendorTagConfig);
        } else {
            i = -1;
        }
        if (1 == i) {
            return true;
        }
        return false;
    }

    public static ArrayList g(int[] iArr, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (((FaceBeautyItem) hashMap.get(Integer.valueOf(i))) != null) {
                arrayList.add((FaceBeautyItem) hashMap.get(Integer.valueOf(i)));
            }
        }
        return arrayList;
    }

    public final ArrayList a() {
        try {
            int[] iArr = this.d;
            if (iArr == null) {
                iArr = this.c;
            }
            int[] oldItems = ItemsManagerSDK.getOldItems(iArr, 0);
            boolean configBooleanValue = CommonUtil.getConfigBooleanValue("com.oplus.feature.custom.beauty.back.camera.support");
            c cVar = g;
            if (configBooleanValue) {
                FaceBeautyItem faceBeautyItem = cVar.get(Integer.valueOf(FaceBeautyItem.FaceBeautyType.TOUCH_UP.ordinal()));
                faceBeautyItem.getClass();
                faceBeautyItem.b = "camera_beauty_custom_complexion";
            }
            ArrayList g2 = g(oldItems, cVar);
            IPULog.v("FaceBeautyItemsManager", "getCustomItems, print customBeautyList: " + Arrays.toString(g2.toArray()));
            return g2;
        } catch (Exception unused) {
            IPULog.v("FaceBeautyItemsManager", "ipu sdk version is not support, return null items.");
            return null;
        }
    }

    public final ArrayList b() {
        try {
            HashMap hashMap = new HashMap(f);
            if (CommonUtil.getConfigBooleanValue("com.oplus.feature.custom.beauty.back.camera.support")) {
                FaceBeautyItem faceBeautyItem = (FaceBeautyItem) hashMap.get(Integer.valueOf(FaceBeautyItem.FaceBeautyType.TOUCH_UP.ordinal()));
                faceBeautyItem.getClass();
                faceBeautyItem.b = "camera_beauty_custom_complexion";
            }
            int[] iArr = this.d;
            if (iArr == null) {
                iArr = this.f15986a;
            }
            ArrayList g2 = g(ItemsManagerSDK.getDoubleItems(iArr, 0), hashMap);
            IPULog.v("FaceBeautyItemsManager", "getDoubleModeNewCustomItems, print customBeautyList: " + Arrays.toString(g2.toArray()));
            return g2;
        } catch (Exception unused) {
            IPULog.v("FaceBeautyItemsManager", "ipu sdk version is not support, return null items.");
            return null;
        }
    }

    public final ArrayList c() {
        try {
            int[] iArr = this.d;
            if (iArr == null) {
                iArr = this.b;
            }
            ArrayList g2 = g(ItemsManagerSDK.getNewItems(iArr, 0), e);
            IPULog.v("FaceBeautyItemsManager", "getNewCustomItems, print customBeautyList: " + Arrays.toString(g2.toArray()));
            return g2;
        } catch (Exception unused) {
            IPULog.v("FaceBeautyItemsManager", "ipu sdk version is not support, return null items.");
            return null;
        }
    }

    public final boolean d(int i) {
        int[] iArr = this.d;
        if (iArr == null) {
            iArr = this.c;
        }
        if (Arrays.binarySearch(ItemsManagerSDK.getOldItems(iArr, i), FaceBeautyItem.FaceBeautyType.TOUCH_UP.ordinal()) >= 0) {
            return true;
        }
        return false;
    }
}
