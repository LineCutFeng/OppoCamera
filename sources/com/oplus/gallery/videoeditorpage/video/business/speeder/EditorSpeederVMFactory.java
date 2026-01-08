package com.oplus.gallery.videoeditorpage.video.business.speeder;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.i9a;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.x3l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorSpeederVM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/speeder/EditorSpeederVMFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorSpeederVMFactory implements ViewModelProvider.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final Application f15802a;
    public final jge b;
    public final ch6 c;
    public final List<x3l> d;
    public final ipa e;
    public final List<i9a> f;

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.i9a> */
    /* JADX WARN: Multi-variable type inference failed */
    public EditorSpeederVMFactory(Application application, jge jge, ch6 ch6, List<x3l> list, ipa ipa, List<? extends i9a> list2) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(jge, "operationSaveHelper");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        Intrinsics.checkNotNullParameter(list, "changeSpeedCurveInfoList");
        this.f15802a = application;
        this.b = jge;
        this.c = ch6;
        this.d = list;
        this.e = ipa;
        this.f = list2;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        if (cls.isAssignableFrom(EditorSpeederVM.class)) {
            return new EditorSpeederVM(this.f15802a, this.b, this.c, this.d, this.e, this.f);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
