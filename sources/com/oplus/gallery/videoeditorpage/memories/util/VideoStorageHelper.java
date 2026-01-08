package com.oplus.gallery.videoeditorpage.memories.util;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.rdn;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.wcl;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;

/* loaded from: classes11.dex */
public final class VideoStorageHelper {

    /* renamed from: a  reason: collision with root package name */
    public static tt7 f15692a;
    public static tt7 b;
    public static tt7 c;
    public static tt7 d;

    /* loaded from: classes11.dex */
    public enum VideoType {
        MEMORIES,
        VIDEO_EDITOR
    }

    /* loaded from: classes11.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15693a;

        static {
            int[] iArr = new int[VideoType.values().length];
            f15693a = iArr;
            try {
                iArr[VideoType.MEMORIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15693a[VideoType.VIDEO_EDITOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static void a(VideoType videoType, OplusEnvironment.StorageType storageType, String str) {
        int i = a.f15693a[videoType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (OplusEnvironment.StorageType.PHONE_STORAGE.equals(storageType)) {
                    if (str != null) {
                        c = pv7.h(storageType, str);
                    } else if (c == null) {
                        c = pv7.h(storageType, null);
                    }
                } else if (str != null) {
                    d = pv7.h(storageType, str);
                } else if (d == null) {
                    d = pv7.h(storageType, null);
                }
            }
        } else if (OplusEnvironment.StorageType.PHONE_STORAGE.equals(storageType)) {
            if (f15692a == null) {
                f15692a = pv7.h(storageType, str);
            }
        } else if (b == null) {
            b = pv7.h(storageType, str);
        }
    }

    public static tt7 b(Context context, VideoType videoType, String str, int i) {
        tt7 tt7;
        tt7 tt72;
        OplusEnvironment.StorageType storageType = OplusEnvironment.StorageType.PHONE_STORAGE;
        a(videoType, storageType, str);
        VideoType videoType2 = VideoType.MEMORIES;
        if (videoType == videoType2) {
            tt7 = f15692a;
        } else {
            tt7 = c;
        }
        if (!StorageLimitHelper.f(storageType, 104857600)) {
            if (!OplusEnvironment.n()) {
                if (i != -1) {
                    kg8.K("VideoStorageHelper", "checkStorageEnough show phone storage no space dialog.", null);
                    wcl.c(context, storageType, StorageLimitHelper.State.NO_SPACE, i);
                } else {
                    kg8.K("VideoStorageHelper", "checkStorageEnough phone storage no space", null);
                }
                return null;
            }
            OplusEnvironment.StorageType storageType2 = OplusEnvironment.StorageType.SDCARD_STORAGE;
            a(videoType, storageType2, str);
            if (videoType == videoType2) {
                tt72 = b;
            } else {
                tt72 = d;
            }
            tt7 = tt72;
            if (!StorageLimitHelper.f(storageType2, 104857600)) {
                if (i != -1) {
                    kg8.K("VideoStorageHelper", "checkStorageEnough show sdcard storage no space dialog.", null);
                    wcl.c(context, storageType2, StorageLimitHelper.State.NO_SPACE, i);
                } else {
                    kg8.K("VideoStorageHelper", "checkStorageEnough sdcard storage no space", null);
                }
                return null;
            }
        }
        return tt7;
    }

    public static void c(Context context, VideoType videoType, String str) {
        tt7 tt7;
        tt7 tt72;
        String str2;
        if (TextUtils.isEmpty(str)) {
            if (videoType == VideoType.MEMORIES) {
                str2 = "key_memories_video_pref";
            } else {
                str2 = "key_video_editor_temp_save_name_pref";
            }
            str = rdn.e(context, str2, null);
        }
        kg8.d("VideoStorageHelper", "deleteOldVideoFile1, oldVideoName = " + str);
        if (!TextUtils.isEmpty(str)) {
            try {
                VideoType videoType2 = VideoType.MEMORIES;
                if (videoType == videoType2) {
                    tt7 = f15692a;
                } else {
                    tt7 = c;
                }
                tt7 tt73 = new tt7(tt7, str);
                if (tt73.e()) {
                    kg8.d("VideoStorageHelper", "deleteOldVideoFile1, delete oldFile = " + tt73);
                    if (!tt73.d()) {
                        kg8.I("VideoStorageHelper", "deleteOldVideoFile1, delete old file failed. oldFile = " + tt73);
                        return;
                    }
                    return;
                }
                if (videoType == videoType2) {
                    tt72 = b;
                } else {
                    tt72 = d;
                }
                tt7 tt74 = new tt7(tt72, str);
                if (tt74.e()) {
                    kg8.d("VideoStorageHelper", "deleteOldVideoFile2, delete oldFile = " + tt74);
                    if (!tt74.d()) {
                        kg8.I("VideoStorageHelper", "deleteOldVideoFile2, delete old file failed. oldFile = " + tt74);
                    }
                }
            } catch (Exception e) {
                kg8.K("VideoStorageHelper", "deleteOldVideoFile, e: ", e);
            }
        }
    }
}
