package com.oplus.aiunit.vision;

import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.EditAction;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditUiBeanId;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class hxn implements COUISeekBar.OnSeekBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkPersonalizedEditSection f5257a;

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $p2;
        final /* synthetic */ int $progress;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, boolean z) {
            super(0);
            this.$progress = i;
            this.$p2 = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onProgressChanged] progress: " + this.$progress + ", p2: " + this.$p2;
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onStartTrackingTouch]..";
        }
    }

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onStopTrackingTouch]..";
        }
    }

    public hxn(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
        this.f5257a = watermarkPersonalizedEditSection;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "p0");
        kg8.c("WatermarkPersonalizedEditSection", 3, new a(i, z));
        int i2 = WatermarkPersonalizedEditSection.i1;
        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.f5257a;
        watermarkPersonalizedEditSection.W0(i);
        rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.CHANGE_STYLE_JSON, 67108862);
        rxn.t = new vsn(null, EditAction.CHANGE_COMPOSITE_TEXT_SIZE, null, null, null, null, null, Integer.valueOf(i), null, null, null, null, null, null, null, null, null, null, 1048317);
        gmd<Unit> gmd = watermarkPersonalizedEditSection.q;
        if (gmd != null) {
            gmd.a(rxn);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "p0");
        kg8.c("WatermarkPersonalizedEditSection", 3, b.INSTANCE);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        Intrinsics.checkNotNullParameter(cOUISeekBar, "p0");
        kg8.c("WatermarkPersonalizedEditSection", 3, c.INSTANCE);
    }
}
