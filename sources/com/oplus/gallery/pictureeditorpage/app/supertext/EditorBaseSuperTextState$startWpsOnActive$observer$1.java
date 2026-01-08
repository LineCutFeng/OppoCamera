package com.oplus.gallery.pictureeditorpage.app.supertext;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.he6;
import com.oplus.aiunit.vision.tt7;
import kotlin.Metadata;

/* compiled from: EditorBaseSuperTextState.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/pictureeditorpage/app/supertext/EditorBaseSuperTextState$startWpsOnActive$observer$1", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/tt7;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditorBaseSuperTextState$startWpsOnActive$observer$1 implements Observer<tt7> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ he6 f15318a;
    public final /* synthetic */ String b;
    public final /* synthetic */ MutableLiveData<tt7> c;

    public EditorBaseSuperTextState$startWpsOnActive$observer$1(he6 he6, String str, MutableLiveData<tt7> mutableLiveData) {
        this.f15318a = he6;
        this.b = str;
        this.c = mutableLiveData;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(tt7 tt7) {
        this.f15318a.W(tt7, this.b);
        this.c.removeObserver(this);
    }
}
