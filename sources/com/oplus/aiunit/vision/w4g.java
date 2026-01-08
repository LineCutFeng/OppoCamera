package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class w4g implements p3d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoMenuControlViewModel f11552a;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<createGroupPhotoModelUpdateListener> onDownloadCancel notifyUpdateMenu!!!";
        }
    }

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<createGroupPhotoModelUpdateListener> onInstallSuccess notifyUpdateMenu!!!";
        }
    }

    public w4g(PhotoMenuControlViewModel photoMenuControlViewModel) {
        this.f11552a = photoMenuControlViewModel;
    }

    @Override // com.oplus.aiunit.vision.v2d
    public final void a() {
        kg8.c("PhotoMenuControlViewModel", 3, b.INSTANCE);
        MutableStateFlow<uwc> mutableStateFlow = this.f11552a.P;
        mutableStateFlow.tryEmit(mutableStateFlow.getValue().a());
    }

    @Override // com.oplus.aiunit.vision.v2d
    public final void b() {
        kg8.H("PhotoMenuControlViewModel", 3, y4g.INSTANCE);
        MutableStateFlow<uwc> mutableStateFlow = this.f11552a.P;
        mutableStateFlow.tryEmit(mutableStateFlow.getValue().a());
    }

    @Override // com.oplus.aiunit.vision.l2d
    public final void c() {
        kg8.H("PhotoMenuControlViewModel", 3, x4g.INSTANCE);
        MutableStateFlow<uwc> mutableStateFlow = this.f11552a.P;
        mutableStateFlow.tryEmit(mutableStateFlow.getValue().a());
    }

    @Override // com.oplus.aiunit.vision.l2d
    public final void f() {
        kg8.H("PhotoMenuControlViewModel", 3, a.INSTANCE);
        MutableStateFlow<uwc> mutableStateFlow = this.f11552a.P;
        mutableStateFlow.tryEmit(mutableStateFlow.getValue().a());
    }

    @Override // com.oplus.aiunit.vision.l2d
    public final void e() {
    }

    @Override // com.oplus.aiunit.vision.l2d
    public final void d(long j, long j2) {
    }
}
