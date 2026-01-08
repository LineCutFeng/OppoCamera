package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.hardware.FileDescriptorMonitor;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.zbl;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.util.VideoStorageHelper;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class lu7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6923a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu7(Object obj, int i) {
        this.f6923a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i;
        Context context;
        int i2 = this.f6923a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                FileDescriptorMonitor.mCleanupRunnable$lambda$2((FileDescriptorMonitor) obj);
                return;
            case 1:
                ((gad) obj).W(null);
                return;
            case 2:
                BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) obj;
                int i3 = BaseAlbumFragment.R1;
                Intrinsics.checkNotNullParameter(baseAlbumFragment, "this$0");
                BaseListAdapter<vbb> O3 = baseAlbumFragment.O3();
                vei vei = O3.h;
                vei.f11210a = -1;
                vei.b = -1;
                O3.N();
                return;
            case 3:
                Context context2 = (Context) obj;
                Intrinsics.checkNotNullParameter(context2, "$context");
                wcl.d(context2);
                return;
            case 4:
                int i4 = ImageQualityEnhanceIntroductionDialogBuilder.g;
                ((EffectiveAnimationView) obj).playAnimation();
                return;
            case 5:
                zbl.a.a((r52) obj);
                return;
            case 6:
                WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = (WatermarkPersonalizedEditSection) obj;
                int i5 = WatermarkPersonalizedEditSection.i1;
                Intrinsics.checkNotNullParameter(watermarkPersonalizedEditSection, "this$0");
                if (watermarkPersonalizedEditSection.A) {
                    watermarkPersonalizedEditSection.J0().a(0);
                    return;
                }
                return;
            default:
                muc muc = (muc) obj;
                CpuFrequencyManager.Action action = muc.k;
                muc.getClass();
                String i6 = uam.i();
                if (TextUtils.isEmpty(i6)) {
                    kg8.K("MemoriesManager", "createVideoFileForSend dateTime is null", null);
                    return;
                }
                int i7 = R$string.videoeditor_video_editor_disk_space_not_enough;
                VideoStorageHelper.VideoType videoType = VideoStorageHelper.VideoType.MEMORIES;
                String f = oj5.i.f();
                Context context3 = muc.b;
                tt7 b = VideoStorageHelper.b(context3, videoType, f, i7);
                muc.f = b;
                if (b == null) {
                    kg8.K("MemoriesManager", "createVideoFileForSend saveDir is null", null);
                    return;
                }
                VideoStorageHelper.c(context3, videoType, null);
                String str = "Story_" + i6 + ".mp4";
                muc.g = str;
                rdn.h(context3, "key_memories_video_pref", str);
                tt7 tt7 = new tt7(muc.f, muc.g);
                kg8.e("MemoriesManager", "createVideoFileForSend, mVideoFileName = " + muc.g + ", file = " + tt7, null);
                CpuFrequencyManager.a(muc.k, CloudConfigCtrl.MIN_UPDATE_INTERVAL);
                Uri f2 = rdn.f(context3.getApplicationContext(), tt7, muc.g, System.currentTimeMillis());
                muc.h = f2;
                rdn.h(context3, "key_memories_video_uri_pref", f2.toString());
                String f3 = tt7.f();
                frc frc = muc.f7337a.f7335a;
                Intrinsics.checkNotNull(f3);
                frc.getClass();
                Intrinsics.checkNotNullParameter(f3, "stringUri");
                NvsStreamingContext c = frc.c();
                if (c == null) {
                    kg8.G(3, "MeicamVideoEngine", "saveVideo: NvsStreaming context isn't initialized or has been recycled");
                } else {
                    c.setCustomCompileVideoHeight(VideoUtils.VIDEO_RESOLUTION_1280);
                    NvsTimeline nvsTimeline = frc.q;
                    long b2 = frc.b();
                    if ((frc.u & 4) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 257;
                    } else {
                        i = 1;
                    }
                    boolean compileTimeline = c.compileTimeline(nvsTimeline, 0, b2, f3, 256, 2, i);
                    kg8.b("MeicamVideoEngine", 3, "saveVideo: success ? " + compileTimeline + ", file is " + f3);
                    if (compileTimeline && (context = frc.r) != null && !TextUtils.isEmpty(f3)) {
                        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                        intent.setData(Uri.fromFile(new File(f3)));
                        long currentTimeMillis = System.currentTimeMillis();
                        String str2 = "com.google.android.providers.media.module";
                        String a2 = voe.a(context, new String[]{"com.android.providers.media.module", str2});
                        if (!TextUtils.isEmpty(a2)) {
                            str2 = a2;
                        }
                        StringBuilder a3 = yxh.a("getMediaProviderPackageName packageName =  ", str2, ", cost time = ");
                        a3.append(System.currentTimeMillis() - currentTimeMillis);
                        kg8.b("MeicamVideoEngine", 3, a3.toString());
                        intent.setPackage(str2);
                        context.sendBroadcast(intent, (String) y11.h.f12354a.getValue());
                    }
                }
                int i8 = R$string.videoeditor_memories_dialog_video_creating;
                h6i.a aVar = new h6i.a(context3, true);
                COUIThemeOverlay.getInstance().applyThemeOverlays(aVar.c());
                aVar.l(context3.getResources().getString(17039360), new ztc(muc, 0));
                aVar.i(i8);
                aVar.e(false);
                h6i k = aVar.a();
                k.k();
                muc.i = k;
                ogj.g(k.e());
                muc.e = System.currentTimeMillis();
                return;
        }
    }
}
