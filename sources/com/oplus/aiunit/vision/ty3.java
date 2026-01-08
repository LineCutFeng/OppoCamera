package com.oplus.aiunit.vision;

import android.net.Uri;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportConfigureSubErrorType;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportImageSubErrorType;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportLivePhotoSubErrorType;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportRunTimeSubErrorType;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportVideoSubErrorType;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoBoxError.kt */
/* loaded from: classes8.dex */
public abstract class ty3 implements ry3 {

    /* renamed from: a  reason: collision with root package name */
    public final xi7 f10573a;
    public final String b;

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class a extends ty3 {
        public final ExportConfigureSubErrorType c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yi7 yi7, ExportConfigureSubErrorType exportConfigureSubErrorType) {
            super(yi7, "ExportConfigError");
            Intrinsics.checkNotNullParameter(yi7, "causedReply");
            Intrinsics.checkNotNullParameter(exportConfigureSubErrorType, "subType");
            this.c = exportConfigureSubErrorType;
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class b extends ty3 {
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class c extends ty3 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(CollageViewModel.g gVar) {
            super(gVar, "ExportIOError");
            Intrinsics.checkNotNullParameter(gVar, "causedReply");
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class d extends ty3 {
        public final ExportImageSubErrorType c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(yi7 yi7, ExportImageSubErrorType exportImageSubErrorType) {
            super(yi7, "ExportImageError");
            Intrinsics.checkNotNullParameter(yi7, "causedReply");
            Intrinsics.checkNotNullParameter(exportImageSubErrorType, "subType");
            this.c = exportImageSubErrorType;
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class e extends ty3 {
        public final ExportLivePhotoSubErrorType c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(yi7 yi7, ExportLivePhotoSubErrorType exportLivePhotoSubErrorType) {
            super(yi7, "ExportLivePhotoError");
            Intrinsics.checkNotNullParameter(yi7, "causedReply");
            Intrinsics.checkNotNullParameter(exportLivePhotoSubErrorType, "subType");
            this.c = exportLivePhotoSubErrorType;
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class f extends ty3 {
        public final ExportRunTimeSubErrorType c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(yi7 yi7, ExportRunTimeSubErrorType exportRunTimeSubErrorType) {
            super(yi7, "ExportRunTimeError");
            Intrinsics.checkNotNullParameter(yi7, "causedReply");
            Intrinsics.checkNotNullParameter(exportRunTimeSubErrorType, "subType");
            this.c = exportRunTimeSubErrorType;
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class g extends ty3 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(xi7 xi7, Uri uri) {
            super(xi7, "ExportSpaceInsufficientError");
            Intrinsics.checkNotNullParameter(xi7, "causedReply");
            Intrinsics.checkNotNullParameter(uri, Downloads.Impl.COLUMN_DESTINATION);
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class h extends ty3 {
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class i extends ty3 {
        public final ExportVideoSubErrorType c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(xi7 xi7, ExportVideoSubErrorType exportVideoSubErrorType) {
            super(xi7, "ExportVideoError");
            Intrinsics.checkNotNullParameter(xi7, "causedReply");
            Intrinsics.checkNotNullParameter(exportVideoSubErrorType, "subType");
            this.c = exportVideoSubErrorType;
        }
    }

    public ty3(xi7 xi7, String str) {
        this.f10573a = xi7;
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.dx3
    public final String a() {
        return this.b;
    }
}
