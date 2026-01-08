package com.oplus.dmp.sdk.index.config;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.ogc;
import com.oplus.dmp.sdk.common.StorageUtils;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.CollectionUtils;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.dmp.sdk.index.config.FieldConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class IndexConfig implements IIndexConfig {
    private final List<FieldConfig> mFields;
    private final int mMaxDocumentCount;
    private final int mMaxPositionCount;
    private final long mMaxStorageSize;
    private final int mSupportVectorContentLimit;
    private final int mVersion;

    /* renamed from: com.oplus.dmp.sdk.index.config.IndexConfig$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$oplus$dmp$sdk$index$config$DataType;

        static {
            int[] iArr = new int[DataType.values().length];
            $SwitchMap$com$oplus$dmp$sdk$index$config$DataType = iArr;
            try {
                iArr[DataType.DATA_TYPE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class Builder {
        private static final FieldConfig CHECKSUM_FIELD = new FieldConfig(FieldConfig.Builder.getDefaultChecksumFieldConfig());
        private static final String TAG = "IndexConfig.Builder";
        private String mJsonConfig;
        private int mVersion;
        public final List<FieldConfig> mFieldConfigs = new ArrayList();
        private long mMaxStorageSize = 0;
        private int mMaxDocumentCount = 200000;
        private int mMaxPositionCount = 0;
        private int mSupportVectorContentLimit = -1;

        private void check() {
            checkStorage();
            checkDocumentCount();
            checkPositionCount();
            checkDuplicatedFields();
            checkSearchFields();
            checkIdentification();
            checkChecksum();
            checkFieldCount();
        }

        private void checkChecksum() {
            boolean z;
            Iterator<FieldConfig> it = this.mFieldConfigs.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                FieldConfig next = it.next();
                if ("checksum".equals(next.getName())) {
                    if (CHECKSUM_FIELD.equals(next)) {
                        z = true;
                    } else {
                        throw new ConfigException("Error Checksum field:" + next);
                    }
                }
            }
            if (!z) {
                this.mFieldConfigs.add(CHECKSUM_FIELD);
            }
        }

        private void checkDocumentCount() {
            int i = this.mMaxDocumentCount;
            if (i > 1000000) {
                Logger.w(TAG, cic.a(new StringBuilder("MaxDocumentCount ["), this.mMaxDocumentCount, "] is larger than 1000000, reset to max:1000000"), new Object[0]);
                this.mMaxDocumentCount = 1000000;
            } else if (i <= 0) {
                Logger.w(TAG, cic.a(new StringBuilder("MaxDocumentCount ["), this.mMaxDocumentCount, "] is invalid, reset to default:200000"), new Object[0]);
                this.mMaxDocumentCount = 200000;
            }
        }

        private void checkDuplicatedFields() {
            HashSet hashSet = new HashSet(this.mFieldConfigs.size());
            for (FieldConfig fieldConfig : this.mFieldConfigs) {
                String name = fieldConfig.getName();
                if (!hashSet.contains(name)) {
                    hashSet.add(name);
                } else {
                    throw new ConfigException(lda.b("Duplicated field:", name));
                }
            }
        }

        private void checkFieldCount() {
            if (this.mFieldConfigs.size() > 100) {
                throw new ConfigException("field count [" + this.mFieldConfigs.size() + "] is larger than max [100]");
            }
        }

        private void checkIdentification() {
            DataType dataType;
            Iterator<FieldConfig> it = this.mFieldConfigs.iterator();
            while (true) {
                if (!it.hasNext()) {
                    dataType = null;
                    break;
                }
                FieldConfig next = it.next();
                if ("identification".equals(next.getName())) {
                    dataType = next.getType();
                    break;
                }
            }
            if (dataType == null) {
                dataType = DataType.DATA_TYPE_STRING;
                this.mFieldConfigs.add(new FieldConfig(FieldConfig.Builder.getDefaultIdentificationFieldConfig(dataType)));
            }
            int i = AnonymousClass1.$SwitchMap$com$oplus$dmp$sdk$index$config$DataType[dataType.ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                throw new ConfigException("Error Identification type:" + dataType + ", only support:int long String");
            }
        }

        private void checkPositionCount() {
            for (FieldConfig fieldConfig : this.mFieldConfigs) {
                if (fieldConfig.getMaxPositionCount() > this.mMaxPositionCount) {
                    this.mMaxPositionCount = fieldConfig.getMaxPositionCount();
                }
            }
        }

        private void checkSearchFields() {
            boolean z = false;
            for (int i = 0; i < this.mFieldConfigs.size() && !z; i++) {
                z = !CollectionUtils.isEmpty(this.mFieldConfigs.get(i).getTokenizers());
            }
            if (!z) {
                Logger.w(TAG, "No search field", new Object[0]);
            }
        }

        private void checkStorage() {
            float dataDirectorySize = (float) StorageUtils.getDataDirectorySize();
            long j = (long) (0.01f * dataDirectorySize);
            long j2 = this.mMaxStorageSize;
            if (j2 > j) {
                StringBuilder sb = new StringBuilder("MaxStorageSize [");
                sb.append(this.mMaxStorageSize);
                ogc.b(sb, "] is larger than ", j, ", reset to max:");
                sb.append(j);
                Logger.w(TAG, sb.toString(), new Object[0]);
                this.mMaxStorageSize = j;
            } else if (j2 <= 0) {
                long j3 = (long) (dataDirectorySize * 0.001f);
                StringBuilder sb2 = new StringBuilder("MaxStorageSize [");
                sb2.append(this.mMaxStorageSize);
                Logger.w(TAG, lp6.b(sb2, "] is invalid, reset to default:", j3), new Object[0]);
                this.mMaxStorageSize = j3;
            }
        }

        private void parseJsonConfig() {
            if (!TextUtils.isEmpty(this.mJsonConfig)) {
                try {
                    JSONObject jSONObject = new JSONObject(this.mJsonConfig);
                    if (jSONObject.has("version")) {
                        setVersion(jSONObject.getInt("version"));
                    }
                    if (jSONObject.has(IndexProtocol.CONFIG_MAX_STORAGE)) {
                        setMaxStorageSize(jSONObject.getLong(IndexProtocol.CONFIG_MAX_STORAGE));
                    }
                    if (jSONObject.has(IndexProtocol.CONFIG_MAX_DOC_CNT)) {
                        setMaxDocumentCount(jSONObject.getInt(IndexProtocol.CONFIG_MAX_DOC_CNT));
                    }
                    if (jSONObject.has(IndexProtocol.CONFIG_MAX_POS_CNT)) {
                        setMaxPositionCount(jSONObject.getInt(IndexProtocol.CONFIG_MAX_POS_CNT));
                    }
                    if (jSONObject.has(IndexProtocol.CONFIG_SUPPORT_VECTOR_CONTENT_LIMIT)) {
                        setSupportVectorContentLimit(jSONObject.getInt(IndexProtocol.CONFIG_SUPPORT_VECTOR_CONTENT_LIMIT));
                    }
                    if (jSONObject.has(IndexProtocol.CONFIG_FIELDS)) {
                        JSONArray jSONArray = jSONObject.getJSONArray(IndexProtocol.CONFIG_FIELDS);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            addField(new FieldConfig.Builder().setJsonConfig(jSONArray.getString(i)).build());
                        }
                    }
                } catch (JSONException e) {
                    throw new ConfigException(e);
                }
            }
        }

        private void setMaxPositionCount(int i) {
            this.mMaxPositionCount = i;
        }

        public Builder addField(FieldConfig fieldConfig) {
            this.mFieldConfigs.add(fieldConfig);
            return this;
        }

        public IndexConfig build() {
            parseJsonConfig();
            check();
            return new IndexConfig(this.mVersion, this.mMaxStorageSize, this.mMaxDocumentCount, this.mMaxPositionCount, this.mSupportVectorContentLimit, this.mFieldConfigs, 0);
        }

        public Builder setJsonConfig(String str) {
            this.mJsonConfig = str;
            return this;
        }

        public Builder setMaxDocumentCount(int i) {
            this.mMaxDocumentCount = i;
            return this;
        }

        public Builder setMaxStorageSize(long j) {
            this.mMaxStorageSize = j;
            return this;
        }

        public void setSupportVectorContentLimit(int i) {
            this.mSupportVectorContentLimit = i;
        }

        public Builder setVersion(int i) {
            this.mVersion = i;
            return this;
        }
    }

    public /* synthetic */ IndexConfig(int i, long j, int i2, int i3, int i4, List list, int i5) {
        this(i, j, i2, i3, i4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IndexConfig indexConfig = (IndexConfig) obj;
        if (this.mVersion == indexConfig.mVersion && this.mMaxStorageSize == indexConfig.mMaxStorageSize && this.mMaxDocumentCount == indexConfig.mMaxDocumentCount && this.mMaxPositionCount == indexConfig.mMaxPositionCount && this.mSupportVectorContentLimit == indexConfig.mSupportVectorContentLimit && Objects.equals(this.mFields, indexConfig.mFields)) {
            return true;
        }
        return false;
    }

    public FieldConfig getFieldConfig(String str) {
        for (FieldConfig fieldConfig : this.mFields) {
            if (fieldConfig.getName().equals(str)) {
                return fieldConfig;
            }
        }
        return null;
    }

    public List<FieldConfig> getFieldConfigs() {
        return this.mFields;
    }

    public DataType getFieldDataType(String str) {
        FieldConfig fieldConfig;
        if (TextUtils.isEmpty(str) || (fieldConfig = getFieldConfig(str)) == null) {
            return null;
        }
        return fieldConfig.getType();
    }

    public int getMaxDocumentCount() {
        return this.mMaxDocumentCount;
    }

    public int getMaxPositionCount() {
        return this.mMaxPositionCount;
    }

    public long getMaxStorageSize() {
        return this.mMaxStorageSize;
    }

    public int getSupportVectorContentLimit() {
        return this.mSupportVectorContentLimit;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mVersion), Long.valueOf(this.mMaxStorageSize), Integer.valueOf(this.mMaxDocumentCount), Integer.valueOf(this.mMaxPositionCount), Integer.valueOf(this.mSupportVectorContentLimit), this.mFields);
    }

    public String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", this.mVersion);
        jSONObject.put(IndexProtocol.CONFIG_MAX_STORAGE, this.mMaxStorageSize);
        jSONObject.put(IndexProtocol.CONFIG_MAX_DOC_CNT, this.mMaxDocumentCount);
        jSONObject.put(IndexProtocol.CONFIG_MAX_POS_CNT, this.mMaxPositionCount);
        jSONObject.put(IndexProtocol.CONFIG_SUPPORT_VECTOR_CONTENT_LIMIT, this.mSupportVectorContentLimit);
        jSONObject.put(IndexProtocol.CONFIG_STRUCTURE_VERSION, 1);
        JSONArray jSONArray = new JSONArray();
        for (FieldConfig fieldConfig : this.mFields) {
            jSONArray.put(fieldConfig.toJsonString());
        }
        jSONObject.put(IndexProtocol.CONFIG_FIELDS, jSONArray);
        return jSONObject.toString();
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("IndexConfig{mVersion=");
        sb.append(this.mVersion);
        sb.append(", mMaxStorageSize=");
        sb.append(this.mMaxStorageSize);
        sb.append(", mMaxDocumentCount=");
        sb.append(this.mMaxDocumentCount);
        sb.append(", mMaxPositionCount=");
        sb.append(this.mMaxPositionCount);
        sb.append(", mSupportVectorContentLimit=");
        sb.append(this.mSupportVectorContentLimit);
        sb.append(", mFields=");
        return irl.a(sb, this.mFields, '}');
    }

    private IndexConfig(int i, long j, int i2, int i3, int i4, List<FieldConfig> list) {
        this.mVersion = i;
        this.mMaxStorageSize = j;
        this.mMaxDocumentCount = i2;
        this.mMaxPositionCount = i3;
        this.mSupportVectorContentLimit = i4;
        this.mFields = list;
    }
}
