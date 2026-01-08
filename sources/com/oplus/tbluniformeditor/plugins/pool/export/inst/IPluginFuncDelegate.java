package com.oplus.tbluniformeditor.plugins.pool.export.inst;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

/* loaded from: classes3.dex */
public interface IPluginFuncDelegate {
    boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor);

    boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor);

    String getAlgoPluginName();

    boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor);

    boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor);

    boolean hasInitialized();

    @WorkerThread
    boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor);

    default boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return true;
    }

    default boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return true;
    }

    void release();
}
