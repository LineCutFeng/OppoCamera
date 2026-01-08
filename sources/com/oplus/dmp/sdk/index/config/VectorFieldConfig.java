package com.oplus.dmp.sdk.index.config;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.vdo;
import com.oplus.dmp.sdk.aisearch.chunk.ChunkGetterFactory;
import com.oplus.dmp.sdk.aisearch.chunk.ChunkSetterFactory;
import com.oplus.dmp.sdk.aisearch.chunk.GetterAndSetterChunkConverter;
import com.oplus.dmp.sdk.aisearch.chunk.IChunkGetter;
import com.oplus.dmp.sdk.aisearch.chunk.IChunkSetter;
import com.oplus.dmp.sdk.aisearch.chunk.OnlyGetterChunkConverter;
import com.oplus.dmp.sdk.analyzer.tokenizer.IRemoteTokenizer;
import com.oplus.dmp.sdk.analyzer.tokenizer.RemoteTokenizerFactory;
import com.oplus.dmp.sdk.common.exception.ParseException;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.CollectionUtils;
import com.oplus.dmp.sdk.common.utils.StringUtils;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Keep
/* loaded from: classes5.dex */
public class VectorFieldConfig {
    private static final String TAG = "VectorFieldConfig";
    private Builder mBuilder;
    private IChunkGetter mChunkGetter;
    private IChunkSetter mChunkSetter;
    private Object mDefaultValue;
    private boolean mIsSearchDocLevel;
    private boolean mIsVector;
    private boolean mIsVectorDocLevel;
    private int mMaxPositionCount;
    private String mName;
    private boolean mNullable;
    private boolean mStored;
    private List<IRemoteTokenizer> mTokenizers;
    private DataType mType;

    /* renamed from: com.oplus.dmp.sdk.index.config.VectorFieldConfig$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$oplus$dmp$sdk$index$config$DataType;

        static {
            int[] iArr = new int[DataType.values().length];
            $SwitchMap$com$oplus$dmp$sdk$index$config$DataType = iArr;
            try {
                iArr[DataType.DATA_TYPE_BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_ENUM_STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class Builder {
        private IChunkGetter mChunkGetter;
        private IChunkSetter mChunkSetter;
        private Object mDefaultValue;
        private boolean mIsSearchDocLevel;
        private boolean mIsVector;
        private boolean mIsVectorDocLevel;
        private String mJsonConfig;
        private String mName;
        private boolean mNullable;
        private List<IRemoteTokenizer> mTokenizers;
        private DataType mType;
        private boolean mStored = true;
        private int mMaxPositionCount = 0;

        private boolean checkDataType(Object obj, boolean z) {
            if (obj == null) {
                return z;
            }
            switch (AnonymousClass1.$SwitchMap$com$oplus$dmp$sdk$index$config$DataType[this.mType.ordinal()]) {
                case 1:
                    return obj instanceof Boolean;
                case 2:
                    return obj instanceof Byte;
                case 3:
                    return obj instanceof Short;
                case 4:
                    return obj instanceof Integer;
                case 5:
                    return obj instanceof Long;
                case 6:
                    return obj instanceof Float;
                case 7:
                    return obj instanceof Double;
                case 8:
                    return obj instanceof byte[];
                case 9:
                case 10:
                    return obj instanceof String;
                default:
                    return false;
            }
        }

        public static VectorFieldConfig newChunkVector(FieldConfig fieldConfig) {
            if (fieldConfig.isStored()) {
                String name = fieldConfig.getName();
                DataType type = fieldConfig.getType();
                List<IRemoteTokenizer> tokenizers = fieldConfig.getTokenizers();
                int maxPositionCount = fieldConfig.getMaxPositionCount();
                Builder builder = new Builder();
                Builder defaultValue = builder.setName(name).setType(type).setStored().setSearched(tokenizers).setMaxPositionCount(maxPositionCount).setNullable().setDefaultValue(null);
                GetterAndSetterChunkConverter getterAndSetterChunkConverter = GetterAndSetterChunkConverter.CHUNK;
                defaultValue.setChunkGetter(getterAndSetterChunkConverter).setChunkSetter(getterAndSetterChunkConverter).setSearchDocLevel(false).setVector(true).setVectorDocLevel(false);
                return builder.build();
            }
            throw new ConfigException("must is stored");
        }

        public static VectorFieldConfig newDocumentVector(FieldConfig fieldConfig) {
            if (fieldConfig.isStored()) {
                String name = fieldConfig.getName();
                DataType type = fieldConfig.getType();
                fieldConfig.getTokenizers();
                fieldConfig.getMaxPositionCount();
                Builder builder = new Builder();
                builder.setName(name).setType(type).setStored().setNullable().setDefaultValue(null).setChunkGetter(OnlyGetterChunkConverter.META_INFO).setSearchDocLevel(true).setVector(true).setVectorDocLevel(true);
                return builder.build();
            }
            throw new ConfigException("must is stored");
        }

        public static VectorFieldConfig newOnlySearch(FieldConfig fieldConfig) {
            if (fieldConfig.isStored()) {
                String name = fieldConfig.getName();
                DataType type = fieldConfig.getType();
                fieldConfig.getTokenizers();
                fieldConfig.getMaxPositionCount();
                Builder builder = new Builder();
                builder.setName(name).setType(type).setStored().setNullable().setDefaultValue(null).setChunkGetter(OnlyGetterChunkConverter.META_INFO).setSearchDocLevel(true).setVector(false);
                return builder.build();
            }
            throw new ConfigException("must is stored");
        }

        private void parseJsonConfig() {
            DataType dataType;
            String str = this.mJsonConfig;
            if (str != null && str.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(this.mJsonConfig);
                    if (jSONObject.has("name")) {
                        setName(jSONObject.getString("name"));
                    }
                    if (jSONObject.has("type")) {
                        dataType = DataType.fromValue(jSONObject.getString("type"));
                        setType(dataType);
                    } else {
                        dataType = null;
                    }
                    if (jSONObject.optBoolean(IndexProtocol.CONFIG_NULLABLE, false)) {
                        setNullable();
                    }
                    setDefaultValue(StringUtils.decode(dataType, jSONObject.optString(IndexProtocol.CONFIG_DFT_VAL, null)));
                    if (jSONObject.optBoolean(IndexProtocol.CONFIG_STORED, false)) {
                        setStored();
                    }
                    setSearchDocLevel(jSONObject.optBoolean(IndexProtocol.CONFIG_IS_SEARCH_DOC_LEVEL, false));
                    setVectorDocLevel(jSONObject.optBoolean(IndexProtocol.CONFIG_IS_VECTOR_DOC_LEVEL, false));
                    setVector(jSONObject.optBoolean(IndexProtocol.CONFIG_IS_VECTOR, false));
                    if (jSONObject.has(IndexProtocol.CONFIG_CHUNK_GETTER)) {
                        setChunkGetter(ChunkGetterFactory.create(jSONObject.getString(IndexProtocol.CONFIG_CHUNK_GETTER)));
                    }
                    if (jSONObject.has(IndexProtocol.CONFIG_CHUNK_SETTER)) {
                        setChunkSetter(ChunkSetterFactory.create(jSONObject.getString(IndexProtocol.CONFIG_CHUNK_SETTER)));
                    }
                    if (jSONObject.has(IndexProtocol.CONFIG_TOKENIZERS)) {
                        JSONArray jSONArray = jSONObject.getJSONArray(IndexProtocol.CONFIG_TOKENIZERS);
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.add(RemoteTokenizerFactory.create(jSONArray.getString(i)));
                        }
                        setSearched(arrayList);
                        setMaxPositionCount(jSONObject.optInt(IndexProtocol.CONFIG_MAX_POS_CNT, 0));
                    }
                } catch (ParseException | JSONException e) {
                    throw new ConfigException(e);
                }
            }
        }

        public VectorFieldConfig build() {
            parseJsonConfig();
            check();
            return new VectorFieldConfig(this, 0);
        }

        public void check() {
            if (TextUtils.isEmpty(this.mName) || this.mType == null) {
                throw new ConfigException("field name or data type is empty");
            } else if (this.mName.toLowerCase().startsWith(IndexProtocol.CONFIG_RESERVED_FIELD_PREFIX)) {
                throw new ConfigException(vdo.a(new StringBuilder("field name ["), this.mName, "] should not be start with:dmp"));
            } else if (IndexProtocol.CONFIG_RESERVED_VECTOR_FIELDS.contains(this.mName)) {
                throw new ConfigException("field name [" + this.mName + "] should not be reserved names:" + IndexProtocol.CONFIG_RESERVED_FIELDS);
            } else if (!checkDataType(this.mDefaultValue, true)) {
                throw new ConfigException("default doc value type:" + this.mDefaultValue.getClass() + ", required:" + this.mType.getName());
            } else if (this.mStored) {
                if (CollectionUtils.isEmpty(this.mTokenizers)) {
                    if (this.mMaxPositionCount > 0) {
                        throw new ConfigException("MaxPositionCount is valid only if tokenizers is not empty");
                    }
                } else if (this.mMaxPositionCount < 0) {
                    throw new ConfigException("MaxPositionCount should be >= 0, current:" + this.mMaxPositionCount);
                }
                if (!CollectionUtils.isEmpty(this.mTokenizers) && !DataType.DATA_TYPE_STRING.equals(this.mType) && !DataType.DATA_TYPE_ENUM_STRING.equals(this.mType)) {
                    throw new ConfigException("data type should be string or enum_string if tokenizers is not empty");
                }
            } else {
                throw new ConfigException(IndexProtocol.CONFIG_STORED);
            }
        }

        public Builder setChunkGetter(IChunkGetter iChunkGetter) {
            this.mChunkGetter = iChunkGetter;
            return this;
        }

        public Builder setChunkSetter(IChunkSetter iChunkSetter) {
            this.mChunkSetter = iChunkSetter;
            return this;
        }

        public Builder setDefaultValue(Object obj) {
            this.mDefaultValue = obj;
            return this;
        }

        public Builder setJsonConfig(String str) {
            this.mJsonConfig = str;
            return this;
        }

        public Builder setMaxPositionCount(int i) {
            this.mMaxPositionCount = i;
            return this;
        }

        public Builder setName(String str) {
            this.mName = str;
            return this;
        }

        public Builder setNullable() {
            this.mNullable = true;
            return this;
        }

        public Builder setSearchDocLevel(boolean z) {
            this.mIsSearchDocLevel = z;
            return this;
        }

        public Builder setSearched(List<IRemoteTokenizer> list) {
            this.mTokenizers = list;
            return this;
        }

        public Builder setStored() {
            this.mStored = true;
            return this;
        }

        public Builder setType(DataType dataType) {
            this.mType = dataType;
            return this;
        }

        public Builder setVector(boolean z) {
            this.mIsVector = z;
            return this;
        }

        public Builder setVectorDocLevel(boolean z) {
            this.mIsVectorDocLevel = z;
            return this;
        }

        public Builder setVector() {
            this.mIsVector = true;
            return this;
        }
    }

    public /* synthetic */ VectorFieldConfig(Builder builder, int i) {
        this(builder);
    }

    public boolean check() {
        try {
            this.mBuilder.check();
            return true;
        } catch (ConfigException e) {
            Logger.e(TAG, "check vector field config happen error : " + e, new Object[0]);
            return false;
        }
    }

    public boolean checkIsChunkVector() {
        if (!this.mIsVector || this.mIsVectorDocLevel) {
            return false;
        }
        return true;
    }

    public boolean checkIsDocVector() {
        if (!this.mIsVector || !this.mIsVectorDocLevel) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VectorFieldConfig vectorFieldConfig = (VectorFieldConfig) obj;
        if (this.mNullable == vectorFieldConfig.mNullable && this.mStored == vectorFieldConfig.mStored && this.mMaxPositionCount == vectorFieldConfig.mMaxPositionCount && this.mIsSearchDocLevel == vectorFieldConfig.mIsSearchDocLevel && this.mIsVector == vectorFieldConfig.mIsVector && this.mIsVectorDocLevel == vectorFieldConfig.mIsVectorDocLevel && Objects.equals(this.mName, vectorFieldConfig.mName) && this.mType == vectorFieldConfig.mType && Objects.equals(this.mDefaultValue, vectorFieldConfig.mDefaultValue) && Objects.equals(this.mChunkGetter, vectorFieldConfig.mChunkGetter) && Objects.equals(this.mChunkSetter, vectorFieldConfig.mChunkSetter) && CollectionUtils.equals(this.mTokenizers, vectorFieldConfig.mTokenizers)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.mName, this.mType, Boolean.valueOf(this.mNullable), this.mDefaultValue, Boolean.valueOf(this.mStored), Integer.valueOf(this.mMaxPositionCount), this.mChunkGetter, this.mChunkSetter, Boolean.valueOf(this.mIsSearchDocLevel), Boolean.valueOf(this.mIsVector), Boolean.valueOf(this.mIsVectorDocLevel), this.mTokenizers);
    }

    public String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.mName);
        jSONObject.put("type", this.mType.getName());
        jSONObject.put(IndexProtocol.CONFIG_NULLABLE, this.mNullable);
        jSONObject.put(IndexProtocol.CONFIG_DFT_VAL, StringUtils.encode(this.mType, this.mDefaultValue));
        jSONObject.put(IndexProtocol.CONFIG_STORED, this.mStored);
        jSONObject.put(IndexProtocol.CONFIG_MAX_POS_CNT, this.mMaxPositionCount);
        IChunkGetter iChunkGetter = this.mChunkGetter;
        if (iChunkGetter != null) {
            jSONObject.put(IndexProtocol.CONFIG_CHUNK_GETTER, iChunkGetter.getName());
        }
        IChunkSetter iChunkSetter = this.mChunkSetter;
        if (iChunkSetter != null) {
            jSONObject.put(IndexProtocol.CONFIG_CHUNK_SETTER, iChunkSetter.getName());
        }
        jSONObject.put(IndexProtocol.CONFIG_IS_SEARCH_DOC_LEVEL, this.mIsSearchDocLevel);
        jSONObject.put(IndexProtocol.CONFIG_IS_VECTOR, this.mIsVector);
        jSONObject.put(IndexProtocol.CONFIG_IS_VECTOR_DOC_LEVEL, this.mIsVectorDocLevel);
        if (!CollectionUtils.isEmpty(this.mTokenizers)) {
            JSONArray jSONArray = new JSONArray();
            for (IRemoteTokenizer iRemoteTokenizer : this.mTokenizers) {
                jSONArray.put(iRemoteTokenizer.getName());
            }
            jSONObject.put(IndexProtocol.CONFIG_TOKENIZERS, jSONArray);
        }
        return jSONObject.toString();
    }

    public String toString() {
        Class<?> cls;
        StringBuilder sb = new StringBuilder("VectorFieldConfig{mName=");
        sb.append(this.mName);
        sb.append(", mType=");
        sb.append(this.mType);
        sb.append(", mNullable=");
        sb.append(this.mNullable);
        sb.append(", mDefaultValue[");
        Object obj = this.mDefaultValue;
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        sb.append(cls);
        sb.append("]=");
        sb.append(this.mDefaultValue);
        sb.append(", mStored=");
        sb.append(this.mStored);
        sb.append(", mMaxPositionCount=");
        sb.append(this.mMaxPositionCount);
        sb.append(", mChunkGetter=");
        sb.append(this.mChunkGetter);
        sb.append(", mChunkSetter=");
        sb.append(this.mChunkSetter);
        sb.append(", mIsSearchDocLevel=");
        sb.append(this.mIsSearchDocLevel);
        sb.append(", mIsVector=");
        sb.append(this.mIsVector);
        sb.append(", mIsVectorDocLevel=");
        sb.append(this.mIsVectorDocLevel);
        sb.append(", mTokenizers=");
        return irl.a(sb, this.mTokenizers, '}');
    }

    private VectorFieldConfig(Builder builder) {
        this.mStored = true;
        this.mMaxPositionCount = 0;
        this.mName = builder.mName;
        this.mType = builder.mType;
        this.mNullable = builder.mNullable;
        this.mDefaultValue = builder.mDefaultValue;
        this.mStored = builder.mStored;
        this.mMaxPositionCount = builder.mMaxPositionCount;
        this.mChunkGetter = builder.mChunkGetter;
        this.mChunkSetter = builder.mChunkSetter;
        this.mIsSearchDocLevel = builder.mIsSearchDocLevel;
        this.mIsVector = builder.mIsVector;
        this.mIsVectorDocLevel = builder.mIsVectorDocLevel;
        this.mTokenizers = builder.mTokenizers;
        this.mBuilder = builder;
    }
}
