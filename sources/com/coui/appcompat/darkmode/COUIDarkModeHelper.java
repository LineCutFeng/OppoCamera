package com.coui.appcompat.darkmode;

import android.app.Application;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.Color;
import android.provider.Settings;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class COUIDarkModeHelper {
    private static final String KEY_BACKGROUNDMAXL = "DarkMode_BackgroundMaxL";
    private static final String KEY_DIALOGBGMAXL = "DarkMode_DialogBgMaxL";
    private static final String KEY_FOREGROUNDMINL = "DarkMode_ForegroundMinL";
    private float mSystemDarkModeDialogBgMaxL = -1.0f;
    private float mSystemDarkModeBackgroundMaxL = -1.0f;
    private float mSystemDarkModeForegroundMinL = -1.0f;
    private List<ICOUIDarkColorObserver> mObservers = new ArrayList();

    /* loaded from: classes5.dex */
    public static class Holder {
        static COUIDarkModeHelper INSTANCE = new COUIDarkModeHelper();

        private Holder() {
        }
    }

    /* loaded from: classes5.dex */
    public interface ICOUIDarkColorObserver {
        void onBackgroundChange();

        void onDialogBackgroundChange();

        void onForegroundChange();
    }

    public static COUIDarkModeHelper getInstance() {
        return Holder.INSTANCE;
    }

    private void initObserver(final Context context) {
        this.mSystemDarkModeDialogBgMaxL = Settings.Global.getFloat(context.getContentResolver(), KEY_DIALOGBGMAXL, -1.0f);
        this.mSystemDarkModeBackgroundMaxL = Settings.Global.getFloat(context.getContentResolver(), KEY_BACKGROUNDMAXL, -1.0f);
        this.mSystemDarkModeForegroundMinL = Settings.Global.getFloat(context.getContentResolver(), KEY_FOREGROUNDMINL, -1.0f);
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor(KEY_DIALOGBGMAXL), true, new ContentObserver(null) { // from class: com.coui.appcompat.darkmode.COUIDarkModeHelper.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
                COUIDarkModeHelper.this.mSystemDarkModeDialogBgMaxL = Settings.Global.getFloat(context.getContentResolver(), COUIDarkModeHelper.KEY_DIALOGBGMAXL, -1.0f);
                COUIDarkModeHelper.this.notifyDialogBackgroundObserver();
            }
        });
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor(KEY_BACKGROUNDMAXL), true, new ContentObserver(null) { // from class: com.coui.appcompat.darkmode.COUIDarkModeHelper.2
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
                COUIDarkModeHelper.this.mSystemDarkModeBackgroundMaxL = Settings.Global.getFloat(context.getContentResolver(), COUIDarkModeHelper.KEY_BACKGROUNDMAXL, -1.0f);
                COUIDarkModeHelper.this.notifyBackgroundObserver();
            }
        });
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor(KEY_FOREGROUNDMINL), true, new ContentObserver(null) { // from class: com.coui.appcompat.darkmode.COUIDarkModeHelper.3
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
                COUIDarkModeHelper.this.mSystemDarkModeForegroundMinL = Settings.Global.getFloat(context.getContentResolver(), COUIDarkModeHelper.KEY_FOREGROUNDMINL, -1.0f);
                COUIDarkModeHelper.this.notifyForegroundObserver();
            }
        });
    }

    /* access modifiers changed from: private */
    public void notifyBackgroundObserver() {
        List<ICOUIDarkColorObserver> list = this.mObservers;
        if (!(list == null || list.size() == 0)) {
            for (ICOUIDarkColorObserver iCOUIDarkColorObserver : this.mObservers) {
                iCOUIDarkColorObserver.onBackgroundChange();
            }
        }
    }

    /* access modifiers changed from: private */
    public void notifyDialogBackgroundObserver() {
        List<ICOUIDarkColorObserver> list = this.mObservers;
        if (!(list == null || list.size() == 0)) {
            for (ICOUIDarkColorObserver iCOUIDarkColorObserver : this.mObservers) {
                iCOUIDarkColorObserver.onDialogBackgroundChange();
            }
        }
    }

    /* access modifiers changed from: private */
    public void notifyForegroundObserver() {
        List<ICOUIDarkColorObserver> list = this.mObservers;
        if (!(list == null || list.size() == 0)) {
            for (ICOUIDarkColorObserver iCOUIDarkColorObserver : this.mObservers) {
                iCOUIDarkColorObserver.onForegroundChange();
            }
        }
    }

    public void addObserver(COUIDarkColorObserver cOUIDarkColorObserver) {
        if (cOUIDarkColorObserver != null && !this.mObservers.contains(cOUIDarkColorObserver)) {
            this.mObservers.add(cOUIDarkColorObserver);
        }
    }

    public void attach(Application application) {
        initObserver(application.getApplicationContext());
    }

    public int getBackgroundColor() {
        return makeDark(-1);
    }

    public int getDialogBackgroundColor() {
        return makeDialogDark(-1);
    }

    public int getForegroundColor() {
        return makeLight(ViewCompat.MEASURED_STATE_MASK);
    }

    public int makeDark(int i) {
        float f = this.mSystemDarkModeBackgroundMaxL;
        double[] dArr = new double[3];
        ColorUtils.colorToLAB(i, dArr);
        double d = dArr[0];
        double d2 = 100.0d - d;
        if (d2 >= d) {
            return i;
        }
        if (f != -1.0f) {
            d2 = ((d2 / 50.0d) * ((double) (50.0f - f))) + ((double) f);
        }
        dArr[0] = d2;
        int LABToColor = ColorUtils.LABToColor(d2, dArr[1], dArr[2]);
        return Color.argb(Color.alpha(i), Color.red(LABToColor), Color.green(LABToColor), Color.blue(LABToColor));
    }

    public int makeDialogDark(int i) {
        float f = this.mSystemDarkModeDialogBgMaxL;
        double[] dArr = new double[3];
        ColorUtils.colorToLAB(i, dArr);
        double d = dArr[0];
        double d2 = 100.0d - d;
        if (d2 >= d) {
            return i;
        }
        if (f != -1.0f) {
            d2 = ((d2 / 50.0d) * ((double) (50.0f - f))) + ((double) f);
        }
        dArr[0] = d2;
        int LABToColor = ColorUtils.LABToColor(d2, dArr[1], dArr[2]);
        return Color.argb(Color.alpha(i), Color.red(LABToColor), Color.green(LABToColor), Color.blue(LABToColor));
    }

    public int makeLight(int i) {
        float f = this.mSystemDarkModeForegroundMinL;
        double[] dArr = new double[3];
        ColorUtils.colorToLAB(i, dArr);
        double d = dArr[0];
        double d2 = 100.0d - d;
        if (d2 <= d) {
            return i;
        }
        if (f != -1.0f) {
            d2 = (((d2 - 50.0d) / 50.0d) * ((double) (f - 50.0f))) + 50.0d;
        }
        dArr[0] = d2;
        int LABToColor = ColorUtils.LABToColor(d2, dArr[1], dArr[2]);
        return Color.argb(Color.alpha(i), Color.red(LABToColor), Color.green(LABToColor), Color.blue(LABToColor));
    }

    public void removeObserver(COUIDarkColorObserver cOUIDarkColorObserver) {
        if (cOUIDarkColorObserver != null) {
            this.mObservers.remove(cOUIDarkColorObserver);
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class COUIDarkColorObserver implements ICOUIDarkColorObserver {
        @Override // com.coui.appcompat.darkmode.COUIDarkModeHelper.ICOUIDarkColorObserver
        public void onBackgroundChange() {
        }

        @Override // com.coui.appcompat.darkmode.COUIDarkModeHelper.ICOUIDarkColorObserver
        public void onDialogBackgroundChange() {
        }

        @Override // com.coui.appcompat.darkmode.COUIDarkModeHelper.ICOUIDarkColorObserver
        public void onForegroundChange() {
        }
    }

    private void COUIDarkModeHelper() {
    }
}
