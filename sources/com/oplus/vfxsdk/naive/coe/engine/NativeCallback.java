package com.oplus.vfxsdk.naive.coe.engine;

import androidx.annotation.Keep;
import com.oplus.vfxsdk.naive.coe.engine.Event.Event;

@Keep
/* loaded from: classes4.dex */
public interface NativeCallback {
    int getID();

    void onAnimEnd(String str);

    void onAnimStart(String str);

    void onAnimUpdate(String str, double d, float... fArr);

    void onEvent(Event event);

    void onStart();

    void onUpdate(double d);

    default void onRenderQuit() {
    }

    default void onRenderStart() {
    }

    default void postUpdate(double d) {
    }
}
