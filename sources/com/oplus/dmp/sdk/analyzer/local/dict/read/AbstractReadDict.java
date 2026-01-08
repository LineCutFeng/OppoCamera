package com.oplus.dmp.sdk.analyzer.local.dict.read;

import com.oplus.dmp.sdk.analyzer.local.dict.reader.AbstractReader;
import com.oplus.dmp.sdk.analyzer.normalize.INormalize;
import com.oplus.dmp.sdk.analyzer.normalize.UpperToLowerNormalize;
import com.oplus.dmp.sdk.common.exception.IllegalArgumentException;
import com.oplus.dmp.sdk.common.log.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

/* loaded from: classes5.dex */
public abstract class AbstractReadDict<T> {
    private static final String TAG = "AbstractReadDict";
    public T mData;
    private AbstractReader mFileReader;
    private INormalize mNormalize;

    public AbstractReadDict(T t, AbstractReader abstractReader) {
        this(t, abstractReader, new UpperToLowerNormalize());
    }

    public abstract void clear(T t);

    public T getDict() {
        return this.mData;
    }

    public abstract void handleLine(String str, T t);

    public boolean initDict() {
        Logger.d(TAG, "entry initDict", new Object[0]);
        clear(this.mData);
        try {
            Reader reader = this.mFileReader.getReader();
            BufferedReader bufferedReader = new BufferedReader(reader);
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                INormalize iNormalize = this.mNormalize;
                if (iNormalize != null) {
                    readLine = iNormalize.normalize(readLine);
                }
                handleLine(readLine, this.mData);
            }
            bufferedReader.close();
            if (reader == null) {
                return true;
            }
            reader.close();
            return true;
        } catch (IOException e) {
            Logger.e(TAG, "init dict failure getDictList:due to IOException:", e);
            return false;
        }
    }

    public AbstractReadDict(T t, AbstractReader abstractReader, INormalize iNormalize) {
        if (t == null) {
            throw new IllegalArgumentException("when create AbstractDictFileReader,data is empty", 3);
        } else if (abstractReader != null) {
            this.mData = t;
            this.mFileReader = abstractReader;
            this.mNormalize = iNormalize;
        } else {
            throw new IllegalArgumentException("when create AbstractDictFileReader,fileReader is Empty", 4);
        }
    }
}
