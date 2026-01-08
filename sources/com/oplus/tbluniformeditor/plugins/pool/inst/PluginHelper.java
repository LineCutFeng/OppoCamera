package com.oplus.tbluniformeditor.plugins.pool.inst;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.vmi;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* loaded from: classes3.dex */
public class PluginHelper {
    private static final String TAG = e93.a("plugins:pool", "PluginHelper");

    private static IPluginFuncDelegate createInstance(@NonNull PluginContext pluginContext) {
        Object obj;
        String identifier = pluginContext.getMeta().getIdentifier();
        String str = vmi.f11330a;
        Objects.requireNonNull(identifier, "Class name is null!");
        try {
            Constructor<?> declaredConstructor = Class.forName(identifier).getDeclaredConstructor(PluginContext.class);
            declaredConstructor.setAccessible(true);
            obj = declaredConstructor.newInstance(pluginContext);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            cj0.m(vmi.f11330a, "Construct object failed.", e);
            obj = null;
        }
        IPluginFuncDelegate iPluginFuncDelegate = (IPluginFuncDelegate) obj;
        if (iPluginFuncDelegate == null) {
            cj0.f(TAG, "Create plugin instance failed for " + pluginContext.getMeta().getIdentifier(), null);
        }
        return iPluginFuncDelegate;
    }

    public static IPluginFuncDelegate createPlugin(@NonNull PluginContext pluginContext) {
        if (pluginContext.getContext() == null) {
            cj0.m(TAG, "Create plugin instance failed for invalid app context.", null);
            return null;
        } else if (pluginMetaValid(pluginContext.getMeta())) {
            return createInstance(pluginContext);
        } else {
            cj0.m(TAG, "Create plugin instance failed for invalid plugin meta.", null);
            return null;
        }
    }

    private static boolean pluginMetaValid(IPluginMetaDelegate iPluginMetaDelegate) {
        if (iPluginMetaDelegate == null) {
            return false;
        }
        if (TextUtils.isEmpty(iPluginMetaDelegate.getIdentifier())) {
            cj0.f(TAG, "Invalid plugin identifier found!", null);
            return false;
        } else if (!TextUtils.isEmpty(iPluginMetaDelegate.getName())) {
            return true;
        } else {
            cj0.f(TAG, "Invalid plugin name found!", null);
            return false;
        }
    }
}
