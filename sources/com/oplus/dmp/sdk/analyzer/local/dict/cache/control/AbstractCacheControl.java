package com.oplus.dmp.sdk.analyzer.local.dict.cache.control;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.np;
import com.oplus.aiunit.vision.o58;
import com.oplus.dmp.sdk.analyzer.local.dict.cache.helper.ICacheObjectHelper;
import com.oplus.dmp.sdk.common.dict.DictConfig;
import com.oplus.dmp.sdk.common.exception.IllegalArgumentException;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.thread.ThreadUtils;
import com.oplus.dmp.sdk.common.utils.StringUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;

/* loaded from: classes5.dex */
public abstract class AbstractCacheControl<T> {
    public static final String CACHE_FILE_NAME;
    public static final String DICT_DIGEST_KEY;
    private static final String TAG;
    private T mCache;
    public Context mContext;
    private ICacheObjectHelper<T> mFactory;

    /* renamed from: com.oplus.dmp.sdk.analyzer.local.dict.cache.control.AbstractCacheControl$1 */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$oplus$dmp$sdk$common$dict$DictConfig$FileLocationType;

        static {
            int[] iArr = new int[DictConfig.FileLocationType.values().length];
            $SwitchMap$com$oplus$dmp$sdk$common$dict$DictConfig$FileLocationType = iArr;
            try {
                iArr[DictConfig.FileLocationType.SYSTEM_FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$common$dict$DictConfig$FileLocationType[DictConfig.FileLocationType.ASSETS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AbstractCacheControl(Context context, ICacheObjectHelper<T> iCacheObjectHelper) {
        if (iCacheObjectHelper == null) {
            throw new IllegalArgumentException("when create AbstractCacheControl,factory is Empty", 9);
        } else if (context != null) {
            this.mFactory = iCacheObjectHelper;
            this.mContext = context.getApplicationContext();
        } else {
            throw new IllegalArgumentException("when create AbstractCacheControl,context is Empty", 10);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$writeCache$0(Object obj) {
        Context context;
        String str = TAG;
        Log.d(str, "entry writeCache thread");
        if (obj != 0) {
            try {
                this.mCache = obj;
                if (!isNeedCache()) {
                    Log.d(str, "do not need cache");
                    return;
                }
                ICacheObjectHelper<T> iCacheObjectHelper = this.mFactory;
                if (iCacheObjectHelper != null && (context = this.mContext) != null && iCacheObjectHelper.putCache(getCachePath(context), this.mCache)) {
                    saveParam();
                }
            } catch (Exception e) {
                String str2 = TAG;
                Logger.e(str2, "write cache error, e :" + e.toString(), new Object[0]);
            }
        }
    }

    public void checkFileDigest(DictConfig dictConfig) {
        String str = TAG;
        Log.d(str, "entry checkFileDigest");
        if (!StringUtils.isEmpty(dictConfig.getDigest())) {
            Log.d(str, "DictConfig has digest");
            return;
        }
        String fullFilePath = getFullFilePath(dictConfig);
        int i = AnonymousClass1.$SwitchMap$com$oplus$dmp$sdk$common$dict$DictConfig$FileLocationType[dictConfig.getFileLocationType().ordinal()];
        if (i == 1) {
            File file = new File(fullFilePath);
            if (!file.exists()) {
                Logger.w(str, if3.a("dict file ", fullFilePath, " not exist"), new Object[0]);
            } else if (!file.canRead()) {
                Logger.w(str, lda.b("can not read dict file from ", fullFilePath), new Object[0]);
            } else if (!file.isFile()) {
                Logger.w(str, lda.b("dict file is not file,filename ", fullFilePath), new Object[0]);
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fullFilePath);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                    dictConfig.setDigest(new String(Hex.encodeHex(DigestUtils.md5(bufferedInputStream))));
                    bufferedInputStream.close();
                    fileInputStream.close();
                } catch (IOException e) {
                    Logger.e(TAG, "read file digest of system file ", e);
                }
            }
        } else if (i != 2) {
            Logger.e(str, "read file digest, no such type: " + dictConfig.getFileLocationType(), new Object[0]);
        } else {
            try {
                InputStream open = this.mContext.getAssets().open(fullFilePath);
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(open);
                try {
                    dictConfig.setDigest(new String(Hex.encodeHex(DigestUtils.md5(bufferedInputStream2))));
                    bufferedInputStream2.close();
                    if (open != null) {
                        open.close();
                    }
                } catch (Throwable th) {
                    try {
                        bufferedInputStream2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                Logger.e(TAG, "read file digest of asset file ", e2);
            }
        }
    }

    public T getCache() {
        String str = TAG;
        Log.d(str, "entry getCache");
        if (this.mCache != null) {
            Log.d(str, "cache not empty");
            return this.mCache;
        } else if (!isNeedCache()) {
            Log.d(str, "do not need cache");
            return null;
        } else if (this.mFactory == null) {
            Log.d(str, "mFactory is not null");
            return null;
        } else {
            Context context = this.mContext;
            if (context == null) {
                Log.d(str, "context is not null");
                return null;
            }
            File file = new File(getCachePath(context));
            if (!file.exists() || !file.isFile()) {
                Log.d(str, "cache file does not exists or cache file is not file");
                return null;
            } else if (!isAvailableCache(this.mContext)) {
                Log.d(str, "dict file has changed");
                return null;
            } else {
                T cache = this.mFactory.getCache(getCachePath(this.mContext));
                this.mCache = cache;
                return cache;
            }
        }
    }

    public String getCacheDirPath() {
        File cacheDir = this.mContext.getApplicationContext().getCacheDir();
        if (cacheDir != null) {
            String absolutePath = cacheDir.getAbsolutePath();
            if (!TextUtils.isEmpty(absolutePath)) {
                return absolutePath;
            }
            throw new IllegalArgumentException("when create MoreFileCacheControl,dictConfigs is Empty", 14);
        }
        throw new IllegalArgumentException("when create MoreFileCacheControl,dictConfigs is Empty", 13);
    }

    public abstract String getCachePath(Context context);

    public String getCachePath(Context context, String str, DictConfig dictConfig) {
        if (TextUtils.isEmpty(str)) {
            str = getConfigNameDigest(dictConfig);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getCacheDirPath());
        return o58.a(sb, File.separator, str, CACHE_FILE_NAME);
    }

    public String getConfigNameDigest(DictConfig dictConfig) {
        return StringUtils.getDigest(dictConfig.getDictName());
    }

    public String getFullFilePath(DictConfig dictConfig) {
        return dictConfig.getFullFilePath();
    }

    public abstract boolean isAvailableCache(Context context);

    public abstract boolean isNeedCache();

    public abstract void saveParam();

    public void writeCache(T t) {
        Log.d(TAG, "entry writeCache");
        ThreadUtils.execute(new np(0, this, t));
    }
}
