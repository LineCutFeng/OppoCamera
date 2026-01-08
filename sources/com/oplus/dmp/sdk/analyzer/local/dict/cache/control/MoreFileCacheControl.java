package com.oplus.dmp.sdk.analyzer.local.dict.cache.control;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.mb7;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.vm2;
import com.oplus.dmp.sdk.analyzer.local.dict.cache.helper.ICacheObjectHelper;
import com.oplus.dmp.sdk.analyzer.local.dict.cache.helper.SerializableCacheHelper;
import com.oplus.dmp.sdk.common.dict.DictConfig;
import com.oplus.dmp.sdk.common.exception.IllegalArgumentException;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.PrefsUtil;
import java.io.File;
import java.util.List;
import java.util.Objects;

/* loaded from: classes5.dex */
public class MoreFileCacheControl<T> extends AbstractCacheControl<T> {
    private static final String CURRENT_NON_TIME_NER_DICT_NUMBER_KEY = "current_non_time_ner_dict_number_key";
    private static final String NON_TIME_NER_DICT_CACHE_FILE_NAME = "non_time_ner_dict.cache";
    private static final String TAG = "MoreFileCacheControl";
    private List<DictConfig> mDictConfigs;

    public MoreFileCacheControl(Context context, List<DictConfig> list) {
        this(context, new SerializableCacheHelper(), list);
    }

    @Override // com.oplus.dmp.sdk.analyzer.local.dict.cache.control.AbstractCacheControl
    public String getCachePath(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(getCacheDirPath());
        String a2 = vdo.a(sb, File.separator, NON_TIME_NER_DICT_CACHE_FILE_NAME);
        Logger.d(TAG, lda.b("cachePath ：", a2), new Object[0]);
        return a2;
    }

    @Override // com.oplus.dmp.sdk.analyzer.local.dict.cache.control.AbstractCacheControl
    public boolean isAvailableCache(Context context) {
        int i = PrefsUtil.getInt(context, CURRENT_NON_TIME_NER_DICT_NUMBER_KEY, 0);
        if (i == 0) {
            Logger.d(TAG, bic.a("oldDictNumber:", i), new Object[0]);
            return false;
        } else if (i != this.mDictConfigs.size()) {
            Logger.d(TAG, dic.a(this.mDictConfigs, be8.a("oldDictNumber not equal newDictNumber,oldDictNumber:", i, ",newDictNumber:")), new Object[0]);
            return false;
        } else {
            for (DictConfig dictConfig : this.mDictConfigs) {
                String string = PrefsUtil.getString(context, getConfigNameDigest(dictConfig) + AbstractCacheControl.DICT_DIGEST_KEY, "");
                if (TextUtils.isEmpty(string)) {
                    Logger.d(TAG, "old Dict  md5 is empty", new Object[0]);
                    return false;
                }
                checkFileDigest(dictConfig);
                if (!Objects.equals(dictConfig.getDigest(), string)) {
                    String cachePath = getCachePath(context);
                    if (!TextUtils.isEmpty(cachePath)) {
                        File file = new File(cachePath);
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                    String str = TAG;
                    Logger.d(str, "file ：" + dictConfig.getFullFilePath() + ",old digest not equal new digest, old: " + string + ", new: " + dictConfig.getDigest(), new Object[0]);
                    return false;
                }
            }
            return true;
        }
    }

    @Override // com.oplus.dmp.sdk.analyzer.local.dict.cache.control.AbstractCacheControl
    public boolean isNeedCache() {
        boolean allMatch = this.mDictConfigs.stream().allMatch(new mb7(1));
        Logger.d(TAG, vm2.b("isNeedCache:", allMatch), new Object[0]);
        return allMatch;
    }

    @Override // com.oplus.dmp.sdk.analyzer.local.dict.cache.control.AbstractCacheControl
    public void saveParam() {
        Logger.d(TAG, "entry saveParam", new Object[0]);
        for (DictConfig dictConfig : this.mDictConfigs) {
            checkFileDigest(dictConfig);
            PrefsUtil.setString(this.mContext, getConfigNameDigest(dictConfig) + AbstractCacheControl.DICT_DIGEST_KEY, dictConfig.getDigest());
        }
        PrefsUtil.setInt(this.mContext, CURRENT_NON_TIME_NER_DICT_NUMBER_KEY, this.mDictConfigs.size());
    }

    public MoreFileCacheControl(Context context, ICacheObjectHelper<T> iCacheObjectHelper, List<DictConfig> list) {
        super(context, iCacheObjectHelper);
        if (list != null) {
            this.mDictConfigs = list;
            return;
        }
        throw new IllegalArgumentException("when create MoreFileCacheControl,dictConfigs is Empty", 12);
    }
}
