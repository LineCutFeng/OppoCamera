package com.coui.appcompat.soundloadutil;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.annotation.WorkerThread;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.uiutil.COUIWorkHandler;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.wn4;
import com.oplus.aiunit.vision.zr2;

/* loaded from: classes5.dex */
public class COUIAsyncSoundUtil {
    private static final boolean COUI_DEBUG;
    public static final int FLAG_BYPASS_MUTE;
    private static final String TAG;
    private static COUIAsyncSoundUtil sInstance;
    private final Context mContext;
    private volatile SoundPool mSoundPool = null;
    private final SparseIntArray mSoundMap = new SparseIntArray();

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        COUI_DEBUG = z;
    }

    private COUIAsyncSoundUtil(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private static void ensureSoundPoolInstance() {
        if (sInstance.mSoundPool == null) {
            if (COUI_DEBUG) {
                Log.d(TAG, "init sound pool");
            }
            sInstance.initSoundPool();
        }
    }

    @WorkerThread
    private void initSoundPool() {
        boolean z = COUI_DEBUG;
        if (z) {
            Log.d(TAG, "init sound pool begin");
        }
        SoundPool.Builder builder = new SoundPool.Builder();
        AudioAttributes build = new AudioAttributes.Builder().setFlags(128).setLegacyStreamType(1).build();
        builder.setMaxStreams(10);
        builder.setAudioAttributes(build);
        this.mSoundPool = builder.build();
        if (z) {
            Log.d(TAG, "init sound pool end");
        }
    }

    public static /* synthetic */ void lambda$register$0(int[] iArr) {
        ensureSoundPoolInstance();
        if (COUI_DEBUG) {
            Log.d(TAG, "sound pool initialized, load sound file");
        }
        for (int i : iArr) {
            COUIAsyncSoundUtil cOUIAsyncSoundUtil = sInstance;
            cOUIAsyncSoundUtil.loadSoundFile(cOUIAsyncSoundUtil.mContext, i);
        }
    }

    @WorkerThread
    private void loadSoundFile(Context context, int i) {
        boolean z = COUI_DEBUG;
        if (z) {
            zr2.c("load sound file id = ", i, TAG);
        }
        if (this.mSoundMap.indexOfKey(i) < 0 || this.mSoundMap.get(i) == 0) {
            this.mSoundMap.put(i, this.mSoundPool.load(context, i, 0));
        } else if (z) {
            Log.d(TAG, i + " already loaded");
        }
    }

    public static void play(Context context, int i, float f, float f2, int i2, int i3, float f3) {
        if (sInstance.mSoundPool != null && querySoundEffectsEnabled(context)) {
            sInstance.playSound(i, f, f2, i2, i3, f3);
        }
    }

    private void playSound(int i, float f, float f2, int i2, int i3, float f3) {
        int i4 = this.mSoundMap.get(i);
        if (COUI_DEBUG) {
            zr2.c("soundId = ", i4, TAG);
        }
        if (i4 != 0) {
            this.mSoundPool.play(i4, f, f2, i2, i3, f3);
        }
    }

    private static boolean querySoundEffectsEnabled(Context context) {
        if (Settings.System.getInt(context.getContentResolver(), "sound_effects_enabled", 0) != 0) {
            return true;
        }
        return false;
    }

    public static void register(Context context, int... iArr) {
        boolean z = COUI_DEBUG;
        if (z) {
            ci5.a(new StringBuilder("register, sound file num: "), iArr.length, TAG);
        }
        if (sInstance == null) {
            if (z) {
                Log.d(TAG, "init util");
            }
            sInstance = new COUIAsyncSoundUtil(context);
        }
        COUIWorkHandler.getInstance(1).start(new wn4(iArr, 1));
    }
}
