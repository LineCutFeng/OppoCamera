package com.oppo.gallery3d.predecode;

import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.cmh;
import com.oplus.aiunit.vision.cy2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.vlh;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.yxh;
import com.oppo.gallery3d.predecode.IPreDecode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreTileDecodeService.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oppo/gallery3d/predecode/PreTileDecodeService;", "Landroid/app/Service;", "<init>", "()V", "PredecodeBinder", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class PreTileDecodeService extends Service {
    public static final /* synthetic */ int c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f16301a = LazyKt.lazy(new b(this));
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: PreTileDecodeService.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J.\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/oppo/gallery3d/predecode/PreTileDecodeService$PredecodeBinder;", "Lcom/oppo/gallery3d/predecode/IPreDecode$Stub;", "", RequestParamConstant.PARAM_KEY_IMAGE_URI, "imagePath", "", "imageDate", "", "isNewImage", "", "setImageInfo", "", "targetSize", "Landroid/graphics/Bitmap;", "getBitmap", "Lcom/oplus/aiunit/vision/cmh;", "predecodeManager", "Lcom/oplus/aiunit/vision/cmh;", "<init>", "(Lcom/oplus/aiunit/vision/cmh;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nPreTileDecodeService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreTileDecodeService.kt\ncom/oppo/gallery3d/predecode/PreTileDecodeService$PredecodeBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
    /* loaded from: classes4.dex */
    public static final class PredecodeBinder extends IPreDecode.Stub {
        private final cmh predecodeManager;

        public PredecodeBinder(cmh cmh) {
            Intrinsics.checkNotNullParameter(cmh, "predecodeManager");
            this.predecodeManager = cmh;
        }

        @Override // com.oppo.gallery3d.predecode.IPreDecode
        public Bitmap getBitmap(String str, String str2, long j, int i) {
            boolean z;
            StringBuilder a2 = yxh.a("[getBitmap] uri: ", str, ", path: ");
            xr4.c(que.b, str2, a2, ", date: ");
            a2.append(j);
            a2.append(", targetSize: ");
            a2.append(i);
            kg8.e("PreTileDecodeService", a2.toString(), null);
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            long clearCallingIdentity = Binder.clearCallingIdentity();
            Bitmap b = this.predecodeManager.b(new vlh(str, str2, j, i));
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return b;
        }

        @Override // com.oppo.gallery3d.predecode.IPreDecode
        public void setImageInfo(String str, String str2, long j, boolean z) {
            boolean z2;
            StringBuilder a2 = yxh.a("[setImageInfo] uri: ", str, ", path: ");
            xr4.c(que.b, str2, a2, ", date: ");
            a2.append(j);
            a2.append(", isNew: ");
            a2.append(z);
            kg8.e("PreTileDecodeService", a2.toString(), null);
            if (str == null || str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long clearCallingIdentity = Binder.clearCallingIdentity();
                this.predecodeManager.c(new vlh(str, str2, j, 0));
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    /* compiled from: PreTileDecodeService.kt */
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function0<PredecodeBinder> {
        final /* synthetic */ PreTileDecodeService this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PreTileDecodeService preTileDecodeService) {
            super(0);
            this.this$0 = preTileDecodeService;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PredecodeBinder invoke() {
            PreTileDecodeService preTileDecodeService = this.this$0;
            int i = PreTileDecodeService.c;
            return new PredecodeBinder(preTileDecodeService.a());
        }
    }

    /* compiled from: PreTileDecodeService.kt */
    /* loaded from: classes4.dex */
    public static final class b extends Lambda implements Function0<cmh> {
        final /* synthetic */ PreTileDecodeService this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PreTileDecodeService preTileDecodeService) {
            super(0);
            this.this$0 = preTileDecodeService;
        }

        @Override // kotlin.jvm.functions.Function0
        public final cmh invoke() {
            return new cmh(this.this$0);
        }
    }

    public final cmh a() {
        return (cmh) this.f16301a.getValue();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Boolean bool;
        kg8.e("PreTileDecodeService", "[onBind]", null);
        if (intent != null) {
            bool = Boolean.valueOf(intent.getBooleanExtra("forceDecodeForLargeImage", false));
        } else {
            bool = null;
        }
        kg8.e("PreTileDecodeService", "onBind: forceDecodeForLargeImage :  " + bool, null);
        if (bool != null) {
            a().b = bool.booleanValue();
        }
        cmh a2 = a();
        synchronized (a2.d) {
            a2.c++;
            a2.d.m();
            Unit unit = Unit.INSTANCE;
        }
        return (PredecodeBinder) this.b.getValue();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        kg8.e("PreTileDecodeService", "[onDestroy]", null);
        cmh a2 = a();
        cy2 cy2 = a2.f;
        if (cy2 != null) {
            cy2.a();
        }
        a2.d.k();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        kg8.e("PreTileDecodeService", "[onUnbind]", null);
        a().b = false;
        cmh a2 = a();
        synchronized (a2.d) {
            a2.c--;
            if (a2.c <= 0) {
                a2.d.l();
            }
            Unit unit = Unit.INSTANCE;
        }
        return super.onUnbind(intent);
    }
}
