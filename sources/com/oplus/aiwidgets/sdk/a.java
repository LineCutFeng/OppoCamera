package com.oplus.aiwidgets.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.oplus.aiunit.vision.bj;
import com.oplus.aiwidgets.sdk.IAIWidgetProvider;
import kotlin.Unit;

/* compiled from: AIWidgetsResolver.kt */
/* loaded from: classes7.dex */
public final class a implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bj f13204a;

    public a(bj bjVar) {
        this.f13204a = bjVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.d("AIWidgets.AIWidgetsResolver", "onServiceConnected, componentName " + componentName + " binder " + iBinder);
        bj bjVar = this.f13204a;
        synchronized (bjVar) {
            bjVar.c = IAIWidgetProvider.Stub.asInterface(iBinder);
            Unit unit = Unit.INSTANCE;
        }
        this.f13204a.b.onServiceConnected();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.d("AIWidgets.AIWidgetsResolver", "onServiceDisconnected, componentName " + componentName);
        bj bjVar = this.f13204a;
        synchronized (bjVar) {
            bjVar.c = null;
            Unit unit = Unit.INSTANCE;
        }
        this.f13204a.b.onServiceDisconnected();
    }
}
