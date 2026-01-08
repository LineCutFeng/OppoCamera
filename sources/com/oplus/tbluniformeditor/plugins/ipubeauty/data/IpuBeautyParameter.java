package com.oplus.tbluniformeditor.plugins.ipubeauty.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class IpuBeautyParameter<T> implements IPluginMetaDelegate.Parameter<T> {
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
}
