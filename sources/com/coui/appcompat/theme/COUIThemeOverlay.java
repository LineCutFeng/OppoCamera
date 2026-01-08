package com.coui.appcompat.theme;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.widget.ImageView;
import androidx.annotation.IdRes;
import androidx.annotation.StyleRes;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.tintimageview.COUITintUtil;
import com.coui.appcompat.version.COUICompatUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.bic;
import com.support.appcompat.R$array;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$id;
import com.support.appcompat.R$style;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import okhttp3.internal.ws.WebSocketProtocol;
import oplus.content.res.OplusExtraConfiguration;

/* loaded from: classes5.dex */
public class COUIThemeOverlay {
    private static final String BASE_CONFIG_NEW = "android.content.res.OplusBaseConfiguration";
    private static final String COLOR_MATERIAL_ENABLE = "color_material_enable";
    private static final int COMPAT_VERSION = 12000;
    private static final int COUI_CUSTOM_FALG = 131072;
    private static final int COUI_CUSTOM_THEME_FLAG = 256;
    private static final int COUI_ONLINE_FALG = 1048576;
    private static final int COUI_SELECT_FALG = 65535;
    private static final int COUI_SINGLE_FALG = 65536;
    private static final int COUI_THIRD_THEME_FLAG = 1;
    private static final int COUI_TYPE_FALG = 16711680;
    private static final int COUI_WALLPAPER_FALG = 262144;
    private static final String CUSTOM_THEME_PATH = "my_company/media/theme/";
    private static final String CUSTOM_THEME_PATH_SETTING = "custom_theme_path_setting";
    private static final String DATA_THEME_PATH = "data/theme/";
    private static final String TAG = "COUIThemeOverlay";
    private static final String THEME_VERSION_KEY = "ro.oplus.theme.version";
    private static final String WRAPPER_CLASS_NEW = "com.oplus.inner.content.res.ConfigurationWrapper";
    private static int mCompatVersion;
    private static boolean mThemeO;
    private static String mThemeOverlayName;
    private static boolean mThemeP;
    private static boolean mThemeR;
    private SparseIntArray themeOverlays = new SparseIntArray();
    private HashMap<String, WeakReference<Boolean>> mMetaCaches = new HashMap<>();

    /* loaded from: classes5.dex */
    public static class SingleTone {
        private static final COUIThemeOverlay INSTANCE = new COUIThemeOverlay();

        private SingleTone() {
        }
    }

    static {
        String str;
        boolean z;
        if (canReachFrameworkWrapper()) {
            str = WRAPPER_CLASS_NEW;
        } else {
            str = COUICompatUtil.getInstance().getConfigurationName();
        }
        mThemeOverlayName = str;
        mThemeO = isThemeO();
        mThemeR = isThemeR();
        if (!isThemeP() || COUIVersionUtil.getOSVersionCode() <= 0) {
            z = false;
        } else {
            z = true;
        }
        mThemeP = z;
        mCompatVersion = getCompatVersion();
    }

    private boolean canReachBaseConfiguration() {
        try {
            Class.forName(BASE_CONFIG_NEW);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean canReachFrameworkWrapper() {
        try {
            Class.forName(WRAPPER_CLASS_NEW);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean getBoolValue(Resources resources, int i) {
        if (resources == null || i == 0) {
            return false;
        }
        return resources.getBoolean(i);
    }

    private static int getCompatVersion() {
        Exception e;
        int i;
        int i2 = 0;
        try {
            Method method = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getMethod("get", String.class);
            String str = (String) method.invoke(null, THEME_VERSION_KEY);
            if (!TextUtils.isEmpty(str)) {
                i = Integer.parseInt(str.trim());
            } else {
                i = 0;
            }
            if (i != 0) {
                return i;
            }
            try {
                String str2 = (String) method.invoke(null, COUICompatUtil.getInstance().getThemeVerisonName());
                if (!TextUtils.isEmpty(str2)) {
                    return Integer.parseInt(str2.trim());
                }
                return i;
            } catch (Exception e2) {
                e = e2;
                i2 = i;
                COUILog.e(TAG, "getCompatVersion e: " + e);
                return i2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    private OplusExtraConfiguration getExtraConfig(Configuration configuration) {
        OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) typeCasting(OplusBaseConfiguration.class, configuration);
        if (oplusBaseConfiguration == null) {
            return null;
        }
        return oplusBaseConfiguration.mOplusExtraConfiguration;
    }

    public static COUIThemeOverlay getInstance() {
        return SingleTone.INSTANCE;
    }

    private int getResId(Context context, String str, String str2) {
        if (context.getResources() == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(context.getPackageName())) {
            return 0;
        }
        return context.getResources().getIdentifier(str, str2, context.getPackageName());
    }

    private int getThemeArrayId(Context context, int i, int i2) {
        String str;
        String str2;
        int i3 = 0;
        if (i > 0 && context.getResources() != null) {
            Resources resources = context.getResources();
            int i4 = mCompatVersion;
            if (i4 > 12000) {
                TypedArray obtainTypedArray = resources.obtainTypedArray(R$array.coui_theme_arrays_ids);
                if (obtainTypedArray.length() >= i) {
                    i3 = obtainTypedArray.getResourceId(i - 1, 0);
                }
                obtainTypedArray.recycle();
            } else if (i4 == 12000) {
                if (mThemeR) {
                    str2 = "coui_theme_arrays_ids_patch_r";
                } else {
                    str2 = "coui_theme_arrays_ids_patch_o";
                }
                int resId = getResId(context, str2, "array");
                if (mThemeO && i2 == 1048576) {
                    resId = R$array.coui_theme_arrays_ids;
                }
                if (resId != 0) {
                    TypedArray obtainTypedArray2 = resources.obtainTypedArray(resId);
                    if (obtainTypedArray2.length() >= i) {
                        i3 = obtainTypedArray2.getResourceId(i - 1, 0);
                    }
                    obtainTypedArray2.recycle();
                }
            } else {
                if (mThemeR) {
                    str = "coui_theme_arrays_ids_repatch_r";
                } else {
                    str = "coui_theme_arrays_ids_repatch_o";
                }
                int resId2 = getResId(context, str, "array");
                if (resId2 != 0) {
                    TypedArray obtainTypedArray3 = resources.obtainTypedArray(resId2);
                    if (obtainTypedArray3.length() >= i) {
                        i3 = obtainTypedArray3.getResourceId(i - 1, 0);
                    }
                    obtainTypedArray3.recycle();
                }
            }
        }
        return i3;
    }

    private boolean hasCustomThemePkg(Context context) {
        String packageName = context.getPackageName();
        File file = new File(CUSTOM_THEME_PATH);
        if (!file.exists() || TextUtils.isEmpty(packageName)) {
            return false;
        }
        if (new File(file, packageName).exists()) {
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return false;
        }
        String string = Settings.System.getString(context.getContentResolver(), CUSTOM_THEME_PATH_SETTING);
        if (!TextUtils.isEmpty(string)) {
            return new File(string, packageName).exists();
        }
        return false;
    }

    private boolean hasDataThemePkg(Context context) {
        String packageName = context.getPackageName();
        int i = 0;
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        OplusExtraConfiguration extraConfig = getExtraConfig(context.getResources().getConfiguration());
        if (extraConfig != null) {
            i = extraConfig.mUserId;
        }
        String str = DATA_THEME_PATH;
        if (i > 0) {
            str = bic.a(str, i);
        }
        return new File(str, packageName).exists();
    }

    private boolean isCOUIEnable(Context context) {
        Boolean bool;
        WeakReference<Boolean> weakReference = this.mMetaCaches.get(context.getPackageName());
        if (weakReference != null) {
            bool = weakReference.get();
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData.getBoolean(COLOR_MATERIAL_ENABLE)) {
                z = true;
            }
            this.mMetaCaches.put(context.getPackageName(), new WeakReference<>(Boolean.valueOf(z)));
        } catch (PackageManager.NameNotFoundException e) {
            COUILog.e(TAG, "isCOUIEnable e: " + e);
        }
        return z;
    }

    private static boolean isThemeO() {
        String str = Build.MANUFACTURER;
        if (str.equals(String.valueOf(new char[]{'O', 'P', 'P', 'O'})) || str.equals(String.valueOf(new char[]{'O', 'p', 'p', 'o'}))) {
            return true;
        }
        return false;
    }

    private static boolean isThemeP() {
        String str = Build.MANUFACTURER;
        if (str.equals(String.valueOf(new char[]{'O', 'n', 'e', 'P', 'l', 'u', 's'})) || str.equals(String.valueOf(new char[]{'O', 'N', 'E', 'P', 'L', 'U', 'S'})) || str.equals(String.valueOf(new char[]{'G', 'A', 'L', 'I', 'L', 'E', 'I'})) || str.equals(String.valueOf(new char[]{'g', 'a', 'l', 'i', 'l', 'e', 'i'})) || str.equals(String.valueOf(new char[]{'F', 'A', 'R', 'A', 'D', 'A', 'Y'})) || str.equals(String.valueOf(new char[]{'f', 'a', 'r', 'a', 'd', 'a', 'y'}))) {
            return true;
        }
        return false;
    }

    private static boolean isThemeR() {
        String str = Build.MANUFACTURER;
        if (str.equals(String.valueOf(new char[]{'R', 'E', 'A', 'L', 'M', 'E'})) || str.equals(String.valueOf(new char[]{'R', 'e', 'a', 'l', 'm', 'e'})) || str.equals(String.valueOf(new char[]{'r', 'e', 'a', 'l', 'm', 'e'}))) {
            return true;
        }
        return false;
    }

    private void resolveThemeStyle(Context context) {
        boolean z;
        int i;
        int themeArrayId;
        String str;
        if (context != null && !isRejectTheme(context)) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.couiThemeIdentifier});
            int integer = obtainStyledAttributes.getInteger(0, 0);
            obtainStyledAttributes.recycle();
            long cOUITheme = getCOUITheme(context.getResources().getConfiguration());
            int i2 = (int) (WebSocketProtocol.PAYLOAD_SHORT_MAX & cOUITheme);
            int i3 = (int) (16711680 & cOUITheme);
            if (mCompatVersion < 12000) {
                z = true;
            } else {
                z = false;
            }
            if (cOUITheme == 0) {
                return;
            }
            if (i2 != 0 || i3 != 0) {
                if (i3 == 131072) {
                    setThemeOverlay(R$id.coui_global_theme, R$style.COUIOverlay_Theme_Single_First);
                    return;
                }
                if (i3 != 65536) {
                    if (i3 == 262144) {
                        themeArrayId = R$array.coui_theme_arrays_default_patch;
                    } else if (i3 == 0 || i3 == 1048576) {
                        themeArrayId = getThemeArrayId(context, i2, i3);
                    } else {
                        i = 0;
                        i2 = -1;
                    }
                    int i4 = integer - 1;
                    i = themeArrayId;
                    i2 = i4;
                } else if (mThemeP) {
                    if (z) {
                        str = "coui_theme_arrays_single_repatch_p";
                    } else {
                        str = "coui_theme_arrays_single_patch_p";
                    }
                    i = getResId(context, str, "array");
                } else {
                    i = R$array.coui_theme_arrays_single;
                }
                if (i != 0 && i2 != -1) {
                    TypedArray obtainTypedArray = context.getResources().obtainTypedArray(i);
                    if (obtainTypedArray.length() > i2) {
                        setThemeOverlay(R$id.coui_global_theme, obtainTypedArray.getResourceId(i2, 0));
                    }
                    obtainTypedArray.recycle();
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    private <T> T typeCasting(Class<T> cls, Object obj) {
        if (obj == 0 || !cls.isInstance(obj)) {
            return null;
        }
        return obj;
    }

    public void applyCOUITintIcon(Context context, ImageView imageView, boolean z) {
        Drawable drawable;
        if (imageView == null || isRejectTheme(context)) {
            return;
        }
        if ((getInstance().isCOUITheme(context) || z) && (drawable = imageView.getDrawable()) != null) {
            if (drawable instanceof LayerDrawable) {
                COUITintUtil.tintDrawable(((LayerDrawable) drawable).getDrawable(0), COUIContextUtil.getAttrColor(context, R$attr.couiColorPrimaryText));
            } else {
                COUITintUtil.tintDrawable(drawable, COUIContextUtil.getAttrColor(context, R$attr.couiColorPrimaryText));
            }
            COUIDarkModeUtil.setForceDarkAllow(imageView, false);
            imageView.setImageDrawable(drawable);
        }
    }

    public void applyThemeOverlays(Context context) {
        synchronized (this.themeOverlays) {
            clearThemeOverlays();
            resolveThemeStyle(context);
            for (int i = 0; i < this.themeOverlays.size(); i++) {
                context.setTheme(this.themeOverlays.valueAt(i));
            }
        }
    }

    public void clearThemeOverlays() {
        synchronized (this.themeOverlays) {
            this.themeOverlays.clear();
        }
    }

    public long getCOUITheme(Configuration configuration) {
        if (!canReachBaseConfiguration()) {
            return 0;
        }
        OplusExtraConfiguration extraConfig = getExtraConfig(configuration);
        if (extraConfig != null) {
            return extraConfig.mMaterialColor;
        }
        try {
            Class<?> cls = Class.forName(mThemeOverlayName);
            if (cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]) != null) {
                return ((Long) cls.getMethod("getMaterialColor", Configuration.class).invoke(null, configuration)).longValue();
            }
            return 0;
        } catch (Exception e) {
            COUILog.e(TAG, "getCOUITheme e: " + e);
            return 0;
        }
    }

    public int getThemeOverlay(@IdRes int i) {
        int i2;
        synchronized (this.themeOverlays) {
            i2 = this.themeOverlays.get(i);
        }
        return i2;
    }

    public boolean isCOUITheme(Context context) {
        long cOUITheme = getCOUITheme(context.getResources().getConfiguration());
        if (cOUITheme <= 0 || (cOUITheme & 2147483647L) == 0) {
            return false;
        }
        return true;
    }

    public boolean isGreenMaterial(Context context) {
        long cOUITheme = getCOUITheme(context.getResources().getConfiguration());
        if (cOUITheme <= 0 || (cOUITheme & WebSocketProtocol.PAYLOAD_SHORT_MAX) != 5) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isRejectTheme(android.content.Context r14) {
        /*
            r13 = this;
            java.lang.String r0 = "COUIThemeOverlay"
            android.content.res.Resources r1 = r14.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            r2 = 0
            if (r1 == 0) goto L_0x00aa
            boolean r3 = r13.canReachBaseConfiguration()
            if (r3 != 0) goto L_0x0015
            goto L_0x00aa
        L_0x0015:
            r3 = 0
            r4 = 0
            android.content.res.Resources r6 = r14.getResources()     // Catch: Exception -> 0x0030
            android.content.res.Configuration r6 = r6.getConfiguration()     // Catch: Exception -> 0x0030
            oplus.content.res.OplusExtraConfiguration r6 = r13.getExtraConfig(r6)     // Catch: Exception -> 0x0030
            boolean r7 = r6 instanceof oplus.content.res.OplusExtraConfiguration     // Catch: Exception -> 0x002e
            if (r7 == 0) goto L_0x0047
            r7 = r6
            oplus.content.res.OplusExtraConfiguration r7 = (oplus.content.res.OplusExtraConfiguration) r7     // Catch: Exception -> 0x002e
            long r7 = r6.mThemeChangedFlags     // Catch: Exception -> 0x002e
            goto L_0x0048
        L_0x002e:
            r7 = move-exception
            goto L_0x0032
        L_0x0030:
            r7 = move-exception
            r6 = r3
        L_0x0032:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "get extra config failed : "
            r8.<init>(r9)
            java.lang.String r7 = r7.getMessage()
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            android.util.Log.d(r0, r7)
        L_0x0047:
            r7 = r4
        L_0x0048:
            r9 = 1
            if (r6 != 0) goto L_0x0085
            java.lang.String r6 = com.coui.appcompat.theme.COUIThemeOverlay.mThemeOverlayName     // Catch: Exception -> 0x0073
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch: Exception -> 0x0073
            java.lang.Object r10 = r6.newInstance()     // Catch: Exception -> 0x0073
            if (r10 == 0) goto L_0x0085
            java.lang.String r10 = "getThemeChangedFlags"
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch: Exception -> 0x0073
            java.lang.Class<android.content.res.Configuration> r12 = android.content.res.Configuration.class
            r11[r2] = r12     // Catch: Exception -> 0x0073
            java.lang.reflect.Method r6 = r6.getMethod(r10, r11)     // Catch: Exception -> 0x0073
            java.lang.Object[] r10 = new java.lang.Object[]{r1}     // Catch: Exception -> 0x0073
            java.lang.Object r3 = r6.invoke(r3, r10)     // Catch: Exception -> 0x0073
            java.lang.Long r3 = (java.lang.Long) r3     // Catch: Exception -> 0x0073
            long r6 = r3.longValue()     // Catch: Exception -> 0x0073
            r7 = r6
            goto L_0x0085
        L_0x0073:
            r3 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r10 = "isRejectTheme e: "
            r6.<init>(r10)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            com.coui.appcompat.log.COUILog.e(r0, r3)
        L_0x0085:
            r10 = 1
            long r10 = r10 & r7
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L_0x009e
            r10 = 256(0x100, double:1.265E-321)
            long r6 = r7 & r10
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L_0x0099
            boolean r13 = r13.hasCustomThemePkg(r14)
            goto L_0x009f
        L_0x0099:
            boolean r13 = r13.hasDataThemePkg(r14)
            goto L_0x009f
        L_0x009e:
            r13 = r2
        L_0x009f:
            if (r13 == 0) goto L_0x00aa
            int r13 = r1.uiMode
            r13 = r13 & 48
            r14 = 32
            if (r13 == r14) goto L_0x00aa
            r2 = r9
        L_0x00aa:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.theme.COUIThemeOverlay.isRejectTheme(android.content.Context):boolean");
    }

    public void setThemeOverlay(@IdRes int i, @StyleRes int i2) {
        synchronized (this.themeOverlays) {
            this.themeOverlays.put(i, i2);
        }
    }

    public boolean shouldResetTheme(Configuration configuration) {
        long cOUITheme = getCOUITheme(configuration);
        if ((2147483647L & cOUITheme) == 0 || (cOUITheme & 262144) != 0) {
            return true;
        }
        return false;
    }
}
