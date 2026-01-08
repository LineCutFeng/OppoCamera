package com.oplus.gallery.business.renderer;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SfImageRenderer.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/business/renderer/SfImageRenderer$presentation$1", "Landroid/view/TextureView;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SfImageRenderer$presentation$1 extends TextureView {

    /* renamed from: a  reason: collision with root package name */
    public int f13535a = getContext().getResources().getConfiguration().smallestScreenWidthDp;
    public final /* synthetic */ SfImageRenderer b;

    /* compiled from: SfImageRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class a implements TextureView.SurfaceTextureListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SfImageRenderer f13536a;

        public a(SfImageRenderer sfImageRenderer) {
            this.f13536a = sfImageRenderer;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
            SfImageRenderer sfImageRenderer = this.f13536a;
            if (sfImageRenderer.j == null) {
                Surface surface = new Surface(surfaceTexture);
                if (!Intrinsics.areEqual(sfImageRenderer.j, surface)) {
                    sfImageRenderer.j = surface;
                    sfImageRenderer.O();
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        }
    }

    /* compiled from: SfImageRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $currentSmallestScreenWidthDp;
        final /* synthetic */ SfImageRenderer$presentation$1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SfImageRenderer$presentation$1 sfImageRenderer$presentation$1, int i) {
            super(0);
            this.this$0 = sfImageRenderer$presentation$1;
            this.$currentSmallestScreenWidthDp = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[dispatchConfigurationChanged] smallestScreenWidth=[");
            sb.append(this.this$0.f13535a);
            sb.append(" --> ");
            return kj1.a(sb, this.$currentSmallestScreenWidthDp, ']');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SfImageRenderer$presentation$1(SfImageRenderer sfImageRenderer, Context context) {
        super(context);
        this.b = sfImageRenderer;
        setSurfaceTextureListener(new a(sfImageRenderer));
    }

    @Override // android.view.View
    public final void dispatchConfigurationChanged(Configuration configuration) {
        super.dispatchConfigurationChanged(configuration);
        int i = getContext().getResources().getConfiguration().smallestScreenWidthDp;
        kg8.i("SfImageRenderer", new b(this, i), 2);
        if (this.f13535a != i) {
            this.f13535a = i;
            this.b.P();
        }
    }
}
