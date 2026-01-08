package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListAdapter;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class waf implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11621a;
    public final /* synthetic */ Object b;

    public /* synthetic */ waf(Object obj, int i) {
        this.f11621a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Integer num;
        PhotoCastingDeviceListAdapter.c cVar;
        int i9 = this.f11621a;
        Object obj = this.b;
        switch (i9) {
            case 0:
                PhotoCastingDeviceListAdapter.b bVar = (PhotoCastingDeviceListAdapter.b) obj;
                Intrinsics.checkNotNullParameter(bVar, "this$0");
                Object tag = view.getTag();
                if (tag instanceof PhotoCastingDeviceListAdapter.c) {
                    cVar = (PhotoCastingDeviceListAdapter.c) tag;
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    bVar.D(cVar);
                    return;
                }
                return;
            default:
                GifSynthesisPreviewView gifSynthesisPreviewView = (GifSynthesisPreviewView) obj;
                int i10 = GifSynthesisPreviewView.l;
                Intrinsics.checkNotNullParameter(gifSynthesisPreviewView, "this$0");
                boolean z2 = false;
                if ((i3 - i) - (i7 - i5) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((i4 - i2) - (i8 - i6) != 0) {
                    z2 = true;
                }
                if ((z || z2) && (num = gifSynthesisPreviewView.i) != null) {
                    int intValue = num.intValue();
                    Integer num2 = gifSynthesisPreviewView.j;
                    if (num2 != null) {
                        gifSynthesisPreviewView.c(intValue, num2.intValue(), true);
                        gifSynthesisPreviewView.d(gifSynthesisPreviewView.g, gifSynthesisPreviewView.h);
                    }
                }
                if (bi8.y()) {
                    kg8.i("GifSynthesisPreviewView", new GifSynthesisPreviewView.d(z, z2, gifSynthesisPreviewView), 2);
                    return;
                }
                return;
        }
    }
}
