package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkMasterTypeAdapter.kt */
/* loaded from: classes10.dex */
public final class nun implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f7785a;
    public final /* synthetic */ WatermarkMasterTypeAdapter b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1<Drawable, Unit> d;

    public nun(View view, WatermarkMasterTypeAdapter watermarkMasterTypeAdapter, String str, b bVar) {
        this.f7785a = view;
        this.b = watermarkMasterTypeAdapter;
        this.c = str;
        this.d = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.f7785a;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int width = view.getWidth();
        String str = this.c;
        Function1<Drawable, Unit> function1 = this.d;
        WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.b;
        Job unused = BuildersKt__Builders_commonKt.launch$default(watermarkMasterTypeAdapter.y, Dispatchers.getIO(), null, new gun(watermarkMasterTypeAdapter, width, str, function1, null), 2, null);
    }
}
