package com.oplus.tbluniformeditor.plugins.pool.meta.bean;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.vdo;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.pool.meta.bean.PluginMeta;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/* loaded from: classes3.dex */
public final class PluginMeta implements IPluginMetaDelegate {
    private static final String TAG = e93.a("plugins:pool", "PluginMeta");
    private long mVersion = 0;
    private boolean mIsDynamic = false;
    private boolean mSupportHDR = false;
    private String mIdentifier = null;
    private String mDescription = null;
    private String mName = null;
    private String mCopyright = null;
    private String mCreator = null;
    private String mDynamicIdentifier = null;
    private List<IPluginMetaDelegate.Parameter<?>> mParameters = new ArrayList();
    private List<String> mHDRSchemes = new ArrayList();
    private List<String> mHDREditSchemes = new ArrayList();

    /* loaded from: classes3.dex */
    public static class Parameter<T> implements IPluginMetaDelegate.Parameter<T> {
        private String mIdentifier = null;
        private String mDescription = null;
        private T mMin = null;
        private T mMax = null;
        private T mDefault = null;
        private final List<T> mDiscreteValues = new ArrayList();
        private boolean mIsDiscrete = false;
        private String mType = null;
        private String mExtras = null;

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.Parameter
        public T getDefault() {
            return this.mDefault;
        }

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.Parameter
        public String getDescription() {
            return this.mDescription;
        }

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.Parameter
        @Nullable
        public List<T> getDiscreteValues() {
            return this.mDiscreteValues;
        }

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.Parameter
        @Nullable
        public String getExtras() {
            return this.mExtras;
        }

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.Parameter
        @NonNull
        public String getIdentifier() {
            return this.mIdentifier;
        }

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.Parameter
        public T getMax() {
            return this.mMax;
        }

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.Parameter
        public T getMin() {
            return this.mMin;
        }

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.Parameter
        @NonNull
        public String getType() {
            return this.mType;
        }

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate.Parameter
        public boolean isDiscrete() {
            return this.mIsDiscrete;
        }

        public void setDefault(T t) {
            this.mDefault = t;
        }

        public void setDescription(String str) {
            this.mDescription = str;
        }

        public void setDiscrete(boolean z) {
            this.mIsDiscrete = z;
        }

        public void setDiscreteValues(@NonNull ArrayList<T> arrayList) {
            this.mDiscreteValues.addAll(arrayList);
        }

        public void setExtras(String str) {
            this.mExtras = str;
        }

        public void setIdentifier(String str) {
            this.mIdentifier = str;
        }

        public void setMax(T t) {
            this.mMax = t;
        }

        public void setMin(T t) {
            this.mMin = t;
        }

        public void setType(String str) {
            this.mType = str;
        }

        @NonNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Parameter info: \nidentifier: ");
            sb.append(this.mIdentifier);
            sb.append("\n, type: ");
            return vdo.a(sb, this.mType, "\n");
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getParameter$0(String str, IPluginMetaDelegate.Parameter parameter) {
        return parameter.getIdentifier().equals(str);
    }

    public void addParameter(IPluginMetaDelegate.Parameter<?> parameter) {
        this.mParameters.add(parameter);
    }

    public void copy(PluginMeta pluginMeta) {
        this.mVersion = pluginMeta.mVersion;
        this.mIsDynamic = pluginMeta.mIsDynamic;
        this.mSupportHDR = pluginMeta.mSupportHDR;
        this.mIdentifier = pluginMeta.mIdentifier;
        this.mDescription = pluginMeta.mDescription;
        this.mName = pluginMeta.mName;
        this.mCopyright = pluginMeta.mCopyright;
        this.mCreator = pluginMeta.mCreator;
        this.mDynamicIdentifier = pluginMeta.mDynamicIdentifier;
        this.mParameters = pluginMeta.mParameters;
        this.mHDRSchemes = pluginMeta.mHDRSchemes;
        this.mHDREditSchemes = pluginMeta.mHDREditSchemes;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public String getCopyright() {
        return this.mCopyright;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public String getCreator() {
        return this.mCreator;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public String getDescription() {
        return this.mDescription;
    }

    public boolean getDynamic() {
        return this.mIsDynamic;
    }

    public String getDynamicIdentifier() {
        return this.mDynamicIdentifier;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public List<String> getHDREditSchemes() {
        return this.mHDREditSchemes;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public List<String> getHDRSchemes() {
        return this.mHDRSchemes;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    @NonNull
    public String getIdentifier() {
        return this.mIdentifier;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    @NonNull
    public String getName() {
        return this.mName;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    @Nullable
    public <T> IPluginMetaDelegate.Parameter<T> getParameter(@NonNull String str, @Nullable IPluginMetaDelegate.Parameter<T> parameter) {
        return (IPluginMetaDelegate.Parameter<T>) this.mParameters.stream().filter(new Predicate(str) { // from class: com.oplus.aiunit.vision.ydh

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f12515a;

            {
                this.f12515a = r1;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PluginMeta.lambda$getParameter$0(this.f12515a, (IPluginMetaDelegate.Parameter) obj);
            }
        }).findFirst().orElse(parameter);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    @NonNull
    public List<IPluginMetaDelegate.Parameter<?>> getParameters() {
        return this.mParameters;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public long getVersion() {
        return this.mVersion;
    }

    public void setCopyright(String str) {
        this.mCopyright = str;
    }

    public void setCreator(String str) {
        this.mCreator = str;
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    public void setDynamic(boolean z) {
        this.mIsDynamic = z;
    }

    public void setDynamicIdentifier(@NonNull String str) {
        this.mDynamicIdentifier = str;
    }

    public void setHDREditSchemes(@NonNull List<String> list) {
        this.mHDREditSchemes.addAll(list);
    }

    public void setHDRScheme(@NonNull List<String> list) {
        this.mHDRSchemes.addAll(list);
    }

    public void setIdentifier(String str) {
        this.mIdentifier = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setSupportHDR(boolean z) {
        this.mSupportHDR = z;
    }

    public void setVersion(long j) {
        this.mVersion = j;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public boolean supportHDR() {
        return this.mSupportHDR;
    }

    @NonNull
    public String toString() {
        return "Plugin info: \ndynamic: " + this.mIsDynamic + "\n, version: " + this.mVersion + "\n, identifier: " + this.mIdentifier + "\n, name: " + this.mName + "\n, hdr_support: " + this.mSupportHDR + "\n, hdr_scheme: " + Arrays.toString(this.mHDRSchemes.toArray()) + "\n, hdr_schemes: " + Arrays.toString(this.mHDREditSchemes.toArray()) + "\n, copyright: " + this.mCopyright + "\n, creator: " + this.mCreator + "\n, description: " + this.mDescription + "\n, parameters: " + Arrays.toString(this.mParameters.toArray()) + "\n";
    }
}
