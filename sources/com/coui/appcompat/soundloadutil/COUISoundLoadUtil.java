package com.coui.appcompat.soundloadutil;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.provider.Settings;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class COUISoundLoadUtil {
    public static final int FLAG_BYPASS_MUTE = 128;
    private static COUISoundLoadUtil sInstance;
    private HashMap<Integer, Integer> mSoundMap = new HashMap<>();
    private SoundPool mSoundPool;

    private COUISoundLoadUtil() {
        initSoundPool();
    }

    public static synchronized COUISoundLoadUtil getInstance() {
        COUISoundLoadUtil cOUISoundLoadUtil;
        synchronized (COUISoundLoadUtil.class) {
            if (sInstance == null) {
                sInstance = new COUISoundLoadUtil();
            }
            cOUISoundLoadUtil = sInstance;
        }
        return cOUISoundLoadUtil;
    }

    private void initSoundPool() {
        SoundPool.Builder builder = new SoundPool.Builder();
        AudioAttributes build = new AudioAttributes.Builder().setFlags(128).setLegacyStreamType(1).build();
        builder.setMaxStreams(10);
        builder.setAudioAttributes(build);
        this.mSoundPool = builder.build();
    }

    private boolean querySoundEffectsEnabled(Context context) {
        if (Settings.System.getInt(context.getContentResolver(), "sound_effects_enabled", 0) != 0) {
            return true;
        }
        return false;
    }

    public int loadFile(String str, int i) {
        return this.mSoundPool.load(str, i);
    }

    public int loadSoundFile(Context context, int i) {
        if (this.mSoundMap.containsKey(Integer.valueOf(i))) {
            return this.mSoundMap.get(Integer.valueOf(i)).intValue();
        }
        int load = this.mSoundPool.load(context, i, 0);
        this.mSoundMap.put(Integer.valueOf(i), Integer.valueOf(load));
        return load;
    }

    public void play(Context context, int i, float f, float f2, int i2, int i3, float f3) {
        if (querySoundEffectsEnabled(context)) {
            this.mSoundPool.play(i, f, f2, i2, i3, f3);
        }
    }

    public void setCompleteListener(SoundPool.OnLoadCompleteListener onLoadCompleteListener) {
        this.mSoundPool.setOnLoadCompleteListener(onLoadCompleteListener);
    }
}
